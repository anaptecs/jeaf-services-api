/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import com.anaptecs.jeaf.core.api.LoadStrategy;

/**
 * Class defines load strategy for user account and its depending objects. The class can be used to tell a service which
 * associations of an user account should also be returned when the service returns one or more user accounts.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public final class UserAccountLoadStrategy implements LoadStrategy {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant load strategy object to load all associations.
   */
  public static final UserAccountLoadStrategy LOAD_ALL = new UserAccountLoadStrategy(true, true, true, true);

  /**
   * Constant load strategy object to load none of the associations.
   */
  public static final UserAccountLoadStrategy LOAD_NONE = new UserAccountLoadStrategy(false, false, false, false);

  /**
   * Attribute can be used to load all roles of an user account.
   */
  private final boolean loadPermissions;

  /**
   * Attribute can be used to load all authorization types of an user account.
   */
  private final boolean loadAuthorizationTypes;

  /**
   * Attribute can be used to load all person data of a user account.
   */
  private final boolean loadPerson;

  /**
   * Attribute can be used to load all addresses of an user account. The addresses of an user account can only be loaded
   * if its person data is also loaded.
   */
  private final boolean loadAddresses;

  /**
   * Initialize object.
   */
  public UserAccountLoadStrategy( boolean pLoadPermissions, boolean pLoadAuthorizationTypes, boolean pLoadPerson,
      boolean pLoadAddresses ) {
    loadPermissions = pLoadPermissions;
    loadAuthorizationTypes = pLoadAuthorizationTypes;
    loadPerson = pLoadPerson;
    loadAddresses = pLoadAddresses;
  }

  /**
   * Attribute can be used to load all roles of an user account.
   */
  public boolean loadPermissions( ) {
    return loadPermissions;
  }

  /**
   * Attribute can be used to load all authorization types of an user account.
   */
  public boolean loadAuthorizationTypes( ) {
    return loadAuthorizationTypes;
  }

  /**
   * Attribute can be used to load all person data of a user account.
   */
  public boolean loadPerson( ) {
    return loadPerson;
  }

  /**
   * Attribute can be used to load all addresses of an user account. The addresses of an user account can only be loaded
   * if its person data is also loaded.
   */
  public boolean loadAddresses( ) {
    return loadAddresses;
  }
}