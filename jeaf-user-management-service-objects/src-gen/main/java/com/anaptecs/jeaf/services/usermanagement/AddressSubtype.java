/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * Class represents a subtype of a address type. A sub type can be used to precise the address type. For a phone number
 * as communication address type, sub types may be &quot;private&quot;, &quot;work&quot; or mobile. For address type
 * social media sub types could be &quot;Xing&quot;, &quot;Facebook&quot; or &quot;Twitter&quot;. For a postal address
 * this could be something like &quot;Home Address&quot;, &quot;Shipping Address&quot; etc.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class AddressSubtype implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "subtypeName".
   */
  public static final String SUBTYPENAME = "subtypeName";

  /**
   * Constant for the name of attribute "parentType".
   */
  public static final String PARENTTYPE = "parentType";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Name of the address subtype. Its length is restricted to 64 characters.
   */
  private String subtypeName;

  /**
   * Reference to address type to which this address sub type belongs to.
   */
  private AddressType parentType;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected AddressSubtype( ) {
    objectID = null;
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected AddressSubtype( Builder pBuilder ) {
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
    subtypeName = pBuilder.subtypeName;
    parentType = pBuilder.parentType;
    if (parentType != null) {
      // As association is bidirectional we also have to set it in the other direction.
      parentType.addToSubtypes((AddressSubtype) this);
    }
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new AddressSubtype objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>AddressSubtype</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Name of the address subtype. Its length is restricted to 64 characters.
     */
    private String subtypeName;

    /**
     * Reference to address type to which this address sub type belongs to.
     */
    private AddressType parentType;

    /**
     * Use {@link AddressSubtype#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link AddressSubtype#builder(AddressSubtype)} instead of private constructor to create new builder.
     */
    protected Builder( AddressSubtype pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setSubtypeName(pObject.subtypeName);
        this.setParentType(pObject.parentType);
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
     * Method sets attribute {@link #subtypeName}.<br/>
     *
     * @param pSubtypeName Value to which {@link #subtypeName} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setSubtypeName( String pSubtypeName ) {
      // Assign value to attribute
      subtypeName = pSubtypeName;
      return this;
    }

    /**
     * Method sets association {@link #parentType}.<br/>
     *
     * @param pParentType Value to which {@link #parentType} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setParentType( AddressType pParentType ) {
      parentType = pParentType;
      return this;
    }

    /**
     * Method creates a new instance of class AddressSubtype. The object will be initialized with the values of the
     * builder.
     *
     * @return AddressSubtype Created object. The method never returns null.
     */
    public AddressSubtype build( ) {
      return new AddressSubtype(this);
    }

    /**
     * Method creates a new validated instance of class AddressSubtype. The object will be initialized with the values
     * of the builder and validated afterwards.
     *
     * @return AddressSubtype Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public AddressSubtype buildValidated( ) throws ConstraintViolationException {
      AddressSubtype lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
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
   * Method returns attribute {@link #subtypeName}.<br/>
   * Name of the address subtype. Its length is restricted to 64 characters.
   *
   * @return {@link String} Value to which {@link #subtypeName} is set.
   */
  public String getSubtypeName( ) {
    return subtypeName;
  }

  /**
   * Method sets attribute {@link #subtypeName}.<br/>
   * Name of the address subtype. Its length is restricted to 64 characters.
   *
   * @param pSubtypeName Value to which {@link #subtypeName} should be set.
   */
  public void setSubtypeName( String pSubtypeName ) {
    // Assign value to attribute
    subtypeName = pSubtypeName;
  }

  /**
   * Method returns association {@link #parentType}.<br/>
   * Reference to address type to which this address sub type belongs to.
   *
   * @return {@link AddressType} Value to which {@link #parentType} is set.
   */
  public AddressType getParentType( ) {
    return parentType;
  }

  /**
   * Method sets association {@link #parentType}.<br/>
   * Reference to address type to which this address sub type belongs to.
   *
   * @param pParentType Value to which {@link #parentType} should be set.
   */
  public void setParentType( AddressType pParentType ) {
    // pParentType must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pParentType, "pParentType");
    // Release already referenced object before setting a new association.
    if (parentType != null) {
      parentType.removeFromSubtypes((AddressSubtype) this);
    }
    parentType = pParentType;
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (pParentType.getSubtypes().contains(this) == false) {
      pParentType.addToSubtypes((AddressSubtype) this);
    }
  }

  /**
   * Method unsets {@link #parentType}.
   */
  public final void unsetParentType( ) {
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    AddressType lAddressType = parentType;
    parentType = null;
    if (lAddressType != null && lAddressType.getSubtypes().contains(this) == true) {
      lAddressType.removeFromSubtypes((AddressSubtype) this);
    }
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
    lBuilder.append("subtypeName: ");
    lBuilder.append(subtypeName);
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
   * @return {@link Builder} New builder that can be used to create new AddressSubtype objects. The method never returns
   * null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}