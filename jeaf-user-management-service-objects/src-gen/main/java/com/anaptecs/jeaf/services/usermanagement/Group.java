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

public class Group extends OrganizationalElement {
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
   * Constant for the name of attribute "type".
   */
  public static final String TYPE = "type";

  /**
   * Constant for the name of attribute "groupChildElements".
   */
  public static final String GROUPCHILDELEMENTS = "groupChildElements";

  /**
   * Constant for the name of attribute "owner".
   */
  public static final String OWNER = "owner";

  private String name;

  private String description;

  private GroupType type;

  private Set<OrganizationalElement> groupChildElements;

  private UserAccount owner;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected Group( ) {
    groupChildElements = new HashSet<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected Group( Builder pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    name = pBuilder.name;
    description = pBuilder.description;
    type = pBuilder.type;
    groupChildElements = (pBuilder.groupChildElements == null) ? new HashSet<>() : pBuilder.groupChildElements;
    // As association is bidirectional we also have to set it in the other direction.
    for (OrganizationalElement lNext : groupChildElements) {
      lNext.addToParentGroup((Group) this);
    }
    owner = pBuilder.owner;
    if (owner != null) {
      // As association is bidirectional we also have to set it in the other direction.
      owner.addToGroups((Group) this);
    }
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new Group objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>Group</code>.
   */
  public static class Builder extends OrganizationalElement.Builder {
    private String name;

    private String description;

    private GroupType type;

    private Set<OrganizationalElement> groupChildElements;

    private UserAccount owner;

    /**
     * Use {@link Group#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
      super();
    }

    /**
     * Use {@link Group#builder(Group)} instead of private constructor to create new builder.
     */
    protected Builder( Group pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setName(pObject.name);
        this.setDescription(pObject.description);
        this.setType(pObject.type);
        this.setGroupChildElements(pObject.groupChildElements);
        this.setOwner(pObject.owner);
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
     * Method sets association {@link #type}.<br/>
     *
     * @param pType Value to which {@link #type} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setType( GroupType pType ) {
      type = pType;
      return this;
    }

    /**
     * Method sets association {@link #groupChildElements}.<br/>
     *
     * @param pGroupChildElements Collection to which {@link #groupChildElements} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setGroupChildElements( Set<OrganizationalElement> pGroupChildElements ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pGroupChildElements != null) {
        groupChildElements = new HashSet<OrganizationalElement>(pGroupChildElements);
      }
      else {
        groupChildElements = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #groupChildElements}.<br/>
     *
     * @param pGroupChildElements Array of objects that should be added to {@link #groupChildElements}. The parameter
     * may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToGroupChildElements( OrganizationalElement... pGroupChildElements ) {
      if (pGroupChildElements != null) {
        if (groupChildElements == null) {
          groupChildElements = new HashSet<OrganizationalElement>();
        }
        groupChildElements.addAll(Arrays.asList(pGroupChildElements));
      }
      return this;
    }

    /**
     * Method sets association {@link #owner}.<br/>
     *
     * @param pOwner Value to which {@link #owner} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setOwner( UserAccount pOwner ) {
      owner = pOwner;
      return this;
    }

    /**
     * Method creates a new instance of class Group. The object will be initialized with the values of the builder.
     *
     * @return Group Created object. The method never returns null.
     */
    public Group build( ) {
      return new Group(this);
    }

    /**
     * Method creates a new validated instance of class Group. The object will be initialized with the values of the
     * builder and validated afterwards.
     *
     * @return Group Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public Group buildValidated( ) throws ConstraintViolationException {
      Group lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #description}.<br/>
   *
   * @return {@link String} Value to which {@link #description} is set.
   */
  public String getDescription( ) {
    return description;
  }

  /**
   * Method sets attribute {@link #description}.<br/>
   *
   * @param pDescription Value to which {@link #description} should be set.
   */
  public void setDescription( String pDescription ) {
    // Assign value to attribute
    description = pDescription;
  }

  /**
   * Method returns association {@link #type}.<br/>
   *
   * @return {@link GroupType} Value to which {@link #type} is set.
   */
  public GroupType getType( ) {
    return type;
  }

  /**
   * Method sets association {@link #type}.<br/>
   *
   * @param pType Value to which {@link #type} should be set.
   */
  public void setType( GroupType pType ) {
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
   * Method returns association {@link #groupChildElements}.<br/>
   *
   * @return {@link Set<OrganizationalElement>} Value to which {@link #groupChildElements} is set. The method never
   * returns null and the returned collection is unmodifiable.
   */
  public Set<OrganizationalElement> getGroupChildElements( ) {
    // Return all OrganizationalElement objects as unmodifiable collection.
    return Collections.unmodifiableSet(groupChildElements);
  }

  /**
   * Method adds the passed object to {@link #groupChildElements}.
   *
   * @param pGroupChildElements Object that should be added to {@link #groupChildElements}. The parameter must not be
   * null.
   */
  public void addToGroupChildElements( OrganizationalElement pGroupChildElements ) {
    // Check parameter "pGroupChildElements" for invalid value null.
    Check.checkInvalidParameterNull(pGroupChildElements, "pGroupChildElements");
    // Add passed object to collection of associated OrganizationalElement objects.
    groupChildElements.add(pGroupChildElements);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (pGroupChildElements.getParentGroup().contains(this) == false) {
      pGroupChildElements.addToParentGroup((Group) this);
    }
  }

  /**
   * Method adds all passed objects to {@link #groupChildElements}.
   *
   * @param pGroupChildElements Collection with all objects that should be added to {@link #groupChildElements}. The
   * parameter must not be null.
   */
  public void addToGroupChildElements( Collection<OrganizationalElement> pGroupChildElements ) {
    // Check parameter "pGroupChildElements" for invalid value null.
    Check.checkInvalidParameterNull(pGroupChildElements, "pGroupChildElements");
    // Add all passed objects.
    for (OrganizationalElement lNextObject : pGroupChildElements) {
      this.addToGroupChildElements(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #groupChildElements}.<br/>
   *
   * @param pGroupChildElements Object that should be removed from {@link #groupChildElements}. The parameter must not
   * be null.
   */
  public void removeFromGroupChildElements( OrganizationalElement pGroupChildElements ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pGroupChildElements, "pGroupChildElements");
    // Remove passed object from collection of associated OrganizationalElement objects.
    groupChildElements.remove(pGroupChildElements);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (pGroupChildElements.getParentGroup().contains(this) == true) {
      pGroupChildElements.removeFromParentGroup((Group) this);
    }
  }

  /**
   * Method removes all objects from {@link #groupChildElements}.
   */
  public void clearGroupChildElements( ) {
    // Remove all objects from association "groupChildElements".
    Collection<OrganizationalElement> lGroupChildElements = new HashSet<OrganizationalElement>(groupChildElements);
    Iterator<OrganizationalElement> lIterator = lGroupChildElements.iterator();
    while (lIterator.hasNext()) {
      // As association is bidirectional we have to clear it in both directions.
      this.removeFromGroupChildElements(lIterator.next());
    }
  }

  /**
   * Method returns association {@link #owner}.<br/>
   *
   * @return {@link UserAccount} Value to which {@link #owner} is set.
   */
  public UserAccount getOwner( ) {
    return owner;
  }

  /**
   * Method sets association {@link #owner}.<br/>
   *
   * @param pOwner Value to which {@link #owner} should be set.
   */
  public void setOwner( UserAccount pOwner ) {
    // pOwner must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pOwner, "pOwner");
    // Release already referenced object before setting a new association.
    if (owner != null) {
      owner.removeFromGroups((Group) this);
    }
    owner = pOwner;
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (pOwner.getGroups().contains(this) == false) {
      pOwner.addToGroups((Group) this);
    }
  }

  /**
   * Method unsets {@link #owner}.
   */
  public final void unsetOwner( ) {
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    UserAccount lUserAccount = owner;
    owner = null;
    if (lUserAccount != null && lUserAccount.getGroups().contains(this) == true) {
      lUserAccount.removeFromGroups((Group) this);
    }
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
   * @return {@link Builder} New builder that can be used to create new Group objects. The method never returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}