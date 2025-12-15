/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;

/**
 * This ServiceObject represents a ServiceProvider. It is used to store gathered informations from
 * {@link ServiceProvider} objects.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class ServiceProviderInfo implements ServiceObject {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "serviceProviderInterface".
   */
  public static final String SERVICEPROVIDERINTERFACE = "serviceProviderInterface";

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "basePackage".
   */
  public static final String BASEPACKAGE = "basePackage";

  private Class<?> serviceProviderInterface;

  /**
   * Name of the Service Provider.
   */
  private String name;

  /**
   * Package of the Service Provider.
   */
  private String basePackage;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected ServiceProviderInfo( ) {
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected ServiceProviderInfo( Builder pBuilder ) {
    // Ensure that builder is not null.
    Check.checkInvalidParameterNull(pBuilder, "pBuilder");
    // Read attribute values from builder.
    serviceProviderInterface = pBuilder.serviceProviderInterface;
    name = pBuilder.name;
    basePackage = pBuilder.basePackage;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new ServiceProviderInfo objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>ServiceProviderInfo</code>.
   */
  public static class Builder {
    private Class<?> serviceProviderInterface;

    /**
     * Name of the Service Provider.
     */
    private String name;

    /**
     * Package of the Service Provider.
     */
    private String basePackage;

    /**
     * Use {@link ServiceProviderInfo#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link ServiceProviderInfo#builder(ServiceProviderInfo)} instead of private constructor to create new
     * builder.
     */
    protected Builder( ServiceProviderInfo pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setServiceProviderInterface(pObject.serviceProviderInterface);
        this.setName(pObject.name);
        this.setBasePackage(pObject.basePackage);
      }
    }

    /**
     * Method sets association {@link #serviceProviderInterface}.<br/>
     *
     * @param pServiceProviderInterface Value to which {@link #serviceProviderInterface} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setServiceProviderInterface( Class<?> pServiceProviderInterface ) {
      serviceProviderInterface = pServiceProviderInterface;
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
     * Method creates a new instance of class ServiceProviderInfo. The object will be initialized with the values of the
     * builder.
     *
     * @return ServiceProviderInfo Created object. The method never returns null.
     */
    public ServiceProviderInfo build( ) {
      return new ServiceProviderInfo(this);
    }

    /**
     * Method creates a new validated instance of class ServiceProviderInfo. The object will be initialized with the
     * values of the builder and validated afterwards.
     *
     * @return ServiceProviderInfo Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public ServiceProviderInfo buildValidated( ) throws ConstraintViolationException {
      ServiceProviderInfo lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns association {@link #serviceProviderInterface}.<br/>
   *
   * @return {@link Class<???>} Value to which {@link #serviceProviderInterface} is set.
   */
  public Class<?> getServiceProviderInterface( ) {
    return serviceProviderInterface;
  }

  /**
   * Method sets association {@link #serviceProviderInterface}.<br/>
   *
   * @param pServiceProviderInterface Value to which {@link #serviceProviderInterface} should be set.
   */
  public void setServiceProviderInterface( Class<?> pServiceProviderInterface ) {
    // pServiceProviderInterface must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pServiceProviderInterface, "pServiceProviderInterface");
    serviceProviderInterface = pServiceProviderInterface;
  }

  /**
   * Method unsets {@link #serviceProviderInterface}.
   */
  public final void unsetServiceProviderInterface( ) {
    serviceProviderInterface = null;
  }

  /**
   * Method returns attribute {@link #name}.<br/>
   * Name of the Service Provider.
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   * Name of the Service Provider.
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #basePackage}.<br/>
   * Package of the Service Provider.
   *
   * @return {@link String} Value to which {@link #basePackage} is set.
   */
  public String getBasePackage( ) {
    return basePackage;
  }

  /**
   * Method sets attribute {@link #basePackage}.<br/>
   * Package of the Service Provider.
   *
   * @param pBasePackage Value to which {@link #basePackage} should be set.
   */
  public void setBasePackage( String pBasePackage ) {
    // Assign value to attribute
    basePackage = pBasePackage;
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
   * @return {@link Builder} New builder that can be used to create new ServiceProviderInfo objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}