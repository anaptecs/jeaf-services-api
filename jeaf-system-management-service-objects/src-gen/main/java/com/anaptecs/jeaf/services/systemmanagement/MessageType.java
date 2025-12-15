/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

/**
 * Enumeration describes all possible types of message definitions.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public enum MessageType {
  /**
   * A localized string may be any string that has translations such as labels on a user interface or anything else.
   */
  LOCALIZED_STRING,
  /**
   * Type &quot;Info&quot; describes info messages that are used by an application. Type &quot;Info&quot; is intended to
   * be used for messages that are used by an application either in log files or to inform the user about something.
   */
  INFO,
  /**
   * Type &quot;Error&quot; is intended to be used for error messages such as in exceptions.
   */
  ERROR;
}