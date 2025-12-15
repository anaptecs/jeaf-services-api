/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.scheduling;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * Class describes a task that will be executed at a defined point of time. The exact scheduling behavior can be set
 * using a execution strategy. JEAF's Scheduling mechanism supports different scheduling strategies such as periodic
 * scheduling e.g.<br/>
 * *
 * </p>
 * <ul>
 * <li>When a scheduled task is executed it will call the service that is defined for the task. Therefore the service
 * that should be called has to extend the interface ScheduleableService.</li>
 * </ul>
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class ScheduledTask implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "serviceClass".
   */
  public static final String SERVICECLASS = "serviceClass";

  /**
   * Constant for the name of attribute "description".
   */
  public static final String DESCRIPTION = "description";

  /**
   * Constant for the name of attribute "executionStrategy".
   */
  public static final String EXECUTIONSTRATEGY = "executionStrategy";

  /**
   * Constant for the name of attribute "nextExecution".
   */
  public static final String NEXTEXECUTION = "nextExecution";

  /**
   * Constant for the name of attribute "additionInfo".
   */
  public static final String ADDITIONINFO = "additionInfo";

  /**
   * Constant for the name of attribute "lastExecution".
   */
  public static final String LASTEXECUTION = "lastExecution";

  /**
   * Constant for the name of attribute "userID".
   */
  public static final String USERID = "userID";

  /**
   * Constant for the name of attribute "executionResults".
   */
  public static final String EXECUTIONRESULTS = "executionResults";

  /**
   * Constant for the name of attribute "currentState".
   */
  public static final String CURRENTSTATE = "currentState";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  /**
   * Class object of the service that should be called when the task is executed. The class has to extend the interface
   * ScheduleableService. The attribute is required.
   */
  private Class<?> serviceClass;

  /**
   * Description of the task. The attribute is optional.
   */
  private String description;

  private ExecutionStrategy executionStrategy;

  /**
   * Timestamp describes when the task will be executed the next time. This attribute will be filled by the Scheduling
   * Service depending on the defined execution strategy. The attribute will be null if the task will not be run again.
   */
  private Calendar nextExecution;

  /**
   * List contains additional information that may be useful for the scheduled service to do the right things when
   * triggered. The information are optional and will be passed to the executed service. In order to provide a flexible
   * mechanism to pass objects the called service. All SchedulingInfo objects will be stored by the Scheduling Service
   * as serialized objects within the database. This allows that there are task specific subclasses.
   */
  private SchedulingInfo additionInfo;

  /**
   * Timestamp describes when the task was executed the last time. The attribute will be null if the task was not
   * executed yet. The attribute will be set by the Scheduling Service.
   */
  private Calendar lastExecution;

  /**
   * User-ID of the user who created the task. The attribute will be set by the Scheduling Service and will not be null
   * after the task was created.
   */
  private String userID;

  /**
   * Set contains the results of all executions of the task (manual and time based executions). The set is sorted by the
   * execution time where the result of the last execution is the first. The set is managed by the Scheduling Service.
   */
  private Collection<ExecutionResult> executionResults;

  /**
   * State of the task the reference is never null and will be set by the Scheduling Service.
   */
  private TaskState currentState;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected ScheduledTask( ) {
    objectID = null;
    executionResults = new ArrayList<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected ScheduledTask( Builder pBuilder ) {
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
    serviceClass = pBuilder.serviceClass;
    description = pBuilder.description;
    executionStrategy = pBuilder.executionStrategy;
    nextExecution = pBuilder.nextExecution;
    additionInfo = pBuilder.additionInfo;
    lastExecution = pBuilder.lastExecution;
    userID = pBuilder.userID;
    executionResults = (pBuilder.executionResults == null) ? new ArrayList<>() : pBuilder.executionResults;
    currentState = pBuilder.currentState;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new ScheduledTask objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>ScheduledTask</code>.
   */
  public static class Builder {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    /**
     * Class object of the service that should be called when the task is executed. The class has to extend the
     * interface ScheduleableService. The attribute is required.
     */
    private Class<?> serviceClass;

    /**
     * Description of the task. The attribute is optional.
     */
    private String description;

    private ExecutionStrategy executionStrategy;

    /**
     * Timestamp describes when the task will be executed the next time. This attribute will be filled by the Scheduling
     * Service depending on the defined execution strategy. The attribute will be null if the task will not be run
     * again.
     */
    private Calendar nextExecution;

    /**
     * List contains additional information that may be useful for the scheduled service to do the right things when
     * triggered. The information are optional and will be passed to the executed service. In order to provide a
     * flexible mechanism to pass objects the called service. All SchedulingInfo objects will be stored by the
     * Scheduling Service as serialized objects within the database. This allows that there are task specific
     * subclasses.
     */
    private SchedulingInfo additionInfo;

    /**
     * Timestamp describes when the task was executed the last time. The attribute will be null if the task was not
     * executed yet. The attribute will be set by the Scheduling Service.
     */
    private Calendar lastExecution;

    /**
     * User-ID of the user who created the task. The attribute will be set by the Scheduling Service and will not be
     * null after the task was created.
     */
    private String userID;

    /**
     * Set contains the results of all executions of the task (manual and time based executions). The set is sorted by
     * the execution time where the result of the last execution is the first. The set is managed by the Scheduling
     * Service.
     */
    private Collection<ExecutionResult> executionResults;

    /**
     * State of the task the reference is never null and will be set by the Scheduling Service.
     */
    private TaskState currentState;

    /**
     * Use {@link ScheduledTask#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link ScheduledTask#builder(ScheduledTask)} instead of private constructor to create new builder.
     */
    protected Builder( ScheduledTask pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setServiceClass(pObject.serviceClass);
        this.setDescription(pObject.description);
        this.setExecutionStrategy(pObject.executionStrategy);
        this.setNextExecution(pObject.nextExecution);
        this.setAdditionInfo(pObject.additionInfo);
        this.setLastExecution(pObject.lastExecution);
        this.setUserID(pObject.userID);
        this.setExecutionResults(pObject.executionResults);
        this.setCurrentState(pObject.currentState);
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
     * Method sets attribute {@link #serviceClass}.<br/>
     *
     * @param pServiceClass Value to which {@link #serviceClass} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setServiceClass( Class<?> pServiceClass ) {
      // Assign value to attribute
      serviceClass = pServiceClass;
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
     * Method sets association {@link #executionStrategy}.<br/>
     *
     * @param pExecutionStrategy Value to which {@link #executionStrategy} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setExecutionStrategy( ExecutionStrategy pExecutionStrategy ) {
      executionStrategy = pExecutionStrategy;
      return this;
    }

    /**
     * Method sets attribute {@link #nextExecution}.<br/>
     *
     * @param pNextExecution Value to which {@link #nextExecution} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setNextExecution( Calendar pNextExecution ) {
      // Assign value to attribute
      nextExecution = pNextExecution;
      return this;
    }

    /**
     * Method sets association {@link #additionInfo}.<br/>
     *
     * @param pAdditionInfo Value to which {@link #additionInfo} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAdditionInfo( SchedulingInfo pAdditionInfo ) {
      additionInfo = pAdditionInfo;
      return this;
    }

    /**
     * Method sets attribute {@link #lastExecution}.<br/>
     *
     * @param pLastExecution Value to which {@link #lastExecution} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setLastExecution( Calendar pLastExecution ) {
      // Assign value to attribute
      lastExecution = pLastExecution;
      return this;
    }

    /**
     * Method sets attribute {@link #userID}.<br/>
     *
     * @param pUserID Value to which {@link #userID} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setUserID( String pUserID ) {
      // Assign value to attribute
      userID = pUserID;
      return this;
    }

    /**
     * Method sets association {@link #executionResults}.<br/>
     *
     * @param pExecutionResults Collection to which {@link #executionResults} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setExecutionResults( Collection<ExecutionResult> pExecutionResults ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pExecutionResults != null) {
        executionResults = new ArrayList<ExecutionResult>(pExecutionResults);
      }
      else {
        executionResults = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #executionResults}.<br/>
     *
     * @param pExecutionResults Array of objects that should be added to {@link #executionResults}. The parameter may be
     * null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToExecutionResults( ExecutionResult... pExecutionResults ) {
      if (pExecutionResults != null) {
        if (executionResults == null) {
          executionResults = new ArrayList<ExecutionResult>();
        }
        executionResults.addAll(Arrays.asList(pExecutionResults));
      }
      return this;
    }

    /**
     * Method sets association {@link #currentState}.<br/>
     *
     * @param pCurrentState Value to which {@link #currentState} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setCurrentState( TaskState pCurrentState ) {
      currentState = pCurrentState;
      return this;
    }

    /**
     * Method creates a new instance of class ScheduledTask. The object will be initialized with the values of the
     * builder.
     *
     * @return ScheduledTask Created object. The method never returns null.
     */
    public ScheduledTask build( ) {
      return new ScheduledTask(this);
    }

    /**
     * Method creates a new validated instance of class ScheduledTask. The object will be initialized with the values of
     * the builder and validated afterwards.
     *
     * @return ScheduledTask Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public ScheduledTask buildValidated( ) throws ConstraintViolationException {
      ScheduledTask lObject = this.build();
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
   * Method returns attribute {@link #serviceClass}.<br/>
   * Class object of the service that should be called when the task is executed. The class has to extend the interface
   * ScheduleableService. The attribute is required.
   *
   * @return {@link Class<?>} Value to which {@link #serviceClass} is set.
   */
  public Class<?> getServiceClass( ) {
    return serviceClass;
  }

  /**
   * Method sets attribute {@link #serviceClass}.<br/>
   * Class object of the service that should be called when the task is executed. The class has to extend the interface
   * ScheduleableService. The attribute is required.
   *
   * @param pServiceClass Value to which {@link #serviceClass} should be set.
   */
  public void setServiceClass( Class<?> pServiceClass ) {
    // Assign value to attribute
    serviceClass = pServiceClass;
  }

  /**
   * Method returns attribute {@link #description}.<br/>
   * Description of the task. The attribute is optional.
   *
   * @return {@link String} Value to which {@link #description} is set.
   */
  public String getDescription( ) {
    return description;
  }

  /**
   * Method sets attribute {@link #description}.<br/>
   * Description of the task. The attribute is optional.
   *
   * @param pDescription Value to which {@link #description} should be set.
   */
  public void setDescription( String pDescription ) {
    // Assign value to attribute
    description = pDescription;
  }

  /**
   * Method returns association {@link #executionStrategy}.<br/>
   *
   * @return {@link ExecutionStrategy} Value to which {@link #executionStrategy} is set.
   */
  public ExecutionStrategy getExecutionStrategy( ) {
    return executionStrategy;
  }

  /**
   * Method sets association {@link #executionStrategy}.<br/>
   *
   * @param pExecutionStrategy Value to which {@link #executionStrategy} should be set.
   */
  public void setExecutionStrategy( ExecutionStrategy pExecutionStrategy ) {
    // pExecutionStrategy must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pExecutionStrategy, "pExecutionStrategy");
    executionStrategy = pExecutionStrategy;
  }

  /**
   * Method unsets {@link #executionStrategy}.
   */
  public final void unsetExecutionStrategy( ) {
    executionStrategy = null;
  }

  /**
   * Method returns attribute {@link #nextExecution}.<br/>
   * Timestamp describes when the task will be executed the next time. This attribute will be filled by the Scheduling
   * Service depending on the defined execution strategy. The attribute will be null if the task will not be run again.
   *
   * @return {@link Calendar} Value to which {@link #nextExecution} is set.
   */
  public Calendar getNextExecution( ) {
    return nextExecution;
  }

  /**
   * Method sets attribute {@link #nextExecution}.<br/>
   * Timestamp describes when the task will be executed the next time. This attribute will be filled by the Scheduling
   * Service depending on the defined execution strategy. The attribute will be null if the task will not be run again.
   *
   * @param pNextExecution Value to which {@link #nextExecution} should be set.
   */
  public void setNextExecution( Calendar pNextExecution ) {
    // Assign value to attribute
    nextExecution = pNextExecution;
  }

  /**
   * Method returns association {@link #additionInfo}.<br/>
   * List contains additional information that may be useful for the scheduled service to do the right things when
   * triggered. The information are optional and will be passed to the executed service. In order to provide a flexible
   * mechanism to pass objects the called service. All SchedulingInfo objects will be stored by the Scheduling Service
   * as serialized objects within the database. This allows that there are task specific subclasses.
   *
   * @return {@link SchedulingInfo} Value to which {@link #additionInfo} is set.
   */
  public SchedulingInfo getAdditionInfo( ) {
    return additionInfo;
  }

  /**
   * Method sets association {@link #additionInfo}.<br/>
   * List contains additional information that may be useful for the scheduled service to do the right things when
   * triggered. The information are optional and will be passed to the executed service. In order to provide a flexible
   * mechanism to pass objects the called service. All SchedulingInfo objects will be stored by the Scheduling Service
   * as serialized objects within the database. This allows that there are task specific subclasses.
   *
   * @param pAdditionInfo Value to which {@link #additionInfo} should be set.
   */
  public void setAdditionInfo( SchedulingInfo pAdditionInfo ) {
    // pAdditionInfo must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pAdditionInfo, "pAdditionInfo");
    additionInfo = pAdditionInfo;
  }

  /**
   * Method unsets {@link #additionInfo}.
   */
  public final void unsetAdditionInfo( ) {
    additionInfo = null;
  }

  /**
   * Method returns attribute {@link #lastExecution}.<br/>
   * Timestamp describes when the task was executed the last time. The attribute will be null if the task was not
   * executed yet. The attribute will be set by the Scheduling Service.
   *
   * @return {@link Calendar} Value to which {@link #lastExecution} is set.
   */
  public Calendar getLastExecution( ) {
    return lastExecution;
  }

  /**
   * Method sets attribute {@link #lastExecution}.<br/>
   * Timestamp describes when the task was executed the last time. The attribute will be null if the task was not
   * executed yet. The attribute will be set by the Scheduling Service.
   *
   * @param pLastExecution Value to which {@link #lastExecution} should be set.
   */
  public void setLastExecution( Calendar pLastExecution ) {
    // Assign value to attribute
    lastExecution = pLastExecution;
  }

  /**
   * Method returns attribute {@link #userID}.<br/>
   * User-ID of the user who created the task. The attribute will be set by the Scheduling Service and will not be null
   * after the task was created.
   *
   * @return {@link String} Value to which {@link #userID} is set.
   */
  public String getUserID( ) {
    return userID;
  }

  /**
   * Method sets attribute {@link #userID}.<br/>
   * User-ID of the user who created the task. The attribute will be set by the Scheduling Service and will not be null
   * after the task was created.
   *
   * @param pUserID Value to which {@link #userID} should be set.
   */
  public void setUserID( String pUserID ) {
    // Assign value to attribute
    userID = pUserID;
  }

  /**
   * Method returns association {@link #executionResults}.<br/>
   * Set contains the results of all executions of the task (manual and time based executions). The set is sorted by the
   * execution time where the result of the last execution is the first. The set is managed by the Scheduling Service.
   *
   * @return {@link Collection<ExecutionResult>} Value to which {@link #executionResults} is set. The method never
   * returns null and the returned collection is unmodifiable.
   */
  public Collection<ExecutionResult> getExecutionResults( ) {
    // Return all ExecutionResult objects as unmodifiable collection.
    return Collections.unmodifiableCollection(executionResults);
  }

  /**
   * Method adds the passed object to {@link #executionResults}.
   *
   * @param pExecutionResults Object that should be added to {@link #executionResults}. The parameter must not be null.
   */
  public void addToExecutionResults( ExecutionResult pExecutionResults ) {
    // Check parameter "pExecutionResults" for invalid value null.
    Check.checkInvalidParameterNull(pExecutionResults, "pExecutionResults");
    // Add passed object to collection of associated ExecutionResult objects.
    executionResults.add(pExecutionResults);
  }

  /**
   * Method adds all passed objects to {@link #executionResults}.
   *
   * @param pExecutionResults Collection with all objects that should be added to {@link #executionResults}. The
   * parameter must not be null.
   */
  public void addToExecutionResults( Collection<ExecutionResult> pExecutionResults ) {
    // Check parameter "pExecutionResults" for invalid value null.
    Check.checkInvalidParameterNull(pExecutionResults, "pExecutionResults");
    // Add all passed objects.
    for (ExecutionResult lNextObject : pExecutionResults) {
      this.addToExecutionResults(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #executionResults}.<br/>
   *
   * @param pExecutionResults Object that should be removed from {@link #executionResults}. The parameter must not be
   * null.
   */
  public void removeFromExecutionResults( ExecutionResult pExecutionResults ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pExecutionResults, "pExecutionResults");
    // Remove passed object from collection of associated ExecutionResult objects.
    executionResults.remove(pExecutionResults);
  }

  /**
   * Method removes all objects from {@link #executionResults}.
   */
  public void clearExecutionResults( ) {
    // Remove all objects from association "executionResults".
    executionResults.clear();
  }

  /**
   * Method returns association {@link #currentState}.<br/>
   * State of the task the reference is never null and will be set by the Scheduling Service.
   *
   * @return {@link TaskState} Value to which {@link #currentState} is set.
   */
  public TaskState getCurrentState( ) {
    return currentState;
  }

  /**
   * Method sets association {@link #currentState}.<br/>
   * State of the task the reference is never null and will be set by the Scheduling Service.
   *
   * @param pCurrentState Value to which {@link #currentState} should be set.
   */
  public void setCurrentState( TaskState pCurrentState ) {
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
    lBuilder.append("description: ");
    lBuilder.append(description);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("nextExecution: ");
    lBuilder.append(nextExecution);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("lastExecution: ");
    lBuilder.append(lastExecution);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("userID: ");
    lBuilder.append(userID);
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
   * @return {@link Builder} New builder that can be used to create new ScheduledTask objects. The method never returns
   * null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}