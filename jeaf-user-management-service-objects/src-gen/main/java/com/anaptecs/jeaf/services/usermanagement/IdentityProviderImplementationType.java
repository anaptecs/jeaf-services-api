/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

/**
 * Enumeration defines the different types of Identity Provider Implementations.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public enum IdentityProviderImplementationType {
  /**
   * JEAF's User Management is used as identity provider
   */
  UserManagement,
  /**
   * An Active Directory is used as identity provider.
   */
  ActiveDirectory,
  /**
   * A OAuthL-based service is used as identity provider.
   */
  OAuth;
}