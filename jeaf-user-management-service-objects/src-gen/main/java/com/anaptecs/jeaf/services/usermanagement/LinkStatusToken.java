/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.Calendar;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

public class LinkStatusToken implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "token".
   */
  public static final String TOKEN = "token";

  /**
   * Constant for the name of attribute "expirationDate".
   */
  public static final String EXPIRATIONDATE = "expirationDate";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  private String token;

  private Calendar expirationDate;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected LinkStatusToken( ) {
    objectID = null;
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected LinkStatusToken( Builder pBuilder ) {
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
    token = pBuilder.token;
    expirationDate = pBuilder.expirationDate;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new LinkStatusToken objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>LinkStatusToken</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    private String token;

    private Calendar expirationDate;

    /**
     * Use {@link LinkStatusToken#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link LinkStatusToken#builder(LinkStatusToken)} instead of private constructor to create new builder.
     */
    protected Builder( LinkStatusToken pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setToken(pObject.token);
        this.setExpirationDate(pObject.expirationDate);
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
     * Method sets attribute {@link #token}.<br/>
     *
     * @param pToken Value to which {@link #token} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setToken( String pToken ) {
      // Assign value to attribute
      token = pToken;
      return this;
    }

    /**
     * Method sets attribute {@link #expirationDate}.<br/>
     *
     * @param pExpirationDate Value to which {@link #expirationDate} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setExpirationDate( Calendar pExpirationDate ) {
      // Assign value to attribute
      expirationDate = pExpirationDate;
      return this;
    }

    /**
     * Method creates a new instance of class LinkStatusToken. The object will be initialized with the values of the
     * builder.
     *
     * @return LinkStatusToken Created object. The method never returns null.
     */
    public LinkStatusToken build( ) {
      return new LinkStatusToken(this);
    }

    /**
     * Method creates a new validated instance of class LinkStatusToken. The object will be initialized with the values
     * of the builder and validated afterwards.
     *
     * @return LinkStatusToken Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public LinkStatusToken buildValidated( ) throws ConstraintViolationException {
      LinkStatusToken lObject = this.build();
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
   * Method returns attribute {@link #token}.<br/>
   *
   * @return {@link String} Value to which {@link #token} is set.
   */
  public String getToken( ) {
    return token;
  }

  /**
   * Method sets attribute {@link #token}.<br/>
   *
   * @param pToken Value to which {@link #token} should be set.
   */
  public void setToken( String pToken ) {
    // Assign value to attribute
    token = pToken;
  }

  /**
   * Method returns attribute {@link #expirationDate}.<br/>
   *
   * @return {@link Calendar} Value to which {@link #expirationDate} is set.
   */
  public Calendar getExpirationDate( ) {
    return expirationDate;
  }

  /**
   * Method sets attribute {@link #expirationDate}.<br/>
   *
   * @param pExpirationDate Value to which {@link #expirationDate} should be set.
   */
  public void setExpirationDate( Calendar pExpirationDate ) {
    // Assign value to attribute
    expirationDate = pExpirationDate;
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
    lBuilder.append("token: ");
    lBuilder.append(token);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("expirationDate: ");
    lBuilder.append(expirationDate);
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
   * @return {@link Builder} New builder that can be used to create new LinkStatusToken objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}