package com.bezkoder.spring.login.controladorExcepciones.excepcionesPropias;

import com.bezkoder.spring.login.controladorExcepciones.estructuraExcepciones.CodigoError;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public abstract class GestionClientesRuntimeException extends RuntimeException {

  protected CodigoError codigoError;

  public abstract String formatException();
}
