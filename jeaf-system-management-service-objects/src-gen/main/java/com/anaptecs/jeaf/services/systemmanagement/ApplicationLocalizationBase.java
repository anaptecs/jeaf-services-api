/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * Object contains all localizations for the represented application. As the message definitions of an application may
 * change from time to time e.g. caused by a new release of the application as set of message definitions always has a
 * validity period and thus there can be more than one validity period.<br/>
 * Message definitions can be grouped within message folders to ease their administration.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public abstract class ApplicationLocalizationBase implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "applicationID".
   */
  public static final String APPLICATIONID = "applicationID";

  /**
   * Constant for the name of attribute "validityPeriods".
   */
  public static final String VALIDITYPERIODS = "validityPeriods";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Name of the application whose localizations are represented by this object.
   */
  private String applicationID;

  /**
   * Reference to all validity periods that belong to this application localization.
   */
  private List<LocalizationValidity> validityPeriods;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected ApplicationLocalizationBase( ) {
    objectID = null;
    validityPeriods = new ArrayList<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected ApplicationLocalizationBase( BuilderBase pBuilder ) {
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
    applicationID = pBuilder.applicationID;
    validityPeriods = (pBuilder.validityPeriods == null) ? new ArrayList<>() : pBuilder.validityPeriods;
  }

  /**
   * Class implements builder to create a new instance of class ApplicationLocalization. As the class has read only
   * attributes or associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static abstract class BuilderBase {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Name of the application whose localizations are represented by this object.
     */
    private String applicationID;

    /**
     * Reference to all validity periods that belong to this application localization.
     */
    private List<LocalizationValidity> validityPeriods;

    /**
     * Use {@link ApplicationLocalization.builder()} instead of protected constructor to create new builder.
     */
    protected BuilderBase( ) {
    }

    /**
     * Use {@link ApplicationLocalization.builder(ApplicationLocalization)} instead of protected constructor to create
     * new builder.
     */
    protected BuilderBase( ApplicationLocalizationBase pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setApplicationID(pObject.applicationID);
        this.setValidityPeriods(pObject.validityPeriods);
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
     * Method sets attribute {@link #applicationID}.<br/>
     *
     * @param pApplicationID Value to which {@link #applicationID} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setApplicationID( String pApplicationID ) {
      // Assign value to attribute
      applicationID = pApplicationID;
      return this;
    }

    /**
     * Method sets association {@link #validityPeriods}.<br/>
     *
     * @param pValidityPeriods Collection to which {@link #validityPeriods} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setValidityPeriods( List<LocalizationValidity> pValidityPeriods ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pValidityPeriods != null) {
        validityPeriods = new ArrayList<LocalizationValidity>(pValidityPeriods);
      }
      else {
        validityPeriods = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #validityPeriods}.<br/>
     *
     * @param pValidityPeriods Array of objects that should be added to {@link #validityPeriods}. The parameter may be
     * null.
     * @return {@link BuilderBase} Instance of this builder to support chaining. Method never returns null.
     */
    public BuilderBase addToValidityPeriods( LocalizationValidity... pValidityPeriods ) {
      if (pValidityPeriods != null) {
        if (validityPeriods == null) {
          validityPeriods = new ArrayList<LocalizationValidity>();
        }
        validityPeriods.addAll(Arrays.asList(pValidityPeriods));
      }
      return this;
    }

    /**
     * Method creates a new instance of class ApplicationLocalization. The object will be initialized with the values of
     * the builder.
     *
     * @return ApplicationLocalization Created object. The method never returns null.
     */
    public ApplicationLocalization build( ) {
      return new ApplicationLocalization(this);
    }

    /**
     * Method creates a new validated instance of class ApplicationLocalization. The object will be initialized with the
     * values of the builder and validated afterwards.
     *
     * @return ApplicationLocalization Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public ApplicationLocalization buildValidated( ) throws ConstraintViolationException {
      ApplicationLocalization lPOJO = this.build();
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
   * Method returns attribute {@link #applicationID}.<br/>
   * Name of the application whose localizations are represented by this object.
   *
   * @return {@link String} Value to which {@link #applicationID} is set.
   */
  public String getApplicationID( ) {
    return applicationID;
  }

  /**
   * Method sets attribute {@link #applicationID}.<br/>
   * Name of the application whose localizations are represented by this object.
   *
   * @param pApplicationID Value to which {@link #applicationID} should be set.
   */
  public void setApplicationID( String pApplicationID ) {
    // Assign value to attribute
    applicationID = pApplicationID;
  }

  /**
   * Method returns association {@link #validityPeriods}.<br/>
   * Reference to all validity periods that belong to this application localization.
   *
   * @return {@link List<LocalizationValidity>} Value to which {@link #validityPeriods} is set. The method never returns
   * null and the returned collection is unmodifiable.
   */
  public List<LocalizationValidity> getValidityPeriods( ) {
    // Return all LocalizationValidity objects as unmodifiable collection.
    return Collections.unmodifiableList(validityPeriods);
  }

  /**
   * Method adds the passed object to {@link #validityPeriods}.
   *
   * @param pValidityPeriods Object that should be added to {@link #validityPeriods}. The parameter must not be null.
   */
  public void addToValidityPeriods( LocalizationValidity pValidityPeriods ) {
    // Check parameter "pValidityPeriods" for invalid value null.
    Check.checkInvalidParameterNull(pValidityPeriods, "pValidityPeriods");
    // Add passed object to collection of associated LocalizationValidity objects.
    validityPeriods.add(pValidityPeriods);
  }

  /**
   * Method adds all passed objects to {@link #validityPeriods}.
   *
   * @param pValidityPeriods Collection with all objects that should be added to {@link #validityPeriods}. The parameter
   * must not be null.
   */
  public void addToValidityPeriods( Collection<LocalizationValidity> pValidityPeriods ) {
    // Check parameter "pValidityPeriods" for invalid value null.
    Check.checkInvalidParameterNull(pValidityPeriods, "pValidityPeriods");
    // Add all passed objects.
    for (LocalizationValidity lNextObject : pValidityPeriods) {
      this.addToValidityPeriods(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #validityPeriods}.<br/>
   *
   * @param pValidityPeriods Object that should be removed from {@link #validityPeriods}. The parameter must not be
   * null.
   */
  public void removeFromValidityPeriods( LocalizationValidity pValidityPeriods ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pValidityPeriods, "pValidityPeriods");
    // Remove passed object from collection of associated LocalizationValidity objects.
    validityPeriods.remove(pValidityPeriods);
  }

  /**
   * Method removes all objects from {@link #validityPeriods}.
   */
  public void clearValidityPeriods( ) {
    // Remove all objects from association "validityPeriods".
    validityPeriods.clear();
  }

  /**
   * Method returns the message folders of the validity period that is currently valid.
   *
   * @return {@link Set<MessageFolder>} All directly associated message folders of the validity period that is currently
   * valid. The method never returns null.
   */
  public abstract Set<MessageFolder> getCurrentlyValidMessageFolders( );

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
    lBuilder.append("applicationID: ");
    lBuilder.append(applicationID);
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
   * @return {@link Builder} New builder that can be used to create new ApplicationLocalization objects. The method
   * never returns null.
   */
  public ApplicationLocalization.Builder toBuilder( ) {
    return new ApplicationLocalization.Builder((ApplicationLocalization) this);
  }
}