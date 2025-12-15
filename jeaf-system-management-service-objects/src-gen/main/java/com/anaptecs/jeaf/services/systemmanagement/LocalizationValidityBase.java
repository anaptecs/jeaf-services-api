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

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;
import com.anaptecs.jeaf.xfun.types.Period;

/**
 * A validity period defines the period of time within a set of message definitions is valid.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public abstract class LocalizationValidityBase implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "validity".
   */
  public static final String VALIDITY = "validity";

  /**
   * Constant for the name of attribute "folders".
   */
  public static final String FOLDERS = "folders";

  /**
   * Constant for the name of attribute "description".
   */
  public static final String DESCRIPTION = "description";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Object describing the period within which the validity period is valid.
   */
  private Period validity;

  /**
   * Reference to all message folders that belong to this validity period.
   */
  private List<MessageFolder> folders;

  /**
   * Description of the validity period e.g. the software release to which it belongs
   */
  private String description;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected LocalizationValidityBase( ) {
    objectID = null;
    folders = new ArrayList<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected LocalizationValidityBase( BuilderBase pBuilder ) {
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
    folders = (pBuilder.folders == null) ? new ArrayList<>() : pBuilder.folders;
    description = pBuilder.description;
  }

  /**
   * Class implements builder to create a new instance of class LocalizationValidity. As the class has read only
   * attributes or associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static abstract class BuilderBase {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Object describing the period within which the validity period is valid.
     */
    private Period validity;

    /**
     * Reference to all message folders that belong to this validity period.
     */
    private List<MessageFolder> folders;

    /**
     * Description of the validity period e.g. the software release to which it belongs
     */
    private String description;

    /**
     * Use {@link LocalizationValidity.builder()} instead of protected constructor to create new builder.
     */
    protected BuilderBase( ) {
    }

    /**
     * Use {@link LocalizationValidity.builder(LocalizationValidity)} instead of protected constructor to create new
     * builder.
     */
    protected BuilderBase( LocalizationValidityBase pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setValidity(pObject.validity);
        this.setFolders(pObject.folders);
        this.setDescription(pObject.description);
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
     * Method sets association {@link #folders}.<br/>
     *
     * @param pFolders Collection to which {@link #folders} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setFolders( List<MessageFolder> pFolders ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pFolders != null) {
        folders = new ArrayList<MessageFolder>(pFolders);
      }
      else {
        folders = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #folders}.<br/>
     *
     * @param pFolders Array of objects that should be added to {@link #folders}. The parameter may be null.
     * @return {@link BuilderBase} Instance of this builder to support chaining. Method never returns null.
     */
    public BuilderBase addToFolders( MessageFolder... pFolders ) {
      if (pFolders != null) {
        if (folders == null) {
          folders = new ArrayList<MessageFolder>();
        }
        folders.addAll(Arrays.asList(pFolders));
      }
      return this;
    }

    /**
     * Method sets attribute {@link #description}.<br/>
     *
     * @param pDescription Value to which {@link #description} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setDescription( String pDescription ) {
      // Assign value to attribute
      description = pDescription;
      return this;
    }

    /**
     * Method creates a new instance of class LocalizationValidity. The object will be initialized with the values of
     * the builder.
     *
     * @return LocalizationValidity Created object. The method never returns null.
     */
    public LocalizationValidity build( ) {
      return new LocalizationValidity(this);
    }

    /**
     * Method creates a new validated instance of class LocalizationValidity. The object will be initialized with the
     * values of the builder and validated afterwards.
     *
     * @return LocalizationValidity Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public LocalizationValidity buildValidated( ) throws ConstraintViolationException {
      LocalizationValidity lPOJO = this.build();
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
   * Object describing the period within which the validity period is valid.
   *
   * @return {@link Period} Value to which {@link #validity} is set.
   */
  public Period getValidity( ) {
    return validity;
  }

  /**
   * Method sets attribute {@link #validity}.<br/>
   * Object describing the period within which the validity period is valid.
   *
   * @param pValidity Value to which {@link #validity} should be set.
   */
  public void setValidity( Period pValidity ) {
    // Assign value to attribute
    validity = pValidity;
  }

  /**
   * Method returns association {@link #folders}.<br/>
   * Reference to all message folders that belong to this validity period.
   *
   * @return {@link List<MessageFolder>} Value to which {@link #folders} is set. The method never returns null and the
   * returned collection is unmodifiable.
   */
  public List<MessageFolder> getFolders( ) {
    // Return all MessageFolder objects as unmodifiable collection.
    return Collections.unmodifiableList(folders);
  }

  /**
   * Method adds the passed object to {@link #folders}.
   *
   * @param pFolders Object that should be added to {@link #folders}. The parameter must not be null.
   */
  public void addToFolders( MessageFolder pFolders ) {
    // Check parameter "pFolders" for invalid value null.
    Check.checkInvalidParameterNull(pFolders, "pFolders");
    // Add passed object to collection of associated MessageFolder objects.
    folders.add(pFolders);
  }

  /**
   * Method adds all passed objects to {@link #folders}.
   *
   * @param pFolders Collection with all objects that should be added to {@link #folders}. The parameter must not be
   * null.
   */
  public void addToFolders( Collection<MessageFolder> pFolders ) {
    // Check parameter "pFolders" for invalid value null.
    Check.checkInvalidParameterNull(pFolders, "pFolders");
    // Add all passed objects.
    for (MessageFolder lNextObject : pFolders) {
      this.addToFolders(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #folders}.<br/>
   *
   * @param pFolders Object that should be removed from {@link #folders}. The parameter must not be null.
   */
  public void removeFromFolders( MessageFolder pFolders ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pFolders, "pFolders");
    // Remove passed object from collection of associated MessageFolder objects.
    folders.remove(pFolders);
  }

  /**
   * Method removes all objects from {@link #folders}.
   */
  public void clearFolders( ) {
    // Remove all objects from association "folders".
    folders.clear();
  }

  /**
   * Method returns attribute {@link #description}.<br/>
   * Description of the validity period e.g. the software release to which it belongs
   *
   * @return {@link String} Value to which {@link #description} is set.
   */
  public String getDescription( ) {
    return description;
  }

  /**
   * Method sets attribute {@link #description}.<br/>
   * Description of the validity period e.g. the software release to which it belongs
   *
   * @param pDescription Value to which {@link #description} should be set.
   */
  public void setDescription( String pDescription ) {
    // Assign value to attribute
    description = pDescription;
  }

  /**
   * @return boolean
   */
  public abstract boolean isValid( );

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
    lBuilder.append(pIndent);
    lBuilder.append("description: ");
    lBuilder.append(description);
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
   * @return {@link Builder} New builder that can be used to create new LocalizationValidity objects. The method never
   * returns null.
   */
  public LocalizationValidity.Builder toBuilder( ) {
    return new LocalizationValidity.Builder((LocalizationValidity) this);
  }
}