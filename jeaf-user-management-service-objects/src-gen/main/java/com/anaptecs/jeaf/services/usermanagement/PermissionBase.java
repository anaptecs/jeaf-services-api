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
import com.anaptecs.jeaf.xfun.types.Period;

/**
 * This is the base class for all permissions. The class does not define which permission concept is used (class /
 * objects based authorizations or role based). This is defined by the class' subclasses. All permissions support a
 * concept called inheritance. If inheritance is enabled for a permission, the permission will be derived to all child
 * elements in the organization hierarchy.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public abstract class PermissionBase implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "inheritable".
   */
  public static final String INHERITABLE = "inheritable";

  /**
   * Constant for the name of attribute "validity".
   */
  public static final String VALIDITY = "validity";

  /**
   * Constant for the name of attribute "comment".
   */
  public static final String COMMENT = "comment";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Attribute defines if an owned permission is inherited to child elements. Inheritance only makes sense for
   * permissions that are owned by organization units. In case that inheritance is enabled for a permission, a owned
   * permission will not only be assigned to all persons that belong to an organization unit but also to all persons in
   * child organization units. For permissions that are owned by a person this flag has no meaning.
   */
  private Boolean inheritable;

  /**
   * Attribute defines the period within the permission is valid. A permission may also be unlimited valid.
   */
  private Period validity;

  /**
   * Comment for the permission. This attribute is intended for users to leave any comment they want to.
   */
  private String comment;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected PermissionBase( ) {
    objectID = null;
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected PermissionBase( BuilderBase pBuilder ) {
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
    inheritable = pBuilder.inheritable;
    validity = pBuilder.validity;
    comment = pBuilder.comment;
  }

  /**
   * Class implements builder to create a new instance of class Permission. As the class has read only attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static abstract class BuilderBase {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Attribute defines if an owned permission is inherited to child elements. Inheritance only makes sense for
     * permissions that are owned by organization units. In case that inheritance is enabled for a permission, a owned
     * permission will not only be assigned to all persons that belong to an organization unit but also to all persons
     * in child organization units. For permissions that are owned by a person this flag has no meaning.
     */
    private Boolean inheritable;

    /**
     * Attribute defines the period within the permission is valid. A permission may also be unlimited valid.
     */
    private Period validity;

    /**
     * Comment for the permission. This attribute is intended for users to leave any comment they want to.
     */
    private String comment;

    /**
     * Use {@link Permission.builder()} instead of protected constructor to create new builder.
     */
    protected BuilderBase( ) {
    }

    /**
     * Use {@link Permission.builder(Permission)} instead of protected constructor to create new builder.
     */
    protected BuilderBase( PermissionBase pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setInheritable(pObject.inheritable);
        this.setValidity(pObject.validity);
        this.setComment(pObject.comment);
      }
    }

    /**
     * Method sets the identifier for the object created using the builder. The reference may be null since an id is not
     * mandatory.
     */
    public BuilderBase setID( ObjectIdentity<?> pObjectID ) {
      objectID = pObjectID;
      return this;
    }

    /**
     * Method sets attribute {@link #inheritable}.<br/>
     *
     * @param pInheritable Value to which {@link #inheritable} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setInheritable( Boolean pInheritable ) {
      // Assign value to attribute
      inheritable = pInheritable;
      return this;
    }

    /**
     * Method sets attribute {@link #validity}.<br/>
     *
     * @param pValidity Value to which {@link #validity} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setValidity( Period pValidity ) {
      // Assign value to attribute
      validity = pValidity;
      return this;
    }

    /**
     * Method sets attribute {@link #comment}.<br/>
     *
     * @param pComment Value to which {@link #comment} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setComment( String pComment ) {
      // Assign value to attribute
      comment = pComment;
      return this;
    }

    /**
     * Method creates a new instance of class Permission. The object will be initialized with the values of the builder.
     *
     * @return Permission Created object. The method never returns null.
     */
    public Permission build( ) {
      return new Permission(this);
    }

    /**
     * Method creates a new validated instance of class Permission. The object will be initialized with the values of
     * the builder and validated afterwards.
     *
     * @return Permission Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public Permission buildValidated( ) throws ConstraintViolationException {
      Permission lPOJO = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lPOJO);
      return lPOJO;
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
   * Method returns attribute {@link #inheritable}.<br/>
   * Attribute defines if an owned permission is inherited to child elements. Inheritance only makes sense for
   * permissions that are owned by organization units. In case that inheritance is enabled for a permission, a owned
   * permission will not only be assigned to all persons that belong to an organization unit but also to all persons in
   * child organization units. For permissions that are owned by a person this flag has no meaning.
   *
   * @return {@link Boolean} Value to which {@link #inheritable} is set.
   */
  public Boolean getInheritable( ) {
    return inheritable;
  }

  /**
   * Method sets attribute {@link #inheritable}.<br/>
   * Attribute defines if an owned permission is inherited to child elements. Inheritance only makes sense for
   * permissions that are owned by organization units. In case that inheritance is enabled for a permission, a owned
   * permission will not only be assigned to all persons that belong to an organization unit but also to all persons in
   * child organization units. For permissions that are owned by a person this flag has no meaning.
   *
   * @param pInheritable Value to which {@link #inheritable} should be set.
   */
  public void setInheritable( Boolean pInheritable ) {
    // Assign value to attribute
    inheritable = pInheritable;
  }

  /**
   * Method returns attribute {@link #validity}.<br/>
   * Attribute defines the period within the permission is valid. A permission may also be unlimited valid.
   *
   * @return {@link Period} Value to which {@link #validity} is set.
   */
  public Period getValidity( ) {
    return validity;
  }

  /**
   * Method sets attribute {@link #validity}.<br/>
   * Attribute defines the period within the permission is valid. A permission may also be unlimited valid.
   *
   * @param pValidity Value to which {@link #validity} should be set.
   */
  public void setValidity( Period pValidity ) {
    // Assign value to attribute
    validity = pValidity;
  }

  /**
   * Method returns attribute {@link #comment}.<br/>
   * Comment for the permission. This attribute is intended for users to leave any comment they want to.
   *
   * @return {@link String} Value to which {@link #comment} is set.
   */
  public String getComment( ) {
    return comment;
  }

  /**
   * Method sets attribute {@link #comment}.<br/>
   * Comment for the permission. This attribute is intended for users to leave any comment they want to.
   *
   * @param pComment Value to which {@link #comment} should be set.
   */
  public void setComment( String pComment ) {
    // Assign value to attribute
    comment = pComment;
  }

  /**
   * Method checks if the permission is currently valid. Valid means that the current point of time is within the
   * defined validity period of the permission.
   *
   * @return boolean Method returns true if the permission is currently valid and false in all other cases.
   */
  public abstract boolean isCurrentlyValid( );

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
    lBuilder.append("inheritable: ");
    lBuilder.append(inheritable);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("validity: ");
    lBuilder.append(validity);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("comment: ");
    lBuilder.append(comment);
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
   * @return {@link Builder} New builder that can be used to create new Permission objects. The method never returns
   * null.
   */
  public Permission.Builder toBuilder( ) {
    return new Permission.Builder((Permission) this);
  }
}