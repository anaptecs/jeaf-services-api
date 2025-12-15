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
 * Class describes the access privileges that are granted for a specific object or class.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class ObjectAccessPrivilege implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "mayCreate".
   */
  public static final String MAYCREATE = "mayCreate";

  /**
   * Constant for the name of attribute "mayRead".
   */
  public static final String MAYREAD = "mayRead";

  /**
   * Constant for the name of attribute "mayUpdate".
   */
  public static final String MAYUPDATE = "mayUpdate";

  /**
   * Constant for the name of attribute "mayDelete".
   */
  public static final String MAYDELETE = "mayDelete";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Attribute defines if the object permission grants create for the object(s) to all accounts that have this
   * permission. This permission does not make sense if it is granted for a single instance of a class, but it may be
   * used to allow creation of objects for a class or for a customer specific authorization check algorithm.
   */
  private Boolean mayCreate;

  /**
   * Attribute defines if the object permission grants read access for the object(s) to all accounts that have this
   * permission.
   */
  private Boolean mayRead;

  /**
   * Attribute defines if the object permission grants write access for the object(s) to all accounts that have this
   * permission.
   */
  private Boolean mayUpdate;

  /**
   * Attribute defines if the object permission grants delete access for the object(s) to all accounts that have this
   * permission.
   */
  private Boolean mayDelete;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected ObjectAccessPrivilege( ) {
    objectID = null;
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected ObjectAccessPrivilege( Builder pBuilder ) {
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
    mayCreate = pBuilder.mayCreate;
    mayRead = pBuilder.mayRead;
    mayUpdate = pBuilder.mayUpdate;
    mayDelete = pBuilder.mayDelete;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new ObjectAccessPrivilege objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>ObjectAccessPrivilege</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Attribute defines if the object permission grants create for the object(s) to all accounts that have this
     * permission. This permission does not make sense if it is granted for a single instance of a class, but it may be
     * used to allow creation of objects for a class or for a customer specific authorization check algorithm.
     */
    private Boolean mayCreate;

    /**
     * Attribute defines if the object permission grants read access for the object(s) to all accounts that have this
     * permission.
     */
    private Boolean mayRead;

    /**
     * Attribute defines if the object permission grants write access for the object(s) to all accounts that have this
     * permission.
     */
    private Boolean mayUpdate;

    /**
     * Attribute defines if the object permission grants delete access for the object(s) to all accounts that have this
     * permission.
     */
    private Boolean mayDelete;

    /**
     * Use {@link ObjectAccessPrivilege#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link ObjectAccessPrivilege#builder(ObjectAccessPrivilege)} instead of private constructor to create new
     * builder.
     */
    protected Builder( ObjectAccessPrivilege pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setMayCreate(pObject.mayCreate);
        this.setMayRead(pObject.mayRead);
        this.setMayUpdate(pObject.mayUpdate);
        this.setMayDelete(pObject.mayDelete);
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
     * Method sets attribute {@link #mayCreate}.<br/>
     *
     * @param pMayCreate Value to which {@link #mayCreate} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setMayCreate( Boolean pMayCreate ) {
      // Assign value to attribute
      mayCreate = pMayCreate;
      return this;
    }

    /**
     * Method sets attribute {@link #mayRead}.<br/>
     *
     * @param pMayRead Value to which {@link #mayRead} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setMayRead( Boolean pMayRead ) {
      // Assign value to attribute
      mayRead = pMayRead;
      return this;
    }

    /**
     * Method sets attribute {@link #mayUpdate}.<br/>
     *
     * @param pMayUpdate Value to which {@link #mayUpdate} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setMayUpdate( Boolean pMayUpdate ) {
      // Assign value to attribute
      mayUpdate = pMayUpdate;
      return this;
    }

    /**
     * Method sets attribute {@link #mayDelete}.<br/>
     *
     * @param pMayDelete Value to which {@link #mayDelete} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setMayDelete( Boolean pMayDelete ) {
      // Assign value to attribute
      mayDelete = pMayDelete;
      return this;
    }

    /**
     * Method creates a new instance of class ObjectAccessPrivilege. The object will be initialized with the values of
     * the builder.
     *
     * @return ObjectAccessPrivilege Created object. The method never returns null.
     */
    public ObjectAccessPrivilege build( ) {
      return new ObjectAccessPrivilege(this);
    }

    /**
     * Method creates a new validated instance of class ObjectAccessPrivilege. The object will be initialized with the
     * values of the builder and validated afterwards.
     *
     * @return ObjectAccessPrivilege Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public ObjectAccessPrivilege buildValidated( ) throws ConstraintViolationException {
      ObjectAccessPrivilege lObject = this.build();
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
   * Method returns attribute {@link #mayCreate}.<br/>
   * Attribute defines if the object permission grants create for the object(s) to all accounts that have this
   * permission. This permission does not make sense if it is granted for a single instance of a class, but it may be
   * used to allow creation of objects for a class or for a customer specific authorization check algorithm.
   *
   * @return {@link Boolean} Value to which {@link #mayCreate} is set.
   */
  public Boolean getMayCreate( ) {
    return mayCreate;
  }

  /**
   * Method sets attribute {@link #mayCreate}.<br/>
   * Attribute defines if the object permission grants create for the object(s) to all accounts that have this
   * permission. This permission does not make sense if it is granted for a single instance of a class, but it may be
   * used to allow creation of objects for a class or for a customer specific authorization check algorithm.
   *
   * @param pMayCreate Value to which {@link #mayCreate} should be set.
   */
  public void setMayCreate( Boolean pMayCreate ) {
    // Assign value to attribute
    mayCreate = pMayCreate;
  }

  /**
   * Method returns attribute {@link #mayRead}.<br/>
   * Attribute defines if the object permission grants read access for the object(s) to all accounts that have this
   * permission.
   *
   * @return {@link Boolean} Value to which {@link #mayRead} is set.
   */
  public Boolean getMayRead( ) {
    return mayRead;
  }

  /**
   * Method sets attribute {@link #mayRead}.<br/>
   * Attribute defines if the object permission grants read access for the object(s) to all accounts that have this
   * permission.
   *
   * @param pMayRead Value to which {@link #mayRead} should be set.
   */
  public void setMayRead( Boolean pMayRead ) {
    // Assign value to attribute
    mayRead = pMayRead;
  }

  /**
   * Method returns attribute {@link #mayUpdate}.<br/>
   * Attribute defines if the object permission grants write access for the object(s) to all accounts that have this
   * permission.
   *
   * @return {@link Boolean} Value to which {@link #mayUpdate} is set.
   */
  public Boolean getMayUpdate( ) {
    return mayUpdate;
  }

  /**
   * Method sets attribute {@link #mayUpdate}.<br/>
   * Attribute defines if the object permission grants write access for the object(s) to all accounts that have this
   * permission.
   *
   * @param pMayUpdate Value to which {@link #mayUpdate} should be set.
   */
  public void setMayUpdate( Boolean pMayUpdate ) {
    // Assign value to attribute
    mayUpdate = pMayUpdate;
  }

  /**
   * Method returns attribute {@link #mayDelete}.<br/>
   * Attribute defines if the object permission grants delete access for the object(s) to all accounts that have this
   * permission.
   *
   * @return {@link Boolean} Value to which {@link #mayDelete} is set.
   */
  public Boolean getMayDelete( ) {
    return mayDelete;
  }

  /**
   * Method sets attribute {@link #mayDelete}.<br/>
   * Attribute defines if the object permission grants delete access for the object(s) to all accounts that have this
   * permission.
   *
   * @param pMayDelete Value to which {@link #mayDelete} should be set.
   */
  public void setMayDelete( Boolean pMayDelete ) {
    // Assign value to attribute
    mayDelete = pMayDelete;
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
    lBuilder.append("mayCreate: ");
    lBuilder.append(mayCreate);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("mayRead: ");
    lBuilder.append(mayRead);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("mayUpdate: ");
    lBuilder.append(mayUpdate);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("mayDelete: ");
    lBuilder.append(mayDelete);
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
   * @return {@link Builder} New builder that can be used to create new ObjectAccessPrivilege objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}