/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.scheduling;

/**
 * Enumeration describes the reason why a task was executed.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public enum ExecutionTrigger {
  /**
   * The task was started manual.
   */
  MANUAL,
  /**
   * The task was executed because his execution time was reached.
   */
  TIME;
}