/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * Class represents a postal address.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class PostalAddress extends Address {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "street".
   */
  public static final String STREET = "street";

  /**
   * Constant for the name of attribute "postalCode".
   */
  public static final String POSTALCODE = "postalCode";

  /**
   * Constant for the name of attribute "city".
   */
  public static final String CITY = "city";

  /**
   * Constant for the name of attribute "country".
   */
  public static final String COUNTRY = "country";

  /**
   * Constant for the name of attribute "state".
   */
  public static final String STATE = "state";

  /**
   * Name of the street.
   */
  private String street;

  /**
   * Postal code of the address
   */
  private Integer postalCode;

  /**
   * Name of the city.
   */
  private String city;

  /**
   * Country to which this address belongs to.
   */
  private Country country;

  /**
   * State to which the address belongs to. The reference may be null.
   */
  private State state;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected PostalAddress( ) {
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected PostalAddress( Builder pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    street = pBuilder.street;
    postalCode = pBuilder.postalCode;
    city = pBuilder.city;
    country = pBuilder.country;
    state = pBuilder.state;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new PostalAddress objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>PostalAddress</code>.
   */
  public static class Builder extends Address.Builder {
    /**
     * Name of the street.
     */
    private String street;

    /**
     * Postal code of the address
     */
    private Integer postalCode;

    /**
     * Name of the city.
     */
    private String city;

    /**
     * Country to which this address belongs to.
     */
    private Country country;

    /**
     * State to which the address belongs to. The reference may be null.
     */
    private State state;

    /**
     * Use {@link PostalAddress#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
      super();
    }

    /**
     * Use {@link PostalAddress#builder(PostalAddress)} instead of private constructor to create new builder.
     */
    protected Builder( PostalAddress pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setStreet(pObject.street);
        this.setPostalCode(pObject.postalCode);
        this.setCity(pObject.city);
        this.setCountry(pObject.country);
        this.setState(pObject.state);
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
     * Method sets attribute {@link #street}.<br/>
     *
     * @param pStreet Value to which {@link #street} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setStreet( String pStreet ) {
      // Assign value to attribute
      street = pStreet;
      return this;
    }

    /**
     * Method sets attribute {@link #postalCode}.<br/>
     *
     * @param pPostalCode Value to which {@link #postalCode} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setPostalCode( Integer pPostalCode ) {
      // Assign value to attribute
      postalCode = pPostalCode;
      return this;
    }

    /**
     * Method sets attribute {@link #city}.<br/>
     *
     * @param pCity Value to which {@link #city} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setCity( String pCity ) {
      // Assign value to attribute
      city = pCity;
      return this;
    }

    /**
     * Method sets association {@link #country}.<br/>
     *
     * @param pCountry Value to which {@link #country} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setCountry( Country pCountry ) {
      country = pCountry;
      return this;
    }

    /**
     * Method sets association {@link #state}.<br/>
     *
     * @param pState Value to which {@link #state} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setState( State pState ) {
      state = pState;
      return this;
    }

    /**
     * Method creates a new instance of class PostalAddress. The object will be initialized with the values of the
     * builder.
     *
     * @return PostalAddress Created object. The method never returns null.
     */
    public PostalAddress build( ) {
      return new PostalAddress(this);
    }

    /**
     * Method creates a new validated instance of class PostalAddress. The object will be initialized with the values of
     * the builder and validated afterwards.
     *
     * @return PostalAddress Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public PostalAddress buildValidated( ) throws ConstraintViolationException {
      PostalAddress lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns attribute {@link #street}.<br/>
   * Name of the street.
   *
   * @return {@link String} Value to which {@link #street} is set.
   */
  public String getStreet( ) {
    return street;
  }

  /**
   * Method sets attribute {@link #street}.<br/>
   * Name of the street.
   *
   * @param pStreet Value to which {@link #street} should be set.
   */
  public void setStreet( String pStreet ) {
    // Assign value to attribute
    street = pStreet;
  }

  /**
   * Method returns attribute {@link #postalCode}.<br/>
   * Postal code of the address
   *
   * @return {@link Integer} Value to which {@link #postalCode} is set.
   */
  public Integer getPostalCode( ) {
    return postalCode;
  }

  /**
   * Method sets attribute {@link #postalCode}.<br/>
   * Postal code of the address
   *
   * @param pPostalCode Value to which {@link #postalCode} should be set.
   */
  public void setPostalCode( Integer pPostalCode ) {
    // Assign value to attribute
    postalCode = pPostalCode;
  }

  /**
   * Method returns attribute {@link #city}.<br/>
   * Name of the city.
   *
   * @return {@link String} Value to which {@link #city} is set.
   */
  public String getCity( ) {
    return city;
  }

  /**
   * Method sets attribute {@link #city}.<br/>
   * Name of the city.
   *
   * @param pCity Value to which {@link #city} should be set.
   */
  public void setCity( String pCity ) {
    // Assign value to attribute
    city = pCity;
  }

  /**
   * Method returns association {@link #country}.<br/>
   * Country to which this address belongs to.
   *
   * @return {@link Country} Value to which {@link #country} is set.
   */
  public Country getCountry( ) {
    return country;
  }

  /**
   * Method sets association {@link #country}.<br/>
   * Country to which this address belongs to.
   *
   * @param pCountry Value to which {@link #country} should be set.
   */
  public void setCountry( Country pCountry ) {
    // pCountry must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pCountry, "pCountry");
    country = pCountry;
  }

  /**
   * Method unsets {@link #country}.
   */
  public final void unsetCountry( ) {
    country = null;
  }

  /**
   * Method returns association {@link #state}.<br/>
   * State to which the address belongs to. The reference may be null.
   *
   * @return {@link State} Value to which {@link #state} is set.
   */
  public State getState( ) {
    return state;
  }

  /**
   * Method sets association {@link #state}.<br/>
   * State to which the address belongs to. The reference may be null.
   *
   * @param pState Value to which {@link #state} should be set.
   */
  public void setState( State pState ) {
    // pState must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pState, "pState");
    state = pState;
  }

  /**
   * Method unsets {@link #state}.
   */
  public final void unsetState( ) {
    state = null;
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
    lBuilder.append("street: ");
    lBuilder.append(street);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("postalCode: ");
    lBuilder.append(postalCode);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("city: ");
    lBuilder.append(city);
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
   * @return {@link Builder} New builder that can be used to create new PostalAddress objects. The method never returns
   * null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}