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
import java.util.List;
import java.util.Set;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

public abstract class PartnerBase implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "addresses".
   */
  public static final String ADDRESSES = "addresses";

  /**
   * Constant for the name of attribute "mainAddress".
   */
  public static final String MAINADDRESS = "mainAddress";

  /**
   * Constant for the name of attribute "mainEMailAddress".
   */
  public static final String MAINEMAILADDRESS = "mainEMailAddress";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Name of the partner. This could either be the family name or the name of a company.
   */
  private String name;

  /**
   * Reference to all addresses that are assigned to this organizational element.
   */
  private Set<Address> addresses;

  private PostalAddress mainAddress;

  private CommunicationAddress mainEMailAddress;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected PartnerBase( ) {
    objectID = null;
    addresses = new HashSet<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected PartnerBase( BuilderBase pBuilder ) {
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
    addresses = (pBuilder.addresses == null) ? new HashSet<>() : pBuilder.addresses;
    mainAddress = pBuilder.mainAddress;
    mainEMailAddress = pBuilder.mainEMailAddress;
  }

  /**
   * Class implements builder to create a new instance of class Partner. As the class has read only attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static abstract class BuilderBase {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Name of the partner. This could either be the family name or the name of a company.
     */
    private String name;

    /**
     * Reference to all addresses that are assigned to this organizational element.
     */
    private Set<Address> addresses;

    private PostalAddress mainAddress;

    private CommunicationAddress mainEMailAddress;

    /**
     * Use {@link Partner.builder()} instead of protected constructor to create new builder.
     */
    protected BuilderBase( ) {
    }

    /**
     * Use {@link Partner.builder(Partner)} instead of protected constructor to create new builder.
     */
    protected BuilderBase( PartnerBase pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setName(pObject.name);
        this.setAddresses(pObject.addresses);
        this.setMainAddress(pObject.mainAddress);
        this.setMainEMailAddress(pObject.mainEMailAddress);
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
     * Method sets association {@link #addresses}.<br/>
     *
     * @param pAddresses Collection to which {@link #addresses} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setAddresses( Set<Address> pAddresses ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pAddresses != null) {
        addresses = new HashSet<Address>(pAddresses);
      }
      else {
        addresses = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #addresses}.<br/>
     *
     * @param pAddresses Array of objects that should be added to {@link #addresses}. The parameter may be null.
     * @return {@link BuilderBase} Instance of this builder to support chaining. Method never returns null.
     */
    public BuilderBase addToAddresses( Address... pAddresses ) {
      if (pAddresses != null) {
        if (addresses == null) {
          addresses = new HashSet<Address>();
        }
        addresses.addAll(Arrays.asList(pAddresses));
      }
      return this;
    }

    /**
     * Method sets association {@link #mainAddress}.<br/>
     *
     * @param pMainAddress Value to which {@link #mainAddress} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setMainAddress( PostalAddress pMainAddress ) {
      mainAddress = pMainAddress;
      return this;
    }

    /**
     * Method sets association {@link #mainEMailAddress}.<br/>
     *
     * @param pMainEMailAddress Value to which {@link #mainEMailAddress} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setMainEMailAddress( CommunicationAddress pMainEMailAddress ) {
      mainEMailAddress = pMainEMailAddress;
      return this;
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
   * Name of the partner. This could either be the family name or the name of a company.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the partner. This could either be the family name or the name of a company.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns association {@link #addresses}.<br/>
   * Reference to all addresses that are assigned to this organizational element.
   *
   * @return {@link Set<Address>} Value to which {@link #addresses} is set. The method never returns null and the
   * returned collection is unmodifiable.
   */
  public Set<Address> getAddresses( ) {
    // Return all Address objects as unmodifiable collection.
    return Collections.unmodifiableSet(addresses);
  }

  /**
   * Method adds the passed object to {@link #addresses}.
   *
   * @param pAddresses Object that should be added to {@link #addresses}. The parameter must not be null.
   */
  public void addToAddresses( Address pAddresses ) {
    // Check parameter "pAddresses" for invalid value null.
    Check.checkInvalidParameterNull(pAddresses, "pAddresses");
    // Add passed object to collection of associated Address objects.
    addresses.add(pAddresses);
  }

  /**
   * Method adds all passed objects to {@link #addresses}.
   *
   * @param pAddresses Collection with all objects that should be added to {@link #addresses}. The parameter must not be
   * null.
   */
  public void addToAddresses( Collection<Address> pAddresses ) {
    // Check parameter "pAddresses" for invalid value null.
    Check.checkInvalidParameterNull(pAddresses, "pAddresses");
    // Add all passed objects.
    for (Address lNextObject : pAddresses) {
      this.addToAddresses(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #addresses}.<br/>
   *
   * @param pAddresses Object that should be removed from {@link #addresses}. The parameter must not be null.
   */
  public void removeFromAddresses( Address pAddresses ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pAddresses, "pAddresses");
    // Remove passed object from collection of associated Address objects.
    addresses.remove(pAddresses);
  }

  /**
   * Method removes all objects from {@link #addresses}.
   */
  public void clearAddresses( ) {
    // Remove all objects from association "addresses".
    addresses.clear();
  }

  /**
   * Method returns association {@link #mainAddress}.<br/>
   *
   * @return {@link PostalAddress} Value to which {@link #mainAddress} is set.
   */
  public PostalAddress getMainAddress( ) {
    return mainAddress;
  }

  /**
   * Method sets association {@link #mainAddress}.<br/>
   *
   * @param pMainAddress Value to which {@link #mainAddress} should be set.
   */
  public void setMainAddress( PostalAddress pMainAddress ) {
    // pMainAddress must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pMainAddress, "pMainAddress");
    mainAddress = pMainAddress;
  }

  /**
   * Method unsets {@link #mainAddress}.
   */
  public final void unsetMainAddress( ) {
    mainAddress = null;
  }

  /**
   * Method returns association {@link #mainEMailAddress}.<br/>
   *
   * @return {@link CommunicationAddress} Value to which {@link #mainEMailAddress} is set.
   */
  public CommunicationAddress getMainEMailAddress( ) {
    return mainEMailAddress;
  }

  /**
   * Method sets association {@link #mainEMailAddress}.<br/>
   *
   * @param pMainEMailAddress Value to which {@link #mainEMailAddress} should be set.
   */
  public void setMainEMailAddress( CommunicationAddress pMainEMailAddress ) {
    // pMainEMailAddress must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pMainEMailAddress, "pMainEMailAddress");
    mainEMailAddress = pMainEMailAddress;
  }

  /**
   * Method unsets {@link #mainEMailAddress}.
   */
  public final void unsetMainEMailAddress( ) {
    mainEMailAddress = null;
  }

  /**
   * Method returns all postal addresses that are assigned to the organizational element.
   *
   * @return {@link List<PostalAddress>} List with all postal addresses of this object. The method never returns null.
   */
  public abstract List<PostalAddress> getAllPostalAddresses( );

  /**
   * Method returns all communication addresses that are assigned to this organizational element.
   *
   * @return {@link List<CommunicationAddress>} List with all communication addresses of this object. The method never
   * returns null.
   */
  public abstract List<CommunicationAddress> getAllCommunicationAddresses( );

  /**
   * Method returns all addresses that have the passed address type.
   *
   * @param pAddressType Address type which the returned addresses should have. The parameter must not be null and the
   * passed address type must have a service object id.
   * @return {@link List<Address>} List with all addresses that have the passed type. The method never returns null.
   */
  public abstract List<Address> getAddresses( AddressType pAddressType );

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
}