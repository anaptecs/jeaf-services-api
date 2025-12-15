/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import com.anaptecs.jeaf.core.api.QueryObject;
import com.anaptecs.jeaf.xfun.types.Gender;
import com.anaptecs.jeaf.xfun.types.Period;

/**
 * Class defines the criteria that can be used to query persons. If more than one criteria is set they are conjuncted by
 * a logical AND.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class PersonQuery extends QueryObject {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "firstName".
   */
  public static final String FIRSTNAME = "firstName";

  /**
   * Constant for the name of attribute "loginName".
   */
  public static final String LOGINNAME = "loginName";

  /**
   * Constant for the name of attribute "gender".
   */
  public static final String GENDER = "gender";

  /**
   * Constant for the name of attribute "postalCode".
   */
  public static final String POSTALCODE = "postalCode";

  /**
   * Constant for the name of attribute "city".
   */
  public static final String CITY = "city";

  /**
   * Constant for the name of attribute "dateOfBirthPeriod".
   */
  public static final String DATEOFBIRTHPERIOD = "dateOfBirthPeriod";

  /**
   * Query string for the family name of the person. The query string is used as part of a LIKE statement and thus no
   * SQL specific characters have to be added.
   */
  private String name;

  /**
   * Query string for the first name of the person. The query string is used as part of a LIKE statement and thus no SQL
   * specific characters have to be added.
   */
  private String firstName;

  /**
   * Query string for the login name of the user account that belongs to the person. The query string is used as part of
   * a LIKE statement and thus no SQL specific characters have to be added.
   */
  private String loginName;

  /**
   * Criteria for querying a person by its gender.
   */
  private Gender gender;

  /**
   * Starting number of the postal code as query criteria. The criteria is used as part of a LIKE statement.
   */
  private Integer postalCode;

  /**
   * Query string for the name of the city. The query string is used as part of a LIKE statement and thus no SQL
   * specific characters have to be added.
   */
  private String city;

  /**
   * Period of time within which the query person should be born in. As all periods the period may be unlimited or
   * partly open.
   */
  private Period dateOfBirthPeriod;

  /**
   * Initialize object. Nothing special to do.
   */
  public PersonQuery( ) {
    // Nothing to do.
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   * Query string for the family name of the person. The query string is used as part of a LIKE statement and thus no
   * SQL specific characters have to be added.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Query string for the family name of the person. The query string is used as part of a LIKE statement and thus no
   * SQL specific characters have to be added.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #firstName}.<br/>
   * Query string for the first name of the person. The query string is used as part of a LIKE statement and thus no SQL
   * specific characters have to be added.
   *
   * @return {@link String} Value to which {@link #firstName} is set.
   */
  public String getFirstName( ) {
    return firstName;
  }

  /**
   * Method sets attribute {@link #firstName}.<br/>
   * Query string for the first name of the person. The query string is used as part of a LIKE statement and thus no SQL
   * specific characters have to be added.
   *
   * @param pFirstName Value to which {@link #firstName} should be set.
   */
  public void setFirstName( String pFirstName ) {
    // Assign value to attribute
    firstName = pFirstName;
  }

  /**
   * Method returns attribute {@link #loginName}.<br/>
   * Query string for the login name of the user account that belongs to the person. The query string is used as part of
   * a LIKE statement and thus no SQL specific characters have to be added.
   *
   * @return {@link String} Value to which {@link #loginName} is set.
   */
  public String getLoginName( ) {
    return loginName;
  }

  /**
   * Method sets attribute {@link #loginName}.<br/>
   * Query string for the login name of the user account that belongs to the person. The query string is used as part of
   * a LIKE statement and thus no SQL specific characters have to be added.
   *
   * @param pLoginName Value to which {@link #loginName} should be set.
   */
  public void setLoginName( String pLoginName ) {
    // Assign value to attribute
    loginName = pLoginName;
  }

  /**
   * Method returns attribute {@link #gender}.<br/>
   * Criteria for querying a person by its gender.
   *
   * @return {@link Gender} Value to which {@link #gender} is set.
   */
  public Gender getGender( ) {
    return gender;
  }

  /**
   * Method sets attribute {@link #gender}.<br/>
   * Criteria for querying a person by its gender.
   *
   * @param pGender Value to which {@link #gender} should be set.
   */
  public void setGender( Gender pGender ) {
    // Assign value to attribute
    gender = pGender;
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
   * Method returns attribute {@link #dateOfBirthPeriod}.<br/>
   * Period of time within which the query person should be born in. As all periods the period may be unlimited or
   * partly open.
   *
   * @return {@link Period} Value to which {@link #dateOfBirthPeriod} is set.
   */
  public Period getDateOfBirthPeriod( ) {
    return dateOfBirthPeriod;
  }

  /**
   * Method sets attribute {@link #dateOfBirthPeriod}.<br/>
   * Period of time within which the query person should be born in. As all periods the period may be unlimited or
   * partly open.
   *
   * @param pDateOfBirthPeriod Value to which {@link #dateOfBirthPeriod} should be set.
   */
  public void setDateOfBirthPeriod( Period pDateOfBirthPeriod ) {
    // Assign value to attribute
    dateOfBirthPeriod = pDateOfBirthPeriod;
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
    lBuilder.append("firstName: ");
    lBuilder.append(firstName);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("loginName: ");
    lBuilder.append(loginName);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("gender: ");
    lBuilder.append(gender);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("postalCode: ");
    lBuilder.append(postalCode);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("city: ");
    lBuilder.append(city);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("dateOfBirthPeriod: ");
    lBuilder.append(dateOfBirthPeriod);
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