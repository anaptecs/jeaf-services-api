/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.scheduling;

import java.util.Calendar;

import com.anaptecs.jeaf.core.api.QueryObject;

/**
 * Class defines the query criterias for searching scheduled tasks. All the possible attributes will be linked by a
 * logical AND if they are set.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class ScheduledTaskQuery extends QueryObject {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "serviceClass".
   */
  public static final String SERVICECLASS = "serviceClass";

  /**
   * Constant for the name of attribute "executionIntervalBegin".
   */
  public static final String EXECUTIONINTERVALBEGIN = "executionIntervalBegin";

  /**
   * Constant for the name of attribute "executionIntervalEnd".
   */
  public static final String EXECUTIONINTERVALEND = "executionIntervalEnd";

  /**
   * Constant for the name of attribute "successful".
   */
  public static final String SUCCESSFUL = "successful";

  /**
   * Type of service that will be called when the task will be executed.
   */
  private Class<?> serviceClass;

  /**
   * Begin of the interval when the task will be executed the next time.
   */
  private Calendar executionIntervalBegin;

  /**
   * End of the interval when the task will be executed the next time.
   */
  private Calendar executionIntervalEnd;

  /**
   * Attribute defines whether only successful or failed task should be searched.
   */
  private boolean successful;

  /**
   * Initialize object. Nothing special to do.
   */
  public ScheduledTaskQuery( ) {
    // Nothing to do.
  }

  /**
   * Method returns attribute {@link #serviceClass}.<br/>
   * Type of service that will be called when the task will be executed.
   *
   * @return {@link Class<?>} Value to which {@link #serviceClass} is set.
   */
  public Class<?> getServiceClass( ) {
    return serviceClass;
  }

  /**
   * Method sets attribute {@link #serviceClass}.<br/>
   * Type of service that will be called when the task will be executed.
   *
   * @param pServiceClass Value to which {@link #serviceClass} should be set.
   */
  public void setServiceClass( Class<?> pServiceClass ) {
    // Assign value to attribute
    serviceClass = pServiceClass;
  }

  /**
   * Method returns attribute {@link #executionIntervalBegin}.<br/>
   * Begin of the interval when the task will be executed the next time.
   *
   * @return {@link Calendar} Value to which {@link #executionIntervalBegin} is set.
   */
  public Calendar getExecutionIntervalBegin( ) {
    return executionIntervalBegin;
  }

  /**
   * Method sets attribute {@link #executionIntervalBegin}.<br/>
   * Begin of the interval when the task will be executed the next time.
   *
   * @param pExecutionIntervalBegin Value to which {@link #executionIntervalBegin} should be set.
   */
  public void setExecutionIntervalBegin( Calendar pExecutionIntervalBegin ) {
    // Assign value to attribute
    executionIntervalBegin = pExecutionIntervalBegin;
  }

  /**
   * Method returns attribute {@link #executionIntervalEnd}.<br/>
   * End of the interval when the task will be executed the next time.
   *
   * @return {@link Calendar} Value to which {@link #executionIntervalEnd} is set.
   */
  public Calendar getExecutionIntervalEnd( ) {
    return executionIntervalEnd;
  }

  /**
   * Method sets attribute {@link #executionIntervalEnd}.<br/>
   * End of the interval when the task will be executed the next time.
   *
   * @param pExecutionIntervalEnd Value to which {@link #executionIntervalEnd} should be set.
   */
  public void setExecutionIntervalEnd( Calendar pExecutionIntervalEnd ) {
    // Assign value to attribute
    executionIntervalEnd = pExecutionIntervalEnd;
  }

  /**
   * Method returns attribute {@link #successful}.<br/>
   * Attribute defines whether only successful or failed task should be searched.
   *
   * @return boolean Value to which {@link #successful} is set.
   */
  @Deprecated
  public boolean getSuccessful( ) {
    return successful;
  }

  /**
   * Method returns attribute {@link #successful}.<br/>
   * Attribute defines whether only successful or failed task should be searched.
   *
   * @return boolean Value to which {@link #successful} is set.
   */
  public boolean isSuccessful( ) {
    return successful;
  }

  /**
   * Method sets attribute {@link #successful}.<br/>
   * Attribute defines whether only successful or failed task should be searched.
   *
   * @param pSuccessful Value to which {@link #successful} should be set.
   */
  public void setSuccessful( boolean pSuccessful ) {
    // Assign value to attribute
    successful = pSuccessful;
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
    lBuilder.append("serviceClass: ");
    lBuilder.append(serviceClass);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("executionIntervalBegin: ");
    lBuilder.append(executionIntervalBegin);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("executionIntervalEnd: ");
    lBuilder.append(executionIntervalEnd);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("successful: ");
    lBuilder.append(successful);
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