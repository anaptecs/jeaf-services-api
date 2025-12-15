/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.scheduling;

/**
 * Enumeration describes the possible states of scheduled task.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public enum TaskState {
  /**
   * The task has been scheduled.
   */
  SCHEDULED,
  /**
   * The task has been locked by the scheduler in order to execute it.
   */
  LOCKED,
  /**
   * The task has been executed and will not be scheduled again.
   */
  EXECUTED,
  /**
   * The task has been stopped.
   */
  STOPPED;
}