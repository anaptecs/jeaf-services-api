/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import java.util.Locale;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * A Localization describes one concrete localization of a message definition.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class Localization implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "locale".
   */
  public static final String LOCALE = "locale";

  /**
   * Constant for the name of attribute "localizedText".
   */
  public static final String LOCALIZEDTEXT = "localizedText";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Locale for which this localization can be used. According to Java localization implementations the determination of
   * the locale to choose, it depends on the defined localization algorithm which locale will be used. If this object is
   * defined for locale de_DE it will only be used in Germany. If locale de is defined it may also be used in
   * Switzerland as long as locale de_CH is not defined.
   */
  private Locale locale;

  /**
   * Localized text for this localization. The message text can be parameterized according to class
   * java.text.MessageFormat.
   */
  private String localizedText;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected Localization( ) {
    objectID = null;
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected Localization( Builder pBuilder ) {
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
    locale = pBuilder.locale;
    localizedText = pBuilder.localizedText;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new Localization objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>Localization</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Locale for which this localization can be used. According to Java localization implementations the determination
     * of the locale to choose, it depends on the defined localization algorithm which locale will be used. If this
     * object is defined for locale de_DE it will only be used in Germany. If locale de is defined it may also be used
     * in Switzerland as long as locale de_CH is not defined.
     */
    private Locale locale;

    /**
     * Localized text for this localization. The message text can be parameterized according to class
     * java.text.MessageFormat.
     */
    private String localizedText;

    /**
     * Use {@link Localization#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link Localization#builder(Localization)} instead of private constructor to create new builder.
     */
    protected Builder( Localization pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setLocale(pObject.locale);
        this.setLocalizedText(pObject.localizedText);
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
     * Method sets attribute {@link #locale}.<br/>
     *
     * @param pLocale Value to which {@link #locale} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setLocale( Locale pLocale ) {
      // Assign value to attribute
      locale = pLocale;
      return this;
    }

    /**
     * Method sets attribute {@link #localizedText}.<br/>
     *
     * @param pLocalizedText Value to which {@link #localizedText} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setLocalizedText( String pLocalizedText ) {
      // Assign value to attribute
      localizedText = pLocalizedText;
      return this;
    }

    /**
     * Method creates a new instance of class Localization. The object will be initialized with the values of the
     * builder.
     *
     * @return Localization Created object. The method never returns null.
     */
    public Localization build( ) {
      return new Localization(this);
    }

    /**
     * Method creates a new validated instance of class Localization. The object will be initialized with the values of
     * the builder and validated afterwards.
     *
     * @return Localization Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public Localization buildValidated( ) throws ConstraintViolationException {
      Localization lObject = this.build();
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
   * Method returns attribute {@link #locale}.<br/>
   * Locale for which this localization can be used. According to Java localization implementations the determination of
   * the locale to choose, it depends on the defined localization algorithm which locale will be used. If this object is
   * defined for locale de_DE it will only be used in Germany. If locale de is defined it may also be used in
   * Switzerland as long as locale de_CH is not defined.
   *
   * @return {@link Locale} Value to which {@link #locale} is set.
   */
  public Locale getLocale( ) {
    return locale;
  }

  /**
   * Method sets attribute {@link #locale}.<br/>
   * Locale for which this localization can be used. According to Java localization implementations the determination of
   * the locale to choose, it depends on the defined localization algorithm which locale will be used. If this object is
   * defined for locale de_DE it will only be used in Germany. If locale de is defined it may also be used in
   * Switzerland as long as locale de_CH is not defined.
   *
   * @param pLocale Value to which {@link #locale} should be set.
   */
  public void setLocale( Locale pLocale ) {
    // Assign value to attribute
    locale = pLocale;
  }

  /**
   * Method returns attribute {@link #localizedText}.<br/>
   * Localized text for this localization. The message text can be parameterized according to class
   * java.text.MessageFormat.
   *
   * @return {@link String} Value to which {@link #localizedText} is set.
   */
  public String getLocalizedText( ) {
    return localizedText;
  }

  /**
   * Method sets attribute {@link #localizedText}.<br/>
   * Localized text for this localization. The message text can be parameterized according to class
   * java.text.MessageFormat.
   *
   * @param pLocalizedText Value to which {@link #localizedText} should be set.
   */
  public void setLocalizedText( String pLocalizedText ) {
    // Assign value to attribute
    localizedText = pLocalizedText;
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
    lBuilder.append("locale: ");
    lBuilder.append(locale);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("localizedText: ");
    lBuilder.append(localizedText);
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
   * @return {@link Builder} New builder that can be used to create new Localization objects. The method never returns
   * null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}