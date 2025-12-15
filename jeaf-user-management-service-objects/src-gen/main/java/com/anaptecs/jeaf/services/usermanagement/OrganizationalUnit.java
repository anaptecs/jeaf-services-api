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
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * Class represents an organization unit and can be used to build up organizational structures.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class OrganizationalUnit extends OrganizationalElement {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "description".
   */
  public static final String DESCRIPTION = "description";

  /**
   * Constant for the name of attribute "acronym".
   */
  public static final String ACRONYM = "acronym";

  /**
   * Constant for the name of attribute "childElements".
   */
  public static final String CHILDELEMENTS = "childElements";

  /**
   * Constant for the name of attribute "type".
   */
  public static final String TYPE = "type";

  /**
   * Constant for the name of attribute "addresses".
   */
  public static final String ADDRESSES = "addresses";

  /**
   * Constant for the name of attribute "organizationalUnitAccount".
   */
  public static final String ORGANIZATIONALUNITACCOUNT = "organizationalUnitAccount";

  /**
   * Constant for the name of attribute "registrationNumber".
   */
  public static final String REGISTRATIONNUMBER = "registrationNumber";

  /**
   * Constant for the name of attribute "taxNumber".
   */
  public static final String TAXNUMBER = "taxNumber";

  /**
   * Constant for the name of attribute "mainAddress".
   */
  public static final String MAINADDRESS = "mainAddress";

  /**
   * Constant for the name of attribute "mainEMailAddress".
   */
  public static final String MAINEMAILADDRESS = "mainEMailAddress";

  /**
   * Name of the organization unit.
   */
  private String name;

  /**
   * Optional description of the organization unit.
   */
  private String description;

  /**
   * Acronym of the organization unit. The attribute may be null.
   */
  private String acronym;

  /**
   * Reference to all organizational elements that belong to this organization unit. This can either be persons or other
   * organization units.
   */
  private Set<OrganizationalElement> childElements;

  /**
   * Reference to the type of the organization unit.
   */
  private OrganizationUnitType type;

  private Set<Address> addresses;

  private OrganizationalUnitAccount organizationalUnitAccount;

  /**
   * The registration Number of a OrganizationalUnit. The attribute may be null if the organizational Unit has no
   * registrationNumber.
   */
  private String registrationNumber;

  /**
   * The tax number of a OrganizationalUnit. The attribute may be null if the organizational Unit has no taxNumber.
   */
  private String taxNumber;

  private PostalAddress mainAddress;

  private CommunicationAddress mainEMailAddress;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected OrganizationalUnit( ) {
    childElements = new HashSet<>();
    addresses = new HashSet<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected OrganizationalUnit( Builder pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    name = pBuilder.name;
    description = pBuilder.description;
    acronym = pBuilder.acronym;
    childElements = (pBuilder.childElements == null) ? new HashSet<>() : pBuilder.childElements;
    // As association is bidirectional we also have to set it in the other direction.
    for (OrganizationalElement lNext : childElements) {
      lNext.setParentUnit((OrganizationalUnit) this);
    }
    type = pBuilder.type;
    addresses = (pBuilder.addresses == null) ? new HashSet<>() : pBuilder.addresses;
    organizationalUnitAccount = pBuilder.organizationalUnitAccount;
    if (organizationalUnitAccount != null) {
      // As association is bidirectional we also have to set it in the other direction.
      organizationalUnitAccount.setOrganizationalUnit((OrganizationalUnit) this);
    }
    registrationNumber = pBuilder.registrationNumber;
    taxNumber = pBuilder.taxNumber;
    mainAddress = pBuilder.mainAddress;
    mainEMailAddress = pBuilder.mainEMailAddress;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new OrganizationalUnit objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>OrganizationalUnit</code>.
   */
  public static class Builder extends OrganizationalElement.Builder {
    /**
     * Name of the organization unit.
     */
    private String name;

    /**
     * Optional description of the organization unit.
     */
    private String description;

    /**
     * Acronym of the organization unit. The attribute may be null.
     */
    private String acronym;

    /**
     * Reference to all organizational elements that belong to this organization unit. This can either be persons or
     * other organization units.
     */
    private Set<OrganizationalElement> childElements;

    /**
     * Reference to the type of the organization unit.
     */
    private OrganizationUnitType type;

    private Set<Address> addresses;

    private OrganizationalUnitAccount organizationalUnitAccount;

    /**
     * The registration Number of a OrganizationalUnit. The attribute may be null if the organizational Unit has no
     * registrationNumber.
     */
    private String registrationNumber;

    /**
     * The tax number of a OrganizationalUnit. The attribute may be null if the organizational Unit has no taxNumber.
     */
    private String taxNumber;

    private PostalAddress mainAddress;

    private CommunicationAddress mainEMailAddress;

    /**
     * Use {@link OrganizationalUnit#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
      super();
    }

    /**
     * Use {@link OrganizationalUnit#builder(OrganizationalUnit)} instead of private constructor to create new builder.
     */
    protected Builder( OrganizationalUnit pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setName(pObject.name);
        this.setDescription(pObject.description);
        this.setAcronym(pObject.acronym);
        this.setChildElements(pObject.childElements);
        this.setType(pObject.type);
        this.setAddresses(pObject.addresses);
        this.setOrganizationalUnitAccount(pObject.organizationalUnitAccount);
        this.setRegistrationNumber(pObject.registrationNumber);
        this.setTaxNumber(pObject.taxNumber);
        this.setMainAddress(pObject.mainAddress);
        this.setMainEMailAddress(pObject.mainEMailAddress);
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
     * Method sets association {@link #parentUnit}.<br/>
     *
     * @param pParentUnit Value to which {@link #parentUnit} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setParentUnit( OrganizationalUnit pParentUnit ) {
      // Call super class implementation.
      super.setParentUnit(pParentUnit);
      return this;
    }

    /**
     * Method sets association {@link #ownedPermissions}.<br/>
     *
     * @param pOwnedPermissions Collection to which {@link #ownedPermissions} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setOwnedPermissions( Set<Permission> pOwnedPermissions ) {
      // Call super class implementation.
      super.setOwnedPermissions(pOwnedPermissions);
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #ownedPermissions}.<br/>
     *
     * @param pOwnedPermissions Array of objects that should be added to {@link #ownedPermissions}. The parameter may be
     * null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToOwnedPermissions( Permission... pOwnedPermissions ) {
      // Call super class implementation.
      super.addToOwnedPermissions(pOwnedPermissions);
      return this;
    }

    /**
     * Method sets association {@link #parentGroup}.<br/>
     *
     * @param pParentGroup Collection to which {@link #parentGroup} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setParentGroup( List<Group> pParentGroup ) {
      // Call super class implementation.
      super.setParentGroup(pParentGroup);
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #parentGroup}.<br/>
     *
     * @param pParentGroup Array of objects that should be added to {@link #parentGroup}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToParentGroup( Group... pParentGroup ) {
      // Call super class implementation.
      super.addToParentGroup(pParentGroup);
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
     * Method sets attribute {@link #description}.<br/>
     *
     * @param pDescription Value to which {@link #description} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setDescription( String pDescription ) {
      // Assign value to attribute
      description = pDescription;
      return this;
    }

    /**
     * Method sets attribute {@link #acronym}.<br/>
     *
     * @param pAcronym Value to which {@link #acronym} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAcronym( String pAcronym ) {
      // Assign value to attribute
      acronym = pAcronym;
      return this;
    }

    /**
     * Method sets association {@link #childElements}.<br/>
     *
     * @param pChildElements Collection to which {@link #childElements} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setChildElements( Set<OrganizationalElement> pChildElements ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pChildElements != null) {
        childElements = new HashSet<OrganizationalElement>(pChildElements);
      }
      else {
        childElements = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #childElements}.<br/>
     *
     * @param pChildElements Array of objects that should be added to {@link #childElements}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToChildElements( OrganizationalElement... pChildElements ) {
      if (pChildElements != null) {
        if (childElements == null) {
          childElements = new HashSet<OrganizationalElement>();
        }
        childElements.addAll(Arrays.asList(pChildElements));
      }
      return this;
    }

    /**
     * Method sets association {@link #type}.<br/>
     *
     * @param pType Value to which {@link #type} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setType( OrganizationUnitType pType ) {
      type = pType;
      return this;
    }

    /**
     * Method sets association {@link #addresses}.<br/>
     *
     * @param pAddresses Collection to which {@link #addresses} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAddresses( Set<Address> pAddresses ) {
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
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToAddresses( Address... pAddresses ) {
      if (pAddresses != null) {
        if (addresses == null) {
          addresses = new HashSet<Address>();
        }
        addresses.addAll(Arrays.asList(pAddresses));
      }
      return this;
    }

    /**
     * Method sets association {@link #organizationalUnitAccount}.<br/>
     *
     * @param pOrganizationalUnitAccount Value to which {@link #organizationalUnitAccount} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setOrganizationalUnitAccount( OrganizationalUnitAccount pOrganizationalUnitAccount ) {
      organizationalUnitAccount = pOrganizationalUnitAccount;
      return this;
    }

    /**
     * Method sets attribute {@link #registrationNumber}.<br/>
     *
     * @param pRegistrationNumber Value to which {@link #registrationNumber} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setRegistrationNumber( String pRegistrationNumber ) {
      // Assign value to attribute
      registrationNumber = pRegistrationNumber;
      return this;
    }

    /**
     * Method sets attribute {@link #taxNumber}.<br/>
     *
     * @param pTaxNumber Value to which {@link #taxNumber} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setTaxNumber( String pTaxNumber ) {
      // Assign value to attribute
      taxNumber = pTaxNumber;
      return this;
    }

    /**
     * Method sets association {@link #mainAddress}.<br/>
     *
     * @param pMainAddress Value to which {@link #mainAddress} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setMainAddress( PostalAddress pMainAddress ) {
      mainAddress = pMainAddress;
      return this;
    }

    /**
     * Method sets association {@link #mainEMailAddress}.<br/>
     *
     * @param pMainEMailAddress Value to which {@link #mainEMailAddress} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setMainEMailAddress( CommunicationAddress pMainEMailAddress ) {
      mainEMailAddress = pMainEMailAddress;
      return this;
    }

    /**
     * Method creates a new instance of class OrganizationalUnit. The object will be initialized with the values of the
     * builder.
     *
     * @return OrganizationalUnit Created object. The method never returns null.
     */
    public OrganizationalUnit build( ) {
      return new OrganizationalUnit(this);
    }

    /**
     * Method creates a new validated instance of class OrganizationalUnit. The object will be initialized with the
     * values of the builder and validated afterwards.
     *
     * @return OrganizationalUnit Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public OrganizationalUnit buildValidated( ) throws ConstraintViolationException {
      OrganizationalUnit lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   * Name of the organization unit.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the organization unit.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #description}.<br/>
   * Optional description of the organization unit.
   *
   * @return {@link String} Value to which {@link #description} is set.
   */
  public String getDescription( ) {
    return description;
  }

  /**
   * Method sets attribute {@link #description}.<br/>
   * Optional description of the organization unit.
   *
   * @param pDescription Value to which {@link #description} should be set.
   */
  public void setDescription( String pDescription ) {
    // Assign value to attribute
    description = pDescription;
  }

  /**
   * Method returns attribute {@link #acronym}.<br/>
   * Acronym of the organization unit. The attribute may be null.
   *
   * @return {@link String} Value to which {@link #acronym} is set.
   */
  public String getAcronym( ) {
    return acronym;
  }

  /**
   * Method sets attribute {@link #acronym}.<br/>
   * Acronym of the organization unit. The attribute may be null.
   *
   * @param pAcronym Value to which {@link #acronym} should be set.
   */
  public void setAcronym( String pAcronym ) {
    // Assign value to attribute
    acronym = pAcronym;
  }

  /**
   * Method returns association {@link #childElements}.<br/>
   * Reference to all organizational elements that belong to this organization unit. This can either be persons or other
   * organization units.
   *
   * @return {@link Set<OrganizationalElement>} Value to which {@link #childElements} is set. The method never returns
   * null and the returned collection is unmodifiable.
   */
  public Set<OrganizationalElement> getChildElements( ) {
    // Return all OrganizationalElement objects as unmodifiable collection.
    return Collections.unmodifiableSet(childElements);
  }

  /**
   * Method adds the passed object to {@link #childElements}.
   *
   * @param pChildElements Object that should be added to {@link #childElements}. The parameter must not be null.
   */
  public void addToChildElements( OrganizationalElement pChildElements ) {
    // Check parameter "pChildElements" for invalid value null.
    Check.checkInvalidParameterNull(pChildElements, "pChildElements");
    // Since this is not a many-to-many association the association to which the passed object belongs, has to be
    // released.
    pChildElements.unsetParentUnit();
    // Add passed object to collection of associated OrganizationalElement objects.
    childElements.add(pChildElements);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pChildElements.getParentUnit()) == false) {
      pChildElements.setParentUnit((OrganizationalUnit) this);
    }
  }

  /**
   * Method adds all passed objects to {@link #childElements}.
   *
   * @param pChildElements Collection with all objects that should be added to {@link #childElements}. The parameter
   * must not be null.
   */
  public void addToChildElements( Collection<OrganizationalElement> pChildElements ) {
    // Check parameter "pChildElements" for invalid value null.
    Check.checkInvalidParameterNull(pChildElements, "pChildElements");
    // Add all passed objects.
    for (OrganizationalElement lNextObject : pChildElements) {
      this.addToChildElements(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #childElements}.<br/>
   *
   * @param pChildElements Object that should be removed from {@link #childElements}. The parameter must not be null.
   */
  public void removeFromChildElements( OrganizationalElement pChildElements ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pChildElements, "pChildElements");
    // Remove passed object from collection of associated OrganizationalElement objects.
    childElements.remove(pChildElements);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pChildElements.getParentUnit()) == true) {
      pChildElements.unsetParentUnit();
    }
  }

  /**
   * Method removes all objects from {@link #childElements}.
   */
  public void clearChildElements( ) {
    // Remove all objects from association "childElements".
    Collection<OrganizationalElement> lChildElements = new HashSet<OrganizationalElement>(childElements);
    Iterator<OrganizationalElement> lIterator = lChildElements.iterator();
    while (lIterator.hasNext()) {
      // As association is bidirectional we have to clear it in both directions.
      this.removeFromChildElements(lIterator.next());
    }
  }

  /**
   * Method returns association {@link #type}.<br/>
   * Reference to the type of the organization unit.
   *
   * @return {@link OrganizationUnitType} Value to which {@link #type} is set.
   */
  public OrganizationUnitType getType( ) {
    return type;
  }

  /**
   * Method sets association {@link #type}.<br/>
   * Reference to the type of the organization unit.
   *
   * @param pType Value to which {@link #type} should be set.
   */
  public void setType( OrganizationUnitType pType ) {
    // pType must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pType, "pType");
    type = pType;
  }

  /**
   * Method unsets {@link #type}.
   */
  public final void unsetType( ) {
    type = null;
  }

  /**
   * Method returns association {@link #addresses}.<br/>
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
   * Method returns association {@link #organizationalUnitAccount}.<br/>
   *
   * @return {@link OrganizationalUnitAccount} Value to which {@link #organizationalUnitAccount} is set.
   */
  public OrganizationalUnitAccount getOrganizationalUnitAccount( ) {
    return organizationalUnitAccount;
  }

  /**
   * Method sets association {@link #organizationalUnitAccount}.<br/>
   *
   * @param pOrganizationalUnitAccount Value to which {@link #organizationalUnitAccount} should be set.
   */
  public void setOrganizationalUnitAccount( OrganizationalUnitAccount pOrganizationalUnitAccount ) {
    // pOrganizationalUnitAccount must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pOrganizationalUnitAccount, "pOrganizationalUnitAccount");
    // Release already referenced object before setting a new association.
    if (organizationalUnitAccount != null) {
      organizationalUnitAccount.unsetOrganizationalUnit();
    }
    organizationalUnitAccount = pOrganizationalUnitAccount;
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pOrganizationalUnitAccount.getOrganizationalUnit()) == false) {
      pOrganizationalUnitAccount.setOrganizationalUnit((OrganizationalUnit) this);
    }
  }

  /**
   * Method unsets {@link #organizationalUnitAccount}.
   */
  public final void unsetOrganizationalUnitAccount( ) {
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    OrganizationalUnitAccount lOrganizationalUnitAccount = organizationalUnitAccount;
    organizationalUnitAccount = null;
    if (lOrganizationalUnitAccount != null && this.equals(lOrganizationalUnitAccount.getOrganizationalUnit()) == true) {
      lOrganizationalUnitAccount.unsetOrganizationalUnit();
    }
  }

  /**
   * Method returns attribute {@link #registrationNumber}.<br/>
   * The registration Number of a OrganizationalUnit. The attribute may be null if the organizational Unit has no
   * registrationNumber.
   *
   * @return {@link String} Value to which {@link #registrationNumber} is set.
   */
  public String getRegistrationNumber( ) {
    return registrationNumber;
  }

  /**
   * Method sets attribute {@link #registrationNumber}.<br/>
   * The registration Number of a OrganizationalUnit. The attribute may be null if the organizational Unit has no
   * registrationNumber.
   *
   * @param pRegistrationNumber Value to which {@link #registrationNumber} should be set.
   */
  public void setRegistrationNumber( String pRegistrationNumber ) {
    // Assign value to attribute
    registrationNumber = pRegistrationNumber;
  }

  /**
   * Method returns attribute {@link #taxNumber}.<br/>
   * The tax number of a OrganizationalUnit. The attribute may be null if the organizational Unit has no taxNumber.
   *
   * @return {@link String} Value to which {@link #taxNumber} is set.
   */
  public String getTaxNumber( ) {
    return taxNumber;
  }

  /**
   * Method sets attribute {@link #taxNumber}.<br/>
   * The tax number of a OrganizationalUnit. The attribute may be null if the organizational Unit has no taxNumber.
   *
   * @param pTaxNumber Value to which {@link #taxNumber} should be set.
   */
  public void setTaxNumber( String pTaxNumber ) {
    // Assign value to attribute
    taxNumber = pTaxNumber;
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
   * Method returns a StringBuilder that can be used to create a String representation of this object. The returned
   * StringBuilder also takes care about attributes of super classes.
   *
   * @return {@link StringBuilder} StringBuilder representing this object. The method never returns null.
   */
  @Override
  public StringBuilder toStringBuilder( String pIndent ) {
    StringBuilder lBuilder = super.toStringBuilder(pIndent);
    lBuilder.append(pIndent);
    lBuilder.append("name: ");
    lBuilder.append(name);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("description: ");
    lBuilder.append(description);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("acronym: ");
    lBuilder.append(acronym);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("registrationNumber: ");
    lBuilder.append(registrationNumber);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("taxNumber: ");
    lBuilder.append(taxNumber);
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
   * @return {@link Builder} New builder that can be used to create new OrganizationalUnit objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}