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
import com.anaptecs.jeaf.xfun.api.health.HealthStatus;

/**
 * This ServiceObject represents a Service. It is used to store gathered informations from {@link Service} objects.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class ServiceInfo implements ServiceObject {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "provider".
   */
  public static final String PROVIDER = "provider";

  /**
   * Constant for the name of attribute "serviceInterface".
   */
  public static final String SERVICEINTERFACE = "serviceInterface";

  /**
   * Constant for the name of attribute "currentState".
   */
  public static final String CURRENTSTATE = "currentState";

  /**
   * Constant for the name of attribute "methodInfos".
   */
  public static final String METHODINFOS = "methodInfos";

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "servicePackage".
   */
  public static final String SERVICEPACKAGE = "servicePackage";

  /**
   * Constant for the name of attribute "calls".
   */
  public static final String CALLS = "calls";

  /**
   * Constant for the name of attribute "totalRuntime".
   */
  public static final String TOTALRUNTIME = "totalRuntime";

  private ComponentInfo provider;

  private Class<?> serviceInterface;

  /**
   * Current state of the service. The state is
   */
  private HealthStatus currentState;

  private Set<MethodInfo> methodInfos;

  /**
   * Name of the Service.
   */
  private String name;

  /**
   * Package of the Service.
   */
  private String servicePackage;

  /**
   * The amount of times the Service was called. Includes the calls of its Methods.
   */
  private Long calls;

  /**
   * The total runtime of the Service in nanoseconds. Includes the runtimes of its Methods.
   */
  private Long totalRuntime;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected ServiceInfo( ) {
    methodInfos = new HashSet<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected ServiceInfo( Builder pBuilder ) {
    // Ensure that builder is not null.
    Check.checkInvalidParameterNull(pBuilder, "pBuilder");
    // Read attribute values from builder.
    provider = pBuilder.provider;
    if (provider != null) {
      // As association is bidirectional we also have to set it in the other direction.
      provider.addToProvidedServiceInfos((ServiceInfo) this);
    }
    serviceInterface = pBuilder.serviceInterface;
    currentState = pBuilder.currentState;
    methodInfos = (pBuilder.methodInfos == null) ? new HashSet<>() : pBuilder.methodInfos;
    // As association is bidirectional we also have to set it in the other direction.
    for (MethodInfo lNext : methodInfos) {
      lNext.setServiceInfo((ServiceInfo) this);
    }
    name = pBuilder.name;
    servicePackage = pBuilder.servicePackage;
    calls = pBuilder.calls;
    totalRuntime = pBuilder.totalRuntime;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new ServiceInfo objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>ServiceInfo</code>.
   */
  public static class Builder {
    private ComponentInfo provider;

    private Class<?> serviceInterface;

    /**
     * Current state of the service. The state is
     */
    private HealthStatus currentState;

    private Set<MethodInfo> methodInfos;

    /**
     * Name of the Service.
     */
    private String name;

    /**
     * Package of the Service.
     */
    private String servicePackage;

    /**
     * The amount of times the Service was called. Includes the calls of its Methods.
     */
    private Long calls;

    /**
     * The total runtime of the Service in nanoseconds. Includes the runtimes of its Methods.
     */
    private Long totalRuntime;

    /**
     * Use {@link ServiceInfo#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link ServiceInfo#builder(ServiceInfo)} instead of private constructor to create new builder.
     */
    protected Builder( ServiceInfo pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setProvider(pObject.provider);
        this.setServiceInterface(pObject.serviceInterface);
        this.setCurrentState(pObject.currentState);
        this.setMethodInfos(pObject.methodInfos);
        this.setName(pObject.name);
        this.setServicePackage(pObject.servicePackage);
        this.setCalls(pObject.calls);
        this.setTotalRuntime(pObject.totalRuntime);
      }
    }

    /**
     * Method sets association {@link #provider}.<br/>
     *
     * @param pProvider Value to which {@link #provider} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setProvider( ComponentInfo pProvider ) {
      provider = pProvider;
      return this;
    }

    /**
     * Method sets association {@link #serviceInterface}.<br/>
     *
     * @param pServiceInterface Value to which {@link #serviceInterface} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setServiceInterface( Class<?> pServiceInterface ) {
      serviceInterface = pServiceInterface;
      return this;
    }

    /**
     * Method sets association {@link #currentState}.<br/>
     *
     * @param pCurrentState Value to which {@link #currentState} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setCurrentState( HealthStatus pCurrentState ) {
      currentState = pCurrentState;
      return this;
    }

    /**
     * Method sets association {@link #methodInfos}.<br/>
     *
     * @param pMethodInfos Collection to which {@link #methodInfos} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setMethodInfos( Set<MethodInfo> pMethodInfos ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pMethodInfos != null) {
        methodInfos = new HashSet<MethodInfo>(pMethodInfos);
      }
      else {
        methodInfos = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #methodInfos}.<br/>
     *
     * @param pMethodInfos Array of objects that should be added to {@link #methodInfos}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToMethodInfos( MethodInfo... pMethodInfos ) {
      if (pMethodInfos != null) {
        if (methodInfos == null) {
          methodInfos = new HashSet<MethodInfo>();
        }
        methodInfos.addAll(Arrays.asList(pMethodInfos));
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
     * Method sets attribute {@link #servicePackage}.<br/>
     *
     * @param pServicePackage Value to which {@link #servicePackage} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setServicePackage( String pServicePackage ) {
      // Assign value to attribute
      servicePackage = pServicePackage;
      return this;
    }

    /**
     * Method sets attribute {@link #calls}.<br/>
     *
     * @param pCalls Value to which {@link #calls} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setCalls( Long pCalls ) {
      // Assign value to attribute
      calls = pCalls;
      return this;
    }

    /**
     * Method sets attribute {@link #totalRuntime}.<br/>
     *
     * @param pTotalRuntime Value to which {@link #totalRuntime} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setTotalRuntime( Long pTotalRuntime ) {
      // Assign value to attribute
      totalRuntime = pTotalRuntime;
      return this;
    }

    /**
     * Method creates a new instance of class ServiceInfo. The object will be initialized with the values of the
     * builder.
     *
     * @return ServiceInfo Created object. The method never returns null.
     */
    public ServiceInfo build( ) {
      return new ServiceInfo(this);
    }

    /**
     * Method creates a new validated instance of class ServiceInfo. The object will be initialized with the values of
     * the builder and validated afterwards.
     *
     * @return ServiceInfo Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public ServiceInfo buildValidated( ) throws ConstraintViolationException {
      ServiceInfo lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns association {@link #provider}.<br/>
   *
   * @return {@link ComponentInfo} Value to which {@link #provider} is set.
   */
  public ComponentInfo getProvider( ) {
    return provider;
  }

  /**
   * Method sets association {@link #provider}.<br/>
   *
   * @param pProvider Value to which {@link #provider} should be set.
   */
  public void setProvider( ComponentInfo pProvider ) {
    // pProvider must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pProvider, "pProvider");
    // Release already referenced object before setting a new association.
    if (provider != null) {
      provider.removeFromProvidedServiceInfos((ServiceInfo) this);
    }
    provider = pProvider;
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (pProvider.getProvidedServiceInfos().contains(this) == false) {
      pProvider.addToProvidedServiceInfos((ServiceInfo) this);
    }
  }

  /**
   * Method unsets {@link #provider}.
   */
  public final void unsetProvider( ) {
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    ComponentInfo lComponentInfo = provider;
    provider = null;
    if (lComponentInfo != null && lComponentInfo.getProvidedServiceInfos().contains(this) == true) {
      lComponentInfo.removeFromProvidedServiceInfos((ServiceInfo) this);
    }
  }

  /**
   * Method returns association {@link #serviceInterface}.<br/>
   *
   * @return {@link Class<???>} Value to which {@link #serviceInterface} is set.
   */
  public Class<?> getServiceInterface( ) {
    return serviceInterface;
  }

  /**
   * Method sets association {@link #serviceInterface}.<br/>
   *
   * @param pServiceInterface Value to which {@link #serviceInterface} should be set.
   */
  public void setServiceInterface( Class<?> pServiceInterface ) {
    // pServiceInterface must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pServiceInterface, "pServiceInterface");
    serviceInterface = pServiceInterface;
  }

  /**
   * Method unsets {@link #serviceInterface}.
   */
  public final void unsetServiceInterface( ) {
    serviceInterface = null;
  }

  /**
   * Method returns association {@link #currentState}.<br/>
   * Current state of the service. The state is
   *
   * @return {@link HealthStatus} Value to which {@link #currentState} is set.
   */
  public HealthStatus getCurrentState( ) {
    return currentState;
  }

  /**
   * Method sets association {@link #currentState}.<br/>
   * Current state of the service. The state is
   *
   * @param pCurrentState Value to which {@link #currentState} should be set.
   */
  public void setCurrentState( HealthStatus pCurrentState ) {
    // pCurrentState must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pCurrentState, "pCurrentState");
    currentState = pCurrentState;
  }

  /**
   * Method unsets {@link #currentState}.
   */
  public final void unsetCurrentState( ) {
    currentState = null;
  }

  /**
   * Method returns association {@link #methodInfos}.<br/>
   *
   * @return {@link Set<MethodInfo>} Value to which {@link #methodInfos} is set. The method never returns null and the
   * returned collection is unmodifiable.
   */
  public Set<MethodInfo> getMethodInfos( ) {
    // Return all MethodInfo objects as unmodifiable collection.
    return Collections.unmodifiableSet(methodInfos);
  }

  /**
   * Method adds the passed object to {@link #methodInfos}.
   *
   * @param pMethodInfos Object that should be added to {@link #methodInfos}. The parameter must not be null.
   */
  public void addToMethodInfos( MethodInfo pMethodInfos ) {
    // Check parameter "pMethodInfos" for invalid value null.
    Check.checkInvalidParameterNull(pMethodInfos, "pMethodInfos");
    // Since this is not a many-to-many association the association to which the passed object belongs, has to be
    // released.
    pMethodInfos.unsetServiceInfo();
    // Add passed object to collection of associated MethodInfo objects.
    methodInfos.add(pMethodInfos);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pMethodInfos.getServiceInfo()) == false) {
      pMethodInfos.setServiceInfo((ServiceInfo) this);
    }
  }

  /**
   * Method adds all passed objects to {@link #methodInfos}.
   *
   * @param pMethodInfos Collection with all objects that should be added to {@link #methodInfos}. The parameter must
   * not be null.
   */
  public void addToMethodInfos( Collection<MethodInfo> pMethodInfos ) {
    // Check parameter "pMethodInfos" for invalid value null.
    Check.checkInvalidParameterNull(pMethodInfos, "pMethodInfos");
    // Add all passed objects.
    for (MethodInfo lNextObject : pMethodInfos) {
      this.addToMethodInfos(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #methodInfos}.<br/>
   *
   * @param pMethodInfos Object that should be removed from {@link #methodInfos}. The parameter must not be null.
   */
  public void removeFromMethodInfos( MethodInfo pMethodInfos ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pMethodInfos, "pMethodInfos");
    // Remove passed object from collection of associated MethodInfo objects.
    methodInfos.remove(pMethodInfos);
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (this.equals(pMethodInfos.getServiceInfo()) == true) {
      pMethodInfos.unsetServiceInfo();
    }
  }

  /**
   * Method removes all objects from {@link #methodInfos}.
   */
  public void clearMethodInfos( ) {
    // Remove all objects from association "methodInfos".
    Collection<MethodInfo> lMethodInfos = new HashSet<MethodInfo>(methodInfos);
    Iterator<MethodInfo> lIterator = lMethodInfos.iterator();
    while (lIterator.hasNext()) {
      // As association is bidirectional we have to clear it in both directions.
      this.removeFromMethodInfos(lIterator.next());
    }
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   * Name of the Service.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the Service.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #servicePackage}.<br/>
   * Package of the Service.
   *
   * @return {@link String} Value to which {@link #servicePackage} is set.
   */
  public String getServicePackage( ) {
    return servicePackage;
  }

  /**
   * Method sets attribute {@link #servicePackage}.<br/>
   * Package of the Service.
   *
   * @param pServicePackage Value to which {@link #servicePackage} should be set.
   */
  public void setServicePackage( String pServicePackage ) {
    // Assign value to attribute
    servicePackage = pServicePackage;
  }

  /**
   * Method returns attribute {@link #calls}.<br/>
   * The amount of times the Service was called. Includes the calls of its Methods.
   *
   * @return {@link Long} Value to which {@link #calls} is set.
   */
  public Long getCalls( ) {
    return calls;
  }

  /**
   * Method sets attribute {@link #calls}.<br/>
   * The amount of times the Service was called. Includes the calls of its Methods.
   *
   * @param pCalls Value to which {@link #calls} should be set.
   */
  public void setCalls( Long pCalls ) {
    // Assign value to attribute
    calls = pCalls;
  }

  /**
   * Method returns attribute {@link #totalRuntime}.<br/>
   * The total runtime of the Service in nanoseconds. Includes the runtimes of its Methods.
   *
   * @return {@link Long} Value to which {@link #totalRuntime} is set.
   */
  public Long getTotalRuntime( ) {
    return totalRuntime;
  }

  /**
   * Method sets attribute {@link #totalRuntime}.<br/>
   * The total runtime of the Service in nanoseconds. Includes the runtimes of its Methods.
   *
   * @param pTotalRuntime Value to which {@link #totalRuntime} should be set.
   */
  public void setTotalRuntime( Long pTotalRuntime ) {
    // Assign value to attribute
    totalRuntime = pTotalRuntime;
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
    lBuilder.append("servicePackage: ");
    lBuilder.append(servicePackage);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("calls: ");
    lBuilder.append(calls);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("totalRuntime: ");
    lBuilder.append(totalRuntime);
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
   * @return {@link Builder} New builder that can be used to create new ServiceInfo objects. The method never returns
   * null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}