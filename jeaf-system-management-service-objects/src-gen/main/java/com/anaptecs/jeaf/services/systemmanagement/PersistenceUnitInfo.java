/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;

/**
 * This ServiceObject represents a PersistenceUnit. It is used to store gathered informations from
 * {@link PersistenceUnit} objects.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class PersistenceUnitInfo implements ServiceObject {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "componentInfo".
   */
  public static final String COMPONENTINFO = "componentInfo";

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  private Set<ComponentInfo> componentInfo;

  /**
   * Name of the Persistence Unit.
   */
  private String name;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected PersistenceUnitInfo( ) {
    componentInfo = new HashSet<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected PersistenceUnitInfo( Builder pBuilder ) {
    // Ensure that builder is not null.
    Check.checkInvalidParameterNull(pBuilder, "pBuilder");
    // Read attribute values from builder.
    componentInfo = (pBuilder.componentInfo == null) ? new HashSet<>() : pBuilder.componentInfo;
    // As association is bidirectional we also have to set it in the other direction.
    for (ComponentInfo lNext : componentInfo) {
      lNext.setPersistenceUnitInfo((PersistenceUnitInfo) this);
    }
    name = pBuilder.name;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new PersistenceUnitInfo objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>PersistenceUnitInfo</code>.
   */
  public static class Builder {
    private Set<ComponentInfo> componentInfo;

    /**
     * Name of the Persistence Unit.
     */
    private String name;

    /**
     * Use {@link PersistenceUnitInfo#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link PersistenceUnitInfo#builder(PersistenceUnitInfo)} instead of private constructor to create new
     * builder.
     */
    protected Builder( PersistenceUnitInfo pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setComponentInfo(pObject.componentInfo);
        this.setName(pObject.name);
      }
    }

    /**
     * Method sets association {@link #componentInfo}.<br/>
     *
     * @param pComponentInfo Collection to which {@link #componentInfo} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setComponentInfo( Set<ComponentInfo> pComponentInfo ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pComponentInfo != null) {
        componentInfo = new HashSet<ComponentInfo>(pComponentInfo);
      }
      else {
        componentInfo = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #componentInfo}.<br/>
     *
     * @param pComponentInfo Array of objects that should be added to {@link #componentInfo}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToComponentInfo( ComponentInfo... pComponentInfo ) {
      if (pComponentInfo != null) {
        if (componentInfo == null) {
          componentInfo = new HashSet<ComponentInfo>();
        }
        componentInfo.addAll(Arrays.asList(pComponentInfo));
      }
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
     * Method creates a new instance of class PersistenceUnitInfo. The object will be initialized with the values of the
     * builder.
     *
     * @return PersistenceUnitInfo Created object. The method never returns null.
     */
    public PersistenceUnitInfo build( ) {
      return new PersistenceUnitInfo(this);
    }

    /**
     * Method creates a new validated instance of class PersistenceUnitInfo. The object will be initialized with the
     * values of the builder and validated afterwards.
     *
     * @return PersistenceUnitInfo Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public PersistenceUnitInfo buildValidated( ) throws ConstraintViolationException {
      PersistenceUnitInfo lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns association {@link #componentInfo}.<br/>
   *
   * @return {@link Set<ComponentInfo>} Value to which {@link #componentInfo} is set. The method never returns null and
   * the returned collection is unmodifiable.
   */
  public Set<ComponentInfo> getComponentInfo( ) {
    // Return all ComponentInfo objects as unmodifiable collection.
    return Collections.unmodifiableSet(componentInfo);
  }

  /**
   * Method adds the passed object to {@link #componentInfo}.
   *
   * @param pComponentInfo Object that should be added to {@link #componentInfo}. The parameter must not be null.
   */
  public void addToComponentInfo( ComponentInfo pComponentInfo ) {
    // Check parameter "pComponentInfo" for invalid value null.
    Check.checkInvalidParameterNull(pComponentInfo, "pComponentInfo");
    // Since this is not a many-to-many association the association to which the passed object belongs, has to be
    // released.
    pComponentInfo.unsetPersistenceUnitInfo();
    // Add passed object to collection of associated ComponentInfo objects.
    componentInfo.add(pComponentInfo);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pComponentInfo.getPersistenceUnitInfo()) == false) {
      pComponentInfo.setPersistenceUnitInfo((PersistenceUnitInfo) this);
    }
  }

  /**
   * Method adds all passed objects to {@link #componentInfo}.
   *
   * @param pComponentInfo Collection with all objects that should be added to {@link #componentInfo}. The parameter
   * must not be null.
   */
  public void addToComponentInfo( Collection<ComponentInfo> pComponentInfo ) {
    // Check parameter "pComponentInfo" for invalid value null.
    Check.checkInvalidParameterNull(pComponentInfo, "pComponentInfo");
    // Add all passed objects.
    for (ComponentInfo lNextObject : pComponentInfo) {
      this.addToComponentInfo(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #componentInfo}.<br/>
   *
   * @param pComponentInfo Object that should be removed from {@link #componentInfo}. The parameter must not be null.
   */
  public void removeFromComponentInfo( ComponentInfo pComponentInfo ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pComponentInfo, "pComponentInfo");
    // Remove passed object from collection of associated ComponentInfo objects.
    componentInfo.remove(pComponentInfo);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pComponentInfo.getPersistenceUnitInfo()) == true) {
      pComponentInfo.unsetPersistenceUnitInfo();
    }
  }

  /**
   * Method removes all objects from {@link #componentInfo}.
   */
  public void clearComponentInfo( ) {
    // Remove all objects from association "componentInfo".
    Collection<ComponentInfo> lComponentInfo = new HashSet<ComponentInfo>(componentInfo);
    Iterator<ComponentInfo> lIterator = lComponentInfo.iterator();
    while (lIterator.hasNext()) {
      // As association is bidirectional we have to clear it in both directions.
      this.removeFromComponentInfo(lIterator.next());
    }
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   * Name of the Persistence Unit.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the Persistence Unit.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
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

  /**
   * Method creates a new builder and initializes it with the data of this object.
   *
   * @return {@link Builder} New builder that can be used to create new PersistenceUnitInfo objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}