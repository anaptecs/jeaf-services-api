/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

/**
 * Enumeration describes how an object should be accessed.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public enum ObjectAccessMode {
  /**
   * Read access to an object.
   */
  READ,
  /**
   * Write / update access to an object.
   */
  WRITE,
  /**
   * Delete access for an object.
   */
  DELETE;
}