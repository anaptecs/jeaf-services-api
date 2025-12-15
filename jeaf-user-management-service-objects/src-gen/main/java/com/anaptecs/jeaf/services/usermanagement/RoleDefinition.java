/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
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
 * A role definition defines a certain role in a system or application. Usually role definitions match with the
 * definition of actors from the use case model. Roles are used to encapsulate authorization types which are assigned to
 * a role for a period of time. This indirection is useful to ease the administration of privileges within a
 * application. Instead of assigning lots of authorization types to a user account simply a role has to be assigned.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class RoleDefinition implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "authorizations".
   */
  public static final String AUTHORIZATIONS = "authorizations";

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "authorizedUseCases".
   */
  public static final String AUTHORIZEDUSECASES = "authorizedUseCases";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Reference to all authorizations that are assigned to the role for a certain period of time.
   */
  private Set<Authorization> authorizations;

  /**
   * Name of the role definition. This name usually matches with the name of the actor from the use case model. The name
   * of the role definition must be unique and must not be null.
   */
  private String name;

  /**
   * Reference to all use cases that may be executed by users that have this role assigned.
   */
  private List<UseCaseDefinition> authorizedUseCases;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected RoleDefinition( ) {
    objectID = null;
    authorizations = new HashSet<>();
    authorizedUseCases = new ArrayList<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected RoleDefinition( Builder pBuilder ) {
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
    authorizations = (pBuilder.authorizations == null) ? new HashSet<>() : pBuilder.authorizations;
    name = pBuilder.name;
    authorizedUseCases = (pBuilder.authorizedUseCases == null) ? new ArrayList<>() : pBuilder.authorizedUseCases;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new RoleDefinition objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>RoleDefinition</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Reference to all authorizations that are assigned to the role for a certain period of time.
     */
    private Set<Authorization> authorizations;

    /**
     * Name of the role definition. This name usually matches with the name of the actor from the use case model. The
     * name of the role definition must be unique and must not be null.
     */
    private String name;

    /**
     * Reference to all use cases that may be executed by users that have this role assigned.
     */
    private List<UseCaseDefinition> authorizedUseCases;

    /**
     * Use {@link RoleDefinition#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link RoleDefinition#builder(RoleDefinition)} instead of private constructor to create new builder.
     */
    protected Builder( RoleDefinition pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setAuthorizations(pObject.authorizations);
        this.setName(pObject.name);
        this.setAuthorizedUseCases(pObject.authorizedUseCases);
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
     * Method sets association {@link #authorizations}.<br/>
     *
     * @param pAuthorizations Collection to which {@link #authorizations} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAuthorizations( Set<Authorization> pAuthorizations ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pAuthorizations != null) {
        authorizations = new HashSet<Authorization>(pAuthorizations);
      }
      else {
        authorizations = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #authorizations}.<br/>
     *
     * @param pAuthorizations Array of objects that should be added to {@link #authorizations}. The parameter may be
     * null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToAuthorizations( Authorization... pAuthorizations ) {
      if (pAuthorizations != null) {
        if (authorizations == null) {
          authorizations = new HashSet<Authorization>();
        }
        authorizations.addAll(Arrays.asList(pAuthorizations));
      }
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
     * Method sets association {@link #authorizedUseCases}.<br/>
     *
     * @param pAuthorizedUseCases Collection to which {@link #authorizedUseCases} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAuthorizedUseCases( List<UseCaseDefinition> pAuthorizedUseCases ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pAuthorizedUseCases != null) {
        authorizedUseCases = new ArrayList<UseCaseDefinition>(pAuthorizedUseCases);
      }
      else {
        authorizedUseCases = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #authorizedUseCases}.<br/>
     *
     * @param pAuthorizedUseCases Array of objects that should be added to {@link #authorizedUseCases}. The parameter
     * may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToAuthorizedUseCases( UseCaseDefinition... pAuthorizedUseCases ) {
      if (pAuthorizedUseCases != null) {
        if (authorizedUseCases == null) {
          authorizedUseCases = new ArrayList<UseCaseDefinition>();
        }
        authorizedUseCases.addAll(Arrays.asList(pAuthorizedUseCases));
      }
      return this;
    }

    /**
     * Method creates a new instance of class RoleDefinition. The object will be initialized with the values of the
     * builder.
     *
     * @return RoleDefinition Created object. The method never returns null.
     */
    public RoleDefinition build( ) {
      return new RoleDefinition(this);
    }

    /**
     * Method creates a new validated instance of class RoleDefinition. The object will be initialized with the values
     * of the builder and validated afterwards.
     *
     * @return RoleDefinition Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public RoleDefinition buildValidated( ) throws ConstraintViolationException {
      RoleDefinition lObject = this.build();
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
   * Method returns association {@link #authorizations}.<br/>
   * Reference to all authorizations that are assigned to the role for a certain period of time.
   *
   * @return {@link Set<Authorization>} Value to which {@link #authorizations} is set. The method never returns null and
   * the returned collection is unmodifiable.
   */
  public Set<Authorization> getAuthorizations( ) {
    // Return all Authorization objects as unmodifiable collection.
    return Collections.unmodifiableSet(authorizations);
  }

  /**
   * Method adds the passed object to {@link #authorizations}.
   *
   * @param pAuthorizations Object that should be added to {@link #authorizations}. The parameter must not be null.
   */
  public void addToAuthorizations( Authorization pAuthorizations ) {
    // Check parameter "pAuthorizations" for invalid value null.
    Check.checkInvalidParameterNull(pAuthorizations, "pAuthorizations");
    // Add passed object to collection of associated Authorization objects.
    authorizations.add(pAuthorizations);
  }

  /**
   * Method adds all passed objects to {@link #authorizations}.
   *
   * @param pAuthorizations Collection with all objects that should be added to {@link #authorizations}. The parameter
   * must not be null.
   */
  public void addToAuthorizations( Collection<Authorization> pAuthorizations ) {
    // Check parameter "pAuthorizations" for invalid value null.
    Check.checkInvalidParameterNull(pAuthorizations, "pAuthorizations");
    // Add all passed objects.
    for (Authorization lNextObject : pAuthorizations) {
      this.addToAuthorizations(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #authorizations}.<br/>
   *
   * @param pAuthorizations Object that should be removed from {@link #authorizations}. The parameter must not be null.
   */
  public void removeFromAuthorizations( Authorization pAuthorizations ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pAuthorizations, "pAuthorizations");
    // Remove passed object from collection of associated Authorization objects.
    authorizations.remove(pAuthorizations);
  }

  /**
   * Method removes all objects from {@link #authorizations}.
   */
  public void clearAuthorizations( ) {
    // Remove all objects from association "authorizations".
    authorizations.clear();
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   * Name of the role definition. This name usually matches with the name of the actor from the use case model. The name
   * of the role definition must be unique and must not be null.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the role definition. This name usually matches with the name of the actor from the use case model. The name
   * of the role definition must be unique and must not be null.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns association {@link #authorizedUseCases}.<br/>
   * Reference to all use cases that may be executed by users that have this role assigned.
   *
   * @return {@link List<UseCaseDefinition>} Value to which {@link #authorizedUseCases} is set. The method never returns
   * null and the returned collection is unmodifiable.
   */
  public List<UseCaseDefinition> getAuthorizedUseCases( ) {
    // Return all UseCaseDefinition objects as unmodifiable collection.
    return Collections.unmodifiableList(authorizedUseCases);
  }

  /**
   * Method adds the passed object to {@link #authorizedUseCases}.
   *
   * @param pAuthorizedUseCases Object that should be added to {@link #authorizedUseCases}. The parameter must not be
   * null.
   */
  public void addToAuthorizedUseCases( UseCaseDefinition pAuthorizedUseCases ) {
    // Check parameter "pAuthorizedUseCases" for invalid value null.
    Check.checkInvalidParameterNull(pAuthorizedUseCases, "pAuthorizedUseCases");
    // Add passed object to collection of associated UseCaseDefinition objects.
    authorizedUseCases.add(pAuthorizedUseCases);
  }

  /**
   * Method adds all passed objects to {@link #authorizedUseCases}.
   *
   * @param pAuthorizedUseCases Collection with all objects that should be added to {@link #authorizedUseCases}. The
   * parameter must not be null.
   */
  public void addToAuthorizedUseCases( Collection<UseCaseDefinition> pAuthorizedUseCases ) {
    // Check parameter "pAuthorizedUseCases" for invalid value null.
    Check.checkInvalidParameterNull(pAuthorizedUseCases, "pAuthorizedUseCases");
    // Add all passed objects.
    for (UseCaseDefinition lNextObject : pAuthorizedUseCases) {
      this.addToAuthorizedUseCases(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #authorizedUseCases}.<br/>
   *
   * @param pAuthorizedUseCases Object that should be removed from {@link #authorizedUseCases}. The parameter must not
   * be null.
   */
  public void removeFromAuthorizedUseCases( UseCaseDefinition pAuthorizedUseCases ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pAuthorizedUseCases, "pAuthorizedUseCases");
    // Remove passed object from collection of associated UseCaseDefinition objects.
    authorizedUseCases.remove(pAuthorizedUseCases);
  }

  /**
   * Method removes all objects from {@link #authorizedUseCases}.
   */
  public void clearAuthorizedUseCases( ) {
    // Remove all objects from association "authorizedUseCases".
    authorizedUseCases.clear();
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
   * @return {@link Builder} New builder that can be used to create new RoleDefinition objects. The method never returns
   * null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}