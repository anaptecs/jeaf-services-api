/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import com.anaptecs.jeaf.core.api.LoadStrategy;

/**
 * Class defines load strategy for class organizational unit and its depending objects. The class can be used to tell a
 * service which associations of a organizational unit should also be returned when the service returns one or more
 * organizational units.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public final class OrganizationalUnitLoadStrategy implements LoadStrategy {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant load strategy object to load all associations.
   */
  public static final OrganizationalUnitLoadStrategy LOAD_ALL =
      new OrganizationalUnitLoadStrategy(true, true, true, true, true, true, true);

  /**
   * Constant load strategy object to load none of the associations.
   */
  public static final OrganizationalUnitLoadStrategy LOAD_NONE =
      new OrganizationalUnitLoadStrategy(false, false, false, false, false, false, false);

  /**
   * Attribute can be used load all persons of an organizational unit.
   */
  private final boolean loadPersons;

  /**
   * Attribute can be used to load all addresses of an organizational unit.
   */
  private final boolean loadAddresses;

  /**
   * Attribute can be used to load all roles of an user account.
   */
  private final boolean loadPermissions;

  /**
   * Attribute can be used to load all authorization types of an user account.
   */
  private final boolean loadAuthorizationTypes;

  /**
   * Attribute can be used to recursively load referenced objects. If the attribute is set the other load attributes are
   * applied on every level of the hierarchy of organizational units. Beware that this can cause huge amounts of objects
   * to be loaded from the database and thus may decrease the performance.
   */
  private final boolean loadRecursive;

  private final boolean loadUserAccount;

  private final boolean loadEmployees;

  /**
   * Initialize object.
   */
  public OrganizationalUnitLoadStrategy( boolean pLoadPersons, boolean pLoadAddresses, boolean pLoadPermissions,
      boolean pLoadAuthorizationTypes, boolean pLoadRecursive, boolean pLoadUserAccount, boolean pLoadEmployees ) {
    loadPersons = pLoadPersons;
    loadAddresses = pLoadAddresses;
    loadPermissions = pLoadPermissions;
    loadAuthorizationTypes = pLoadAuthorizationTypes;
    loadRecursive = pLoadRecursive;
    loadUserAccount = pLoadUserAccount;
    loadEmployees = pLoadEmployees;
  }

  /**
   * Attribute can be used load all persons of an organizational unit.
   */
  public boolean loadPersons( ) {
    return loadPersons;
  }

  /**
   * Attribute can be used to load all addresses of an organizational unit.
   */
  public boolean loadAddresses( ) {
    return loadAddresses;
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
   * Attribute can be used to recursively load referenced objects. If the attribute is set the other load attributes are
   * applied on every level of the hierarchy of organizational units. Beware that this can cause huge amounts of objects
   * to be loaded from the database and thus may decrease the performance.
   */
  public boolean loadRecursive( ) {
    return loadRecursive;
  }

  public boolean loadUserAccount( ) {
    return loadUserAccount;
  }

  public boolean loadEmployees( ) {
    return loadEmployees;
  }
}