package com.bezkoder.spring.login.controladorExcepciones.excepcionesPropias;

import com.bezkoder.spring.login.controladorExcepciones.estructuraExcepciones.CodigoError;

public class CredencialesIncorrectas extends GestionClientesRuntimeException {

  private static final String FORMATO_EXCEPCION = "%s - Credenciales incorrectas: %s";

  private final String credenciales;

  public CredencialesIncorrectas(final String credenciales) {
    super(CodigoError.CREDENCIALES_INVALIDAS);
    this.credenciales = credenciales;
  }

  @Override
  public String formatException() {
    return String.format(FORMATO_EXCEPCION, codigoError.getCodigo(), credenciales);
  }
}
