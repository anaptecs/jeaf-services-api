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

import com.anaptecs.jeaf.spi.identity.AccountType;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * An organizational unit account is the technical representation of a company within a system. Thus in difference to a
 * company an organizational unit account encapsulates all information that go together with the application such as
 * permissions.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class OrganizationalUnitAccount extends Account {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "organizationalUnit".
   */
  public static final String ORGANIZATIONALUNIT = "organizationalUnit";

  /**
   * Constant for the name of attribute "identityProviders".
   */
  public static final String IDENTITYPROVIDERS = "identityProviders";

  /**
   * Constant for the name of attribute "loginProvider".
   */
  public static final String LOGINPROVIDER = "loginProvider";

  /**
   * Constant for the name of attribute "directoryService".
   */
  public static final String DIRECTORYSERVICE = "directoryService";

  private OrganizationalUnit organizationalUnit;

  private Set<IdentityProvider> identityProviders;

  private IdentityProvider loginProvider;

  private IdentityProvider directoryService;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected OrganizationalUnitAccount( ) {
    identityProviders = new HashSet<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected OrganizationalUnitAccount( Builder pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    organizationalUnit = pBuilder.organizationalUnit;
    if (organizationalUnit != null) {
      // As association is bidirectional we also have to set it in the other direction.
      organizationalUnit.setOrganizationalUnitAccount((OrganizationalUnitAccount) this);
    }
    identityProviders = (pBuilder.identityProviders == null) ? new HashSet<>() : pBuilder.identityProviders;
    loginProvider = pBuilder.loginProvider;
    directoryService = pBuilder.directoryService;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new OrganizationalUnitAccount objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>OrganizationalUnitAccount</code>.
   */
  public static class Builder extends Account.Builder {
    private OrganizationalUnit organizationalUnit;

    private Set<IdentityProvider> identityProviders;

    private IdentityProvider loginProvider;

    private IdentityProvider directoryService;

    /**
     * Use {@link OrganizationalUnitAccount#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
      super();
    }

    /**
     * Use {@link OrganizationalUnitAccount#builder(OrganizationalUnitAccount)} instead of private constructor to create
     * new builder.
     */
    protected Builder( OrganizationalUnitAccount pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setOrganizationalUnit(pObject.organizationalUnit);
        this.setIdentityProviders(pObject.identityProviders);
        this.setLoginProvider(pObject.loginProvider);
        this.setDirectoryService(pObject.directoryService);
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
     * Method sets association {@link #assignedPermissions}.<br/>
     *
     * @param pAssignedPermissions Collection to which {@link #assignedPermissions} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setAssignedPermissions( Set<Permission> pAssignedPermissions ) {
      // Call super class implementation.
      super.setAssignedPermissions(pAssignedPermissions);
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
      // Call super class implementation.
      super.addToAssignedPermissions(pAssignedPermissions);
      return this;
    }

    /**
     * Method sets attribute {@link #accountType}.<br/>
     *
     * @param pAccountType Value to which {@link #accountType} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setAccountType( AccountType pAccountType ) {
      // Call super class implementation.
      super.setAccountType(pAccountType);
      return this;
    }

    /**
     * Method sets association {@link #organizationalUnit}.<br/>
     *
     * @param pOrganizationalUnit Value to which {@link #organizationalUnit} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setOrganizationalUnit( OrganizationalUnit pOrganizationalUnit ) {
      organizationalUnit = pOrganizationalUnit;
      return this;
    }

    /**
     * Method sets association {@link #identityProviders}.<br/>
     *
     * @param pIdentityProviders Collection to which {@link #identityProviders} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setIdentityProviders( Set<IdentityProvider> pIdentityProviders ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pIdentityProviders != null) {
        identityProviders = new HashSet<IdentityProvider>(pIdentityProviders);
      }
      else {
        identityProviders = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #identityProviders}.<br/>
     *
     * @param pIdentityProviders Array of objects that should be added to {@link #identityProviders}. The parameter may
     * be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToIdentityProviders( IdentityProvider... pIdentityProviders ) {
      if (pIdentityProviders != null) {
        if (identityProviders == null) {
          identityProviders = new HashSet<IdentityProvider>();
        }
        identityProviders.addAll(Arrays.asList(pIdentityProviders));
      }
      return this;
    }

    /**
     * Method sets association {@link #loginProvider}.<br/>
     *
     * @param pLoginProvider Value to which {@link #loginProvider} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setLoginProvider( IdentityProvider pLoginProvider ) {
      loginProvider = pLoginProvider;
      return this;
    }

    /**
     * Method sets association {@link #directoryService}.<br/>
     *
     * @param pDirectoryService Value to which {@link #directoryService} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setDirectoryService( IdentityProvider pDirectoryService ) {
      directoryService = pDirectoryService;
      return this;
    }

    /**
     * Method creates a new instance of class OrganizationalUnitAccount. The object will be initialized with the values
     * of the builder.
     *
     * @return OrganizationalUnitAccount Created object. The method never returns null.
     */
    public OrganizationalUnitAccount build( ) {
      return new OrganizationalUnitAccount(this);
    }

    /**
     * Method creates a new validated instance of class OrganizationalUnitAccount. The object will be initialized with
     * the values of the builder and validated afterwards.
     *
     * @return OrganizationalUnitAccount Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public OrganizationalUnitAccount buildValidated( ) throws ConstraintViolationException {
      OrganizationalUnitAccount lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns association {@link #organizationalUnit}.<br/>
   *
   * @return {@link OrganizationalUnit} Value to which {@link #organizationalUnit} is set.
   */
  public OrganizationalUnit getOrganizationalUnit( ) {
    return organizationalUnit;
  }

  /**
   * Method sets association {@link #organizationalUnit}.<br/>
   *
   * @param pOrganizationalUnit Value to which {@link #organizationalUnit} should be set.
   */
  public void setOrganizationalUnit( OrganizationalUnit pOrganizationalUnit ) {
    // pOrganizationalUnit must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pOrganizationalUnit, "pOrganizationalUnit");
    // Release already referenced object before setting a new association.
    if (organizationalUnit != null) {
      organizationalUnit.unsetOrganizationalUnitAccount();
    }
    organizationalUnit = pOrganizationalUnit;
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pOrganizationalUnit.getOrganizationalUnitAccount()) == false) {
      pOrganizationalUnit.setOrganizationalUnitAccount((OrganizationalUnitAccount) this);
    }
  }

  /**
   * Method unsets {@link #organizationalUnit}.
   */
  public final void unsetOrganizationalUnit( ) {
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    OrganizationalUnit lOrganizationalUnit = organizationalUnit;
    organizationalUnit = null;
    if (lOrganizationalUnit != null && this.equals(lOrganizationalUnit.getOrganizationalUnitAccount()) == true) {
      lOrganizationalUnit.unsetOrganizationalUnitAccount();
    }
  }

  /**
   * Method returns association {@link #identityProviders}.<br/>
   *
   * @return {@link Set<IdentityProvider>} Value to which {@link #identityProviders} is set. The method never returns
   * null and the returned collection is unmodifiable.
   */
  public Set<IdentityProvider> getIdentityProviders( ) {
    // Return all IdentityProvider objects as unmodifiable collection.
    return Collections.unmodifiableSet(identityProviders);
  }

  /**
   * Method adds the passed object to {@link #identityProviders}.
   *
   * @param pIdentityProviders Object that should be added to {@link #identityProviders}. The parameter must not be
   * null.
   */
  public void addToIdentityProviders( IdentityProvider pIdentityProviders ) {
    // Check parameter "pIdentityProviders" for invalid value null.
    Check.checkInvalidParameterNull(pIdentityProviders, "pIdentityProviders");
    // Add passed object to collection of associated IdentityProvider objects.
    identityProviders.add(pIdentityProviders);
  }

  /**
   * Method adds all passed objects to {@link #identityProviders}.
   *
   * @param pIdentityProviders Collection with all objects that should be added to {@link #identityProviders}. The
   * parameter must not be null.
   */
  public void addToIdentityProviders( Collection<IdentityProvider> pIdentityProviders ) {
    // Check parameter "pIdentityProviders" for invalid value null.
    Check.checkInvalidParameterNull(pIdentityProviders, "pIdentityProviders");
    // Add all passed objects.
    for (IdentityProvider lNextObject : pIdentityProviders) {
      this.addToIdentityProviders(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #identityProviders}.<br/>
   *
   * @param pIdentityProviders Object that should be removed from {@link #identityProviders}. The parameter must not be
   * null.
   */
  public void removeFromIdentityProviders( IdentityProvider pIdentityProviders ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pIdentityProviders, "pIdentityProviders");
    // Remove passed object from collection of associated IdentityProvider objects.
    identityProviders.remove(pIdentityProviders);
  }

  /**
   * Method removes all objects from {@link #identityProviders}.
   */
  public void clearIdentityProviders( ) {
    // Remove all objects from association "identityProviders".
    identityProviders.clear();
  }

  /**
   * Method returns association {@link #loginProvider}.<br/>
   *
   * @return {@link IdentityProvider} Value to which {@link #loginProvider} is set.
   */
  public IdentityProvider getLoginProvider( ) {
    return loginProvider;
  }

  /**
   * Method sets association {@link #loginProvider}.<br/>
   *
   * @param pLoginProvider Value to which {@link #loginProvider} should be set.
   */
  public void setLoginProvider( IdentityProvider pLoginProvider ) {
    // pLoginProvider must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pLoginProvider, "pLoginProvider");
    loginProvider = pLoginProvider;
  }

  /**
   * Method unsets {@link #loginProvider}.
   */
  public final void unsetLoginProvider( ) {
    loginProvider = null;
  }

  /**
   * Method returns association {@link #directoryService}.<br/>
   *
   * @return {@link IdentityProvider} Value to which {@link #directoryService} is set.
   */
  public IdentityProvider getDirectoryService( ) {
    return directoryService;
  }

  /**
   * Method sets association {@link #directoryService}.<br/>
   *
   * @param pDirectoryService Value to which {@link #directoryService} should be set.
   */
  public void setDirectoryService( IdentityProvider pDirectoryService ) {
    // pDirectoryService must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pDirectoryService, "pDirectoryService");
    directoryService = pDirectoryService;
  }

  /**
   * Method unsets {@link #directoryService}.
   */
  public final void unsetDirectoryService( ) {
    directoryService = null;
  }

  /**
   * Method creates a new builder and initializes it with the data of this object.
   *
   * @return {@link Builder} New builder that can be used to create new OrganizationalUnitAccount objects. The method
   * never returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}