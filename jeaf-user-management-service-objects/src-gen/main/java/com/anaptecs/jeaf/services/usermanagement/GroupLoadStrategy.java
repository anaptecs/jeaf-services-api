/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import com.anaptecs.jeaf.core.api.LoadStrategy;

public final class GroupLoadStrategy implements LoadStrategy {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant load strategy object to load all associations.
   */
  public static final GroupLoadStrategy LOAD_ALL = new GroupLoadStrategy(true, true, true, true, true);

  /**
   * Constant load strategy object to load none of the associations.
   */
  public static final GroupLoadStrategy LOAD_NONE = new GroupLoadStrategy(false, false, false, false, false);

  private final boolean loadPersons;

  private final boolean loadPermissions;

  private final boolean loadRecursive;

  private final boolean loadAUthorizationTypes;

  private final boolean loadUserAccounts;

  /**
   * Initialize object.
   */
  public GroupLoadStrategy( boolean pLoadPersons, boolean pLoadPermissions, boolean pLoadRecursive,
      boolean pLoadAUthorizationTypes, boolean pLoadUserAccounts ) {
    loadPersons = pLoadPersons;
    loadPermissions = pLoadPermissions;
    loadRecursive = pLoadRecursive;
    loadAUthorizationTypes = pLoadAUthorizationTypes;
    loadUserAccounts = pLoadUserAccounts;
  }

  public boolean loadPersons( ) {
    return loadPersons;
  }

  public boolean loadPermissions( ) {
    return loadPermissions;
  }

  public boolean loadRecursive( ) {
    return loadRecursive;
  }

  public boolean loadAUthorizationTypes( ) {
    return loadAUthorizationTypes;
  }

  public boolean loadUserAccounts( ) {
    return loadUserAccounts;
  }
}