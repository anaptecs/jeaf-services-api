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
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.spi.identity.AccountType;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;
import com.anaptecs.jeaf.xfun.types.Gender;

/**
 * The User Info Object collects all necessary information about a user account, such as the first name etc.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public abstract class UserInfoBase implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "loginName".
   */
  public static final String LOGINNAME = "loginName";

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "firstName".
   */
  public static final String FIRSTNAME = "firstName";

  /**
   * Constant for the name of attribute "userLanguage".
   */
  public static final String USERLANGUAGE = "userLanguage";

  /**
   * Constant for the name of attribute "image".
   */
  public static final String IMAGE = "image";

  /**
   * Constant for the name of attribute "gender".
   */
  public static final String GENDER = "gender";

  /**
   * Constant for the name of attribute "eMailAddress".
   */
  public static final String EMAILADDRESS = "eMailAddress";

  /**
   * Constant for the name of attribute "dateOfBirth".
   */
  public static final String DATEOFBIRTH = "dateOfBirth";

  /**
   * Constant for the name of attribute "companyName".
   */
  public static final String COMPANYNAME = "companyName";

  /**
   * Constant for the name of attribute "userState".
   */
  public static final String USERSTATE = "userState";

  /**
   * Constant for the name of attribute "accountType".
   */
  public static final String ACCOUNTTYPE = "accountType";

  /**
   * Constant for the name of attribute "roles".
   */
  public static final String ROLES = "roles";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Login name of the represented user. The attribute is never null.
   */
  private String loginName;

  /**
   * Family name of the represented user. The attribute is never null.
   */
  private String name;

  /**
   * First name of the represented user. The attribute is never null.
   */
  private String firstName;

  /**
   * Language of the represented user. The attribute is never null.
   */
  private Locale userLanguage;

  /**
   * Image of the represented user. The attibute may be null.
   */
  private byte[] image;

  /**
   * The gender of the represented user. The attribute is never null.
   */
  private Gender gender;

  /**
   * The e-mail address of the represented user. The attribute is never null.
   */
  private String eMailAddress;

  /**
   * Date of birth of represented user. The attribute may be null.
   */
  private Date dateOfBirth;

  /**
   * The name of the company if the userInfo is from a companyAccount.
   */
  private String companyName;

  /**
   * The state of a user account this might be active or locked.
   */
  private UserState userState;

  private AccountType accountType;

  private List<String> roles;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected UserInfoBase( ) {
    objectID = null;
    roles = new ArrayList<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected UserInfoBase( BuilderBase pBuilder ) {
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
    loginName = pBuilder.loginName;
    name = pBuilder.name;
    firstName = pBuilder.firstName;
    userLanguage = pBuilder.userLanguage;
    image = pBuilder.image;
    gender = pBuilder.gender;
    eMailAddress = pBuilder.eMailAddress;
    dateOfBirth = pBuilder.dateOfBirth;
    companyName = pBuilder.companyName;
    userState = pBuilder.userState;
    accountType = pBuilder.accountType;
    roles = (pBuilder.roles == null) ? new ArrayList<>() : pBuilder.roles;
  }

  /**
   * Class implements builder to create a new instance of class UserInfo. As the class has read only attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static abstract class BuilderBase {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Login name of the represented user. The attribute is never null.
     */
    private String loginName;

    /**
     * Family name of the represented user. The attribute is never null.
     */
    private String name;

    /**
     * First name of the represented user. The attribute is never null.
     */
    private String firstName;

    /**
     * Language of the represented user. The attribute is never null.
     */
    private Locale userLanguage;

    /**
     * Image of the represented user. The attibute may be null.
     */
    private byte[] image;

    /**
     * The gender of the represented user. The attribute is never null.
     */
    private Gender gender;

    /**
     * The e-mail address of the represented user. The attribute is never null.
     */
    private String eMailAddress;

    /**
     * Date of birth of represented user. The attribute may be null.
     */
    private Date dateOfBirth;

    /**
     * The name of the company if the userInfo is from a companyAccount.
     */
    private String companyName;

    /**
     * The state of a user account this might be active or locked.
     */
    private UserState userState;

    private AccountType accountType;

    private List<String> roles;

    /**
     * Use {@link UserInfo.builder()} instead of protected constructor to create new builder.
     */
    protected BuilderBase( ) {
    }

    /**
     * Use {@link UserInfo.builder(UserInfo)} instead of protected constructor to create new builder.
     */
    protected BuilderBase( UserInfoBase pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setLoginName(pObject.loginName);
        this.setName(pObject.name);
        this.setFirstName(pObject.firstName);
        this.setUserLanguage(pObject.userLanguage);
        this.setImage(pObject.image);
        this.setGender(pObject.gender);
        this.setEMailAddress(pObject.eMailAddress);
        this.setDateOfBirth(pObject.dateOfBirth);
        this.setCompanyName(pObject.companyName);
        this.setUserState(pObject.userState);
        this.setAccountType(pObject.accountType);
        this.setRoles(pObject.roles);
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
     * Method sets attribute {@link #name}.<br/>
     *
     * @param pName Value to which {@link #name} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setName( String pName ) {
      // Assign value to attribute
      name = pName;
      return this;
    }

    /**
     * Method sets attribute {@link #firstName}.<br/>
     *
     * @param pFirstName Value to which {@link #firstName} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setFirstName( String pFirstName ) {
      // Assign value to attribute
      firstName = pFirstName;
      return this;
    }

    /**
     * Method sets attribute {@link #userLanguage}.<br/>
     *
     * @param pUserLanguage Value to which {@link #userLanguage} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setUserLanguage( Locale pUserLanguage ) {
      // Assign value to attribute
      userLanguage = pUserLanguage;
      return this;
    }

    /**
     * Method sets attribute {@link #image}.<br/>
     *
     * @param pImage Value to which {@link #image} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setImage( byte[] pImage ) {
      // Assign value to attribute
      if (pImage != null) {
        image = new byte[pImage.length];
        System.arraycopy(pImage, 0, image, 0, pImage.length);
      }
      else {
        image = null;
      }
      return this;
    }

    /**
     * Method sets attribute {@link #gender}.<br/>
     *
     * @param pGender Value to which {@link #gender} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setGender( Gender pGender ) {
      // Assign value to attribute
      gender = pGender;
      return this;
    }

    /**
     * Method sets attribute {@link #eMailAddress}.<br/>
     *
     * @param pEMailAddress Value to which {@link #eMailAddress} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setEMailAddress( String pEMailAddress ) {
      // Assign value to attribute
      eMailAddress = pEMailAddress;
      return this;
    }

    /**
     * Method sets attribute {@link #dateOfBirth}.<br/>
     *
     * @param pDateOfBirth Value to which {@link #dateOfBirth} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setDateOfBirth( Date pDateOfBirth ) {
      // Assign value to attribute
      dateOfBirth = pDateOfBirth;
      return this;
    }

    /**
     * Method sets attribute {@link #companyName}.<br/>
     *
     * @param pCompanyName Value to which {@link #companyName} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setCompanyName( String pCompanyName ) {
      // Assign value to attribute
      companyName = pCompanyName;
      return this;
    }

    /**
     * Method sets attribute {@link #userState}.<br/>
     *
     * @param pUserState Value to which {@link #userState} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setUserState( UserState pUserState ) {
      // Assign value to attribute
      userState = pUserState;
      return this;
    }

    /**
     * Method sets attribute {@link #accountType}.<br/>
     *
     * @param pAccountType Value to which {@link #accountType} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setAccountType( AccountType pAccountType ) {
      // Assign value to attribute
      accountType = pAccountType;
      return this;
    }

    /**
     * Method sets association {@link #roles}.<br/>
     *
     * @param pRoles Collection to which {@link #roles} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setRoles( List<String> pRoles ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pRoles != null) {
        roles = new ArrayList<String>(pRoles);
      }
      else {
        roles = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #roles}.<br/>
     *
     * @param pRoles Array of objects that should be added to {@link #roles}. The parameter may be null.
     * @return {@link BuilderBase} Instance of this builder to support chaining. Method never returns null.
     */
    public BuilderBase addToRoles( String... pRoles ) {
      if (pRoles != null) {
        if (roles == null) {
          roles = new ArrayList<String>();
        }
        roles.addAll(Arrays.asList(pRoles));
      }
      return this;
    }

    /**
     * Method creates a new instance of class UserInfo. The object will be initialized with the values of the builder.
     *
     * @return UserInfo Created object. The method never returns null.
     */
    public UserInfo build( ) {
      return new UserInfo(this);
    }

    /**
     * Method creates a new validated instance of class UserInfo. The object will be initialized with the values of the
     * builder and validated afterwards.
     *
     * @return UserInfo Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public UserInfo buildValidated( ) throws ConstraintViolationException {
      UserInfo lPOJO = this.build();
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
   * Method returns attribute {@link #loginName}.<br/>
   * Login name of the represented user. The attribute is never null.
   *
   * @return {@link String} Value to which {@link #loginName} is set.
   */
  public String getLoginName( ) {
    return loginName;
  }

  /**
   * Method sets attribute {@link #loginName}.<br/>
   * Login name of the represented user. The attribute is never null.
   *
   * @param pLoginName Value to which {@link #loginName} should be set.
   */
  public void setLoginName( String pLoginName ) {
    // Assign value to attribute
    loginName = pLoginName;
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   * Family name of the represented user. The attribute is never null.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Family name of the represented user. The attribute is never null.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #firstName}.<br/>
   * First name of the represented user. The attribute is never null.
   *
   * @return {@link String} Value to which {@link #firstName} is set.
   */
  public String getFirstName( ) {
    return firstName;
  }

  /**
   * Method sets attribute {@link #firstName}.<br/>
   * First name of the represented user. The attribute is never null.
   *
   * @param pFirstName Value to which {@link #firstName} should be set.
   */
  public void setFirstName( String pFirstName ) {
    // Assign value to attribute
    firstName = pFirstName;
  }

  /**
   * Method returns attribute {@link #userLanguage}.<br/>
   * Language of the represented user. The attribute is never null.
   *
   * @return {@link Locale} Value to which {@link #userLanguage} is set.
   */
  public Locale getUserLanguage( ) {
    return userLanguage;
  }

  /**
   * Method sets attribute {@link #userLanguage}.<br/>
   * Language of the represented user. The attribute is never null.
   *
   * @param pUserLanguage Value to which {@link #userLanguage} should be set.
   */
  public void setUserLanguage( Locale pUserLanguage ) {
    // Assign value to attribute
    userLanguage = pUserLanguage;
  }

  /**
   * Method returns attribute {@link #image}.<br/>
   * Image of the represented user. The attibute may be null.
   *
   * @return byte[] Value to which {@link #image} is set.
   */
  public byte[] getImage( ) {
    byte[] lReturnValue;
    if (image != null) {
      lReturnValue = new byte[image.length];
      System.arraycopy(image, 0, lReturnValue, 0, image.length);
    }
    else {
      lReturnValue = null;
    }
    return lReturnValue;
  }

  /**
   * Method sets attribute {@link #image}.<br/>
   * Image of the represented user. The attibute may be null.
   *
   * @param pImage Value to which {@link #image} should be set.
   */
  public void setImage( byte[] pImage ) {
    // Assign value to attribute
    if (pImage != null) {
      image = new byte[pImage.length];
      System.arraycopy(pImage, 0, image, 0, pImage.length);
    }
    else {
      image = null;
    }
  }

  /**
   * Method returns attribute {@link #gender}.<br/>
   * The gender of the represented user. The attribute is never null.
   *
   * @return {@link Gender} Value to which {@link #gender} is set.
   */
  public Gender getGender( ) {
    return gender;
  }

  /**
   * Method sets attribute {@link #gender}.<br/>
   * The gender of the represented user. The attribute is never null.
   *
   * @param pGender Value to which {@link #gender} should be set.
   */
  public void setGender( Gender pGender ) {
    // Assign value to attribute
    gender = pGender;
  }

  /**
   * Method returns attribute {@link #eMailAddress}.<br/>
   * The e-mail address of the represented user. The attribute is never null.
   *
   * @return {@link String} Value to which {@link #eMailAddress} is set.
   */
  public String getEMailAddress( ) {
    return eMailAddress;
  }

  /**
   * Method sets attribute {@link #eMailAddress}.<br/>
   * The e-mail address of the represented user. The attribute is never null.
   *
   * @param pEMailAddress Value to which {@link #eMailAddress} should be set.
   */
  public void setEMailAddress( String pEMailAddress ) {
    // Assign value to attribute
    eMailAddress = pEMailAddress;
  }

  /**
   * Method returns attribute {@link #dateOfBirth}.<br/>
   * Date of birth of represented user. The attribute may be null.
   *
   * @return {@link Date} Value to which {@link #dateOfBirth} is set.
   */
  public Date getDateOfBirth( ) {
    return dateOfBirth;
  }

  /**
   * Method sets attribute {@link #dateOfBirth}.<br/>
   * Date of birth of represented user. The attribute may be null.
   *
   * @param pDateOfBirth Value to which {@link #dateOfBirth} should be set.
   */
  public void setDateOfBirth( Date pDateOfBirth ) {
    // Assign value to attribute
    dateOfBirth = pDateOfBirth;
  }

  /**
   * Method returns attribute {@link #companyName}.<br/>
   * The name of the company if the userInfo is from a companyAccount.
   *
   * @return {@link String} Value to which {@link #companyName} is set.
   */
  public String getCompanyName( ) {
    return companyName;
  }

  /**
   * Method sets attribute {@link #companyName}.<br/>
   * The name of the company if the userInfo is from a companyAccount.
   *
   * @param pCompanyName Value to which {@link #companyName} should be set.
   */
  public void setCompanyName( String pCompanyName ) {
    // Assign value to attribute
    companyName = pCompanyName;
  }

  /**
   * Method returns attribute {@link #userState}.<br/>
   * The state of a user account this might be active or locked.
   *
   * @return {@link UserState} Value to which {@link #userState} is set.
   */
  public UserState getUserState( ) {
    return userState;
  }

  /**
   * Method sets attribute {@link #userState}.<br/>
   * The state of a user account this might be active or locked.
   *
   * @param pUserState Value to which {@link #userState} should be set.
   */
  public void setUserState( UserState pUserState ) {
    // Assign value to attribute
    userState = pUserState;
  }

  /**
   * Method returns attribute {@link #accountType}.<br/>
   *
   * @return {@link AccountType} Value to which {@link #accountType} is set.
   */
  public AccountType getAccountType( ) {
    return accountType;
  }

  /**
   * Method sets attribute {@link #accountType}.<br/>
   *
   * @param pAccountType Value to which {@link #accountType} should be set.
   */
  public void setAccountType( AccountType pAccountType ) {
    // Assign value to attribute
    accountType = pAccountType;
  }

  /**
   * Method returns association {@link #roles}.<br/>
   *
   * @return {@link List<String>} Value to which {@link #roles} is set. The method never returns null and the returned
   * collection is unmodifiable.
   */
  public List<String> getRoles( ) {
    // Return all String objects as unmodifiable collection.
    return Collections.unmodifiableList(roles);
  }

  /**
   * Method adds the passed object to {@link #roles}.
   *
   * @param pRoles Object that should be added to {@link #roles}. The parameter must not be null.
   */
  public void addToRoles( String pRoles ) {
    // Check parameter "pRoles" for invalid value null.
    Check.checkInvalidParameterNull(pRoles, "pRoles");
    // Add passed object to collection of associated String objects.
    roles.add(pRoles);
  }

  /**
   * Method adds all passed objects to {@link #roles}.
   *
   * @param pRoles Collection with all objects that should be added to {@link #roles}. The parameter must not be null.
   */
  public void addToRoles( Collection<String> pRoles ) {
    // Check parameter "pRoles" for invalid value null.
    Check.checkInvalidParameterNull(pRoles, "pRoles");
    // Add all passed objects.
    for (String lNextObject : pRoles) {
      this.addToRoles(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #roles}.<br/>
   *
   * @param pRoles Object that should be removed from {@link #roles}. The parameter must not be null.
   */
  public void removeFromRoles( String pRoles ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pRoles, "pRoles");
    // Remove passed object from collection of associated String objects.
    roles.remove(pRoles);
  }

  /**
   * Method removes all objects from {@link #roles}.
   */
  public void clearRoles( ) {
    // Remove all objects from association "roles".
    roles.clear();
  }

  /**
   * Method returns the display name of the user that is represented by this object. This is either the combination of
   * first and last name or the user's login name.
   *
   * @return {@link String} Human readable representation of the name of the user. The method never returns null.
   */
  public abstract String getDisplayName( );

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
    lBuilder.append("loginName: ");
    lBuilder.append(loginName);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("name: ");
    lBuilder.append(name);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("firstName: ");
    lBuilder.append(firstName);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("userLanguage: ");
    lBuilder.append(userLanguage);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("gender: ");
    lBuilder.append(gender);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("eMailAddress: ");
    lBuilder.append(eMailAddress);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("dateOfBirth: ");
    lBuilder.append(dateOfBirth);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("companyName: ");
    lBuilder.append(companyName);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("userState: ");
    lBuilder.append(userState);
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
   * @return {@link Builder} New builder that can be used to create new UserInfo objects. The method never returns null.
   */
  public UserInfo.Builder toBuilder( ) {
    return new UserInfo.Builder((UserInfo) this);
  }
}