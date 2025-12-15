/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.scheduling;

import java.util.Calendar;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * Class describes the one time execution of a task. This means that the task will be executed only once at the defined
 * time.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class OneTimeExecution extends ExecutionStrategy {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "executionTime".
   */
  public static final String EXECUTIONTIME = "executionTime";

  /**
   * Timestamp defining when the task should be executed.
   */
  private Calendar executionTime;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected OneTimeExecution( ) {
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected OneTimeExecution( Builder pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    executionTime = pBuilder.executionTime;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new OneTimeExecution objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>OneTimeExecution</code>.
   */
  public static class Builder extends ExecutionStrategy.Builder {
    /**
     * Timestamp defining when the task should be executed.
     */
    private Calendar executionTime;

    /**
     * Use {@link OneTimeExecution#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
      super();
    }

    /**
     * Use {@link OneTimeExecution#builder(OneTimeExecution)} instead of private constructor to create new builder.
     */
    protected Builder( OneTimeExecution pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setExecutionTime(pObject.executionTime);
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
     * Method sets attribute {@link #executionTime}.<br/>
     *
     * @param pExecutionTime Value to which {@link #executionTime} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setExecutionTime( Calendar pExecutionTime ) {
      // Assign value to attribute
      executionTime = pExecutionTime;
      return this;
    }

    /**
     * Method creates a new instance of class OneTimeExecution. The object will be initialized with the values of the
     * builder.
     *
     * @return OneTimeExecution Created object. The method never returns null.
     */
    public OneTimeExecution build( ) {
      return new OneTimeExecution(this);
    }

    /**
     * Method creates a new validated instance of class OneTimeExecution. The object will be initialized with the values
     * of the builder and validated afterwards.
     *
     * @return OneTimeExecution Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public OneTimeExecution buildValidated( ) throws ConstraintViolationException {
      OneTimeExecution lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns attribute {@link #executionTime}.<br/>
   * Timestamp defining when the task should be executed.
   *
   * @return {@link Calendar} Value to which {@link #executionTime} is set.
   */
  public Calendar getExecutionTime( ) {
    return executionTime;
  }

  /**
   * Method sets attribute {@link #executionTime}.<br/>
   * Timestamp defining when the task should be executed.
   *
   * @param pExecutionTime Value to which {@link #executionTime} should be set.
   */
  public void setExecutionTime( Calendar pExecutionTime ) {
    // Assign value to attribute
    executionTime = pExecutionTime;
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
    lBuilder.append("executionTime: ");
    lBuilder.append(executionTime);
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
   * @return {@link Builder} New builder that can be used to create new OneTimeExecution objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}