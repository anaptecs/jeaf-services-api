/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

/**
 * Enumeration describes the status of a user account.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public enum UserState {
  /**
   * Status LOCKED means that the user account is locked and the user can't login or anaything else on the desktop.
   */
  LOCKED,
  /**
   * Status ACTIVE means that the user account is valid and not locked.
   */
  ACTIVE;
}