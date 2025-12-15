/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.Set;

import com.anaptecs.jeaf.core.api.Service;
import com.anaptecs.jeaf.core.api.ServiceObjectID;

/**
 * Service for the Administrational Functionalities.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public interface UserManagementAdminService extends Service {
  /**
   * Method creates a new country from the passed object. The method also creates a new state for every state object
   * that belongs to the passed country object. There must not already exist a country with the same name.
   *
   * @param pCountry Country that should be created. The parameter must not be null.
   * @return {@link Country} Created country object. The reference to all states of the country is also set. The method
   * never returns null.
   */
  Country createCountry( Country pCountry );

  /**
   * Method returns the country with the passed service object id. A country with the passed id must exist.
   *
   * @param pCountryID ID of the country that should be returned. The parameter must not be null.
   * @return {@link Country} Country object with the passed id. The reference to all states of the country is also set.
   * The method never returns null.
   */
  Country getCountry( ServiceObjectID pCountryID );

  /**
   * Method deletes the passed country object. A country object can only be deleted if it is not referenced any more.
   *
   * @param pCountry Country that should be deleted. The parameter must not be null.
   */
  void deleteCountry( Country pCountry );

  /**
   * Method creates a new state from the passed object. As a state can not be on his own the reference to the country to
   * which it belongs has to be set. There must not already exists a state with the same name for the same country.
   *
   * @param pState Object that should be used to create a new state. The reference to the country to which it belongs
   * has to be set. The parameter must not be null.
   * @return {@link State} Created state object. The reference to its country is also set. The method never returns
   * null.
   */
  State createState( State pState );

  /**
   * Method returns the state with the passed id. A state object with the passed id must exist.
   *
   * @param pStateID ID of the state that should be returned. The parameter must not be null.
   * @return {@link State} State with the passed id. The reference to the country to which the returned state belongs to
   * is also set. The method never returns null.
   */
  State getState( ServiceObjectID pStateID );

  /**
   * Method deletes the passed state object. A state object can only be deleted if it is not referenced any more.
   *
   * @param pState State that should be deleted. The parameter must not be null.
   */
  void deleteState( State pState );

  /**
   * Method creates a new address type from the passed object. There must not already exist an address type with the
   * same type name. The method also creates all address subtypes that are referenced by the passed object.
   *
   * @param pAddressType Object that should be used to create a new address type. The parameter must not be null.
   * @return {@link AddressType} Created address type. The object has also set the reference to all address subtypes
   * that belong to this address type. The method never returns null.
   */
  AddressType createAddressType( AddressType pAddressType );

  /**
   * Method returns the address type with the passed id. An address type object with the passed id has to exist.
   *
   * @param pAddressTypeID ID of the address type that should be returned. The parameter must not be null.
   * @return {@link AddressType} Address type with the passed id. The reference to all address subtypes is also set. The
   * method never returns null.
   */
  AddressType getAddressType( ServiceObjectID pAddressTypeID );

  /**
   * Method deletes the passed communication address type. A communication address type can only be deleted if it is not
   * referenced any more.
   *
   * @param pAdressType
   */
  void deleteAddressType( AddressType pAdressType );

  /**
   * Method creates a new address subtype from the passed object. There must not already exist an address subtype with
   * the same type name for the same address type.
   *
   * @param pAddressSubtype Object describing the address subtype that should be created. The reference to the address
   * type to which this subtype belongs to must be set and must reference an existing address type object. The parameter
   * must not be null.
   * @return {@link AddressSubtype} Created address subtype. The method never returns null.
   */
  AddressSubtype createAddressSubtype( AddressSubtype pAddressSubtype );

  /**
   * Method returns the address subtype with the passed service object ID. If the object with the passed ID does not
   * exist an exception will be thrown.
   *
   * @param pAddressSubtypeID ID of the address subtype that should be returned. The parameter must not be null.
   * @return {@link AddressSubtype} Address subtype with the passed ID. The method never returns null.
   */
  AddressSubtype getAddressSubtype( ServiceObjectID pAddressSubtypeID );

  /**
   * Method deletes the address subtype with the passed service object id. If the object does not exist an exception
   * will be thrown.
   *
   * @param pAddressSubtype ID of the address subtype that should be deleted. The parameter must not be null.
   */
  void deleteAddressSubtype( AddressSubtype pAddressSubtype );

  /**
   * Method adds the passed userAccounts. The method will create an new entry in the database for every passed user
   * account object. To also setup all the role associations of the existing roleDefinitions, all roleDefinitions that
   * belong to the newly created UserAccount have to be set on each userAccount. The RoleDefinitions already have to
   * exist in the database and the passed userAccount object doesn't need a valid service object id. If a user account
   * with the same name already exist in the database it depends on the parameter <code>pIgnoreExisting</code> whether
   * the user account will be ignored or an exception will be thrown.
   *
   * @param pUserAccounts All user accounts that should be created. The parameter must not be null.
   * @param pIgnoreExisting Parameter defines whether userAccount whose name already exists in the database should be
   * ignored or not.
   * @return {@link Set<UserAccount>} {@link UserAccount} Set with all user accounts that were created by this method.
   * The reference to all RoleDefinition and Person is also set by this Method.
   */
  Set<UserAccount> importUserAccounts( Set<UserAccount> pUserAccounts, boolean pIgnoreExisting )
    throws UserManagementServiceApplicationException;

  /**
   * @param pGroupType
   * @return {@link GroupType}
   */
  GroupType createGroupType( GroupType pGroupType );

  /**
   * @param pGroupTypeID
   * @return {@link GroupType}
   */
  GroupType getGroupType( ServiceObjectID pGroupTypeID );

  /**
   * @param pGroupType
   */
  void deleteGroupType( GroupType pGroupType );

  /**
   * Method creates a organization unit type.
   *
   * @param pOrganizationUnitType The organization unit type which will be created by this method.
   * @return {@link OrganizationUnitType} the created organization unit type.
   */
  OrganizationUnitType createOrganizationUnitType( OrganizationUnitType pOrganizationUnitType );

  /**
   * Method returns the organization unit type with the given service object id. The method never returns null.
   *
   * @param pOrganizationUnitTypeId the organization unit type's service object id.
   * @return {@link OrganizationUnitType} the organization unit type which the method was looking for.
   */
  OrganizationUnitType getOrganizationUnitType( ServiceObjectID pOrganizationUnitTypeId );

  /**
   * Method deletes the given organization unit type.
   *
   * @param pOrganizationUnitType the organization unit type that will be deleted.
   */
  void deleteOrganizationUnitType( OrganizationUnitType pOrganizationUnitType );

  /**
   * Method creates a new identity provider based on the passed service object. If the passed identity provider is
   * marked as default identity provider then the existing default identity provider will be replaced by this one.
   *
   * @param pIdentityProvider Identity provider that should be created. The parameter must not be null.
   * @param pPassword Password of the technical user that should be used to access the identity provider. The parameter
   * must not be null.
   * @return {@link IdentityProvider}
   */
  IdentityProvider createIdentityProvider( IdentityProvider pIdentityProvider, String pPassword );
}