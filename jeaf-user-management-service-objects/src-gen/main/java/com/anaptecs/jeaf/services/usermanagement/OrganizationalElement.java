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
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * Class is the base class for all service objects that represent organizational elements. Due to the inheritance
 * mechanism of permission that is implemented within JEAF's User Management all permissions are granted to
 * organizational elements. Depending on the concrete organizational element (person or organization unit) the
 * permission is assigned and derived to the user accounts within the hierarchy.<br/>
 * <br/>
 * TODO: Support for customer specific attributes is currently missing
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public abstract class OrganizationalElement implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "parentUnit".
   */
  public static final String PARENTUNIT = "parentUnit";

  /**
   * Constant for the name of attribute "ownedPermissions".
   */
  public static final String OWNEDPERMISSIONS = "ownedPermissions";

  /**
   * Constant for the name of attribute "parentGroup".
   */
  public static final String PARENTGROUP = "parentGroup";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Reference to parent organization unit. It is not required that an organizational element has a parent neither if it
   * is a person nor a organization unit.
   */
  private OrganizationalUnit parentUnit;

  /**
   * Reference to all permissions that are owned by the organizational element. All owned permissions were directly
   * granted to this object.
   */
  private Set<Permission> ownedPermissions;

  private List<Group> parentGroup;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected OrganizationalElement( ) {
    objectID = null;
    ownedPermissions = new HashSet<>();
    parentGroup = new ArrayList<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected OrganizationalElement( Builder pBuilder ) {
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
    parentUnit = pBuilder.parentUnit;
    if (parentUnit != null) {
      // As association is bidirectional we also have to set it in the other direction.
      parentUnit.addToChildElements((OrganizationalElement) this);
    }
    ownedPermissions = (pBuilder.ownedPermissions == null) ? new HashSet<>() : pBuilder.ownedPermissions;
    parentGroup = (pBuilder.parentGroup == null) ? new ArrayList<>() : pBuilder.parentGroup;
    // As association is bidirectional we also have to set it in the other direction.
    for (Group lNext : parentGroup) {
      lNext.addToGroupChildElements((OrganizationalElement) this);
    }
  }

  /**
   * Class implements builder to create a new instance of class <code>OrganizationalElement</code>.
   */
  public static abstract class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Reference to parent organization unit. It is not required that an organizational element has a parent neither if
     * it is a person nor a organization unit.
     */
    private OrganizationalUnit parentUnit;

    /**
     * Reference to all permissions that are owned by the organizational element. All owned permissions were directly
     * granted to this object.
     */
    private Set<Permission> ownedPermissions;

    private List<Group> parentGroup;

    /**
     * Use {@link OrganizationalElement#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link OrganizationalElement#builder(OrganizationalElement)} instead of private constructor to create new
     * builder.
     */
    protected Builder( OrganizationalElement pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setParentUnit(pObject.parentUnit);
        this.setOwnedPermissions(pObject.ownedPermissions);
        this.setParentGroup(pObject.parentGroup);
      }
    }

    /**
     * Method sets the identifier for the object created using the builder. The reference may be null since an id is not
     * mandatory.
     */
    public Builder setID( ObjectIdentity<?> pObjectID ) {
      objectID = pObjectID;
      return this;
    }

    /**
     * Method sets association {@link #parentUnit}.<br/>
     *
     * @param pParentUnit Value to which {@link #parentUnit} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setParentUnit( OrganizationalUnit pParentUnit ) {
      parentUnit = pParentUnit;
      return this;
    }

    /**
     * Method sets association {@link #ownedPermissions}.<br/>
     *
     * @param pOwnedPermissions Collection to which {@link #ownedPermissions} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setOwnedPermissions( Set<Permission> pOwnedPermissions ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pOwnedPermissions != null) {
        ownedPermissions = new HashSet<Permission>(pOwnedPermissions);
      }
      else {
        ownedPermissions = null;
      }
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
      if (pOwnedPermissions != null) {
        if (ownedPermissions == null) {
          ownedPermissions = new HashSet<Permission>();
        }
        ownedPermissions.addAll(Arrays.asList(pOwnedPermissions));
      }
      return this;
    }

    /**
     * Method sets association {@link #parentGroup}.<br/>
     *
     * @param pParentGroup Collection to which {@link #parentGroup} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setParentGroup( List<Group> pParentGroup ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pParentGroup != null) {
        parentGroup = new ArrayList<Group>(pParentGroup);
      }
      else {
        parentGroup = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #parentGroup}.<br/>
     *
     * @param pParentGroup Array of objects that should be added to {@link #parentGroup}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToParentGroup( Group... pParentGroup ) {
      if (pParentGroup != null) {
        if (parentGroup == null) {
          parentGroup = new ArrayList<Group>();
        }
        parentGroup.addAll(Arrays.asList(pParentGroup));
      }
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
   * Method returns association {@link #parentUnit}.<br/>
   * Reference to parent organization unit. It is not required that an organizational element has a parent neither if it
   * is a person nor a organization unit.
   *
   * @return {@link OrganizationalUnit} Value to which {@link #parentUnit} is set.
   */
  public OrganizationalUnit getParentUnit( ) {
    return parentUnit;
  }

  /**
   * Method sets association {@link #parentUnit}.<br/>
   * Reference to parent organization unit. It is not required that an organizational element has a parent neither if it
   * is a person nor a organization unit.
   *
   * @param pParentUnit Value to which {@link #parentUnit} should be set.
   */
  public void setParentUnit( OrganizationalUnit pParentUnit ) {
    // pParentUnit must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pParentUnit, "pParentUnit");
    // Release already referenced object before setting a new association.
    if (parentUnit != null) {
      parentUnit.removeFromChildElements((OrganizationalElement) this);
    }
    parentUnit = pParentUnit;
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (pParentUnit.getChildElements().contains(this) == false) {
      pParentUnit.addToChildElements((OrganizationalElement) this);
    }
  }

  /**
   * Method unsets {@link #parentUnit}.
   */
  public final void unsetParentUnit( ) {
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    OrganizationalUnit lOrganizationalUnit = parentUnit;
    parentUnit = null;
    if (lOrganizationalUnit != null && lOrganizationalUnit.getChildElements().contains(this) == true) {
      lOrganizationalUnit.removeFromChildElements((OrganizationalElement) this);
    }
  }

  /**
   * Method returns association {@link #ownedPermissions}.<br/>
   * Reference to all permissions that are owned by the organizational element. All owned permissions were directly
   * granted to this object.
   *
   * @return {@link Set<Permission>} Value to which {@link #ownedPermissions} is set. The method never returns null and
   * the returned collection is unmodifiable.
   */
  public Set<Permission> getOwnedPermissions( ) {
    // Return all Permission objects as unmodifiable collection.
    return Collections.unmodifiableSet(ownedPermissions);
  }

  /**
   * Method adds the passed object to {@link #ownedPermissions}.
   *
   * @param pOwnedPermissions Object that should be added to {@link #ownedPermissions}. The parameter must not be null.
   */
  public void addToOwnedPermissions( Permission pOwnedPermissions ) {
    // Check parameter "pOwnedPermissions" for invalid value null.
    Check.checkInvalidParameterNull(pOwnedPermissions, "pOwnedPermissions");
    // Add passed object to collection of associated Permission objects.
    ownedPermissions.add(pOwnedPermissions);
  }

  /**
   * Method adds all passed objects to {@link #ownedPermissions}.
   *
   * @param pOwnedPermissions Collection with all objects that should be added to {@link #ownedPermissions}. The
   * parameter must not be null.
   */
  public void addToOwnedPermissions( Collection<Permission> pOwnedPermissions ) {
    // Check parameter "pOwnedPermissions" for invalid value null.
    Check.checkInvalidParameterNull(pOwnedPermissions, "pOwnedPermissions");
    // Add all passed objects.
    for (Permission lNextObject : pOwnedPermissions) {
      this.addToOwnedPermissions(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #ownedPermissions}.<br/>
   *
   * @param pOwnedPermissions Object that should be removed from {@link #ownedPermissions}. The parameter must not be
   * null.
   */
  public void removeFromOwnedPermissions( Permission pOwnedPermissions ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pOwnedPermissions, "pOwnedPermissions");
    // Remove passed object from collection of associated Permission objects.
    ownedPermissions.remove(pOwnedPermissions);
  }

  /**
   * Method removes all objects from {@link #ownedPermissions}.
   */
  public void clearOwnedPermissions( ) {
    // Remove all objects from association "ownedPermissions".
    ownedPermissions.clear();
  }

  /**
   * Method returns association {@link #parentGroup}.<br/>
   *
   * @return {@link List<Group>} Value to which {@link #parentGroup} is set. The method never returns null and the
   * returned collection is unmodifiable.
   */
  public List<Group> getParentGroup( ) {
    // Return all Group objects as unmodifiable collection.
    return Collections.unmodifiableList(parentGroup);
  }

  /**
   * Method adds the passed object to {@link #parentGroup}.
   *
   * @param pParentGroup Object that should be added to {@link #parentGroup}. The parameter must not be null.
   */
  public void addToParentGroup( Group pParentGroup ) {
    // Check parameter "pParentGroup" for invalid value null.
    Check.checkInvalidParameterNull(pParentGroup, "pParentGroup");
    // Add passed object to collection of associated Group objects.
    parentGroup.add(pParentGroup);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (pParentGroup.getGroupChildElements().contains(this) == false) {
      pParentGroup.addToGroupChildElements((OrganizationalElement) this);
    }
  }

  /**
   * Method adds all passed objects to {@link #parentGroup}.
   *
   * @param pParentGroup Collection with all objects that should be added to {@link #parentGroup}. The parameter must
   * not be null.
   */
  public void addToParentGroup( Collection<Group> pParentGroup ) {
    // Check parameter "pParentGroup" for invalid value null.
    Check.checkInvalidParameterNull(pParentGroup, "pParentGroup");
    // Add all passed objects.
    for (Group lNextObject : pParentGroup) {
      this.addToParentGroup(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #parentGroup}.<br/>
   *
   * @param pParentGroup Object that should be removed from {@link #parentGroup}. The parameter must not be null.
   */
  public void removeFromParentGroup( Group pParentGroup ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pParentGroup, "pParentGroup");
    // Remove passed object from collection of associated Group objects.
    parentGroup.remove(pParentGroup);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (pParentGroup.getGroupChildElements().contains(this) == true) {
      pParentGroup.removeFromGroupChildElements((OrganizationalElement) this);
    }
  }

  /**
   * Method removes all objects from {@link #parentGroup}.
   */
  public void clearParentGroup( ) {
    // Remove all objects from association "parentGroup".
    Collection<Group> lParentGroup = new HashSet<Group>(parentGroup);
    Iterator<Group> lIterator = lParentGroup.iterator();
    while (lIterator.hasNext()) {
      // As association is bidirectional we have to clear it in both directions.
      this.removeFromParentGroup(lIterator.next());
    }
  }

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