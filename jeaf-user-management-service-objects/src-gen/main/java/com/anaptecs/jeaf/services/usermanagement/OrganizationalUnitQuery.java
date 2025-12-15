/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import com.anaptecs.jeaf.core.api.QueryObject;

/**
 * Class describes the criteria that can be used to query organizational units. If more than one criteria is set they
 * are conjuncted by a logical AND.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class OrganizationalUnitQuery extends QueryObject {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "acronym".
   */
  public static final String ACRONYM = "acronym";

  /**
   * Constant for the name of attribute "topLevelElement".
   */
  public static final String TOPLEVELELEMENT = "topLevelElement";

  /**
   * Constant for the name of attribute "city".
   */
  public static final String CITY = "city";

  /**
   * Constant for the name of attribute "postalCode".
   */
  public static final String POSTALCODE = "postalCode";

  /**
   * Query string for the name of the organization unit. The query string is used as part of a LIKE statement and thus
   * no SQL specific characters have to be added.
   */
  private String name;

  /**
   * Query string for the acronym of the organizational unit. The query string is used as part of a LIKE statement and
   * thus no SQL specific characters have to be added.
   */
  private String acronym;

  /**
   * Attribute defines if only units should be searched that are top level elements or not. If the attribute is set to
   * true only organizational elements with no parent should be found. If the attribute is false only non top level
   * elements units should be returned. If the attribute is unset it does not matter.
   */
  private Boolean topLevelElement;

  /**
   * Query string for the name of the city. The query string is used as part of a LIKE statement and thus no SQL
   * specific characters have to be added.
   */
  private String city;

  /**
   * Starting number of the postal code as query criteria. The criteria is used as part of a LIKE statement.
   */
  private Integer postalCode;

  /**
   * Initialize object. Nothing special to do.
   */
  public OrganizationalUnitQuery( ) {
    // Nothing to do.
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   * Query string for the name of the organization unit. The query string is used as part of a LIKE statement and thus
   * no SQL specific characters have to be added.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Query string for the name of the organization unit. The query string is used as part of a LIKE statement and thus
   * no SQL specific characters have to be added.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #acronym}.<br/>
   * Query string for the acronym of the organizational unit. The query string is used as part of a LIKE statement and
   * thus no SQL specific characters have to be added.
   *
   * @return {@link String} Value to which {@link #acronym} is set.
   */
  public String getAcronym( ) {
    return acronym;
  }

  /**
   * Method sets attribute {@link #acronym}.<br/>
   * Query string for the acronym of the organizational unit. The query string is used as part of a LIKE statement and
   * thus no SQL specific characters have to be added.
   *
   * @param pAcronym Value to which {@link #acronym} should be set.
   */
  public void setAcronym( String pAcronym ) {
    // Assign value to attribute
    acronym = pAcronym;
  }

  /**
   * Method returns attribute {@link #topLevelElement}.<br/>
   * Attribute defines if only units should be searched that are top level elements or not. If the attribute is set to
   * true only organizational elements with no parent should be found. If the attribute is false only non top level
   * elements units should be returned. If the attribute is unset it does not matter.
   *
   * @return {@link Boolean} Value to which {@link #topLevelElement} is set.
   */
  public Boolean getTopLevelElement( ) {
    return topLevelElement;
  }

  /**
   * Method sets attribute {@link #topLevelElement}.<br/>
   * Attribute defines if only units should be searched that are top level elements or not. If the attribute is set to
   * true only organizational elements with no parent should be found. If the attribute is false only non top level
   * elements units should be returned. If the attribute is unset it does not matter.
   *
   * @param pTopLevelElement Value to which {@link #topLevelElement} should be set.
   */
  public void setTopLevelElement( Boolean pTopLevelElement ) {
    // Assign value to attribute
    topLevelElement = pTopLevelElement;
  }

  /**
   * Method returns attribute {@link #city}.<br/>
   * Query string for the name of the city. The query string is used as part of a LIKE statement and thus no SQL
   * specific characters have to be added.
   *
   * @return {@link String} Value to which {@link #city} is set.
   */
  public String getCity( ) {
    return city;
  }

  /**
   * Method sets attribute {@link #city}.<br/>
   * Query string for the name of the city. The query string is used as part of a LIKE statement and thus no SQL
   * specific characters have to be added.
   *
   * @param pCity Value to which {@link #city} should be set.
   */
  public void setCity( String pCity ) {
    // Assign value to attribute
    city = pCity;
  }

  /**
   * Method returns attribute {@link #postalCode}.<br/>
   * Starting number of the postal code as query criteria. The criteria is used as part of a LIKE statement.
   *
   * @return {@link Integer} Value to which {@link #postalCode} is set.
   */
  public Integer getPostalCode( ) {
    return postalCode;
  }

  /**
   * Method sets attribute {@link #postalCode}.<br/>
   * Starting number of the postal code as query criteria. The criteria is used as part of a LIKE statement.
   *
   * @param pPostalCode Value to which {@link #postalCode} should be set.
   */
  public void setPostalCode( Integer pPostalCode ) {
    // Assign value to attribute
    postalCode = pPostalCode;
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
    lBuilder.append("name: ");
    lBuilder.append(name);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("acronym: ");
    lBuilder.append(acronym);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("topLevelElement: ");
    lBuilder.append(topLevelElement);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("city: ");
    lBuilder.append(city);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("postalCode: ");
    lBuilder.append(postalCode);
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