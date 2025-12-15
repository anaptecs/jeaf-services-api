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
 * Class describes a periodic execution strategy. The execution period can be defined in seconds. This means that a task
 * will be executed every x seconds begin from the defined start time.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class PeriodicExecution extends ExecutionStrategy {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "initialStart".
   */
  public static final String INITIALSTART = "initialStart";

  /**
   * Constant for the name of attribute "endTime".
   */
  public static final String ENDTIME = "endTime";

  /**
   * Constant for the name of attribute "period".
   */
  public static final String PERIOD = "period";

  /**
   * Timestamp when the task should be executed the first time. The attribute may be null. This means that the task
   * should be started immediately.
   */
  private Calendar initialStart;

  /**
   * Timestamp until when the task should be executed. The attribute may be null which means that the task should run
   * for ever.
   */
  private Calendar endTime;

  /**
   * Period within which the task should be executed again. The period will be defined in seconds.
   */
  private Integer period;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected PeriodicExecution( ) {
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected PeriodicExecution( Builder pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    initialStart = pBuilder.initialStart;
    endTime = pBuilder.endTime;
    period = pBuilder.period;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new PeriodicExecution objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>PeriodicExecution</code>.
   */
  public static class Builder extends ExecutionStrategy.Builder {
    /**
     * Timestamp when the task should be executed the first time. The attribute may be null. This means that the task
     * should be started immediately.
     */
    private Calendar initialStart;

    /**
     * Timestamp until when the task should be executed. The attribute may be null which means that the task should run
     * for ever.
     */
    private Calendar endTime;

    /**
     * Period within which the task should be executed again. The period will be defined in seconds.
     */
    private Integer period;

    /**
     * Use {@link PeriodicExecution#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
      super();
    }

    /**
     * Use {@link PeriodicExecution#builder(PeriodicExecution)} instead of private constructor to create new builder.
     */
    protected Builder( PeriodicExecution pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setInitialStart(pObject.initialStart);
        this.setEndTime(pObject.endTime);
        this.setPeriod(pObject.period);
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
     * Method sets attribute {@link #initialStart}.<br/>
     *
     * @param pInitialStart Value to which {@link #initialStart} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setInitialStart( Calendar pInitialStart ) {
      // Assign value to attribute
      initialStart = pInitialStart;
      return this;
    }

    /**
     * Method sets attribute {@link #endTime}.<br/>
     *
     * @param pEndTime Value to which {@link #endTime} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setEndTime( Calendar pEndTime ) {
      // Assign value to attribute
      endTime = pEndTime;
      return this;
    }

    /**
     * Method sets attribute {@link #period}.<br/>
     *
     * @param pPeriod Value to which {@link #period} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setPeriod( Integer pPeriod ) {
      // Assign value to attribute
      period = pPeriod;
      return this;
    }

    /**
     * Method creates a new instance of class PeriodicExecution. The object will be initialized with the values of the
     * builder.
     *
     * @return PeriodicExecution Created object. The method never returns null.
     */
    public PeriodicExecution build( ) {
      return new PeriodicExecution(this);
    }

    /**
     * Method creates a new validated instance of class PeriodicExecution. The object will be initialized with the
     * values of the builder and validated afterwards.
     *
     * @return PeriodicExecution Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public PeriodicExecution buildValidated( ) throws ConstraintViolationException {
      PeriodicExecution lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns attribute {@link #initialStart}.<br/>
   * Timestamp when the task should be executed the first time. The attribute may be null. This means that the task
   * should be started immediately.
   *
   * @return {@link Calendar} Value to which {@link #initialStart} is set.
   */
  public Calendar getInitialStart( ) {
    return initialStart;
  }

  /**
   * Method sets attribute {@link #initialStart}.<br/>
   * Timestamp when the task should be executed the first time. The attribute may be null. This means that the task
   * should be started immediately.
   *
   * @param pInitialStart Value to which {@link #initialStart} should be set.
   */
  public void setInitialStart( Calendar pInitialStart ) {
    // Assign value to attribute
    initialStart = pInitialStart;
  }

  /**
   * Method returns attribute {@link #endTime}.<br/>
   * Timestamp until when the task should be executed. The attribute may be null which means that the task should run
   * for ever.
   *
   * @return {@link Calendar} Value to which {@link #endTime} is set.
   */
  public Calendar getEndTime( ) {
    return endTime;
  }

  /**
   * Method sets attribute {@link #endTime}.<br/>
   * Timestamp until when the task should be executed. The attribute may be null which means that the task should run
   * for ever.
   *
   * @param pEndTime Value to which {@link #endTime} should be set.
   */
  public void setEndTime( Calendar pEndTime ) {
    // Assign value to attribute
    endTime = pEndTime;
  }

  /**
   * Method returns attribute {@link #period}.<br/>
   * Period within which the task should be executed again. The period will be defined in seconds.
   *
   * @return {@link Integer} Value to which {@link #period} is set.
   */
  public Integer getPeriod( ) {
    return period;
  }

  /**
   * Method sets attribute {@link #period}.<br/>
   * Period within which the task should be executed again. The period will be defined in seconds.
   *
   * @param pPeriod Value to which {@link #period} should be set.
   */
  public void setPeriod( Integer pPeriod ) {
    // Assign value to attribute
    period = pPeriod;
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
    lBuilder.append("initialStart: ");
    lBuilder.append(initialStart);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("endTime: ");
    lBuilder.append(endTime);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("period: ");
    lBuilder.append(period);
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
   * @return {@link Builder} New builder that can be used to create new PeriodicExecution objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}