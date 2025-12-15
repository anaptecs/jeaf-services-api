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
 * An authorization defines the period of time for which an authorization type is assigned to a role definition.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public abstract class AuthorizationBase implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "validity".
   */
  public static final String VALIDITY = "validity";

  /**
   * Constant for the name of attribute "authorizationType".
   */
  public static final String AUTHORIZATIONTYPE = "authorizationType";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Period of time for which an authorization type is assigned to a role definition. The validity period may be
   * unlimited.
   */
  private Period validity;

  /**
   * Reference to authorization type that is associated to a role definition.
   */
  private AuthorizationType authorizationType;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected AuthorizationBase( ) {
    objectID = null;
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected AuthorizationBase( BuilderBase pBuilder ) {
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
    validity = pBuilder.validity;
    authorizationType = pBuilder.authorizationType;
  }

  /**
   * Class implements builder to create a new instance of class Authorization. As the class has read only attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static abstract class BuilderBase {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Period of time for which an authorization type is assigned to a role definition. The validity period may be
     * unlimited.
     */
    private Period validity;

    /**
     * Reference to authorization type that is associated to a role definition.
     */
    private AuthorizationType authorizationType;

    /**
     * Use {@link Authorization.builder()} instead of protected constructor to create new builder.
     */
    protected BuilderBase( ) {
    }

    /**
     * Use {@link Authorization.builder(Authorization)} instead of protected constructor to create new builder.
     */
    protected BuilderBase( AuthorizationBase pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setValidity(pObject.validity);
        this.setAuthorizationType(pObject.authorizationType);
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
     * Method sets association {@link #authorizationType}.<br/>
     *
     * @param pAuthorizationType Value to which {@link #authorizationType} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setAuthorizationType( AuthorizationType pAuthorizationType ) {
      authorizationType = pAuthorizationType;
      return this;
    }

    /**
     * Method creates a new instance of class Authorization. The object will be initialized with the values of the
     * builder.
     *
     * @return Authorization Created object. The method never returns null.
     */
    public Authorization build( ) {
      return new Authorization(this);
    }

    /**
     * Method creates a new validated instance of class Authorization. The object will be initialized with the values of
     * the builder and validated afterwards.
     *
     * @return Authorization Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public Authorization buildValidated( ) throws ConstraintViolationException {
      Authorization lPOJO = this.build();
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
   * Method returns attribute {@link #validity}.<br/>
   * Period of time for which an authorization type is assigned to a role definition. The validity period may be
   * unlimited.
   *
   * @return {@link Period} Value to which {@link #validity} is set.
   */
  public Period getValidity( ) {
    return validity;
  }

  /**
   * Method sets attribute {@link #validity}.<br/>
   * Period of time for which an authorization type is assigned to a role definition. The validity period may be
   * unlimited.
   *
   * @param pValidity Value to which {@link #validity} should be set.
   */
  public void setValidity( Period pValidity ) {
    // Assign value to attribute
    validity = pValidity;
  }

  /**
   * Method returns association {@link #authorizationType}.<br/>
   * Reference to authorization type that is associated to a role definition.
   *
   * @return {@link AuthorizationType} Value to which {@link #authorizationType} is set.
   */
  public AuthorizationType getAuthorizationType( ) {
    return authorizationType;
  }

  /**
   * Method sets association {@link #authorizationType}.<br/>
   * Reference to authorization type that is associated to a role definition.
   *
   * @param pAuthorizationType Value to which {@link #authorizationType} should be set.
   */
  public void setAuthorizationType( AuthorizationType pAuthorizationType ) {
    // pAuthorizationType must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pAuthorizationType, "pAuthorizationType");
    authorizationType = pAuthorizationType;
  }

  /**
   * Method unsets {@link #authorizationType}.
   */
  public final void unsetAuthorizationType( ) {
    authorizationType = null;
  }

  /**
   * Method checks if the authorization is currently valid. Valid means that the current point of time is within the
   * defined validity period of the authorization.
   *
   * @return boolean Method returns true if this authorization is currently valid and false in all other cases.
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
    lBuilder.append("validity: ");
    lBuilder.append(validity);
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
   * @return {@link Builder} New builder that can be used to create new Authorization objects. The method never returns
   * null.
   */
  public Authorization.Builder toBuilder( ) {
    return new Authorization.Builder((Authorization) this);
  }
}