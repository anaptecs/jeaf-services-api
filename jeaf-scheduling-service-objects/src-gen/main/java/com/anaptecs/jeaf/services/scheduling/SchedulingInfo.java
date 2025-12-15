/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.scheduling;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * This class describes additional information that may be useful for the scheduled service to do the right things when
 * triggered. The information are optional and will be passed to the executed service. In order to provide a flexible
 * mechanism to pass objects the called service, all SchedulingInfo objects will be stored by the Scheduling Service as
 * serialized objects within the database. This allows that there are task specific subclasses of this class.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class SchedulingInfo implements Serializable, ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "parameters".
   */
  public static final String PARAMETERS = "parameters";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * List contains all key value pairs that should be passed to a service when the task will be executed.
   */
  private Set<KeyValuePair> parameters;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected SchedulingInfo( ) {
    objectID = null;
    parameters = new HashSet<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected SchedulingInfo( Builder pBuilder ) {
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
    parameters = (pBuilder.parameters == null) ? new HashSet<>() : pBuilder.parameters;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new SchedulingInfo objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>SchedulingInfo</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * List contains all key value pairs that should be passed to a service when the task will be executed.
     */
    private Set<KeyValuePair> parameters;

    /**
     * Use {@link SchedulingInfo#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link SchedulingInfo#builder(SchedulingInfo)} instead of private constructor to create new builder.
     */
    protected Builder( SchedulingInfo pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setParameters(pObject.parameters);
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
     * Method sets association {@link #parameters}.<br/>
     *
     * @param pParameters Collection to which {@link #parameters} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setParameters( Set<KeyValuePair> pParameters ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pParameters != null) {
        parameters = new HashSet<KeyValuePair>(pParameters);
      }
      else {
        parameters = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #parameters}.<br/>
     *
     * @param pParameters Array of objects that should be added to {@link #parameters}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToParameters( KeyValuePair... pParameters ) {
      if (pParameters != null) {
        if (parameters == null) {
          parameters = new HashSet<KeyValuePair>();
        }
        parameters.addAll(Arrays.asList(pParameters));
      }
      return this;
    }

    /**
     * Method creates a new instance of class SchedulingInfo. The object will be initialized with the values of the
     * builder.
     *
     * @return SchedulingInfo Created object. The method never returns null.
     */
    public SchedulingInfo build( ) {
      return new SchedulingInfo(this);
    }

    /**
     * Method creates a new validated instance of class SchedulingInfo. The object will be initialized with the values
     * of the builder and validated afterwards.
     *
     * @return SchedulingInfo Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public SchedulingInfo buildValidated( ) throws ConstraintViolationException {
      SchedulingInfo lObject = this.build();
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
   * Method returns association {@link #parameters}.<br/>
   * List contains all key value pairs that should be passed to a service when the task will be executed.
   *
   * @return {@link Set<KeyValuePair>} Value to which {@link #parameters} is set. The method never returns null and the
   * returned collection is unmodifiable.
   */
  public Set<KeyValuePair> getParameters( ) {
    // Return all KeyValuePair objects as unmodifiable collection.
    return Collections.unmodifiableSet(parameters);
  }

  /**
   * Method adds the passed object to {@link #parameters}.
   *
   * @param pParameters Object that should be added to {@link #parameters}. The parameter must not be null.
   */
  public void addToParameters( KeyValuePair pParameters ) {
    // Check parameter "pParameters" for invalid value null.
    Check.checkInvalidParameterNull(pParameters, "pParameters");
    // Add passed object to collection of associated KeyValuePair objects.
    parameters.add(pParameters);
  }

  /**
   * Method adds all passed objects to {@link #parameters}.
   *
   * @param pParameters Collection with all objects that should be added to {@link #parameters}. The parameter must not
   * be null.
   */
  public void addToParameters( Collection<KeyValuePair> pParameters ) {
    // Check parameter "pParameters" for invalid value null.
    Check.checkInvalidParameterNull(pParameters, "pParameters");
    // Add all passed objects.
    for (KeyValuePair lNextObject : pParameters) {
      this.addToParameters(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #parameters}.<br/>
   *
   * @param pParameters Object that should be removed from {@link #parameters}. The parameter must not be null.
   */
  public void removeFromParameters( KeyValuePair pParameters ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pParameters, "pParameters");
    // Remove passed object from collection of associated KeyValuePair objects.
    parameters.remove(pParameters);
  }

  /**
   * Method removes all objects from {@link #parameters}.
   */
  public void clearParameters( ) {
    // Remove all objects from association "parameters".
    parameters.clear();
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

  /**
   * Method creates a new builder and initializes it with the data of this object.
   *
   * @return {@link Builder} New builder that can be used to create new SchedulingInfo objects. The method never returns
   * null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}