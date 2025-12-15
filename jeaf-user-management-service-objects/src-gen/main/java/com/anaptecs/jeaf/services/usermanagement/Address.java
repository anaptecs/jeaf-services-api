/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * This class represents a abstract type of an address. Concrete address types are defined through the class'
 * subclasses.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public abstract class Address implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "addressSubtype".
   */
  public static final String ADDRESSSUBTYPE = "addressSubtype";

  /**
   * Constant for the name of attribute "addressType".
   */
  public static final String ADDRESSTYPE = "addressType";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Subtype of this concrete address. The reference may be null.
   */
  private AddressSubtype addressSubtype;

  /**
   * Address type of this address. The reference must not be null.
   */
  private AddressType addressType;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected Address( ) {
    objectID = null;
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected Address( Builder pBuilder ) {
    // Ensure that builder is not null.
    Check.checkInvalidParameterNull(pBuilder, "pBuilder");
    // Read object ID.
    ObjectIdentity<?> lObjectID = pBuilder.objectID;
    if (lObjectID != null) {
      objectID = new ServiceObjectID(pBuilder.objectID);
    }
    else {
      objectID = null;
    }
    // Read attribute values from builder.
    addressSubtype = pBuilder.addressSubtype;
    addressType = pBuilder.addressType;
  }

  /**
   * Class implements builder to create a new instance of class <code>Address</code>.
   */
  public static abstract class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Subtype of this concrete address. The reference may be null.
     */
    private AddressSubtype addressSubtype;

    /**
     * Address type of this address. The reference must not be null.
     */
    private AddressType addressType;

    /**
     * Use {@link Address#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link Address#builder(Address)} instead of private constructor to create new builder.
     */
    protected Builder( Address pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setAddressSubtype(pObject.addressSubtype);
        this.setAddressType(pObject.addressType);
      }
    }

    /**
     * Method sets the identifier for the object created using the builder. The reference may be null since an id is not
     * mandatory.
     */
    public Builder setID( ObjectIdentity<?> pObjectID ) {
      objectID = pObjectID;
      return this;
    }

    /**
     * Method sets association {@link #addressSubtype}.<br/>
     *
     * @param pAddressSubtype Value to which {@link #addressSubtype} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAddressSubtype( AddressSubtype pAddressSubtype ) {
      addressSubtype = pAddressSubtype;
      return this;
    }

    /**
     * Method sets association {@link #addressType}.<br/>
     *
     * @param pAddressType Value to which {@link #addressType} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAddressType( AddressType pAddressType ) {
      addressType = pAddressType;
      return this;
    }
  }

  /**
   * Method returns the id of this object.
   *
   * @return {@link ServiceObjectID} ID of this object. Since an object must not have an id the method may also return
   * null.
   */
  @Override
  public final ServiceObjectID getID( ) {
    return objectID;
  }

  /**
   * Method returns the unversioned object id of this object.
   *
   * @return {@link ServiceObjectID} ID of this object. Since an object must not have an id the method may also return
   * null.
   */
  @Override
  public final ServiceObjectID getUnversionedID( ) {
    ServiceObjectID lUnversionedID;
    if (objectID != null) {
      lUnversionedID = objectID.getUnversionedObjectID();
    }
    else {
      lUnversionedID = null;
    }
    return lUnversionedID;
  }

  /**
   * Method returns association {@link #addressSubtype}.<br/>
   * Subtype of this concrete address. The reference may be null.
   *
   * @return {@link AddressSubtype} Value to which {@link #addressSubtype} is set.
   */
  public AddressSubtype getAddressSubtype( ) {
    return addressSubtype;
  }

  /**
   * Method sets association {@link #addressSubtype}.<br/>
   * Subtype of this concrete address. The reference may be null.
   *
   * @param pAddressSubtype Value to which {@link #addressSubtype} should be set.
   */
  public void setAddressSubtype( AddressSubtype pAddressSubtype ) {
    // pAddressSubtype must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pAddressSubtype, "pAddressSubtype");
    addressSubtype = pAddressSubtype;
  }

  /**
   * Method unsets {@link #addressSubtype}.
   */
  public final void unsetAddressSubtype( ) {
    addressSubtype = null;
  }

  /**
   * Method returns association {@link #addressType}.<br/>
   * Address type of this address. The reference must not be null.
   *
   * @return {@link AddressType} Value to which {@link #addressType} is set.
   */
  public AddressType getAddressType( ) {
    return addressType;
  }

  /**
   * Method sets association {@link #addressType}.<br/>
   * Address type of this address. The reference must not be null.
   *
   * @param pAddressType Value to which {@link #addressType} should be set.
   */
  public void setAddressType( AddressType pAddressType ) {
    // pAddressType must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pAddressType, "pAddressType");
    addressType = pAddressType;
  }

  /**
   * Method unsets {@link #addressType}.
   */
  public final void unsetAddressType( ) {
    addressType = null;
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