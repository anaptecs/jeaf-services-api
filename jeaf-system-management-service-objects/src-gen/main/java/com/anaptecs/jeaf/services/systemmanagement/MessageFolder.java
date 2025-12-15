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
 * A message folder is a container for message definitions and is used to order them within logical groups. Message
 * folders do not have any relevance at runtime but are used in oder to ease the administration.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class MessageFolder implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "messages".
   */
  public static final String MESSAGES = "messages";

  /**
   * Constant for the name of attribute "children".
   */
  public static final String CHILDREN = "children";

  /**
   * Constant for the name of attribute "description".
   */
  public static final String DESCRIPTION = "description";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Name of the message folder.
   */
  private String name;

  /**
   * Reference to all message definitions that belong to this message folder.
   */
  private List<MessageDefinition> messages;

  /**
   * Reference to all child folders of this message folder.
   */
  private List<MessageFolder> children;

  /**
   * Optional description of the message folder.
   */
  private String description;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected MessageFolder( ) {
    objectID = null;
    messages = new ArrayList<>();
    children = new ArrayList<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected MessageFolder( Builder pBuilder ) {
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
    messages = (pBuilder.messages == null) ? new ArrayList<>() : pBuilder.messages;
    children = (pBuilder.children == null) ? new ArrayList<>() : pBuilder.children;
    description = pBuilder.description;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new MessageFolder objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>MessageFolder</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Name of the message folder.
     */
    private String name;

    /**
     * Reference to all message definitions that belong to this message folder.
     */
    private List<MessageDefinition> messages;

    /**
     * Reference to all child folders of this message folder.
     */
    private List<MessageFolder> children;

    /**
     * Optional description of the message folder.
     */
    private String description;

    /**
     * Use {@link MessageFolder#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link MessageFolder#builder(MessageFolder)} instead of private constructor to create new builder.
     */
    protected Builder( MessageFolder pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setName(pObject.name);
        this.setMessages(pObject.messages);
        this.setChildren(pObject.children);
        this.setDescription(pObject.description);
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
     * Method sets association {@link #messages}.<br/>
     *
     * @param pMessages Collection to which {@link #messages} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setMessages( List<MessageDefinition> pMessages ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pMessages != null) {
        messages = new ArrayList<MessageDefinition>(pMessages);
      }
      else {
        messages = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #messages}.<br/>
     *
     * @param pMessages Array of objects that should be added to {@link #messages}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToMessages( MessageDefinition... pMessages ) {
      if (pMessages != null) {
        if (messages == null) {
          messages = new ArrayList<MessageDefinition>();
        }
        messages.addAll(Arrays.asList(pMessages));
      }
      return this;
    }

    /**
     * Method sets association {@link #children}.<br/>
     *
     * @param pChildren Collection to which {@link #children} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setChildren( List<MessageFolder> pChildren ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pChildren != null) {
        children = new ArrayList<MessageFolder>(pChildren);
      }
      else {
        children = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #children}.<br/>
     *
     * @param pChildren Array of objects that should be added to {@link #children}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToChildren( MessageFolder... pChildren ) {
      if (pChildren != null) {
        if (children == null) {
          children = new ArrayList<MessageFolder>();
        }
        children.addAll(Arrays.asList(pChildren));
      }
      return this;
    }

    /**
     * Method sets attribute {@link #description}.<br/>
     *
     * @param pDescription Value to which {@link #description} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setDescription( String pDescription ) {
      // Assign value to attribute
      description = pDescription;
      return this;
    }

    /**
     * Method creates a new instance of class MessageFolder. The object will be initialized with the values of the
     * builder.
     *
     * @return MessageFolder Created object. The method never returns null.
     */
    public MessageFolder build( ) {
      return new MessageFolder(this);
    }

    /**
     * Method creates a new validated instance of class MessageFolder. The object will be initialized with the values of
     * the builder and validated afterwards.
     *
     * @return MessageFolder Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public MessageFolder buildValidated( ) throws ConstraintViolationException {
      MessageFolder lObject = this.build();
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
   * Name of the message folder.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the message folder.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns association {@link #messages}.<br/>
   * Reference to all message definitions that belong to this message folder.
   *
   * @return {@link List<MessageDefinition>} Value to which {@link #messages} is set. The method never returns null and
   * the returned collection is unmodifiable.
   */
  public List<MessageDefinition> getMessages( ) {
    // Return all MessageDefinition objects as unmodifiable collection.
    return Collections.unmodifiableList(messages);
  }

  /**
   * Method adds the passed object to {@link #messages}.
   *
   * @param pMessages Object that should be added to {@link #messages}. The parameter must not be null.
   */
  public void addToMessages( MessageDefinition pMessages ) {
    // Check parameter "pMessages" for invalid value null.
    Check.checkInvalidParameterNull(pMessages, "pMessages");
    // Add passed object to collection of associated MessageDefinition objects.
    messages.add(pMessages);
  }

  /**
   * Method adds all passed objects to {@link #messages}.
   *
   * @param pMessages Collection with all objects that should be added to {@link #messages}. The parameter must not be
   * null.
   */
  public void addToMessages( Collection<MessageDefinition> pMessages ) {
    // Check parameter "pMessages" for invalid value null.
    Check.checkInvalidParameterNull(pMessages, "pMessages");
    // Add all passed objects.
    for (MessageDefinition lNextObject : pMessages) {
      this.addToMessages(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #messages}.<br/>
   *
   * @param pMessages Object that should be removed from {@link #messages}. The parameter must not be null.
   */
  public void removeFromMessages( MessageDefinition pMessages ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pMessages, "pMessages");
    // Remove passed object from collection of associated MessageDefinition objects.
    messages.remove(pMessages);
  }

  /**
   * Method removes all objects from {@link #messages}.
   */
  public void clearMessages( ) {
    // Remove all objects from association "messages".
    messages.clear();
  }

  /**
   * Method returns association {@link #children}.<br/>
   * Reference to all child folders of this message folder.
   *
   * @return {@link List<MessageFolder>} Value to which {@link #children} is set. The method never returns null and the
   * returned collection is unmodifiable.
   */
  public List<MessageFolder> getChildren( ) {
    // Return all MessageFolder objects as unmodifiable collection.
    return Collections.unmodifiableList(children);
  }

  /**
   * Method adds the passed object to {@link #children}.
   *
   * @param pChildren Object that should be added to {@link #children}. The parameter must not be null.
   */
  public void addToChildren( MessageFolder pChildren ) {
    // Check parameter "pChildren" for invalid value null.
    Check.checkInvalidParameterNull(pChildren, "pChildren");
    // Add passed object to collection of associated MessageFolder objects.
    children.add(pChildren);
  }

  /**
   * Method adds all passed objects to {@link #children}.
   *
   * @param pChildren Collection with all objects that should be added to {@link #children}. The parameter must not be
   * null.
   */
  public void addToChildren( Collection<MessageFolder> pChildren ) {
    // Check parameter "pChildren" for invalid value null.
    Check.checkInvalidParameterNull(pChildren, "pChildren");
    // Add all passed objects.
    for (MessageFolder lNextObject : pChildren) {
      this.addToChildren(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #children}.<br/>
   *
   * @param pChildren Object that should be removed from {@link #children}. The parameter must not be null.
   */
  public void removeFromChildren( MessageFolder pChildren ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pChildren, "pChildren");
    // Remove passed object from collection of associated MessageFolder objects.
    children.remove(pChildren);
  }

  /**
   * Method removes all objects from {@link #children}.
   */
  public void clearChildren( ) {
    // Remove all objects from association "children".
    children.clear();
  }

  /**
   * Method returns attribute {@link #description}.<br/>
   * Optional description of the message folder.
   *
   * @return {@link String} Value to which {@link #description} is set.
   */
  public String getDescription( ) {
    return description;
  }

  /**
   * Method sets attribute {@link #description}.<br/>
   * Optional description of the message folder.
   *
   * @param pDescription Value to which {@link #description} should be set.
   */
  public void setDescription( String pDescription ) {
    // Assign value to attribute
    description = pDescription;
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
   * @return {@link Builder} New builder that can be used to create new MessageFolder objects. The method never returns
   * null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}