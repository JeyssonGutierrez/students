package com.students.technical.domain.exceptions;

import com.students.technical.domain.util.ErrorMessage;

public class FieldsRequired extends RuntimeException {
  public FieldsRequired() {
    super(ErrorMessage.FIELDS_REQUIRED.getMessage());
  }
}
