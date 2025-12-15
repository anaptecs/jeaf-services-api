/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * Class allows the specification of alternative ways of communication. Therefore the class can store a telephone number
 * as well as a nickname in a social network or IMS.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class CommunicationAddress extends Address {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "addressValue".
   */
  public static final String ADDRESSVALUE = "addressValue";

  /**
   * Value of the communication address. This may be a telephone number or nickname of facebook as well. The attribute
   * must not be null and its length is restricted to 128 characters.
   */
  private String addressValue;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected CommunicationAddress( ) {
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected CommunicationAddress( Builder pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    addressValue = pBuilder.addressValue;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new CommunicationAddress objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>CommunicationAddress</code>.
   */
  public static class Builder extends Address.Builder {
    /**
     * Value of the communication address. This may be a telephone number or nickname of facebook as well. The attribute
     * must not be null and its length is restricted to 128 characters.
     */
    private String addressValue;

    /**
     * Use {@link CommunicationAddress#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
      super();
    }

    /**
     * Use {@link CommunicationAddress#builder(CommunicationAddress)} instead of private constructor to create new
     * builder.
     */
    protected Builder( CommunicationAddress pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setAddressValue(pObject.addressValue);
      }
    }

    /**
     * Method sets the identifier for the object created using the builder. The reference may be null since an id is not
     * mandatory.
     */
    @Override
    public Builder setID( ObjectIdentity<?> pObjectID ) {
      super.setID(pObjectID);
      return this;
    }

    /**
     * Method sets association {@link #addressSubtype}.<br/>
     *
     * @param pAddressSubtype Value to which {@link #addressSubtype} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setAddressSubtype( AddressSubtype pAddressSubtype ) {
      // Call super class implementation.
      super.setAddressSubtype(pAddressSubtype);
      return this;
    }

    /**
     * Method sets association {@link #addressType}.<br/>
     *
     * @param pAddressType Value to which {@link #addressType} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setAddressType( AddressType pAddressType ) {
      // Call super class implementation.
      super.setAddressType(pAddressType);
      return this;
    }

    /**
     * Method sets attribute {@link #addressValue}.<br/>
     *
     * @param pAddressValue Value to which {@link #addressValue} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAddressValue( String pAddressValue ) {
      // Assign value to attribute
      addressValue = pAddressValue;
      return this;
    }

    /**
     * Method creates a new instance of class CommunicationAddress. The object will be initialized with the values of
     * the builder.
     *
     * @return CommunicationAddress Created object. The method never returns null.
     */
    public CommunicationAddress build( ) {
      return new CommunicationAddress(this);
    }

    /**
     * Method creates a new validated instance of class CommunicationAddress. The object will be initialized with the
     * values of the builder and validated afterwards.
     *
     * @return CommunicationAddress Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public CommunicationAddress buildValidated( ) throws ConstraintViolationException {
      CommunicationAddress lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns attribute {@link #addressValue}.<br/>
   * Value of the communication address. This may be a telephone number or nickname of facebook as well. The attribute
   * must not be null and its length is restricted to 128 characters.
   *
   * @return {@link String} Value to which {@link #addressValue} is set.
   */
  public String getAddressValue( ) {
    return addressValue;
  }

  /**
   * Method sets attribute {@link #addressValue}.<br/>
   * Value of the communication address. This may be a telephone number or nickname of facebook as well. The attribute
   * must not be null and its length is restricted to 128 characters.
   *
   * @param pAddressValue Value to which {@link #addressValue} should be set.
   */
  public void setAddressValue( String pAddressValue ) {
    // Assign value to attribute
    addressValue = pAddressValue;
  }

  /**
   * Method returns a StringBuilder that can be used to create a String representation of this object. The returned
   * StringBuilder also takes care about attributes of super classes.
   *
   * @return {@link StringBuilder} StringBuilder representing this object. The method never returns null.
   */
  @Override
  public StringBuilder toStringBuilder( String pIndent ) {
    StringBuilder lBuilder = super.toStringBuilder(pIndent);
    lBuilder.append(pIndent);
    lBuilder.append("addressValue: ");
    lBuilder.append(addressValue);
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
   * @return {@link Builder} New builder that can be used to create new CommunicationAddress objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}