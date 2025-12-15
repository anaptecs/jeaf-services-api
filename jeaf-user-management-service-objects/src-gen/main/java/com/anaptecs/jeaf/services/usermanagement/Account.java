/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.spi.identity.AccountType;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

public class Account implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "assignedPermissions".
   */
  public static final String ASSIGNEDPERMISSIONS = "assignedPermissions";

  /**
   * Constant for the name of attribute "accountType".
   */
  public static final String ACCOUNTTYPE = "accountType";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Reference to all permissions that are assigned to this user account. This includes the directly owned permissions
   * as well as derived permissions.
   */
  private Set<Permission> assignedPermissions;

  /**
   * Attribute defines the type of account.
   */
  private AccountType accountType;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected Account( ) {
    objectID = null;
    assignedPermissions = new HashSet<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected Account( Builder pBuilder ) {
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
    assignedPermissions = (pBuilder.assignedPermissions == null) ? new HashSet<>() : pBuilder.assignedPermissions;
    accountType = pBuilder.accountType;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new Account objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>Account</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Reference to all permissions that are assigned to this user account. This includes the directly owned permissions
     * as well as derived permissions.
     */
    private Set<Permission> assignedPermissions;

    /**
     * Attribute defines the type of account.
     */
    private AccountType accountType;

    /**
     * Use {@link Account#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link Account#builder(Account)} instead of private constructor to create new builder.
     */
    protected Builder( Account pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setAssignedPermissions(pObject.assignedPermissions);
        this.setAccountType(pObject.accountType);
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
     * Method sets association {@link #assignedPermissions}.<br/>
     *
     * @param pAssignedPermissions Collection to which {@link #assignedPermissions} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAssignedPermissions( Set<Permission> pAssignedPermissions ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pAssignedPermissions != null) {
        assignedPermissions = new HashSet<Permission>(pAssignedPermissions);
      }
      else {
        assignedPermissions = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #assignedPermissions}.<br/>
     *
     * @param pAssignedPermissions Array of objects that should be added to {@link #assignedPermissions}. The parameter
     * may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToAssignedPermissions( Permission... pAssignedPermissions ) {
      if (pAssignedPermissions != null) {
        if (assignedPermissions == null) {
          assignedPermissions = new HashSet<Permission>();
        }
        assignedPermissions.addAll(Arrays.asList(pAssignedPermissions));
      }
      return this;
    }

    /**
     * Method sets attribute {@link #accountType}.<br/>
     *
     * @param pAccountType Value to which {@link #accountType} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAccountType( AccountType pAccountType ) {
      // Assign value to attribute
      accountType = pAccountType;
      return this;
    }

    /**
     * Method creates a new instance of class Account. The object will be initialized with the values of the builder.
     *
     * @return Account Created object. The method never returns null.
     */
    public Account build( ) {
      return new Account(this);
    }

    /**
     * Method creates a new validated instance of class Account. The object will be initialized with the values of the
     * builder and validated afterwards.
     *
     * @return Account Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public Account buildValidated( ) throws ConstraintViolationException {
      Account lObject = this.build();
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
   * Method returns association {@link #assignedPermissions}.<br/>
   * Reference to all permissions that are assigned to this user account. This includes the directly owned permissions
   * as well as derived permissions.
   *
   * @return {@link Set<Permission>} Value to which {@link #assignedPermissions} is set. The method never returns null
   * and the returned collection is unmodifiable.
   */
  public Set<Permission> getAssignedPermissions( ) {
    // Return all Permission objects as unmodifiable collection.
    return Collections.unmodifiableSet(assignedPermissions);
  }

  /**
   * Method adds the passed object to {@link #assignedPermissions}.
   *
   * @param pAssignedPermissions Object that should be added to {@link #assignedPermissions}. The parameter must not be
   * null.
   */
  public void addToAssignedPermissions( Permission pAssignedPermissions ) {
    // Check parameter "pAssignedPermissions" for invalid value null.
    Check.checkInvalidParameterNull(pAssignedPermissions, "pAssignedPermissions");
    // Add passed object to collection of associated Permission objects.
    assignedPermissions.add(pAssignedPermissions);
  }

  /**
   * Method adds all passed objects to {@link #assignedPermissions}.
   *
   * @param pAssignedPermissions Collection with all objects that should be added to {@link #assignedPermissions}. The
   * parameter must not be null.
   */
  public void addToAssignedPermissions( Collection<Permission> pAssignedPermissions ) {
    // Check parameter "pAssignedPermissions" for invalid value null.
    Check.checkInvalidParameterNull(pAssignedPermissions, "pAssignedPermissions");
    // Add all passed objects.
    for (Permission lNextObject : pAssignedPermissions) {
      this.addToAssignedPermissions(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #assignedPermissions}.<br/>
   *
   * @param pAssignedPermissions Object that should be removed from {@link #assignedPermissions}. The parameter must not
   * be null.
   */
  public void removeFromAssignedPermissions( Permission pAssignedPermissions ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pAssignedPermissions, "pAssignedPermissions");
    // Remove passed object from collection of associated Permission objects.
    assignedPermissions.remove(pAssignedPermissions);
  }

  /**
   * Method removes all objects from {@link #assignedPermissions}.
   */
  public void clearAssignedPermissions( ) {
    // Remove all objects from association "assignedPermissions".
    assignedPermissions.clear();
  }

  /**
   * Method returns attribute {@link #accountType}.<br/>
   * Attribute defines the type of account.
   *
   * @return {@link AccountType} Value to which {@link #accountType} is set.
   */
  public AccountType getAccountType( ) {
    return accountType;
  }

  /**
   * Method sets attribute {@link #accountType}.<br/>
   * Attribute defines the type of account.
   *
   * @param pAccountType Value to which {@link #accountType} should be set.
   */
  public void setAccountType( AccountType pAccountType ) {
    // Assign value to attribute
    accountType = pAccountType;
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
    lBuilder.append("accountType: ");
    lBuilder.append(accountType);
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
   * @return {@link Builder} New builder that can be used to create new Account objects. The method never returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}