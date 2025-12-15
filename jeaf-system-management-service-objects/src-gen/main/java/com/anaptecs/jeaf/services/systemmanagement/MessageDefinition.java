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

/**
 * A message definition describes a localized message and therefor contains all required information.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class MessageDefinition implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "messageID".
   */
  public static final String MESSAGEID = "messageID";

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "defaultText".
   */
  public static final String DEFAULTTEXT = "defaultText";

  /**
   * Constant for the name of attribute "localizations".
   */
  public static final String LOCALIZATIONS = "localizations";

  /**
   * Constant for the name of attribute "messageType".
   */
  public static final String MESSAGETYPE = "messageType";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * The message id identifies a message uniquely within an application.
   */
  private Integer messageID;

  /**
   * Name of the message definition. This name also must be unique within the whole application.
   */
  private String name;

  /**
   * The default text will be used whenever no adequate localization is found for an message. The message text can be
   * parameterized according to class java.text.MessageFormat.
   */
  private String defaultText;

  /**
   * Reference to all localizations of this message definition.
   */
  private List<Localization> localizations;

  /**
   * Type of this message definition.
   */
  private MessageType messageType;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected MessageDefinition( ) {
    objectID = null;
    localizations = new ArrayList<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected MessageDefinition( Builder pBuilder ) {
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
    messageID = pBuilder.messageID;
    name = pBuilder.name;
    defaultText = pBuilder.defaultText;
    localizations = (pBuilder.localizations == null) ? new ArrayList<>() : pBuilder.localizations;
    messageType = pBuilder.messageType;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new MessageDefinition objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>MessageDefinition</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * The message id identifies a message uniquely within an application.
     */
    private Integer messageID;

    /**
     * Name of the message definition. This name also must be unique within the whole application.
     */
    private String name;

    /**
     * The default text will be used whenever no adequate localization is found for an message. The message text can be
     * parameterized according to class java.text.MessageFormat.
     */
    private String defaultText;

    /**
     * Reference to all localizations of this message definition.
     */
    private List<Localization> localizations;

    /**
     * Type of this message definition.
     */
    private MessageType messageType;

    /**
     * Use {@link MessageDefinition#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link MessageDefinition#builder(MessageDefinition)} instead of private constructor to create new builder.
     */
    protected Builder( MessageDefinition pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setMessageID(pObject.messageID);
        this.setName(pObject.name);
        this.setDefaultText(pObject.defaultText);
        this.setLocalizations(pObject.localizations);
        this.setMessageType(pObject.messageType);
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
     * Method sets attribute {@link #messageID}.<br/>
     *
     * @param pMessageID Value to which {@link #messageID} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setMessageID( Integer pMessageID ) {
      // Assign value to attribute
      messageID = pMessageID;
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
     * Method sets attribute {@link #defaultText}.<br/>
     *
     * @param pDefaultText Value to which {@link #defaultText} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setDefaultText( String pDefaultText ) {
      // Assign value to attribute
      defaultText = pDefaultText;
      return this;
    }

    /**
     * Method sets association {@link #localizations}.<br/>
     *
     * @param pLocalizations Collection to which {@link #localizations} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setLocalizations( List<Localization> pLocalizations ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pLocalizations != null) {
        localizations = new ArrayList<Localization>(pLocalizations);
      }
      else {
        localizations = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #localizations}.<br/>
     *
     * @param pLocalizations Array of objects that should be added to {@link #localizations}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToLocalizations( Localization... pLocalizations ) {
      if (pLocalizations != null) {
        if (localizations == null) {
          localizations = new ArrayList<Localization>();
        }
        localizations.addAll(Arrays.asList(pLocalizations));
      }
      return this;
    }

    /**
     * Method sets association {@link #messageType}.<br/>
     *
     * @param pMessageType Value to which {@link #messageType} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setMessageType( MessageType pMessageType ) {
      messageType = pMessageType;
      return this;
    }

    /**
     * Method creates a new instance of class MessageDefinition. The object will be initialized with the values of the
     * builder.
     *
     * @return MessageDefinition Created object. The method never returns null.
     */
    public MessageDefinition build( ) {
      return new MessageDefinition(this);
    }

    /**
     * Method creates a new validated instance of class MessageDefinition. The object will be initialized with the
     * values of the builder and validated afterwards.
     *
     * @return MessageDefinition Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public MessageDefinition buildValidated( ) throws ConstraintViolationException {
      MessageDefinition lObject = this.build();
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
   * Method returns attribute {@link #messageID}.<br/>
   * The message id identifies a message uniquely within an application.
   *
   * @return {@link Integer} Value to which {@link #messageID} is set.
   */
  public Integer getMessageID( ) {
    return messageID;
  }

  /**
   * Method sets attribute {@link #messageID}.<br/>
   * The message id identifies a message uniquely within an application.
   *
   * @param pMessageID Value to which {@link #messageID} should be set.
   */
  public void setMessageID( Integer pMessageID ) {
    // Assign value to attribute
    messageID = pMessageID;
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   * Name of the message definition. This name also must be unique within the whole application.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the message definition. This name also must be unique within the whole application.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #defaultText}.<br/>
   * The default text will be used whenever no adequate localization is found for an message. The message text can be
   * parameterized according to class java.text.MessageFormat.
   *
   * @return {@link String} Value to which {@link #defaultText} is set.
   */
  public String getDefaultText( ) {
    return defaultText;
  }

  /**
   * Method sets attribute {@link #defaultText}.<br/>
   * The default text will be used whenever no adequate localization is found for an message. The message text can be
   * parameterized according to class java.text.MessageFormat.
   *
   * @param pDefaultText Value to which {@link #defaultText} should be set.
   */
  public void setDefaultText( String pDefaultText ) {
    // Assign value to attribute
    defaultText = pDefaultText;
  }

  /**
   * Method returns association {@link #localizations}.<br/>
   * Reference to all localizations of this message definition.
   *
   * @return {@link List<Localization>} Value to which {@link #localizations} is set. The method never returns null and
   * the returned collection is unmodifiable.
   */
  public List<Localization> getLocalizations( ) {
    // Return all Localization objects as unmodifiable collection.
    return Collections.unmodifiableList(localizations);
  }

  /**
   * Method adds the passed object to {@link #localizations}.
   *
   * @param pLocalizations Object that should be added to {@link #localizations}. The parameter must not be null.
   */
  public void addToLocalizations( Localization pLocalizations ) {
    // Check parameter "pLocalizations" for invalid value null.
    Check.checkInvalidParameterNull(pLocalizations, "pLocalizations");
    // Add passed object to collection of associated Localization objects.
    localizations.add(pLocalizations);
  }

  /**
   * Method adds all passed objects to {@link #localizations}.
   *
   * @param pLocalizations Collection with all objects that should be added to {@link #localizations}. The parameter
   * must not be null.
   */
  public void addToLocalizations( Collection<Localization> pLocalizations ) {
    // Check parameter "pLocalizations" for invalid value null.
    Check.checkInvalidParameterNull(pLocalizations, "pLocalizations");
    // Add all passed objects.
    for (Localization lNextObject : pLocalizations) {
      this.addToLocalizations(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #localizations}.<br/>
   *
   * @param pLocalizations Object that should be removed from {@link #localizations}. The parameter must not be null.
   */
  public void removeFromLocalizations( Localization pLocalizations ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pLocalizations, "pLocalizations");
    // Remove passed object from collection of associated Localization objects.
    localizations.remove(pLocalizations);
  }

  /**
   * Method removes all objects from {@link #localizations}.
   */
  public void clearLocalizations( ) {
    // Remove all objects from association "localizations".
    localizations.clear();
  }

  /**
   * Method returns association {@link #messageType}.<br/>
   * Type of this message definition.
   *
   * @return {@link MessageType} Value to which {@link #messageType} is set.
   */
  public MessageType getMessageType( ) {
    return messageType;
  }

  /**
   * Method sets association {@link #messageType}.<br/>
   * Type of this message definition.
   *
   * @param pMessageType Value to which {@link #messageType} should be set.
   */
  public void setMessageType( MessageType pMessageType ) {
    // pMessageType must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pMessageType, "pMessageType");
    messageType = pMessageType;
  }

  /**
   * Method unsets {@link #messageType}.
   */
  public final void unsetMessageType( ) {
    messageType = null;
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
    lBuilder.append("messageID: ");
    lBuilder.append(messageID);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("name: ");
    lBuilder.append(name);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("defaultText: ");
    lBuilder.append(defaultText);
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
   * @return {@link Builder} New builder that can be used to create new MessageDefinition objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}