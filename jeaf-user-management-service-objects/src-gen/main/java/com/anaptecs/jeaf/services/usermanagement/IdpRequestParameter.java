/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;

/**
 * Some identity providers support / require parameters that are send to them as part of an authentication request
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class IdpRequestParameter implements ServiceObject {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "key".
   */
  public static final String KEY = "key";

  /**
   * Constant for the name of attribute "value".
   */
  public static final String VALUE = "value";

  /**
   * Key of the represented request parameter.
   */
  private String key;

  /**
   * Value of the represented request parameter.
   */
  private String value;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected IdpRequestParameter( ) {
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected IdpRequestParameter( Builder pBuilder ) {
    // Ensure that builder is not null.
    Check.checkInvalidParameterNull(pBuilder, "pBuilder");
    // Read attribute values from builder.
    key = pBuilder.key;
    value = pBuilder.value;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new IdpRequestParameter objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>IdpRequestParameter</code>.
   */
  public static class Builder {
    /**
     * Key of the represented request parameter.
     */
    private String key;

    /**
     * Value of the represented request parameter.
     */
    private String value;

    /**
     * Use {@link IdpRequestParameter#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link IdpRequestParameter#builder(IdpRequestParameter)} instead of private constructor to create new
     * builder.
     */
    protected Builder( IdpRequestParameter pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setKey(pObject.key);
        this.setValue(pObject.value);
      }
    }

    /**
     * Method sets attribute {@link #key}.<br/>
     *
     * @param pKey Value to which {@link #key} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setKey( String pKey ) {
      // Assign value to attribute
      key = pKey;
      return this;
    }

    /**
     * Method sets attribute {@link #value}.<br/>
     *
     * @param pValue Value to which {@link #value} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setValue( String pValue ) {
      // Assign value to attribute
      value = pValue;
      return this;
    }

    /**
     * Method creates a new instance of class IdpRequestParameter. The object will be initialized with the values of the
     * builder.
     *
     * @return IdpRequestParameter Created object. The method never returns null.
     */
    public IdpRequestParameter build( ) {
      return new IdpRequestParameter(this);
    }

    /**
     * Method creates a new validated instance of class IdpRequestParameter. The object will be initialized with the
     * values of the builder and validated afterwards.
     *
     * @return IdpRequestParameter Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public IdpRequestParameter buildValidated( ) throws ConstraintViolationException {
      IdpRequestParameter lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns attribute {@link #key}.<br/>
   * Key of the represented request parameter.
   *
   * @return {@link String} Value to which {@link #key} is set.
   */
  public String getKey( ) {
    return key;
  }

  /**
   * Method sets attribute {@link #key}.<br/>
   * Key of the represented request parameter.
   *
   * @param pKey Value to which {@link #key} should be set.
   */
  public void setKey( String pKey ) {
    // Assign value to attribute
    key = pKey;
  }

  /**
   * Method returns attribute {@link #value}.<br/>
   * Value of the represented request parameter.
   *
   * @return {@link String} Value to which {@link #value} is set.
   */
  public String getValue( ) {
    return value;
  }

  /**
   * Method sets attribute {@link #value}.<br/>
   * Value of the represented request parameter.
   *
   * @param pValue Value to which {@link #value} should be set.
   */
  public void setValue( String pValue ) {
    // Assign value to attribute
    value = pValue;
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
    lBuilder.append("key: ");
    lBuilder.append(key);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("value: ");
    lBuilder.append(value);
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

  /**
   * Method creates a new builder and initializes it with the data of this object.
   *
   * @return {@link Builder} New builder that can be used to create new IdpRequestParameter objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}