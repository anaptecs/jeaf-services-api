/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import com.anaptecs.jeaf.core.api.LoadStrategy;

public final class LocalizationLoadStrategy implements LoadStrategy {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant load strategy object to load all associations.
   */
  public static final LocalizationLoadStrategy LOAD_ALL = new LocalizationLoadStrategy(true, true);

  /**
   * Constant load strategy object to load none of the associations.
   */
  public static final LocalizationLoadStrategy LOAD_NONE = new LocalizationLoadStrategy(false, false);

  private final boolean loadValidityPeriods;

  private final boolean loadMessageDefinitions;

  /**
   * Initialize object.
   */
  public LocalizationLoadStrategy( boolean pLoadValidityPeriods, boolean pLoadMessageDefinitions ) {
    loadValidityPeriods = pLoadValidityPeriods;
    loadMessageDefinitions = pLoadMessageDefinitions;
  }

  public boolean loadValidityPeriods( ) {
    return loadValidityPeriods;
  }

  public boolean loadMessageDefinitions( ) {
    return loadMessageDefinitions;
  }
}