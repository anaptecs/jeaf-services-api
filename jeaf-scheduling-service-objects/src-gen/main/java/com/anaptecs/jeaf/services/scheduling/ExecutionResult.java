/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.scheduling;

import java.util.Calendar;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

public class ExecutionResult implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "successful".
   */
  public static final String SUCCESSFUL = "successful";

  /**
   * Constant for the name of attribute "executionTime".
   */
  public static final String EXECUTIONTIME = "executionTime";

  /**
   * Constant for the name of attribute "errorMessage".
   */
  public static final String ERRORMESSAGE = "errorMessage";

  /**
   * Constant for the name of attribute "trigger".
   */
  public static final String TRIGGER = "trigger";

  /**
   * Constant for the name of attribute "exception".
   */
  public static final String EXCEPTION = "exception";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Attribute indicated whether the task was executed successful or not. True means successful.
   */
  private Boolean successful;

  private Calendar executionTime;

  private String errorMessage;

  /**
   * The attribute describes the reason that caused the task to be executed. The reference is never null.
   */
  private ExecutionTrigger trigger;

  /**
   * Exception which might be occurred during Task execution.
   */
  private Exception exception;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected ExecutionResult( ) {
    objectID = null;
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected ExecutionResult( Builder pBuilder ) {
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
    successful = pBuilder.successful;
    executionTime = pBuilder.executionTime;
    errorMessage = pBuilder.errorMessage;
    trigger = pBuilder.trigger;
    exception = pBuilder.exception;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new ExecutionResult objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>ExecutionResult</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Attribute indicated whether the task was executed successful or not. True means successful.
     */
    private Boolean successful;

    private Calendar executionTime;

    private String errorMessage;

    /**
     * The attribute describes the reason that caused the task to be executed. The reference is never null.
     */
    private ExecutionTrigger trigger;

    /**
     * Exception which might be occurred during Task execution.
     */
    private Exception exception;

    /**
     * Use {@link ExecutionResult#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link ExecutionResult#builder(ExecutionResult)} instead of private constructor to create new builder.
     */
    protected Builder( ExecutionResult pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setSuccessful(pObject.successful);
        this.setExecutionTime(pObject.executionTime);
        this.setErrorMessage(pObject.errorMessage);
        this.setTrigger(pObject.trigger);
        this.setException(pObject.exception);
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
     * Method sets attribute {@link #successful}.<br/>
     *
     * @param pSuccessful Value to which {@link #successful} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setSuccessful( Boolean pSuccessful ) {
      // Assign value to attribute
      successful = pSuccessful;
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
     * Method sets attribute {@link #errorMessage}.<br/>
     *
     * @param pErrorMessage Value to which {@link #errorMessage} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setErrorMessage( String pErrorMessage ) {
      // Assign value to attribute
      errorMessage = pErrorMessage;
      return this;
    }

    /**
     * Method sets association {@link #trigger}.<br/>
     *
     * @param pTrigger Value to which {@link #trigger} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setTrigger( ExecutionTrigger pTrigger ) {
      trigger = pTrigger;
      return this;
    }

    /**
     * Method sets attribute {@link #exception}.<br/>
     *
     * @param pException Value to which {@link #exception} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setException( Exception pException ) {
      // Assign value to attribute
      exception = pException;
      return this;
    }

    /**
     * Method creates a new instance of class ExecutionResult. The object will be initialized with the values of the
     * builder.
     *
     * @return ExecutionResult Created object. The method never returns null.
     */
    public ExecutionResult build( ) {
      return new ExecutionResult(this);
    }

    /**
     * Method creates a new validated instance of class ExecutionResult. The object will be initialized with the values
     * of the builder and validated afterwards.
     *
     * @return ExecutionResult Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public ExecutionResult buildValidated( ) throws ConstraintViolationException {
      ExecutionResult lObject = this.build();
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
   * Method returns attribute {@link #successful}.<br/>
   * Attribute indicated whether the task was executed successful or not. True means successful.
   *
   * @return {@link Boolean} Value to which {@link #successful} is set.
   */
  public Boolean getSuccessful( ) {
    return successful;
  }

  /**
   * Method sets attribute {@link #successful}.<br/>
   * Attribute indicated whether the task was executed successful or not. True means successful.
   *
   * @param pSuccessful Value to which {@link #successful} should be set.
   */
  public void setSuccessful( Boolean pSuccessful ) {
    // Assign value to attribute
    successful = pSuccessful;
  }

  /**
   * Method returns attribute {@link #executionTime}.<br/>
   *
   * @return {@link Calendar} Value to which {@link #executionTime} is set.
   */
  public Calendar getExecutionTime( ) {
    return executionTime;
  }

  /**
   * Method sets attribute {@link #executionTime}.<br/>
   *
   * @param pExecutionTime Value to which {@link #executionTime} should be set.
   */
  public void setExecutionTime( Calendar pExecutionTime ) {
    // Assign value to attribute
    executionTime = pExecutionTime;
  }

  /**
   * Method returns attribute {@link #errorMessage}.<br/>
   *
   * @return {@link String} Value to which {@link #errorMessage} is set.
   */
  public String getErrorMessage( ) {
    return errorMessage;
  }

  /**
   * Method sets attribute {@link #errorMessage}.<br/>
   *
   * @param pErrorMessage Value to which {@link #errorMessage} should be set.
   */
  public void setErrorMessage( String pErrorMessage ) {
    // Assign value to attribute
    errorMessage = pErrorMessage;
  }

  /**
   * Method returns association {@link #trigger}.<br/>
   * The attribute describes the reason that caused the task to be executed. The reference is never null.
   *
   * @return {@link ExecutionTrigger} Value to which {@link #trigger} is set.
   */
  public ExecutionTrigger getTrigger( ) {
    return trigger;
  }

  /**
   * Method sets association {@link #trigger}.<br/>
   * The attribute describes the reason that caused the task to be executed. The reference is never null.
   *
   * @param pTrigger Value to which {@link #trigger} should be set.
   */
  public void setTrigger( ExecutionTrigger pTrigger ) {
    // pTrigger must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pTrigger, "pTrigger");
    trigger = pTrigger;
  }

  /**
   * Method unsets {@link #trigger}.
   */
  public final void unsetTrigger( ) {
    trigger = null;
  }

  /**
   * Method returns attribute {@link #exception}.<br/>
   * Exception which might be occurred during Task execution.
   *
   * @return {@link Exception} Value to which {@link #exception} is set.
   */
  public Exception getException( ) {
    return exception;
  }

  /**
   * Method sets attribute {@link #exception}.<br/>
   * Exception which might be occurred during Task execution.
   *
   * @param pException Value to which {@link #exception} should be set.
   */
  public void setException( Exception pException ) {
    // Assign value to attribute
    exception = pException;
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
    lBuilder.append("successful: ");
    lBuilder.append(successful);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("executionTime: ");
    lBuilder.append(executionTime);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("errorMessage: ");
    lBuilder.append(errorMessage);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("exception: ");
    lBuilder.append(exception);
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
   * @return {@link Builder} New builder that can be used to create new ExecutionResult objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}