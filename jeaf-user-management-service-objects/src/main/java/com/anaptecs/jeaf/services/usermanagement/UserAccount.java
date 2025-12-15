/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 * 
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import com.anaptecs.jeaf.tools.api.collections.CollectionTools;
import com.anaptecs.jeaf.tools.api.date.DateTools;
import com.anaptecs.jeaf.xfun.api.checks.Assert;

/**
 * A user account is the technical representation of a person within a system. Thus in difference to a person a user
 * account encapsulates all information that go together with the application such as login information and permissions.
 * 
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */

public class UserAccount extends UserAccountBase {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Initialize object. Nothing special to do.
   */
  protected UserAccount( UserAccount.BuilderBase pBuilder ) {
    super(pBuilder);
  }

  /**
   * Class implements builder to create a new instance of class UserAccount. As the class has readonly attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static class Builder extends UserAccount.BuilderBase {
    /**
     * Use {@link #newBuilder()} instead of protected constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link #newBuilder(UserAccount)} instead of protected constructor to create new builder.
     */
    protected Builder( UserAccount pObject ) {
      super(pObject);
    }

    /**
     * Method returns a new builder.
     * 
     * @return {@link Builder} New builder that can be used to create new ImmutablePOJOParent objects.
     */
    public static Builder newBuilder( ) {
      return new Builder();
    }

