/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

/**
 * Enumeration defines the possible login protocols that may be used by login providers. Depending on the login protocol
 * the login mechanism has to act different.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public enum LoginProtocol {
  /**
   * Type for JAAS based login providers. In case of JAAS a simple login through Java's Servlet API e.g can be
   * performed. This is the default for JEE applications.<br/>
   * JAAS based login providers do not need any external URLs or redirect URLs.
   */
  JAAS,
  /**
   * Type for SAML based login providers. In case of SAML during login some external services is called for the purpose
   * of authenticating a user. When the login was success full the service makes a redirect back to a special URL
   * sending a token for the authenticated user.<br/>
   * <br/>
   * Using SAML so called 2-factor-authentication can be realized.
   */
  SAML;
}