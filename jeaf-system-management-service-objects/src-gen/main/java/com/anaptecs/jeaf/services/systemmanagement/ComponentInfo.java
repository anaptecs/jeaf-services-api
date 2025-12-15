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
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.core.spi.Layer;
import com.anaptecs.jeaf.core.spi.TransactionBehavior;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.ComponentID;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * This ServiceObject represents a Component. It is used to store gathered informations from {@link Component} objects.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class ComponentInfo implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "providedServiceInfos".
   */
  public static final String PROVIDEDSERVICEINFOS = "providedServiceInfos";

  /**
   * Constant for the name of attribute "persistenceUnitInfo".
   */
  public static final String PERSISTENCEUNITINFO = "persistenceUnitInfo";

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "basePackage".
   */
  public static final String BASEPACKAGE = "basePackage";

  /**
   * Constant for the name of attribute "cacheTTL".
   */
  public static final String CACHETTL = "cacheTTL";

  /**
   * Constant for the name of attribute "description".
   */
  public static final String DESCRIPTION = "description";

  /**
   * Constant for the name of attribute "transactionBehavior".
   */
  public static final String TRANSACTIONBEHAVIOR = "transactionBehavior";

  /**
   * Constant for the name of attribute "requiredServiceInfos".
   */
  public static final String REQUIREDSERVICEINFOS = "requiredServiceInfos";

  /**
   * Constant for the name of attribute "layer".
   */
  public static final String LAYER = "layer";

  /**
   * Constant for the name of attribute "usesJEAFSecurity".
   */
  public static final String USESJEAFSECURITY = "usesJEAFSecurity";

  /**
   * Constant for the name of attribute "componentID".
   */
  public static final String COMPONENTID = "componentID";

  /**
   * Constant for the name of attribute "properties".
   */
  public static final String PROPERTIES = "properties";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  private Set<ServiceInfo> providedServiceInfos;

  private PersistenceUnitInfo persistenceUnitInfo;

  /**
   * Name of the Component.
   */
  private String name;

  private String basePackage;

  private Long cacheTTL;

  /**
   * Description of the Component.
   */
  private String description;

  /**
   * The transaction behavior of the Component.
   */
  private TransactionBehavior transactionBehavior;

  private Set<ServiceInfo> requiredServiceInfos;

  /**
   * Layer of the Component.
   */
  private Layer layer;

  /**
   * The attribute indicates whether JEAF Security is used or not.
   */
  private Boolean usesJEAFSecurity;

  private ComponentID componentID;

  private Set<Property> properties;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected ComponentInfo( ) {
    objectID = null;
    providedServiceInfos = new HashSet<>();
    requiredServiceInfos = new HashSet<>();
    properties = new HashSet<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected ComponentInfo( Builder pBuilder ) {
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
    providedServiceInfos = (pBuilder.providedServiceInfos == null) ? new HashSet<>() : pBuilder.providedServiceInfos;
    // As association is bidirectional we also have to set it in the other direction.
    for (ServiceInfo lNext : providedServiceInfos) {
      lNext.setProvider((ComponentInfo) this);
    }
    persistenceUnitInfo = pBuilder.persistenceUnitInfo;
    if (persistenceUnitInfo != null) {
      // As association is bidirectional we also have to set it in the other direction.
      persistenceUnitInfo.addToComponentInfo((ComponentInfo) this);
    }
    name = pBuilder.name;
    basePackage = pBuilder.basePackage;
    cacheTTL = pBuilder.cacheTTL;
    description = pBuilder.description;
    transactionBehavior = pBuilder.transactionBehavior;
    requiredServiceInfos = (pBuilder.requiredServiceInfos == null) ? new HashSet<>() : pBuilder.requiredServiceInfos;
    layer = pBuilder.layer;
    usesJEAFSecurity = pBuilder.usesJEAFSecurity;
    componentID = pBuilder.componentID;
    properties = (pBuilder.properties == null) ? new HashSet<>() : pBuilder.properties;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new ComponentInfo objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>ComponentInfo</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    private Set<ServiceInfo> providedServiceInfos;

    private PersistenceUnitInfo persistenceUnitInfo;

    /**
     * Name of the Component.
     */
    private String name;

    private String basePackage;

    private Long cacheTTL;

    /**
     * Description of the Component.
     */
    private String description;

    /**
     * The transaction behavior of the Component.
     */
    private TransactionBehavior transactionBehavior;

    private Set<ServiceInfo> requiredServiceInfos;

    /**
     * Layer of the Component.
     */
    private Layer layer;

    /**
     * The attribute indicates whether JEAF Security is used or not.
     */
    private Boolean usesJEAFSecurity;

    private ComponentID componentID;

    private Set<Property> properties;

    /**
     * Use {@link ComponentInfo#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link ComponentInfo#builder(ComponentInfo)} instead of private constructor to create new builder.
     */
    protected Builder( ComponentInfo pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setProvidedServiceInfos(pObject.providedServiceInfos);
        this.setPersistenceUnitInfo(pObject.persistenceUnitInfo);
        this.setName(pObject.name);
        this.setBasePackage(pObject.basePackage);
        this.setCacheTTL(pObject.cacheTTL);
        this.setDescription(pObject.description);
        this.setTransactionBehavior(pObject.transactionBehavior);
        this.setRequiredServiceInfos(pObject.requiredServiceInfos);
        this.setLayer(pObject.layer);
        this.setUsesJEAFSecurity(pObject.usesJEAFSecurity);
        this.setComponentID(pObject.componentID);
        this.setProperties(pObject.properties);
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
     * Method sets association {@link #providedServiceInfos}.<br/>
     *
     * @param pProvidedServiceInfos Collection to which {@link #providedServiceInfos} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setProvidedServiceInfos( Set<ServiceInfo> pProvidedServiceInfos ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pProvidedServiceInfos != null) {
        providedServiceInfos = new HashSet<ServiceInfo>(pProvidedServiceInfos);
      }
      else {
        providedServiceInfos = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #providedServiceInfos}.<br/>
     *
     * @param pProvidedServiceInfos Array of objects that should be added to {@link #providedServiceInfos}. The
     * parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToProvidedServiceInfos( ServiceInfo... pProvidedServiceInfos ) {
      if (pProvidedServiceInfos != null) {
        if (providedServiceInfos == null) {
          providedServiceInfos = new HashSet<ServiceInfo>();
        }
        providedServiceInfos.addAll(Arrays.asList(pProvidedServiceInfos));
      }
      return this;
    }

    /**
     * Method sets association {@link #persistenceUnitInfo}.<br/>
     *
     * @param pPersistenceUnitInfo Value to which {@link #persistenceUnitInfo} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setPersistenceUnitInfo( PersistenceUnitInfo pPersistenceUnitInfo ) {
      persistenceUnitInfo = pPersistenceUnitInfo;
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
     * Method sets attribute {@link #basePackage}.<br/>
     *
     * @param pBasePackage Value to which {@link #basePackage} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setBasePackage( String pBasePackage ) {
      // Assign value to attribute
      basePackage = pBasePackage;
      return this;
    }

    /**
     * Method sets attribute {@link #cacheTTL}.<br/>
     *
     * @param pCacheTTL Value to which {@link #cacheTTL} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setCacheTTL( Long pCacheTTL ) {
      // Assign value to attribute
      cacheTTL = pCacheTTL;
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
     * Method sets attribute {@link #transactionBehavior}.<br/>
     *
     * @param pTransactionBehavior Value to which {@link #transactionBehavior} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setTransactionBehavior( TransactionBehavior pTransactionBehavior ) {
      // Assign value to attribute
      transactionBehavior = pTransactionBehavior;
      return this;
    }

    /**
     * Method sets association {@link #requiredServiceInfos}.<br/>
     *
     * @param pRequiredServiceInfos Collection to which {@link #requiredServiceInfos} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setRequiredServiceInfos( Set<ServiceInfo> pRequiredServiceInfos ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pRequiredServiceInfos != null) {
        requiredServiceInfos = new HashSet<ServiceInfo>(pRequiredServiceInfos);
      }
      else {
        requiredServiceInfos = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #requiredServiceInfos}.<br/>
     *
     * @param pRequiredServiceInfos Array of objects that should be added to {@link #requiredServiceInfos}. The
     * parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToRequiredServiceInfos( ServiceInfo... pRequiredServiceInfos ) {
      if (pRequiredServiceInfos != null) {
        if (requiredServiceInfos == null) {
          requiredServiceInfos = new HashSet<ServiceInfo>();
        }
        requiredServiceInfos.addAll(Arrays.asList(pRequiredServiceInfos));
      }
      return this;
    }

    /**
     * Method sets attribute {@link #layer}.<br/>
     *
     * @param pLayer Value to which {@link #layer} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setLayer( Layer pLayer ) {
      // Assign value to attribute
      layer = pLayer;
      return this;
    }

    /**
     * Method sets attribute {@link #usesJEAFSecurity}.<br/>
     *
     * @param pUsesJEAFSecurity Value to which {@link #usesJEAFSecurity} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setUsesJEAFSecurity( Boolean pUsesJEAFSecurity ) {
      // Assign value to attribute
      usesJEAFSecurity = pUsesJEAFSecurity;
      return this;
    }

    /**
     * Method sets association {@link #componentID}.<br/>
     *
     * @param pComponentID Value to which {@link #componentID} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setComponentID( ComponentID pComponentID ) {
      componentID = pComponentID;
      return this;
    }

    /**
     * Method sets association {@link #properties}.<br/>
     *
     * @param pProperties Collection to which {@link #properties} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setProperties( Set<Property> pProperties ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pProperties != null) {
        properties = new HashSet<Property>(pProperties);
      }
      else {
        properties = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #properties}.<br/>
     *
     * @param pProperties Array of objects that should be added to {@link #properties}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToProperties( Property... pProperties ) {
      if (pProperties != null) {
        if (properties == null) {
          properties = new HashSet<Property>();
        }
        properties.addAll(Arrays.asList(pProperties));
      }
      return this;
    }

    /**
     * Method creates a new instance of class ComponentInfo. The object will be initialized with the values of the
     * builder.
     *
     * @return ComponentInfo Created object. The method never returns null.
     */
    public ComponentInfo build( ) {
      return new ComponentInfo(this);
    }

    /**
     * Method creates a new validated instance of class ComponentInfo. The object will be initialized with the values of
     * the builder and validated afterwards.
     *
     * @return ComponentInfo Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public ComponentInfo buildValidated( ) throws ConstraintViolationException {
      ComponentInfo lObject = this.build();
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
   * Method returns association {@link #providedServiceInfos}.<br/>
   *
   * @return {@link Set<ServiceInfo>} Value to which {@link #providedServiceInfos} is set. The method never returns null
   * and the returned collection is unmodifiable.
   */
  public Set<ServiceInfo> getProvidedServiceInfos( ) {
    // Return all ServiceInfo objects as unmodifiable collection.
    return Collections.unmodifiableSet(providedServiceInfos);
  }

  /**
   * Method adds the passed object to {@link #providedServiceInfos}.
   *
   * @param pProvidedServiceInfos Object that should be added to {@link #providedServiceInfos}. The parameter must not
   * be null.
   */
  public void addToProvidedServiceInfos( ServiceInfo pProvidedServiceInfos ) {
    // Check parameter "pProvidedServiceInfos" for invalid value null.
    Check.checkInvalidParameterNull(pProvidedServiceInfos, "pProvidedServiceInfos");
    // Since this is not a many-to-many association the association to which the passed object belongs, has to be
    // released.
    pProvidedServiceInfos.unsetProvider();
    // Add passed object to collection of associated ServiceInfo objects.
    providedServiceInfos.add(pProvidedServiceInfos);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pProvidedServiceInfos.getProvider()) == false) {
      pProvidedServiceInfos.setProvider((ComponentInfo) this);
    }
  }

  /**
   * Method adds all passed objects to {@link #providedServiceInfos}.
   *
   * @param pProvidedServiceInfos Collection with all objects that should be added to {@link #providedServiceInfos}. The
   * parameter must not be null.
   */
  public void addToProvidedServiceInfos( Collection<ServiceInfo> pProvidedServiceInfos ) {
    // Check parameter "pProvidedServiceInfos" for invalid value null.
    Check.checkInvalidParameterNull(pProvidedServiceInfos, "pProvidedServiceInfos");
    // Add all passed objects.
    for (ServiceInfo lNextObject : pProvidedServiceInfos) {
      this.addToProvidedServiceInfos(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #providedServiceInfos}.<br/>
   *
   * @param pProvidedServiceInfos Object that should be removed from {@link #providedServiceInfos}. The parameter must
   * not be null.
   */
  public void removeFromProvidedServiceInfos( ServiceInfo pProvidedServiceInfos ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pProvidedServiceInfos, "pProvidedServiceInfos");
    // Remove passed object from collection of associated ServiceInfo objects.
    providedServiceInfos.remove(pProvidedServiceInfos);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pProvidedServiceInfos.getProvider()) == true) {
      pProvidedServiceInfos.unsetProvider();
    }
  }

  /**
   * Method removes all objects from {@link #providedServiceInfos}.
   */
  public void clearProvidedServiceInfos( ) {
    // Remove all objects from association "providedServiceInfos".
    Collection<ServiceInfo> lProvidedServiceInfos = new HashSet<ServiceInfo>(providedServiceInfos);
    Iterator<ServiceInfo> lIterator = lProvidedServiceInfos.iterator();
    while (lIterator.hasNext()) {
      // As association is bidirectional we have to clear it in both directions.
      this.removeFromProvidedServiceInfos(lIterator.next());
    }
  }

  /**
   * Method returns association {@link #persistenceUnitInfo}.<br/>
   *
   * @return {@link PersistenceUnitInfo} Value to which {@link #persistenceUnitInfo} is set.
   */
  public PersistenceUnitInfo getPersistenceUnitInfo( ) {
    return persistenceUnitInfo;
  }

  /**
   * Method sets association {@link #persistenceUnitInfo}.<br/>
   *
   * @param pPersistenceUnitInfo Value to which {@link #persistenceUnitInfo} should be set.
   */
  public void setPersistenceUnitInfo( PersistenceUnitInfo pPersistenceUnitInfo ) {
    // pPersistenceUnitInfo must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pPersistenceUnitInfo, "pPersistenceUnitInfo");
    // Release already referenced object before setting a new association.
    if (persistenceUnitInfo != null) {
      persistenceUnitInfo.removeFromComponentInfo((ComponentInfo) this);
    }
    persistenceUnitInfo = pPersistenceUnitInfo;
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (pPersistenceUnitInfo.getComponentInfo().contains(this) == false) {
      pPersistenceUnitInfo.addToComponentInfo((ComponentInfo) this);
    }
  }

  /**
   * Method unsets {@link #persistenceUnitInfo}.
   */
  public final void unsetPersistenceUnitInfo( ) {
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    PersistenceUnitInfo lPersistenceUnitInfo = persistenceUnitInfo;
    persistenceUnitInfo = null;
    if (lPersistenceUnitInfo != null && lPersistenceUnitInfo.getComponentInfo().contains(this) == true) {
      lPersistenceUnitInfo.removeFromComponentInfo((ComponentInfo) this);
    }
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   * Name of the Component.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the Component.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #basePackage}.<br/>
   *
   * @return {@link String} Value to which {@link #basePackage} is set.
   */
  public String getBasePackage( ) {
    return basePackage;
  }

  /**
   * Method sets attribute {@link #basePackage}.<br/>
   *
   * @param pBasePackage Value to which {@link #basePackage} should be set.
   */
  public void setBasePackage( String pBasePackage ) {
    // Assign value to attribute
    basePackage = pBasePackage;
  }

  /**
   * Method returns attribute {@link #cacheTTL}.<br/>
   *
   * @return {@link Long} Value to which {@link #cacheTTL} is set.
   */
  public Long getCacheTTL( ) {
    return cacheTTL;
  }

  /**
   * Method sets attribute {@link #cacheTTL}.<br/>
   *
   * @param pCacheTTL Value to which {@link #cacheTTL} should be set.
   */
  public void setCacheTTL( Long pCacheTTL ) {
    // Assign value to attribute
    cacheTTL = pCacheTTL;
  }

  /**
   * Method returns attribute {@link #description}.<br/>
   * Description of the Component.
   *
   * @return {@link String} Value to which {@link #description} is set.
   */
  public String getDescription( ) {
    return description;
  }

  /**
   * Method sets attribute {@link #description}.<br/>
   * Description of the Component.
   *
   * @param pDescription Value to which {@link #description} should be set.
   */
  public void setDescription( String pDescription ) {
    // Assign value to attribute
    description = pDescription;
  }

  /**
   * Method returns attribute {@link #transactionBehavior}.<br/>
   * The transaction behavior of the Component.
   *
   * @return {@link TransactionBehavior} Value to which {@link #transactionBehavior} is set.
   */
  public TransactionBehavior getTransactionBehavior( ) {
    return transactionBehavior;
  }

  /**
   * Method sets attribute {@link #transactionBehavior}.<br/>
   * The transaction behavior of the Component.
   *
   * @param pTransactionBehavior Value to which {@link #transactionBehavior} should be set.
   */
  public void setTransactionBehavior( TransactionBehavior pTransactionBehavior ) {
    // Assign value to attribute
    transactionBehavior = pTransactionBehavior;
  }

  /**
   * Method returns association {@link #requiredServiceInfos}.<br/>
   *
   * @return {@link Set<ServiceInfo>} Value to which {@link #requiredServiceInfos} is set. The method never returns null
   * and the returned collection is unmodifiable.
   */
  public Set<ServiceInfo> getRequiredServiceInfos( ) {
    // Return all ServiceInfo objects as unmodifiable collection.
    return Collections.unmodifiableSet(requiredServiceInfos);
  }

  /**
   * Method adds the passed object to {@link #requiredServiceInfos}.
   *
   * @param pRequiredServiceInfos Object that should be added to {@link #requiredServiceInfos}. The parameter must not
   * be null.
   */
  public void addToRequiredServiceInfos( ServiceInfo pRequiredServiceInfos ) {
    // Check parameter "pRequiredServiceInfos" for invalid value null.
    Check.checkInvalidParameterNull(pRequiredServiceInfos, "pRequiredServiceInfos");
    // Add passed object to collection of associated ServiceInfo objects.
    requiredServiceInfos.add(pRequiredServiceInfos);
  }

  /**
   * Method adds all passed objects to {@link #requiredServiceInfos}.
   *
   * @param pRequiredServiceInfos Collection with all objects that should be added to {@link #requiredServiceInfos}. The
   * parameter must not be null.
   */
  public void addToRequiredServiceInfos( Collection<ServiceInfo> pRequiredServiceInfos ) {
    // Check parameter "pRequiredServiceInfos" for invalid value null.
    Check.checkInvalidParameterNull(pRequiredServiceInfos, "pRequiredServiceInfos");
    // Add all passed objects.
    for (ServiceInfo lNextObject : pRequiredServiceInfos) {
      this.addToRequiredServiceInfos(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #requiredServiceInfos}.<br/>
   *
   * @param pRequiredServiceInfos Object that should be removed from {@link #requiredServiceInfos}. The parameter must
   * not be null.
   */
  public void removeFromRequiredServiceInfos( ServiceInfo pRequiredServiceInfos ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pRequiredServiceInfos, "pRequiredServiceInfos");
    // Remove passed object from collection of associated ServiceInfo objects.
    requiredServiceInfos.remove(pRequiredServiceInfos);
  }

  /**
   * Method removes all objects from {@link #requiredServiceInfos}.
   */
  public void clearRequiredServiceInfos( ) {
    // Remove all objects from association "requiredServiceInfos".
    requiredServiceInfos.clear();
  }

  /**
   * Method returns attribute {@link #layer}.<br/>
   * Layer of the Component.
   *
   * @return {@link Layer} Value to which {@link #layer} is set.
   */
  public Layer getLayer( ) {
    return layer;
  }

  /**
   * Method sets attribute {@link #layer}.<br/>
   * Layer of the Component.
   *
   * @param pLayer Value to which {@link #layer} should be set.
   */
  public void setLayer( Layer pLayer ) {
    // Assign value to attribute
    layer = pLayer;
  }

  /**
   * Method returns attribute {@link #usesJEAFSecurity}.<br/>
   * The attribute indicates whether JEAF Security is used or not.
   *
   * @return {@link Boolean} Value to which {@link #usesJEAFSecurity} is set.
   */
  public Boolean getUsesJEAFSecurity( ) {
    return usesJEAFSecurity;
  }

  /**
   * Method sets attribute {@link #usesJEAFSecurity}.<br/>
   * The attribute indicates whether JEAF Security is used or not.
   *
   * @param pUsesJEAFSecurity Value to which {@link #usesJEAFSecurity} should be set.
   */
  public void setUsesJEAFSecurity( Boolean pUsesJEAFSecurity ) {
    // Assign value to attribute
    usesJEAFSecurity = pUsesJEAFSecurity;
  }

  /**
   * Method returns association {@link #componentID}.<br/>
   *
   * @return {@link ComponentID} Value to which {@link #componentID} is set.
   */
  public ComponentID getComponentID( ) {
    return componentID;
  }

  /**
   * Method sets association {@link #componentID}.<br/>
   *
   * @param pComponentID Value to which {@link #componentID} should be set.
   */
  public void setComponentID( ComponentID pComponentID ) {
    // pComponentID must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pComponentID, "pComponentID");
    componentID = pComponentID;
  }

  /**
   * Method unsets {@link #componentID}.
   */
  public final void unsetComponentID( ) {
    componentID = null;
  }

  /**
   * Method returns association {@link #properties}.<br/>
   *
   * @return {@link Set<Property>} Value to which {@link #properties} is set. The method never returns null and the
   * returned collection is unmodifiable.
   */
  public Set<Property> getProperties( ) {
    // Return all Property objects as unmodifiable collection.
    return Collections.unmodifiableSet(properties);
  }

  /**
   * Method adds the passed object to {@link #properties}.
   *
   * @param pProperties Object that should be added to {@link #properties}. The parameter must not be null.
   */
  public void addToProperties( Property pProperties ) {
    // Check parameter "pProperties" for invalid value null.
    Check.checkInvalidParameterNull(pProperties, "pProperties");
    // Add passed object to collection of associated Property objects.
    properties.add(pProperties);
  }

  /**
   * Method adds all passed objects to {@link #properties}.
   *
   * @param pProperties Collection with all objects that should be added to {@link #properties}. The parameter must not
   * be null.
   */
  public void addToProperties( Collection<Property> pProperties ) {
    // Check parameter "pProperties" for invalid value null.
    Check.checkInvalidParameterNull(pProperties, "pProperties");
    // Add all passed objects.
    for (Property lNextObject : pProperties) {
      this.addToProperties(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #properties}.<br/>
   *
   * @param pProperties Object that should be removed from {@link #properties}. The parameter must not be null.
   */
  public void removeFromProperties( Property pProperties ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pProperties, "pProperties");
    // Remove passed object from collection of associated Property objects.
    properties.remove(pProperties);
  }

  /**
   * Method removes all objects from {@link #properties}.
   */
  public void clearProperties( ) {
    // Remove all objects from association "properties".
    properties.clear();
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
    lBuilder.append(pIndent);
    lBuilder.append("basePackage: ");
    lBuilder.append(basePackage);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("cacheTTL: ");
    lBuilder.append(cacheTTL);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("description: ");
    lBuilder.append(description);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("transactionBehavior: ");
    lBuilder.append(transactionBehavior);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("layer: ");
    lBuilder.append(layer);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("usesJEAFSecurity: ");
    lBuilder.append(usesJEAFSecurity);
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
   * @return {@link Builder} New builder that can be used to create new ComponentInfo objects. The method never returns
   * null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}