    /**
     * Method creates a new builder and initialize it with the data from the passed object.
     * 
     * @param pObject Object that should be used to initialize the builder. The parameter may be null.
     * @return {@link Builder} New builder that can be used to create new POJOWithIDnMethod objects. The method never
     * returns null.
     */
    public static Builder newBuilder( UserAccount pObject ) {
      return new Builder(pObject);
    }
  }

  /**
   * Method returns all role associations that are assigned to this user account.
   * 
   * @param pOnlyValidRoles Parameter defines if the method should return only valid role associations or all assigned.
   * If the parameter is true only currently valid permissions are returned.
   * @return {@link RoleAssociation} List with all role associations that are assigned to this user account. The method
   * never returns null.
   */
  @Override
  public List<RoleAssociation> getAssignedRoles( boolean pOnlyValidRoles ) {
    // Get all role associations.
    List<RoleAssociation> lAllRoleAssociations =
        CollectionTools.getCollectionTools().filter(this.getAssignedPermissions(), RoleAssociation.class);

    // Filter valid permissions only.
    List<RoleAssociation> lAssignedRoles;
    if (pOnlyValidRoles == true) {
      lAssignedRoles = new ArrayList<RoleAssociation>(lAllRoleAssociations.size());

      // Filter valid role associations.
      for (RoleAssociation lNextRoleAssociation : lAllRoleAssociations) {
        if (lNextRoleAssociation.isCurrentlyValid() == true) {
          lAssignedRoles.add(lNextRoleAssociation);
        }
      }
    }
    else {
      lAssignedRoles = lAllRoleAssociations;
    }
    // Return list with assigned roles.
    return lAssignedRoles;
  }

  /**
   * Method returns all object permissions that are assigned to this user account.
   * 
   * @param pOnlyValidObjectPermissions Parameter defines if only permissions should be returned that are currently
   * valid or if all permissions should be returned. If the parameter is true only currently valid permissions are
   * returned.
   * @return {@link ObjectPermission} List with all object permissions that are assigned to this user account. The
   * method never returns null.
   */
  @Override
  public List<ObjectPermission> getAssignedObjectPermissions( boolean pOnlyValidObjectPermissions ) {
    // Get all object permissions.
    List<ObjectPermission> lAllObjectPermissions =
        CollectionTools.getCollectionTools().filter(this.getAssignedPermissions(), ObjectPermission.class);

    // Filter all valid permissions.
    List<ObjectPermission> lAssignedObjectPermissions;
    if (pOnlyValidObjectPermissions == true) {
      lAssignedObjectPermissions = new ArrayList<ObjectPermission>(lAllObjectPermissions.size());

      // Filter valid object permissions.
      for (ObjectPermission lNextObjectPermission : lAllObjectPermissions) {
        if (lNextObjectPermission.isCurrentlyValid() == true) {
          lAssignedObjectPermissions.add(lNextObjectPermission);
        }
      }
    }
    else {
      lAssignedObjectPermissions = lAllObjectPermissions;
    }

    // Return list with all assigned object permissions.
    return lAssignedObjectPermissions;
  }

  /**
   * Method returns all use cases that may be executed by this user account.
   * 
   * @param pOnlyCurrentlyValidUseCases Parameter defines if only the use cases of currently valid roles should be
   * returned or all use cases.
   * @return {@link UseCaseDefinition}
   */
  public List<UseCaseDefinition> getAuthorizedUseCases( boolean pOnlyCurrentlyValidUseCases ) {
    List<UseCaseDefinition> lUseCases = new LinkedList<UseCaseDefinition>();

    // Get use cases from all role definitions.
    List<RoleAssociation> lRoles = this.getAssignedRoles(pOnlyCurrentlyValidUseCases);

    // Handle all roles.
    for (RoleAssociation lNextRoleassociation : lRoles) {
      // Get all use cases from role definition and add the to list of authorized use cases.
      List<UseCaseDefinition> lAuthorizedUseCases = lNextRoleassociation.getRoleDefinition().getAuthorizedUseCases();
      lUseCases.addAll(lAuthorizedUseCases);
    }

    // Return list with all use cases for which the user account is authorized.
    return lUseCases;
  }

  /**
   * Method checks if the password of the user account is expired a the current moment.
   * 
   * @return {@link Boolean} Method returns true if the password is expired and false in all other cases.
   */
  @Override
  public boolean isPasswordExpired( ) {
    boolean lIsPasswordExpired;

    // Check if password is expired
    Calendar lPasswordExpiration = this.getPasswordExpiration();
    if (lPasswordExpiration != null) {
      lIsPasswordExpired = lPasswordExpiration.getTimeInMillis() > System.currentTimeMillis();
    }
    // Password is unlimited and thus can never expire.
    else {
      lIsPasswordExpired = false;
    }
    return lIsPasswordExpired;
  }

  @Override
  public boolean isActivated( ) {
    boolean lResult = false;
    if (this.getActivationToken() == null) {
      lResult = true;
    }
    return lResult;
  }

  /**
   * Method returns the number of days that this user account is valid.
   * 
   * @return {@link int} The method returns -1 if the account is unlimited valid.
   */
  @Override
  public int getValidDays( ) {
    int lValidDays;
    if (this.isActivated()) {
      lValidDays = -1;
    }
    else {
      Date lEndOfValidity = this.getValidity().getEnd();
      DateTools lDateTools = DateTools.getDateTools();
      lValidDays = (int) lDateTools.calculateTimeDifferenceInDays(lEndOfValidity);
    }
    return lValidDays;
  }

  /**
   * Method returns the display name of the user that is represented by this object. This is either the combination of
   * first and last name or the user's login name.
   * 
   * @return String Human readable representation of the name of the user. The method never returns null.
   */
  public String getDisplayName( ) {

    boolean lNameValuesExisting = false;
    String lDisplayName = "";

    Person lPerson = this.getPerson();
    String lName = lPerson.getName();
    String lFirstName = lPerson.getFirstName();
    if (lName != null && lFirstName != null) {
      if (lName.length() > 0 && lFirstName.length() > 0) {
        lNameValuesExisting = true;
      }
    }

    if (lNameValuesExisting) {
      lDisplayName = lFirstName + " " + lName;
    }
    else {
      lDisplayName = this.getLoginName();
    }

    return lDisplayName;
  }

  /**
   * Method creates a new {@link UserInfo} object from this user account. This requires that during creation of this
   * object also its person and optionally its addresses were loaded too.
   * 
   * @return {@link UserInfo} User info object that was created from this object. The method never returns null.
   */
  public UserInfo toUserInfo( ) {
    UserInfo lUserInfo = UserInfo.Builder.newBuilder().setID(this.getID()).build();
    Person lPerson = this.getPerson();
    Assert.assertNotNull(lPerson, "UserAccount.getPerson");

    lUserInfo.setFirstName(lPerson.getFirstName());
    lUserInfo.setName(lPerson.getName());
    lUserInfo.setLoginName(this.getLoginName());
    lUserInfo.setUserLanguage(lPerson.getLanguage());
    lUserInfo.setGender(lPerson.getGender());
    lUserInfo.setImage(lPerson.getImage());
    lUserInfo.setDateOfBirth(lPerson.getDateOfBirth());
    if (this.getLocked() == true) {
      lUserInfo.setUserState(UserState.LOCKED);
    }
    else {
      lUserInfo.setUserState(UserState.ACTIVE);
    }
    lUserInfo.setAccountType(this.getAccountType());
    CommunicationAddress lMainEMailAddress = lPerson.getMainEMailAddress();
    if (lMainEMailAddress != null) {
      lUserInfo.setEMailAddress(lMainEMailAddress.getAddressValue());
    }

    return lUserInfo;
  }
}
