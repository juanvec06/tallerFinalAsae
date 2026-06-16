import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { BehaviorSubject, Observable, of, throwError } from 'rxjs';
import { catchError, map, switchMap, tap } from 'rxjs/operators';

/** Respuesta del microservicio de autenticación (MessageResponseDTO) */
interface CustomTokenResponse {
  message: string;
  token: string;
}

/** Respuesta de Firebase Identity Toolkit al intercambiar el custom token */
interface FirebaseSignInResponse {
  idToken: string;
  refreshToken: string;
  expiresIn: string;
  isNewUser?: boolean;
}

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  /** API Gateway -> microservicio de autenticación */
  private authUrl = 'http://localhost:5004/api/auth/authen';

  /** Firebase Identity Toolkit: intercambia el custom token por un ID token */
  private firebaseApiKey = 'AIzaSyCKYWywizujtVG55ljUEtHZm7nq4EGRMQQ';
  private firebaseUrl =
    `https://identitytoolkit.googleapis.com/v1/accounts:signInWithCustomToken?key=${this.firebaseApiKey}`;

  private httpHeaders = new HttpHeaders({ 'Content-Type': 'application/json' });

  /** Estado de sesión reactivo para que el shell reaccione al login/logout */
  private idTokenSubject = new BehaviorSubject<string | null | undefined>(this.leerTokenGuardado());
  idToken$ = this.idTokenSubject.asObservable();
  autenticado$ = this.idTokenSubject.asObservable().pipe(map(token => !!token));

  private usuarioSubject = new BehaviorSubject<string | null | undefined>(localStorage.getItem('username'));
  usuario$ = this.usuarioSubject.asObservable();

  constructor(private http: HttpClient) {}

  /**
   * Flujo completo de inicio de sesión:
   * 1. Obtiene el custom token del microservicio de autenticación.
   * 2. Lo intercambia por un ID token de Firebase.
   * 3. Guarda el ID token y publica el estado de sesión.
   */
  login(username: string, password: string): Observable<string> {
    return this.obtenerCustomToken(username, password).pipe(
      switchMap(customToken => this.intercambiarPorIdToken(customToken)),
      tap(idToken => this.guardarSesion(idToken, username)),
      catchError(error => this.manejarError(error))
    );
  }

  /** Paso 1: POST localhost:5004/api/auth/authen -> custom token */
  private obtenerCustomToken(username: string, password: string): Observable<string> {
    const body = { username, password };
    return this.http
      .post<CustomTokenResponse>(this.authUrl, body, { headers: this.httpHeaders })
      .pipe(map(respuesta => respuesta.token));
  }

  /** Paso 2: POST a Firebase -> ID token */
  private intercambiarPorIdToken(customToken: string): Observable<string> {
    const body = { token: customToken, returnSecureToken: true };
    return this.http
      .post<FirebaseSignInResponse>(this.firebaseUrl, body, { headers: this.httpHeaders })
      .pipe(map(respuesta => respuesta.idToken));
  }

  private guardarSesion(idToken: string, username: string): void {
    localStorage.setItem('idToken', idToken);
    localStorage.setItem('username', username);
    this.idTokenSubject.next(idToken);
    this.usuarioSubject.next(username);
  }

  logout(): void {
    localStorage.removeItem('idToken');
    localStorage.removeItem('username');
    this.idTokenSubject.next(null);
    this.usuarioSubject.next(null);
  }

  getIdToken(): string | null | undefined {
    return this.idTokenSubject.value;
  }

  estaAutenticado(): boolean {
    return !!this.idTokenSubject.value;
  }

  private leerTokenGuardado(): string | null | undefined {
    return localStorage.getItem('idToken');
  }

  private manejarError(error: any): Observable<never> {
    let mensaje = 'No se pudo iniciar sesión. Intenta de nuevo.';

    // Error del microservicio de autenticación (credenciales inválidas, etc.)
    if (error?.error?.message) {
      mensaje = error.error.message;
    } else if (error?.error?.error) {
      // Estructura de error de Firebase: { error: { message: "..." } } o { error: "..." }
      mensaje = typeof error.error.error === 'string'
        ? error.error.error
        : error.error.error.message ?? mensaje;
    } else if (error?.status === 0) {
      mensaje = 'No se pudo conectar con el servidor de autenticación.';
    }

    return throwError(() => new Error(mensaje));
  }
}
