/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import com.anaptecs.jeaf.core.api.LoadStrategy;

/**
 * Class defines load strategy for class person and its depending objects. The class can be used to tell a service which
 * associations of a person should also be returned when the service returns one or more persons.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public final class PersonLoadStrategy implements LoadStrategy {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant load strategy object to load all associations.
   */
  public static final PersonLoadStrategy LOAD_ALL = new PersonLoadStrategy(true);

  /**
   * Constant load strategy object to load none of the associations.
   */
  public static final PersonLoadStrategy LOAD_NONE = new PersonLoadStrategy(false);

  /**
   * Attribute can be used to load all addresses of an user account. The addresses of an user account can only be loaded
   * if its person data is also loaded.
   */
  private final boolean loadAddresses;

  /**
   * Initialize object.
   */
  public PersonLoadStrategy( boolean pLoadAddresses ) {
    loadAddresses = pLoadAddresses;
  }

  /**
   * Attribute can be used to load all addresses of an user account. The addresses of an user account can only be loaded
   * if its person data is also loaded.
   */
  public boolean loadAddresses( ) {
    return loadAddresses;
  }
}