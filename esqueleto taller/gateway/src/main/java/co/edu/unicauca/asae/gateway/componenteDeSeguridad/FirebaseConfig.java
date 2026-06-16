package co.edu.unicauca.asae.gateway.componenteDeSeguridad;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

@Configuration
public class FirebaseConfig {

    @Bean
    public FirebaseApp initializeFirebase() throws IOException {
        // Carga las credenciales desde un archivo EXTERNO (no empaquetado en el JAR),
        // para no exponer el secreto al subir la imagen a Docker Hub.
        // Prioridad: variable de entorno FIREBASE_CREDENTIALS_PATH (usada en Docker),
        // luego rutas relativas para desarrollo local, y por último el classpath.
        GoogleCredentials credentials;
        try (InputStream credentialsStream = abrirCredenciales()) {
            credentials = GoogleCredentials.fromStream(credentialsStream);
        }

        // Inicializa Firebase Admin SDK
        FirebaseOptions options = FirebaseOptions.builder()
            .setCredentials(credentials)
            // La siguiente línea es opcional si usas servicios como Realtime Database/Storage
            // .setDatabaseUrl("https://<YOUR_PROJECT_ID>.firebaseio.com")
            .build();

        if (FirebaseApp.getApps().isEmpty()) {
            return FirebaseApp.initializeApp(options);
        } else {
            return FirebaseApp.getInstance();
        }
    }

    private InputStream abrirCredenciales() throws IOException {
        String[] rutas = {
            System.getenv("FIREBASE_CREDENTIALS_PATH"), // Docker (volumen montado)
            "secrets/serviceAccountKey.json",            // dev local desde la raíz del proyecto
            "../secrets/serviceAccountKey.json"          // dev local desde el directorio del módulo
        };
        for (String ruta : rutas) {
            if (ruta != null && !ruta.isBlank()) {
                File archivo = new File(ruta);
                if (archivo.exists()) {
                    return new FileInputStream(archivo);
                }
            }
        }
        // Último recurso: classpath (copia local en src/main/resources, ignorada por git)
        Resource resource = new PathMatchingResourcePatternResolver()
            .getResource("classpath:serviceAccountKey.json");
        if (!resource.exists()) {
            throw new IOException("No se encontró serviceAccountKey.json. "
                + "Define FIREBASE_CREDENTIALS_PATH o coloca el archivo en la carpeta secrets/.");
        }
        return resource.getInputStream();
    }
}
