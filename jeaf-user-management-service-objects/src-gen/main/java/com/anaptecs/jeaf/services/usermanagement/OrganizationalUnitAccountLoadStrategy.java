/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import com.anaptecs.jeaf.core.api.LoadStrategy;

/**
 * Class defines load strategy for class organizational unit account and its depending objects. The class can be used to
 * tell a service which associations of a organizational unit account should also be returned when the service returns
 * one or more organizational unit accounts.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public final class OrganizationalUnitAccountLoadStrategy implements LoadStrategy {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant load strategy object to load all associations.
   */
  public static final OrganizationalUnitAccountLoadStrategy LOAD_ALL =
      new OrganizationalUnitAccountLoadStrategy(true, true, true, true, true);

  /**
   * Constant load strategy object to load none of the associations.
   */
  public static final OrganizationalUnitAccountLoadStrategy LOAD_NONE =
      new OrganizationalUnitAccountLoadStrategy(false, false, false, false, false);

  private final boolean loadPermissions;

  private final boolean loadAuthorizationTypes;

  private final boolean loadOrganizationalUnit;

  private final boolean loadAddresses;

  private final boolean loadIndentityProviders;

  /**
   * Initialize object.
   */
  public OrganizationalUnitAccountLoadStrategy( boolean pLoadPermissions, boolean pLoadAuthorizationTypes,
      boolean pLoadOrganizationalUnit, boolean pLoadAddresses, boolean pLoadIndentityProviders ) {
    loadPermissions = pLoadPermissions;
    loadAuthorizationTypes = pLoadAuthorizationTypes;
    loadOrganizationalUnit = pLoadOrganizationalUnit;
    loadAddresses = pLoadAddresses;
    loadIndentityProviders = pLoadIndentityProviders;
  }

  public boolean loadPermissions( ) {
    return loadPermissions;
  }

  public boolean loadAuthorizationTypes( ) {
    return loadAuthorizationTypes;
  }

  public boolean loadOrganizationalUnit( ) {
    return loadOrganizationalUnit;
  }

  public boolean loadAddresses( ) {
    return loadAddresses;
  }

  public boolean loadIndentityProviders( ) {
    return loadIndentityProviders;
  }
}