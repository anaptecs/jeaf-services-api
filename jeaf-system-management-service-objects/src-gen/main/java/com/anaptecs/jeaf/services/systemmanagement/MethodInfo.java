/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import java.lang.reflect.Method;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;

/**
 * This ServiceObject represents a Method. It is used to store gathered informations from {@link Method} objects.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class MethodInfo implements ServiceObject {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "serviceInfo".
   */
  public static final String SERVICEINFO = "serviceInfo";

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "parameters".
   */
  public static final String PARAMETERS = "parameters";

  /**
   * Constant for the name of attribute "targetMethod".
   */
  public static final String TARGETMETHOD = "targetMethod";

  /**
   * Constant for the name of attribute "calls".
   */
  public static final String CALLS = "calls";

  /**
   * Constant for the name of attribute "totalRuntime".
   */
  public static final String TOTALRUNTIME = "totalRuntime";

  /**
   * Constant for the name of attribute "averageRuntime".
   */
  public static final String AVERAGERUNTIME = "averageRuntime";

  private ServiceInfo serviceInfo;

  /**
   * Name of the Method.
   */
  private String name;

  /**
   * Parameters of the Method.
   */
  private String parameters;

  private Method targetMethod;

  /**
   * The amount of times the Method was called.
   */
  private Long calls;

  /**
   * The total runtime of the Method in nanoseconds.
   */
  private Long totalRuntime;

  /**
   * The average runtime of the Method in nanoseconds.
   */
  private Long averageRuntime;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected MethodInfo( ) {
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected MethodInfo( Builder pBuilder ) {
    // Ensure that builder is not null.
    Check.checkInvalidParameterNull(pBuilder, "pBuilder");
    // Read attribute values from builder.
    serviceInfo = pBuilder.serviceInfo;
    if (serviceInfo != null) {
      // As association is bidirectional we also have to set it in the other direction.
      serviceInfo.addToMethodInfos((MethodInfo) this);
    }
    name = pBuilder.name;
    parameters = pBuilder.parameters;
    targetMethod = pBuilder.targetMethod;
    calls = pBuilder.calls;
    totalRuntime = pBuilder.totalRuntime;
    averageRuntime = pBuilder.averageRuntime;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new MethodInfo objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>MethodInfo</code>.
   */
  public static class Builder {
    private ServiceInfo serviceInfo;

    /**
     * Name of the Method.
     */
    private String name;

    /**
     * Parameters of the Method.
     */
    private String parameters;

    private Method targetMethod;

    /**
     * The amount of times the Method was called.
     */
    private Long calls;

    /**
     * The total runtime of the Method in nanoseconds.
     */
    private Long totalRuntime;

    /**
     * The average runtime of the Method in nanoseconds.
     */
    private Long averageRuntime;

    /**
     * Use {@link MethodInfo#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link MethodInfo#builder(MethodInfo)} instead of private constructor to create new builder.
     */
    protected Builder( MethodInfo pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setServiceInfo(pObject.serviceInfo);
        this.setName(pObject.name);
        this.setParameters(pObject.parameters);
        this.setTargetMethod(pObject.targetMethod);
        this.setCalls(pObject.calls);
        this.setTotalRuntime(pObject.totalRuntime);
        this.setAverageRuntime(pObject.averageRuntime);
      }
    }

    /**
     * Method sets association {@link #serviceInfo}.<br/>
     *
     * @param pServiceInfo Value to which {@link #serviceInfo} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setServiceInfo( ServiceInfo pServiceInfo ) {
      serviceInfo = pServiceInfo;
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
     * Method sets attribute {@link #parameters}.<br/>
     *
     * @param pParameters Value to which {@link #parameters} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setParameters( String pParameters ) {
      // Assign value to attribute
      parameters = pParameters;
      return this;
    }

    /**
     * Method sets association {@link #targetMethod}.<br/>
     *
     * @param pTargetMethod Value to which {@link #targetMethod} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setTargetMethod( Method pTargetMethod ) {
      targetMethod = pTargetMethod;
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
     * Method sets attribute {@link #averageRuntime}.<br/>
     *
     * @param pAverageRuntime Value to which {@link #averageRuntime} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAverageRuntime( Long pAverageRuntime ) {
      // Assign value to attribute
      averageRuntime = pAverageRuntime;
      return this;
    }

    /**
     * Method creates a new instance of class MethodInfo. The object will be initialized with the values of the builder.
     *
     * @return MethodInfo Created object. The method never returns null.
     */
    public MethodInfo build( ) {
      return new MethodInfo(this);
    }

    /**
     * Method creates a new validated instance of class MethodInfo. The object will be initialized with the values of
     * the builder and validated afterwards.
     *
     * @return MethodInfo Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public MethodInfo buildValidated( ) throws ConstraintViolationException {
      MethodInfo lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns association {@link #serviceInfo}.<br/>
   *
   * @return {@link ServiceInfo} Value to which {@link #serviceInfo} is set.
   */
  public ServiceInfo getServiceInfo( ) {
    return serviceInfo;
  }

  /**
   * Method sets association {@link #serviceInfo}.<br/>
   *
   * @param pServiceInfo Value to which {@link #serviceInfo} should be set.
   */
  public void setServiceInfo( ServiceInfo pServiceInfo ) {
    // pServiceInfo must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pServiceInfo, "pServiceInfo");
    // Release already referenced object before setting a new association.
    if (serviceInfo != null) {
      serviceInfo.removeFromMethodInfos((MethodInfo) this);
    }
    serviceInfo = pServiceInfo;
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    if (pServiceInfo.getMethodInfos().contains(this) == false) {
      pServiceInfo.addToMethodInfos((MethodInfo) this);
    }
  }

  /**
   * Method unsets {@link #serviceInfo}.
   */
  public final void unsetServiceInfo( ) {
    // The association is set in both directions because within the UML model it is defined to be bidirectional.
    // In case that one side will be removed from the association the other side will also be removed.
    ServiceInfo lServiceInfo = serviceInfo;
    serviceInfo = null;
    if (lServiceInfo != null && lServiceInfo.getMethodInfos().contains(this) == true) {
      lServiceInfo.removeFromMethodInfos((MethodInfo) this);
    }
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   * Name of the Method.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the Method.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #parameters}.<br/>
   * Parameters of the Method.
   *
   * @return {@link String} Value to which {@link #parameters} is set.
   */
  public String getParameters( ) {
    return parameters;
  }

  /**
   * Method sets attribute {@link #parameters}.<br/>
   * Parameters of the Method.
   *
   * @param pParameters Value to which {@link #parameters} should be set.
   */
  public void setParameters( String pParameters ) {
    // Assign value to attribute
    parameters = pParameters;
  }

  /**
   * Method returns association {@link #targetMethod}.<br/>
   *
   * @return {@link Method} Value to which {@link #targetMethod} is set.
   */
  public Method getTargetMethod( ) {
    return targetMethod;
  }

  /**
   * Method sets association {@link #targetMethod}.<br/>
   *
   * @param pTargetMethod Value to which {@link #targetMethod} should be set.
   */
  public void setTargetMethod( Method pTargetMethod ) {
    // pTargetMethod must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pTargetMethod, "pTargetMethod");
    targetMethod = pTargetMethod;
  }

  /**
   * Method unsets {@link #targetMethod}.
   */
  public final void unsetTargetMethod( ) {
    targetMethod = null;
  }

  /**
   * Method returns attribute {@link #calls}.<br/>
   * The amount of times the Method was called.
   *
   * @return {@link Long} Value to which {@link #calls} is set.
   */
  public Long getCalls( ) {
    return calls;
  }

  /**
   * Method sets attribute {@link #calls}.<br/>
   * The amount of times the Method was called.
   *
   * @param pCalls Value to which {@link #calls} should be set.
   */
  public void setCalls( Long pCalls ) {
    // Assign value to attribute
    calls = pCalls;
  }

  /**
   * Method returns attribute {@link #totalRuntime}.<br/>
   * The total runtime of the Method in nanoseconds.
   *
   * @return {@link Long} Value to which {@link #totalRuntime} is set.
   */
  public Long getTotalRuntime( ) {
    return totalRuntime;
  }

  /**
   * Method sets attribute {@link #totalRuntime}.<br/>
   * The total runtime of the Method in nanoseconds.
   *
   * @param pTotalRuntime Value to which {@link #totalRuntime} should be set.
   */
  public void setTotalRuntime( Long pTotalRuntime ) {
    // Assign value to attribute
    totalRuntime = pTotalRuntime;
  }

  /**
   * Method returns attribute {@link #averageRuntime}.<br/>
   * The average runtime of the Method in nanoseconds.
   *
   * @return {@link Long} Value to which {@link #averageRuntime} is set.
   */
  public Long getAverageRuntime( ) {
    return averageRuntime;
  }

  /**
   * Method sets attribute {@link #averageRuntime}.<br/>
   * The average runtime of the Method in nanoseconds.
   *
   * @param pAverageRuntime Value to which {@link #averageRuntime} should be set.
   */
  public void setAverageRuntime( Long pAverageRuntime ) {
    // Assign value to attribute
    averageRuntime = pAverageRuntime;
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
    lBuilder.append("parameters: ");
    lBuilder.append(parameters);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("calls: ");
    lBuilder.append(calls);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("totalRuntime: ");
    lBuilder.append(totalRuntime);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("averageRuntime: ");
    lBuilder.append(averageRuntime);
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
   * @return {@link Builder} New builder that can be used to create new MethodInfo objects. The method never returns
   * null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}