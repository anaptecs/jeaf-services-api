/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import com.anaptecs.jeaf.core.api.QueryObject;

/**
 * Class defines the criteria that can be used to query user accounts. If more than one criteria is set they are
 * conjuncted by a logical AND.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class UserAccountQuery extends QueryObject {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "queryString".
   */
  public static final String QUERYSTRING = "queryString";

  /**
   * Constant for the name of attribute "active".
   */
  public static final String ACTIVE = "active";

  /**
   * Constant for the name of attribute "exists".
   */
  public static final String EXISTS = "exists";

  /**
   * Constant for the name of attribute "userRole".
   */
  public static final String USERROLE = "userRole";

  /**
   * Attribute for quering user accounts by a search string. The search string will be used to query several fields.
   */
  private String queryString;

  private Boolean active;

  private Boolean exists;

  /**
   * Attribute to filter for users with a specific role.
   */
  private String userRole;

  /**
   * Initialize object. Nothing special to do.
   */
  public UserAccountQuery( ) {
    // Nothing to do.
  }

  /**
   * Method returns attribute {@link #queryString}.<br/>
   * Attribute for quering user accounts by a search string. The search string will be used to query several fields.
   *
   * @return {@link String} Value to which {@link #queryString} is set.
   */
  public String getQueryString( ) {
    return queryString;
  }

  /**
   * Method sets attribute {@link #queryString}.<br/>
   * Attribute for quering user accounts by a search string. The search string will be used to query several fields.
   *
   * @param pQueryString Value to which {@link #queryString} should be set.
   */
  public void setQueryString( String pQueryString ) {
    // Assign value to attribute
    queryString = pQueryString;
  }

  /**
   * Method returns attribute {@link #active}.<br/>
   *
   * @return {@link Boolean} Value to which {@link #active} is set.
   */
  public Boolean getActive( ) {
    return active;
  }

  /**
   * Method sets attribute {@link #active}.<br/>
   *
   * @param pActive Value to which {@link #active} should be set.
   */
  public void setActive( Boolean pActive ) {
    // Assign value to attribute
    active = pActive;
  }

  /**
   * Method returns attribute {@link #exists}.<br/>
   *
   * @return {@link Boolean} Value to which {@link #exists} is set.
   */
  public Boolean getExists( ) {
    return exists;
  }

  /**
   * Method sets attribute {@link #exists}.<br/>
   *
   * @param pExists Value to which {@link #exists} should be set.
   */
  public void setExists( Boolean pExists ) {
    // Assign value to attribute
    exists = pExists;
  }

  /**
   * Method returns attribute {@link #userRole}.<br/>
   * Attribute to filter for users with a specific role.
   *
   * @return {@link String} Value to which {@link #userRole} is set.
   */
  public String getUserRole( ) {
    return userRole;
  }

  /**
   * Method sets attribute {@link #userRole}.<br/>
   * Attribute to filter for users with a specific role.
   *
   * @param pUserRole Value to which {@link #userRole} should be set.
   */
  public void setUserRole( String pUserRole ) {
    // Assign value to attribute
    userRole = pUserRole;
  }

  /**
   * Method returns a StringBuilder that can be used to create a String representation of this object. The returned
   * StringBuilder also takes care about attributes of super classes.
   *
   * @return {@link StringBuilder} StringBuilder representing this object. The method never returns null.
   */
  public StringBuilder toStringBuilder( String pIndent ) {
    StringBuilder lBuilder = new StringBuilder();
    lBuilder.append(pIndent);
    lBuilder.append(this.getClass().getName());
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("queryString: ");
    lBuilder.append(queryString);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("active: ");
    lBuilder.append(active);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("exists: ");
    lBuilder.append(exists);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("userRole: ");
    lBuilder.append(userRole);
    lBuilder.append(System.lineSeparator());
    return lBuilder;
  }

  /**
   * Method creates a new String with the values of all attributes of this class. All references to other objects will
   * be ignored.
   *
   * @return {@link String} String representation of this object. The method never returns null.
   */
  @Override
  public String toString( ) {
    return this.toStringBuilder("").toString();
  }
}