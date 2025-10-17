package com.students.technical.domain.exceptions;

import com.students.technical.domain.util.ErrorMessage;

public class ExistingField extends RuntimeException {
  public ExistingField() {
    super(ErrorMessage.EXISTING_FIELD.getMessage());
  }
}
