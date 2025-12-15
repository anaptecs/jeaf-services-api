/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;
import com.anaptecs.jeaf.xfun.types.Period;

/**
 * Class describes a permission that grants a so called role to a user account. This class is part of JEAF's
 * implementation of a role based security concept. Except for the assigned role all other information are already
 * defined in the class' base class.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class RoleAssociation extends Permission {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "roleDefinition".
   */
  public static final String ROLEDEFINITION = "roleDefinition";

  /**
   * Reference to role definition that is assigned through this class. The reference must always be set.
   */
  private RoleDefinition roleDefinition;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected RoleAssociation( ) {
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected RoleAssociation( Builder pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    roleDefinition = pBuilder.roleDefinition;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new RoleAssociation objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>RoleAssociation</code>.
   */
  public static class Builder extends Permission.Builder {
    /**
     * Reference to role definition that is assigned through this class. The reference must always be set.
     */
    private RoleDefinition roleDefinition;

    /**
     * Use {@link RoleAssociation#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
      super();
    }

    /**
     * Use {@link RoleAssociation#builder(RoleAssociation)} instead of private constructor to create new builder.
     */
    protected Builder( RoleAssociation pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setRoleDefinition(pObject.roleDefinition);
      }
    }

    /**
     * Method sets the identifier for the object created using the builder. The reference may be null since an id is not
     * mandatory.
     */
    @Override
    public Builder setID( ObjectIdentity<?> pObjectID ) {
      super.setID(pObjectID);
      return this;
    }

    /**
     * Method sets attribute {@link #inheritable}.<br/>
     *
     * @param pInheritable Value to which {@link #inheritable} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setInheritable( Boolean pInheritable ) {
      // Call super class implementation.
      super.setInheritable(pInheritable);
      return this;
    }

    /**
     * Method sets attribute {@link #validity}.<br/>
     *
     * @param pValidity Value to which {@link #validity} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setValidity( Period pValidity ) {
      // Call super class implementation.
      super.setValidity(pValidity);
      return this;
    }

    /**
     * Method sets attribute {@link #comment}.<br/>
     *
     * @param pComment Value to which {@link #comment} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setComment( String pComment ) {
      // Call super class implementation.
      super.setComment(pComment);
      return this;
    }

    /**
     * Method sets association {@link #roleDefinition}.<br/>
     *
     * @param pRoleDefinition Value to which {@link #roleDefinition} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setRoleDefinition( RoleDefinition pRoleDefinition ) {
      roleDefinition = pRoleDefinition;
      return this;
    }

    /**
     * Method creates a new instance of class RoleAssociation. The object will be initialized with the values of the
     * builder.
     *
     * @return RoleAssociation Created object. The method never returns null.
     */
    public RoleAssociation build( ) {
      return new RoleAssociation(this);
    }

    /**
     * Method creates a new validated instance of class RoleAssociation. The object will be initialized with the values
     * of the builder and validated afterwards.
     *
     * @return RoleAssociation Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public RoleAssociation buildValidated( ) throws ConstraintViolationException {
      RoleAssociation lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns association {@link #roleDefinition}.<br/>
   * Reference to role definition that is assigned through this class. The reference must always be set.
   *
   * @return {@link RoleDefinition} Value to which {@link #roleDefinition} is set.
   */
  public RoleDefinition getRoleDefinition( ) {
    return roleDefinition;
  }

  /**
   * Method sets association {@link #roleDefinition}.<br/>
   * Reference to role definition that is assigned through this class. The reference must always be set.
   *
   * @param pRoleDefinition Value to which {@link #roleDefinition} should be set.
   */
  public void setRoleDefinition( RoleDefinition pRoleDefinition ) {
    // pRoleDefinition must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pRoleDefinition, "pRoleDefinition");
    roleDefinition = pRoleDefinition;
  }

  /**
   * Method unsets {@link #roleDefinition}.
   */
  public final void unsetRoleDefinition( ) {
    roleDefinition = null;
  }

  /**
   * Method creates a new builder and initializes it with the data of this object.
   *
   * @return {@link Builder} New builder that can be used to create new RoleAssociation objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}