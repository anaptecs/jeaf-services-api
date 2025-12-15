/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * Class represents the a type of a communication address. A communication address type precises the kind of a
 * communication address. Common address types are EMail, Instant Messaging, Social Media Network or Phone number.
 * However others types can be defined as well.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class AddressType implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "typeName".
   */
  public static final String TYPENAME = "typeName";

  /**
   * Constant for the name of attribute "subtypes".
   */
  public static final String SUBTYPES = "subtypes";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Name of the address type. Its length is restricted to 64 characters and must be unique.
   */
  private String typeName;

  /**
   * Reference to all supported subtypes that belong to this address type. A address type may have no subtypes.
   */
  private Set<AddressSubtype> subtypes;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected AddressType( ) {
    objectID = null;
    subtypes = new HashSet<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected AddressType( Builder pBuilder ) {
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
    typeName = pBuilder.typeName;
    subtypes = (pBuilder.subtypes == null) ? new HashSet<>() : pBuilder.subtypes;
    // As association is bidirectional we also have to set it in the other direction.
    for (AddressSubtype lNext : subtypes) {
      lNext.setParentType((AddressType) this);
    }
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new AddressType objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>AddressType</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Name of the address type. Its length is restricted to 64 characters and must be unique.
     */
    private String typeName;

    /**
     * Reference to all supported subtypes that belong to this address type. A address type may have no subtypes.
     */
    private Set<AddressSubtype> subtypes;

    /**
     * Use {@link AddressType#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link AddressType#builder(AddressType)} instead of private constructor to create new builder.
     */
    protected Builder( AddressType pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setTypeName(pObject.typeName);
        this.setSubtypes(pObject.subtypes);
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
     * Method sets attribute {@link #typeName}.<br/>
     *
     * @param pTypeName Value to which {@link #typeName} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setTypeName( String pTypeName ) {
      // Assign value to attribute
      typeName = pTypeName;
      return this;
    }

    /**
     * Method sets association {@link #subtypes}.<br/>
     *
     * @param pSubtypes Collection to which {@link #subtypes} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setSubtypes( Set<AddressSubtype> pSubtypes ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pSubtypes != null) {
        subtypes = new HashSet<AddressSubtype>(pSubtypes);
      }
      else {
        subtypes = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #subtypes}.<br/>
     *
     * @param pSubtypes Array of objects that should be added to {@link #subtypes}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToSubtypes( AddressSubtype... pSubtypes ) {
      if (pSubtypes != null) {
        if (subtypes == null) {
          subtypes = new HashSet<AddressSubtype>();
        }
        subtypes.addAll(Arrays.asList(pSubtypes));
      }
      return this;
    }

    /**
     * Method creates a new instance of class AddressType. The object will be initialized with the values of the
     * builder.
     *
     * @return AddressType Created object. The method never returns null.
     */
    public AddressType build( ) {
      return new AddressType(this);
    }

    /**
     * Method creates a new validated instance of class AddressType. The object will be initialized with the values of
     * the builder and validated afterwards.
     *
     * @return AddressType Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public AddressType buildValidated( ) throws ConstraintViolationException {
      AddressType lObject = this.build();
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
   * Method returns attribute {@link #typeName}.<br/>
   * Name of the address type. Its length is restricted to 64 characters and must be unique.
   *
   * @return {@link String} Value to which {@link #typeName} is set.
   */
  public String getTypeName( ) {
    return typeName;
  }

  /**
   * Method sets attribute {@link #typeName}.<br/>
   * Name of the address type. Its length is restricted to 64 characters and must be unique.
   *
   * @param pTypeName Value to which {@link #typeName} should be set.
   */
  public void setTypeName( String pTypeName ) {
    // Assign value to attribute
    typeName = pTypeName;
  }

  /**
   * Method returns association {@link #subtypes}.<br/>
   * Reference to all supported subtypes that belong to this address type. A address type may have no subtypes.
   *
   * @return {@link Set<AddressSubtype>} Value to which {@link #subtypes} is set. The method never returns null and the
   * returned collection is unmodifiable.
   */
  public Set<AddressSubtype> getSubtypes( ) {
    // Return all AddressSubtype objects as unmodifiable collection.
    return Collections.unmodifiableSet(subtypes);
  }

  /**
   * Method adds the passed object to {@link #subtypes}.
   *
   * @param pSubtypes Object that should be added to {@link #subtypes}. The parameter must not be null.
   */
  public void addToSubtypes( AddressSubtype pSubtypes ) {
    // Check parameter "pSubtypes" for invalid value null.
    Check.checkInvalidParameterNull(pSubtypes, "pSubtypes");
    // Since this is not a many-to-many association the association to which the passed object belongs, has to be
    // released.
    pSubtypes.unsetParentType();
    // Add passed object to collection of associated AddressSubtype objects.
    subtypes.add(pSubtypes);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pSubtypes.getParentType()) == false) {
      pSubtypes.setParentType((AddressType) this);
    }
  }

  /**
   * Method adds all passed objects to {@link #subtypes}.
   *
   * @param pSubtypes Collection with all objects that should be added to {@link #subtypes}. The parameter must not be
   * null.
   */
  public void addToSubtypes( Collection<AddressSubtype> pSubtypes ) {
    // Check parameter "pSubtypes" for invalid value null.
    Check.checkInvalidParameterNull(pSubtypes, "pSubtypes");
    // Add all passed objects.
    for (AddressSubtype lNextObject : pSubtypes) {
      this.addToSubtypes(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #subtypes}.<br/>
   *
   * @param pSubtypes Object that should be removed from {@link #subtypes}. The parameter must not be null.
   */
  public void removeFromSubtypes( AddressSubtype pSubtypes ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pSubtypes, "pSubtypes");
    // Remove passed object from collection of associated AddressSubtype objects.
    subtypes.remove(pSubtypes);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pSubtypes.getParentType()) == true) {
      pSubtypes.unsetParentType();
    }
  }

  /**
   * Method removes all objects from {@link #subtypes}.
   */
  public void clearSubtypes( ) {
    // Remove all objects from association "subtypes".
    Collection<AddressSubtype> lSubtypes = new HashSet<AddressSubtype>(subtypes);
    Iterator<AddressSubtype> lIterator = lSubtypes.iterator();
    while (lIterator.hasNext()) {
      // As association is bidirectional we have to clear it in both directions.
      this.removeFromSubtypes(lIterator.next());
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
    lBuilder.append("typeName: ");
    lBuilder.append(typeName);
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
   * @return {@link Builder} New builder that can be used to create new AddressType objects. The method never returns
   * null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}