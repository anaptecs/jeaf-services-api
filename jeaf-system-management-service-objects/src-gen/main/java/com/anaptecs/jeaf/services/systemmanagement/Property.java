/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * This ServiceObject represents a concrete Property of a Component.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class Property implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "value".
   */
  public static final String VALUE = "value";

  /**
   * Constant for the name of attribute "comment".
   */
  public static final String COMMENT = "comment";

  /**
   * Constant for the name of attribute "type".
   */
  public static final String TYPE = "type";

  /**
   * Constant for the name of attribute "encrypted".
   */
  public static final String ENCRYPTED = "encrypted";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Name of the property. The attribute must not be null. The maximum length of a property is 512 characters.
   */
  private String name;

  /**
   * Value of the property as String. The attribute may be null and its maximum length ist 1024 characters.
   */
  private String value;

  /**
   * Comment describing the meaning of the property. The attribute may be null and its maximum length is 4096
   * characters.
   */
  private String comment;

  /**
   * Type of the property as it will be used within the application. The attribute must not be null.
   */
  private Class<?> type;

  /**
   * Attribute defines if the property value should be stored encrypted or not.
   */
  private Boolean encrypted;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected Property( ) {
    objectID = null;
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected Property( Builder pBuilder ) {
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
    name = pBuilder.name;
    value = pBuilder.value;
    comment = pBuilder.comment;
    type = pBuilder.type;
    encrypted = pBuilder.encrypted;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new Property objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>Property</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Name of the property. The attribute must not be null. The maximum length of a property is 512 characters.
     */
    private String name;

    /**
     * Value of the property as String. The attribute may be null and its maximum length ist 1024 characters.
     */
    private String value;

    /**
     * Comment describing the meaning of the property. The attribute may be null and its maximum length is 4096
     * characters.
     */
    private String comment;

    /**
     * Type of the property as it will be used within the application. The attribute must not be null.
     */
    private Class<?> type;

    /**
     * Attribute defines if the property value should be stored encrypted or not.
     */
    private Boolean encrypted;

    /**
     * Use {@link Property#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link Property#builder(Property)} instead of private constructor to create new builder.
     */
    protected Builder( Property pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setName(pObject.name);
        this.setValue(pObject.value);
        this.setComment(pObject.comment);
        this.setType(pObject.type);
        this.setEncrypted(pObject.encrypted);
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
     * Method sets attribute {@link #name}.<br/>
     *
     * @param pName Value to which {@link #name} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setName( String pName ) {
      // Assign value to attribute
      name = pName;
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
     * Method sets attribute {@link #comment}.<br/>
     *
     * @param pComment Value to which {@link #comment} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setComment( String pComment ) {
      // Assign value to attribute
      comment = pComment;
      return this;
    }

    /**
     * Method sets attribute {@link #type}.<br/>
     *
     * @param pType Value to which {@link #type} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setType( Class<?> pType ) {
      // Assign value to attribute
      type = pType;
      return this;
    }

    /**
     * Method sets attribute {@link #encrypted}.<br/>
     *
     * @param pEncrypted Value to which {@link #encrypted} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setEncrypted( Boolean pEncrypted ) {
      // Assign value to attribute
      encrypted = pEncrypted;
      return this;
    }

    /**
     * Method creates a new instance of class Property. The object will be initialized with the values of the builder.
     *
     * @return Property Created object. The method never returns null.
     */
    public Property build( ) {
      return new Property(this);
    }

    /**
     * Method creates a new validated instance of class Property. The object will be initialized with the values of the
     * builder and validated afterwards.
     *
     * @return Property Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public Property buildValidated( ) throws ConstraintViolationException {
      Property lObject = this.build();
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
   * Method returns attribute {@link #name}.<br/>
   * Name of the property. The attribute must not be null. The maximum length of a property is 512 characters.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the property. The attribute must not be null. The maximum length of a property is 512 characters.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #value}.<br/>
   * Value of the property as String. The attribute may be null and its maximum length ist 1024 characters.
   *
   * @return {@link String} Value to which {@link #value} is set.
   */
  public String getValue( ) {
    return value;
  }

  /**
   * Method sets attribute {@link #value}.<br/>
   * Value of the property as String. The attribute may be null and its maximum length ist 1024 characters.
   *
   * @param pValue Value to which {@link #value} should be set.
   */
  public void setValue( String pValue ) {
    // Assign value to attribute
    value = pValue;
  }

  /**
   * Method returns attribute {@link #comment}.<br/>
   * Comment describing the meaning of the property. The attribute may be null and its maximum length is 4096
   * characters.
   *
   * @return {@link String} Value to which {@link #comment} is set.
   */
  public String getComment( ) {
    return comment;
  }

  /**
   * Method sets attribute {@link #comment}.<br/>
   * Comment describing the meaning of the property. The attribute may be null and its maximum length is 4096
   * characters.
   *
   * @param pComment Value to which {@link #comment} should be set.
   */
  public void setComment( String pComment ) {
    // Assign value to attribute
    comment = pComment;
  }

  /**
   * Method returns attribute {@link #type}.<br/>
   * Type of the property as it will be used within the application. The attribute must not be null.
   *
   * @return {@link Class<?>} Value to which {@link #type} is set.
   */
  public Class<?> getType( ) {
    return type;
  }

  /**
   * Method sets attribute {@link #type}.<br/>
   * Type of the property as it will be used within the application. The attribute must not be null.
   *
   * @param pType Value to which {@link #type} should be set.
   */
  public void setType( Class<?> pType ) {
    // Assign value to attribute
    type = pType;
  }

  /**
   * Method returns attribute {@link #encrypted}.<br/>
   * Attribute defines if the property value should be stored encrypted or not.
   *
   * @return {@link Boolean} Value to which {@link #encrypted} is set.
   */
  public Boolean getEncrypted( ) {
    return encrypted;
  }

  /**
   * Method sets attribute {@link #encrypted}.<br/>
   * Attribute defines if the property value should be stored encrypted or not.
   *
   * @param pEncrypted Value to which {@link #encrypted} should be set.
   */
  public void setEncrypted( Boolean pEncrypted ) {
    // Assign value to attribute
    encrypted = pEncrypted;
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
    lBuilder.append("value: ");
    lBuilder.append(value);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("comment: ");
    lBuilder.append(comment);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("type: ");
    lBuilder.append(type);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("encrypted: ");
    lBuilder.append(encrypted);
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
   * @return {@link Builder} New builder that can be used to create new Property objects. The method never returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}