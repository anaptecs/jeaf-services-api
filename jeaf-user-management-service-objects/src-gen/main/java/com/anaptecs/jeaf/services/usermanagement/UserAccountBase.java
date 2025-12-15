/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.spi.identity.AccountType;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;
import com.anaptecs.jeaf.xfun.types.Period;

/**
 * A user account is the technical representation of a person within a system. Thus in difference to a person a user
 * account encapsulates all information that go together with the application such as login information and permissions.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public abstract class UserAccountBase extends Account {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "loginName".
   */
  public static final String LOGINNAME = "loginName";

  /**
   * Constant for the name of attribute "locked".
   */
  public static final String LOCKED = "locked";

  /**
   * Constant for the name of attribute "person".
   */
  public static final String PERSON = "person";

  /**
   * Constant for the name of attribute "passwordExpiration".
   */
  public static final String PASSWORDEXPIRATION = "passwordExpiration";

  /**
   * Constant for the name of attribute "validity".
   */
  public static final String VALIDITY = "validity";

  /**
   * Constant for the name of attribute "activationToken".
   */
  public static final String ACTIVATIONTOKEN = "activationToken";

  /**
   * Constant for the name of attribute "groups".
   */
  public static final String GROUPS = "groups";

  /**
   * Constant for the name of attribute "loginProvider".
   */
  public static final String LOGINPROVIDER = "loginProvider";

  /**
   * Login name of the user. To ensure that depending on the concrete application also the users email address can be
   * used, the attribute has the same database mapping as an email address.
   */
  private String loginName;

  /**
   * Attribute defines if the user account is locked. If the account is locked this means the user can't sign in to the
   * system anymore and all roles and authorizations are blocked.
   */
  private Boolean locked;

  /**
   * Reference to person to which this user account belongs. A user account always belongs to a person. For technical
   * users such as &quot;root&quot; a dummy person exists.
   */
  private Person person;

  /**
   * Attribute defines the date when the password of the account expires. If the password is expired a user can not
   * login anymore.
   */
  private Calendar passwordExpiration;

  /**
   * Period of time within this user account is valid. The validity of a user account may be unlimited.
   */
  private Period validity;

  /**
   * Attribute for a oneTimeToken which every user gets during his the registration. This token is used to activate the
   * user. If the Token is null the user is already activated.
   */
  private String activationToken;

  private List<Group> groups;

  private IdentityProvider loginProvider;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected UserAccountBase( ) {
    groups = new ArrayList<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected UserAccountBase( BuilderBase pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    loginName = pBuilder.loginName;
    locked = pBuilder.locked;
    person = pBuilder.person;
    passwordExpiration = pBuilder.passwordExpiration;
    validity = pBuilder.validity;
    activationToken = pBuilder.activationToken;
    groups = (pBuilder.groups == null) ? new ArrayList<>() : pBuilder.groups;
    // As association is bidirectional we also have to set it in the other direction.
    for (Group lNext : groups) {
      lNext.setOwner((UserAccount) this);
    }
    loginProvider = pBuilder.loginProvider;
  }

  /**
   * Class implements builder to create a new instance of class UserAccount. As the class has read only attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static abstract class BuilderBase extends Account.Builder {
    /**
     * Login name of the user. To ensure that depending on the concrete application also the users email address can be
     * used, the attribute has the same database mapping as an email address.
     */
    private String loginName;

    /**
     * Attribute defines if the user account is locked. If the account is locked this means the user can't sign in to
     * the system anymore and all roles and authorizations are blocked.
     */
    private Boolean locked;

    /**
     * Reference to person to which this user account belongs. A user account always belongs to a person. For technical
     * users such as &quot;root&quot; a dummy person exists.
     */
    private Person person;

    /**
     * Attribute defines the date when the password of the account expires. If the password is expired a user can not
     * login anymore.
     */
    private Calendar passwordExpiration;

    /**
     * Period of time within this user account is valid. The validity of a user account may be unlimited.
     */
    private Period validity;

    /**
     * Attribute for a oneTimeToken which every user gets during his the registration. This token is used to activate
     * the user. If the Token is null the user is already activated.
     */
    private String activationToken;

    private List<Group> groups;

    private IdentityProvider loginProvider;

    /**
     * Use {@link UserAccount.builder()} instead of protected constructor to create new builder.
     */
    protected BuilderBase( ) {
      super();
    }

    /**
     * Use {@link UserAccount.builder(UserAccount)} instead of protected constructor to create new builder.
     */
    protected BuilderBase( UserAccountBase pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setLoginName(pObject.loginName);
        this.setLocked(pObject.locked);
        this.setPerson(pObject.person);
        this.setPasswordExpiration(pObject.passwordExpiration);
        this.setValidity(pObject.validity);
        this.setActivationToken(pObject.activationToken);
        this.setGroups(pObject.groups);
        this.setLoginProvider(pObject.loginProvider);
      }
    }

    /**
     * Method sets the identifier for the object created using the builder. The reference may be null since an id is not
     * mandatory.
     */
    @Override
    public BuilderBase setID( ObjectIdentity<?> pObjectID ) {
      super.setID(pObjectID);
      return this;
    }

    /**
     * Method sets association {@link #assignedPermissions}.<br/>
     *
     * @param pAssignedPermissions Collection to which {@link #assignedPermissions} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public BuilderBase setAssignedPermissions( Set<Permission> pAssignedPermissions ) {
      // Call super class implementation.
      super.setAssignedPermissions(pAssignedPermissions);
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #assignedPermissions}.<br/>
     *
     * @param pAssignedPermissions Array of objects that should be added to {@link #assignedPermissions}. The parameter
     * may be null.
     * @return {@link BuilderBase} Instance of this builder to support chaining. Method never returns null.
     */
    public BuilderBase addToAssignedPermissions( Permission... pAssignedPermissions ) {
      // Call super class implementation.
      super.addToAssignedPermissions(pAssignedPermissions);
      return this;
    }

    /**
     * Method sets attribute {@link #accountType}.<br/>
     *
     * @param pAccountType Value to which {@link #accountType} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public BuilderBase setAccountType( AccountType pAccountType ) {
      // Call super class implementation.
      super.setAccountType(pAccountType);
      return this;
    }

    /**
     * Method sets attribute {@link #loginName}.<br/>
     *
     * @param pLoginName Value to which {@link #loginName} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setLoginName( String pLoginName ) {
      // Assign value to attribute
      loginName = pLoginName;
      return this;
    }

    /**
     * Method sets attribute {@link #locked}.<br/>
     *
     * @param pLocked Value to which {@link #locked} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setLocked( Boolean pLocked ) {
      // Assign value to attribute
      locked = pLocked;
      return this;
    }

    /**
     * Method sets association {@link #person}.<br/>
     *
     * @param pPerson Value to which {@link #person} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setPerson( Person pPerson ) {
      person = pPerson;
      return this;
    }

    /**
     * Method sets attribute {@link #passwordExpiration}.<br/>
     *
     * @param pPasswordExpiration Value to which {@link #passwordExpiration} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setPasswordExpiration( Calendar pPasswordExpiration ) {
      // Assign value to attribute
      passwordExpiration = pPasswordExpiration;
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
     * Method sets attribute {@link #activationToken}.<br/>
     *
     * @param pActivationToken Value to which {@link #activationToken} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setActivationToken( String pActivationToken ) {
      // Assign value to attribute
      activationToken = pActivationToken;
      return this;
    }

    /**
     * Method sets association {@link #groups}.<br/>
     *
     * @param pGroups Collection to which {@link #groups} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setGroups( List<Group> pGroups ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pGroups != null) {
        groups = new ArrayList<Group>(pGroups);
      }
      else {
        groups = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #groups}.<br/>
     *
     * @param pGroups Array of objects that should be added to {@link #groups}. The parameter may be null.
     * @return {@link BuilderBase} Instance of this builder to support chaining. Method never returns null.
     */
    public BuilderBase addToGroups( Group... pGroups ) {
      if (pGroups != null) {
        if (groups == null) {
          groups = new ArrayList<Group>();
        }
        groups.addAll(Arrays.asList(pGroups));
      }
      return this;
    }

    /**
     * Method sets association {@link #loginProvider}.<br/>
     *
     * @param pLoginProvider Value to which {@link #loginProvider} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setLoginProvider( IdentityProvider pLoginProvider ) {
      loginProvider = pLoginProvider;
      return this;
    }

    /**
     * Method creates a new instance of class UserAccount. The object will be initialized with the values of the
     * builder.
     *
     * @return UserAccount Created object. The method never returns null.
     */
    public UserAccount build( ) {
      return new UserAccount(this);
    }

    /**
     * Method creates a new validated instance of class UserAccount. The object will be initialized with the values of
     * the builder and validated afterwards.
     *
     * @return UserAccount Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public UserAccount buildValidated( ) throws ConstraintViolationException {
      UserAccount lPOJO = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lPOJO);
      return lPOJO;
    }
  }

  /**
   * Method returns attribute {@link #loginName}.<br/>
   * Login name of the user. To ensure that depending on the concrete application also the users email address can be
   * used, the attribute has the same database mapping as an email address.
   *
   * @return {@link String} Value to which {@link #loginName} is set.
   */
  public String getLoginName( ) {
    return loginName;
  }

  /**
   * Method sets attribute {@link #loginName}.<br/>
   * Login name of the user. To ensure that depending on the concrete application also the users email address can be
   * used, the attribute has the same database mapping as an email address.
   *
   * @param pLoginName Value to which {@link #loginName} should be set.
   */
  public void setLoginName( String pLoginName ) {
    // Assign value to attribute
    loginName = pLoginName;
  }

  /**
   * Method returns attribute {@link #locked}.<br/>
   * Attribute defines if the user account is locked. If the account is locked this means the user can't sign in to the
   * system anymore and all roles and authorizations are blocked.
   *
   * @return {@link Boolean} Value to which {@link #locked} is set.
   */
  public Boolean getLocked( ) {
    return locked;
  }

  /**
   * Method sets attribute {@link #locked}.<br/>
   * Attribute defines if the user account is locked. If the account is locked this means the user can't sign in to the
   * system anymore and all roles and authorizations are blocked.
   *
   * @param pLocked Value to which {@link #locked} should be set.
   */
  public void setLocked( Boolean pLocked ) {
    // Assign value to attribute
    locked = pLocked;
  }

  /**
   * Method returns association {@link #person}.<br/>
   * Reference to person to which this user account belongs. A user account always belongs to a person. For technical
   * users such as &quot;root&quot; a dummy person exists.
   *
   * @return {@link Person} Value to which {@link #person} is set.
   */
  public Person getPerson( ) {
    return person;
  }

  /**
   * Method sets association {@link #person}.<br/>
   * Reference to person to which this user account belongs. A user account always belongs to a person. For technical
   * users such as &quot;root&quot; a dummy person exists.
   *
   * @param pPerson Value to which {@link #person} should be set.
   */
  public void setPerson( Person pPerson ) {
    // pPerson must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pPerson, "pPerson");
    person = pPerson;
  }

  /**
   * Method unsets {@link #person}.
   */
  public final void unsetPerson( ) {
    person = null;
  }

  /**
   * Method returns attribute {@link #passwordExpiration}.<br/>
   * Attribute defines the date when the password of the account expires. If the password is expired a user can not
   * login anymore.
   *
   * @return {@link Calendar} Value to which {@link #passwordExpiration} is set.
   */
  public Calendar getPasswordExpiration( ) {
    return passwordExpiration;
  }

  /**
   * Method sets attribute {@link #passwordExpiration}.<br/>
   * Attribute defines the date when the password of the account expires. If the password is expired a user can not
   * login anymore.
   *
   * @param pPasswordExpiration Value to which {@link #passwordExpiration} should be set.
   */
  public void setPasswordExpiration( Calendar pPasswordExpiration ) {
    // Assign value to attribute
    passwordExpiration = pPasswordExpiration;
  }

  /**
   * Method returns attribute {@link #validity}.<br/>
   * Period of time within this user account is valid. The validity of a user account may be unlimited.
   *
   * @return {@link Period} Value to which {@link #validity} is set.
   */
  public Period getValidity( ) {
    return validity;
  }

  /**
   * Method sets attribute {@link #validity}.<br/>
   * Period of time within this user account is valid. The validity of a user account may be unlimited.
   *
   * @param pValidity Value to which {@link #validity} should be set.
   */
  public void setValidity( Period pValidity ) {
    // Assign value to attribute
    validity = pValidity;
  }

  /**
   * Method returns attribute {@link #activationToken}.<br/>
   * Attribute for a oneTimeToken which every user gets during his the registration. This token is used to activate the
   * user. If the Token is null the user is already activated.
   *
   * @return {@link String} Value to which {@link #activationToken} is set.
   */
  public String getActivationToken( ) {
    return activationToken;
  }

  /**
   * Method sets attribute {@link #activationToken}.<br/>
   * Attribute for a oneTimeToken which every user gets during his the registration. This token is used to activate the
   * user. If the Token is null the user is already activated.
   *
   * @param pActivationToken Value to which {@link #activationToken} should be set.
   */
  public void setActivationToken( String pActivationToken ) {
    // Assign value to attribute
    activationToken = pActivationToken;
  }

  /**
   * Method returns association {@link #groups}.<br/>
   *
   * @return {@link List<Group>} Value to which {@link #groups} is set. The method never returns null and the returned
   * collection is unmodifiable.
   */
  public List<Group> getGroups( ) {
    // Return all Group objects as unmodifiable collection.
    return Collections.unmodifiableList(groups);
  }

  /**
   * Method adds the passed object to {@link #groups}.
   *
   * @param pGroups Object that should be added to {@link #groups}. The parameter must not be null.
   */
  public void addToGroups( Group pGroups ) {
    // Check parameter "pGroups" for invalid value null.
    Check.checkInvalidParameterNull(pGroups, "pGroups");
    // Since this is not a many-to-many association the association to which the passed object belongs, has to be
    // released.
    pGroups.unsetOwner();
    // Add passed object to collection of associated Group objects.
    groups.add(pGroups);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pGroups.getOwner()) == false) {
      pGroups.setOwner((UserAccount) this);
    }
  }

  /**
   * Method adds all passed objects to {@link #groups}.
   *
   * @param pGroups Collection with all objects that should be added to {@link #groups}. The parameter must not be null.
   */
  public void addToGroups( Collection<Group> pGroups ) {
    // Check parameter "pGroups" for invalid value null.
    Check.checkInvalidParameterNull(pGroups, "pGroups");
    // Add all passed objects.
    for (Group lNextObject : pGroups) {
      this.addToGroups(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #groups}.<br/>
   *
   * @param pGroups Object that should be removed from {@link #groups}. The parameter must not be null.
   */
  public void removeFromGroups( Group pGroups ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pGroups, "pGroups");
    // Remove passed object from collection of associated Group objects.
    groups.remove(pGroups);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pGroups.getOwner()) == true) {
      pGroups.unsetOwner();
    }
  }

  /**
   * Method removes all objects from {@link #groups}.
   */
  public void clearGroups( ) {
    // Remove all objects from association "groups".
    Collection<Group> lGroups = new HashSet<Group>(groups);
    Iterator<Group> lIterator = lGroups.iterator();
    while (lIterator.hasNext()) {
      // As association is bidirectional we have to clear it in both directions.
      this.removeFromGroups(lIterator.next());
    }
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
   * Method returns all role associations that are assigned to this user account.
   *
   * @param pOnlyValidRoles Parameter defines if the method should return only valid role associations or all assigned.
   * If the parameter is true only currently valid permissions are returned.
   * @return {@link List<RoleAssociation>} List with all role associations that are assigned to this user account. The
   * method never returns null.
   */
  public abstract List<RoleAssociation> getAssignedRoles( boolean pOnlyValidRoles );

  /**
   * Method returns all object permissions that are assigned to this user account.
   *
   * @param pOnlyValidObjectPermissions Parameter defines if only permissions should be returned that are currently
   * valid or if all permissions should be returned. If the parameter is true only currently valid permissions are
   * returned.
   * @return {@link List<ObjectPermission>} List with all object permissions that are assigned to this user account. The
   * method never returns null.
   */
  public abstract List<ObjectPermission> getAssignedObjectPermissions( boolean pOnlyValidObjectPermissions );

  /**
   * Method returns all use cases that may be executed by this user account.
   *
   * @param pOnlyCurrentlyValidUseCases Parameter defines if only the use cases of currently valid roles should be
   * returned or all use cases.
   * @return {@link List<UseCaseDefinition>}
   */
  public abstract List<UseCaseDefinition> getAuthorizedUseCases( boolean pOnlyCurrentlyValidUseCases );

  /**
   * Method checks if the password of the user account is expired a the current moment.
   *
   * @return boolean Method returns true if the password is expired and false in all other cases.
   */
  public abstract boolean isPasswordExpired( );

  /**
   * Method checks if a UserAccount is activated.
   *
   * @return boolean Returns true if the UserAccount is activated otherwise it returns false
   */
  public abstract boolean isActivated( );

  /**
   * Method returns the number of days that this user account is valid.
   *
   * @return int The method returns -1 if the account is unlimited valid.
   */
  public abstract int getValidDays( );

  /**
   * Method returns a StringBuilder that can be used to create a String representation of this object. The returned
   * StringBuilder also takes care about attributes of super classes.
   *
   * @return {@link StringBuilder} StringBuilder representing this object. The method never returns null.
   */
  @Override
  public StringBuilder toStringBuilder( String pIndent ) {
    StringBuilder lBuilder = super.toStringBuilder(pIndent);
    lBuilder.append(pIndent);
    lBuilder.append("loginName: ");
    lBuilder.append(loginName);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("locked: ");
    lBuilder.append(locked);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("passwordExpiration: ");
    lBuilder.append(passwordExpiration);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("validity: ");
    lBuilder.append(validity);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("activationToken: ");
    lBuilder.append(activationToken);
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
   * @return {@link Builder} New builder that can be used to create new UserAccount objects. The method never returns
   * null.
   */
  public UserAccount.Builder toBuilder( ) {
    return new UserAccount.Builder((UserAccount) this);
  }
}