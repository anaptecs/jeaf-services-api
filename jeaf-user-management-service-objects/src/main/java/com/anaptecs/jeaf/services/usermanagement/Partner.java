/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 * 
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import com.anaptecs.jeaf.tools.api.collections.CollectionTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;

/**
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */

public abstract class Partner extends PartnerBase {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Default constructor is only intended to be used for deserialization as many frameworks required that. For "normal"
   * object creation builder should be used instead.
   */
  protected Partner( ) {
    // Nothing to do.
  }

  /**
   * Initialize object. Nothing special to do.
   */
  protected Partner( Partner.BuilderBase pBuilder ) {
    super(pBuilder);
  }

  /**
   * Class implements builder to create a new instance of class Partner. As the class has readonly attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static class Builder extends Partner.BuilderBase {
    /**
     * Use {@link #newBuilder()} instead of protected constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link #newBuilder(Partner)} instead of protected constructor to create new builder.
     */
    protected Builder( Partner pObject ) {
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
    public static Builder newBuilder( Partner pObject ) {
      return new Builder(pObject);
    }
  }

  /**
   * Method returns all postal addresses that are assigned to the organizational element.
   * 
   * @return {@link PostalAddress} List with all postal addresses of this object. The method never returns null.
   */
  public List<PostalAddress> getAllPostalAddresses( ) {
    return CollectionTools.getCollectionTools().filter(this.getAddresses(), PostalAddress.class);
  }

  /**
   * Method returns all communication addresses that are assigned to this organizational element.
   * 
   * @return {@link CommunicationAddress} List with all communication addresses of this object. The method never returns
   * null.
   */
  public List<CommunicationAddress> getAllCommunicationAddresses( ) {
    return CollectionTools.getCollectionTools().filter(this.getAddresses(), CommunicationAddress.class);
  }

  /**
   * Method returns all addresses that have the passed address type.
   * 
   * @param pAddressType Address type which the returned addresses should have. The parameter must not be null and the
   * passed address type must have a service object id.
   * @return {@link Address} List with all addresses that have the passed type. The method never returns null.
   */
  public List<Address> getAddresses( AddressType pAddressType ) {
    // Check parameter.
    Check.checkInvalidParameterNull(pAddressType, "pAddressType");

    // Check all addresses if one of them has the passed address type.
    Set<Address> lAddresses = this.getAddresses();
    List<Address> lFilteredAddresses = new LinkedList<Address>();
    for (Address lNextAddress : lAddresses) {
      // Get address type and check if its is the required one.
      AddressType lAddressType = lNextAddress.getAddressType();
      if (pAddressType.getID().equals(lAddressType.getID()) == true) {
        lFilteredAddresses.add(lNextAddress);
      }
    }

    // Return all found addresses.
    return lFilteredAddresses;
  }

  /**
   * Method sets the association "mainAddress".
   * 
   * 
   * @param pMainAddress PostalAddress to which the association "mainAddress" should be set.
   */
  @Override
  public void setMainAddress( PostalAddress pMainAddress ) {
    super.setMainAddress(pMainAddress);

    // Ensure that the reference to the main address and the list of all stay consistent.
    if (this.getAddresses().contains(pMainAddress) == false) {
      this.addToAddresses(pMainAddress);
    }
  }

  /**
   * Method sets the association "mainAddress".
   * 
   * 
   * @param pMainAddress PostalAddress to which the association "mainAddress" should be set.
   */
  @Override
  public void setMainEMailAddress( CommunicationAddress pMainEMailAddress ) {
    super.setMainEMailAddress(pMainEMailAddress);

    // Ensure that the reference to the main address and the list of all stay consistent.
    if (this.getAddresses().contains(pMainEMailAddress) == false) {
      this.addToAddresses(pMainEMailAddress);
    }
  }
}
