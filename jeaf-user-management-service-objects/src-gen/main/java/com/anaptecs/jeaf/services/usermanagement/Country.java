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
import java.util.Set;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * Class represents a country.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class Country implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "states".
   */
  public static final String STATES = "states";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Name of the country.
   */
  private String name;

  /**
   * Reference to all states that belong to this country.
   */
  private Set<State> states;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected Country( ) {
    objectID = null;
    states = new HashSet<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected Country( Builder pBuilder ) {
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
    states = (pBuilder.states == null) ? new HashSet<>() : pBuilder.states;
    // As association is bidirectional we also have to set it in the other direction.
    for (State lNext : states) {
      lNext.setCountry((Country) this);
    }
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new Country objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>Country</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Name of the country.
     */
    private String name;

    /**
     * Reference to all states that belong to this country.
     */
    private Set<State> states;

    /**
     * Use {@link Country#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link Country#builder(Country)} instead of private constructor to create new builder.
     */
    protected Builder( Country pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setName(pObject.name);
        this.setStates(pObject.states);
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
     * Method sets association {@link #states}.<br/>
     *
     * @param pStates Collection to which {@link #states} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setStates( Set<State> pStates ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pStates != null) {
        states = new HashSet<State>(pStates);
      }
      else {
        states = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #states}.<br/>
     *
     * @param pStates Array of objects that should be added to {@link #states}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToStates( State... pStates ) {
      if (pStates != null) {
        if (states == null) {
          states = new HashSet<State>();
        }
        states.addAll(Arrays.asList(pStates));
      }
      return this;
    }

    /**
     * Method creates a new instance of class Country. The object will be initialized with the values of the builder.
     *
     * @return Country Created object. The method never returns null.
     */
    public Country build( ) {
      return new Country(this);
    }

    /**
     * Method creates a new validated instance of class Country. The object will be initialized with the values of the
     * builder and validated afterwards.
     *
     * @return Country Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public Country buildValidated( ) throws ConstraintViolationException {
      Country lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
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
   * Name of the country.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the country.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns association {@link #states}.<br/>
   * Reference to all states that belong to this country.
   *
   * @return {@link Set<State>} Value to which {@link #states} is set. The method never returns null and the returned
   * collection is unmodifiable.
   */
  public Set<State> getStates( ) {
    // Return all State objects as unmodifiable collection.
    return Collections.unmodifiableSet(states);
  }

  /**
   * Method adds the passed object to {@link #states}.
   *
   * @param pStates Object that should be added to {@link #states}. The parameter must not be null.
   */
  public void addToStates( State pStates ) {
    // Check parameter "pStates" for invalid value null.
    Check.checkInvalidParameterNull(pStates, "pStates");
    // Since this is not a many-to-many association the association to which the passed object belongs, has to be
    // released.
    pStates.unsetCountry();
    // Add passed object to collection of associated State objects.
    states.add(pStates);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pStates.getCountry()) == false) {
      pStates.setCountry((Country) this);
    }
  }

  /**
   * Method adds all passed objects to {@link #states}.
   *
   * @param pStates Collection with all objects that should be added to {@link #states}. The parameter must not be null.
   */
  public void addToStates( Collection<State> pStates ) {
    // Check parameter "pStates" for invalid value null.
    Check.checkInvalidParameterNull(pStates, "pStates");
    // Add all passed objects.
    for (State lNextObject : pStates) {
      this.addToStates(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #states}.<br/>
   *
   * @param pStates Object that should be removed from {@link #states}. The parameter must not be null.
   */
  public void removeFromStates( State pStates ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pStates, "pStates");
    // Remove passed object from collection of associated State objects.
    states.remove(pStates);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pStates.getCountry()) == true) {
      pStates.unsetCountry();
    }
  }

  /**
   * Method removes all objects from {@link #states}.
   */
  public void clearStates( ) {
    // Remove all objects from association "states".
    Collection<State> lStates = new HashSet<State>(states);
    Iterator<State> lIterator = lStates.iterator();
    while (lIterator.hasNext()) {
      // As association is bidirectional we have to clear it in both directions.
      this.removeFromStates(lIterator.next());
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
   * @return {@link Builder} New builder that can be used to create new Country objects. The method never returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}