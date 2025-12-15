/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.List;

import com.anaptecs.jeaf.core.api.MessageConstants;
import com.anaptecs.jeaf.core.api.Service;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.core.servicechannel.api.Command;
import com.anaptecs.jeaf.core.servicechannel.api.ServiceProxy;
import com.anaptecs.jeaf.core.spi.TransactionBehavior;
import com.anaptecs.jeaf.xfun.api.XFun;
import com.anaptecs.jeaf.xfun.api.errorhandling.ApplicationException;
import com.anaptecs.jeaf.xfun.api.errorhandling.JEAFSystemException;
import com.anaptecs.jeaf.xfun.api.trace.Trace;
import com.anaptecs.jeaf.xfun.types.Period;

/**
 * ServiceProxy class for JEAF service LocalizationAdminService.
 */
public final class LocalizationAdminServiceProxy extends ServiceProxy implements LocalizationAdminService {
  /**
   * Serial version uid for the proxy class.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Initialize object.
   *
   * @param pTransactionBehavior Definition of transactional behavior. The Parameter must not be null.
   */
  public LocalizationAdminServiceProxy( TransactionBehavior pTransactionBehavior ) {
    super(LocalizationAdminService.class, pTransactionBehavior);
  }

  /**
   * Generated proxy implementation for method
   * {@link com.anaptecs.jeaf.services.systemmanagement.LocalizationAdminService#createApplicationLocalization}
   */
  public ApplicationLocalization createApplicationLocalization( ApplicationLocalization pApplication )
    throws LocalizationApplicationException {
    try {
      Command lCommand =
          new CreateApplicationLocalization_ApplicationLocalization_LocalizationAdminService_Command(pApplication);
      return (ApplicationLocalization) this.executeCommand(lCommand);
    }
    catch (LocalizationApplicationException e) {
      throw e;
    }
    catch (ApplicationException e) {
      throw new JEAFSystemException(e.getErrorCode(), e, e.getMessageParameters());
    }
  }

  /**
   * Generated proxy implementation for method
   * {@link com.anaptecs.jeaf.services.systemmanagement.LocalizationAdminService#getAllMessageDefinitions}
   */
  @SuppressWarnings("unchecked")
  public List<MessageDefinition> getAllMessageDefinitions( ) {
    try {
      Command lCommand = new GetAllMessageDefinitions_LocalizationAdminService_Command();
      return (List<MessageDefinition>) this.executeCommand(lCommand);
    }
    catch (ApplicationException e) {
      throw new JEAFSystemException(e.getErrorCode(), e, e.getMessageParameters());
    }
  }

  /**
   * Generated proxy implementation for method
   * {@link com.anaptecs.jeaf.services.systemmanagement.LocalizationAdminService#getApplicationLocalization}
   */
  public ApplicationLocalization getApplicationLocalization( ServiceObjectID pServiceObjectID,
      LocalizationLoadStrategy pLoadStrategy ) {
    try {
      Command lCommand =
          new GetApplicationLocalization_ServiceObjectID_LocalizationLoadStrategy_LocalizationAdminService_Command(
              pServiceObjectID, pLoadStrategy);
      return (ApplicationLocalization) this.executeCommand(lCommand);
    }
    catch (ApplicationException e) {
      throw new JEAFSystemException(e.getErrorCode(), e, e.getMessageParameters());
    }
  }

  /**
   * Generated proxy implementation for method
   * {@link com.anaptecs.jeaf.services.systemmanagement.LocalizationAdminService#getApplicationLocalization}
   */
  public ApplicationLocalization getApplicationLocalization( String pApplicationID,
      LocalizationLoadStrategy pLoadStrategy ) {
    try {
      Command lCommand =
          new GetApplicationLocalization_String_LocalizationLoadStrategy_LocalizationAdminService_Command(
              pApplicationID, pLoadStrategy);
      return (ApplicationLocalization) this.executeCommand(lCommand);
    }
    catch (ApplicationException e) {
      throw new JEAFSystemException(e.getErrorCode(), e, e.getMessageParameters());
    }
  }

  /**
   * Generated proxy implementation for method
   * {@link com.anaptecs.jeaf.services.systemmanagement.LocalizationAdminService#getAllApplicationLocalizations}
   */
  @SuppressWarnings("unchecked")
  public List<ApplicationLocalization> getAllApplicationLocalizations( ) {
    try {
      Command lCommand = new GetAllApplicationLocalizations_LocalizationAdminService_Command();
      return (List<ApplicationLocalization>) this.executeCommand(lCommand);
    }
    catch (ApplicationException e) {
      throw new JEAFSystemException(e.getErrorCode(), e, e.getMessageParameters());
    }
  }

  /**
   * Generated proxy implementation for method
   * {@link com.anaptecs.jeaf.services.systemmanagement.LocalizationAdminService#createLocalizationValidity}
   */
  public LocalizationValidity createLocalizationValidity( ApplicationLocalization pApplicationLocalization,
      Period pValidity, String pDescription )
    throws LocalizationApplicationException {
    try {
      Command lCommand =
          new CreateLocalizationValidity_ApplicationLocalization_Period_String_LocalizationAdminService_Command(
              pApplicationLocalization, pValidity, pDescription);
      return (LocalizationValidity) this.executeCommand(lCommand);
    }
    catch (LocalizationApplicationException e) {
      throw e;
    }
    catch (ApplicationException e) {
      throw new JEAFSystemException(e.getErrorCode(), e, e.getMessageParameters());
    }
  }

  /**
   * Generated proxy implementation for method
   * {@link com.anaptecs.jeaf.services.systemmanagement.LocalizationAdminService#updateLocalizationValidity}
   */
  public void updateLocalizationValidity( LocalizationValidity pLocalizationValidity ) {
    try {
      Command lCommand =
          new UpdateLocalizationValidity_LocalizationValidity_LocalizationAdminService_Command(pLocalizationValidity);
      this.executeCommand(lCommand);
    }
    catch (ApplicationException e) {
      throw new JEAFSystemException(e.getErrorCode(), e, e.getMessageParameters());
    }
  }

  /**
   * Generated proxy implementation for method
   * {@link com.anaptecs.jeaf.services.systemmanagement.LocalizationAdminService#addMessageFolder}
   */
  public MessageFolder addMessageFolder( MessageFolder pFolder, LocalizationValidity pLocalizationValidity ) {
    try {
      Command lCommand = new AddMessageFolder_MessageFolder_LocalizationValidity_LocalizationAdminService_Command(
          pFolder, pLocalizationValidity);
      return (MessageFolder) this.executeCommand(lCommand);
    }
    catch (ApplicationException e) {
      throw new JEAFSystemException(e.getErrorCode(), e, e.getMessageParameters());
    }
  }

  /**
   * Generated proxy implementation for method
   * {@link com.anaptecs.jeaf.services.systemmanagement.LocalizationAdminService#addMessageFolder}
   */
  public MessageFolder addMessageFolder( MessageFolder pFolder, MessageFolder pParentFolder ) {
    try {
      Command lCommand =
          new AddMessageFolder_MessageFolder_MessageFolder_LocalizationAdminService_Command(pFolder, pParentFolder);
      return (MessageFolder) this.executeCommand(lCommand);
    }
    catch (ApplicationException e) {
      throw new JEAFSystemException(e.getErrorCode(), e, e.getMessageParameters());
    }
  }

  /**
   * Generated proxy implementation for method
   * {@link com.anaptecs.jeaf.services.systemmanagement.LocalizationAdminService#addMessageDefinition}
   */
  public MessageDefinition addMessageDefinition( MessageDefinition pMessageDefinition, MessageFolder pFolder ) {
    try {
      Command lCommand = new AddMessageDefinition_MessageDefinition_MessageFolder_LocalizationAdminService_Command(
          pMessageDefinition, pFolder);
      return (MessageDefinition) this.executeCommand(lCommand);
    }
    catch (ApplicationException e) {
      throw new JEAFSystemException(e.getErrorCode(), e, e.getMessageParameters());
    }
  }

  /**
   * Generated proxy implementation for method
   * {@link com.anaptecs.jeaf.services.systemmanagement.LocalizationAdminService#updateMessageDefinition}
   */
  public void updateMessageDefinition( MessageDefinition pMessageDefinition ) {
    try {
      Command lCommand =
          new UpdateMessageDefinition_MessageDefinition_LocalizationAdminService_Command(pMessageDefinition);
      this.executeCommand(lCommand);
    }
    catch (ApplicationException e) {
      throw new JEAFSystemException(e.getErrorCode(), e, e.getMessageParameters());
    }
  }
}

/**
 * Generated command class for service method "createApplicationLocalization".
 */
final class CreateApplicationLocalization_ApplicationLocalization_LocalizationAdminService_Command extends Command {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for factor to convert nano seconds to milliseconds.
   */
  private static final int MILLISECONDS = 1000 * 1000;

  /**
   * Constant describes the service method that is called by this proxy class.
   */
  private static final Method SERVICE_METHOD;

  /**
   * Object array with all parameters that are passed to the service.
   */
  private final Object[] parameters;
  /**
   * Initializer is used to get the method object describing the called service method only once.
   */
  static {
    try {
      SERVICE_METHOD =
          LocalizationAdminService.class.getMethod("createApplicationLocalization", ApplicationLocalization.class);
    }
    catch (NoSuchMethodException e) {
      throw new JEAFSystemException(MessageConstants.SERVICE_METHOD_DOES_NOT_EXIST, e,
          LocalizationAdminService.class.getName(), "createApplicationLocalization(ApplicationLocalization.class)");
    }
  }

  /**
   * Attribute transports the method parameter "pApplication" to the service implementation via the service channel.
   */
  private final ApplicationLocalization application;

  /**
   * Initialize object. All parameters from method "createApplicationLocalization" have to be passed as parameters to
   * this command object.
   *
   * @param pApplication ApplicationLocalization
   */
  CreateApplicationLocalization_ApplicationLocalization_LocalizationAdminService_Command(
      ApplicationLocalization pApplication ) {
    super(LocalizationAdminService.class);
    application = pApplication;
    parameters = new Object[] { application };
  }

  /**
   * Method executes the service call represented by this command object via JEAFs service channel.
   *
   * @param pTargetService Reference to the service which should be called by this command. The parameter must not be
   * null.
   * @return Serializable Result object of the service call. Due to the fact that all returned objects of remote calls
   * in Java (EJBs e.g.) have to be serializable services always have to return serializable objects no matter if it
   * will be serialized or not. If a service method has no return type (void) then the method returns null. Service
   * methods also may return null as return value.
   */
  @Override
  public Serializable execute( Service pTargetService ) throws LocalizationApplicationException {
    // Execute service call.
    LocalizationAdminService lService = (LocalizationAdminService) pTargetService;
    // Trace service call.
    Trace lTrace = XFun.getTrace();
    lTrace.write(MessageConstants.EXECUTING_SERVICE_CALL, this.getCalledServiceMethod());
    long lStartTime = System.nanoTime();
    Serializable lResult = (Serializable) lService.createApplicationLocalization(application);
    // Calculate duration of service call in milliseconds
    String lDuration = Long.toString((System.nanoTime() - lStartTime) / MILLISECONDS);
    // Trace result of service call.
    lTrace.write(MessageConstants.RETURNING_FROM_SERVICE_CALL, this.getCalledServiceMethod(), lDuration);
    return lResult;
  }

  /**
   * Method returns a method object describing the service method that will be called by this command object.
   *
   * @return {@link Method} Method object describing the called service method. The method never returns null.
   */
  @Override
  public final Method getServiceMethod( ) {
    return SERVICE_METHOD;
  }

  /**
   * Method returns all parameters that will be passed to the service.
   *
   * @return {@link Object} Object array with all parameters that will be passed to the service. The method may return
   * an empty array in case that the method has no parameters.
   */
  @Override
  public Object[] getParameters( ) {
    return parameters;
  }
}

/**
 * Generated command class for service method "getAllMessageDefinitions".
 */
final class GetAllMessageDefinitions_LocalizationAdminService_Command extends Command {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for factor to convert nano seconds to milliseconds.
   */
  private static final int MILLISECONDS = 1000 * 1000;

  /**
   * Constant describes the service method that is called by this proxy class.
   */
  private static final Method SERVICE_METHOD;

  /**
   * Object array with all parameters that are passed to the service.
   */
  private final Object[] parameters;
  /**
   * Initializer is used to get the method object describing the called service method only once.
   */
  static {
    try {
      SERVICE_METHOD = LocalizationAdminService.class.getMethod("getAllMessageDefinitions");
    }
    catch (NoSuchMethodException e) {
      throw new JEAFSystemException(MessageConstants.SERVICE_METHOD_DOES_NOT_EXIST, e,
          LocalizationAdminService.class.getName(), "getAllMessageDefinitions(null)");
    }
  }

  /**
   * Initialize object. All parameters from method "getAllMessageDefinitions" have to be passed as parameters to this
   * command object.
   *
   *
   */
  GetAllMessageDefinitions_LocalizationAdminService_Command( ) {
    super(LocalizationAdminService.class);
    parameters = new Object[] {};
  }

  /**
   * Method executes the service call represented by this command object via JEAFs service channel.
   *
   * @param pTargetService Reference to the service which should be called by this command. The parameter must not be
   * null.
   * @return Serializable Result object of the service call. Due to the fact that all returned objects of remote calls
   * in Java (EJBs e.g.) have to be serializable services always have to return serializable objects no matter if it
   * will be serialized or not. If a service method has no return type (void) then the method returns null. Service
   * methods also may return null as return value.
   */
  @Override
  public Serializable execute( Service pTargetService ) {
    // Execute service call.
    LocalizationAdminService lService = (LocalizationAdminService) pTargetService;
    // Trace service call.
    Trace lTrace = XFun.getTrace();
    lTrace.write(MessageConstants.EXECUTING_SERVICE_CALL, this.getCalledServiceMethod());
    long lStartTime = System.nanoTime();
    Serializable lResult = (Serializable) lService.getAllMessageDefinitions();
    // Calculate duration of service call in milliseconds
    String lDuration = Long.toString((System.nanoTime() - lStartTime) / MILLISECONDS);
    // Trace result of service call.
    lTrace.write(MessageConstants.RETURNING_FROM_SERVICE_CALL, this.getCalledServiceMethod(), lDuration);
    return lResult;
  }

  /**
   * Method returns a method object describing the service method that will be called by this command object.
   *
   * @return {@link Method} Method object describing the called service method. The method never returns null.
   */
  @Override
  public final Method getServiceMethod( ) {
    return SERVICE_METHOD;
  }

  /**
   * Method returns all parameters that will be passed to the service.
   *
   * @return {@link Object} Object array with all parameters that will be passed to the service. The method may return
   * an empty array in case that the method has no parameters.
   */
  @Override
  public Object[] getParameters( ) {
    return parameters;
  }
}

/**
 * Generated command class for service method "getApplicationLocalization".
 */
final class GetApplicationLocalization_ServiceObjectID_LocalizationLoadStrategy_LocalizationAdminService_Command
    extends Command {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for factor to convert nano seconds to milliseconds.
   */
  private static final int MILLISECONDS = 1000 * 1000;

  /**
   * Constant describes the service method that is called by this proxy class.
   */
  private static final Method SERVICE_METHOD;

  /**
   * Object array with all parameters that are passed to the service.
   */
  private final Object[] parameters;
  /**
   * Initializer is used to get the method object describing the called service method only once.
   */
  static {
    try {
      SERVICE_METHOD = LocalizationAdminService.class.getMethod("getApplicationLocalization", ServiceObjectID.class,
          LocalizationLoadStrategy.class);
    }
    catch (NoSuchMethodException e) {
      throw new JEAFSystemException(MessageConstants.SERVICE_METHOD_DOES_NOT_EXIST, e,
          LocalizationAdminService.class.getName(),
          "getApplicationLocalization(ServiceObjectID.class, LocalizationLoadStrategy.class)");
    }
  }

  /**
   * Attribute transports the method parameter "pServiceObjectID" to the service implementation via the service channel.
   */
  private final ServiceObjectID serviceObjectID;

  /**
   * Attribute transports the method parameter "pLoadStrategy" to the service implementation via the service channel.
   */
  private final LocalizationLoadStrategy loadStrategy;

  /**
   * Initialize object. All parameters from method "getApplicationLocalization" have to be passed as parameters to this
   * command object.
   *
   * @param pServiceObjectID ServiceObjectID
   * @param pLoadStrategy LocalizationLoadStrategy
   */
  GetApplicationLocalization_ServiceObjectID_LocalizationLoadStrategy_LocalizationAdminService_Command(
      ServiceObjectID pServiceObjectID, LocalizationLoadStrategy pLoadStrategy ) {
    super(LocalizationAdminService.class);
    serviceObjectID = pServiceObjectID;
    loadStrategy = pLoadStrategy;
    parameters = new Object[] { serviceObjectID, loadStrategy };
  }

  /**
   * Method executes the service call represented by this command object via JEAFs service channel.
   *
   * @param pTargetService Reference to the service which should be called by this command. The parameter must not be
   * null.
   * @return Serializable Result object of the service call. Due to the fact that all returned objects of remote calls
   * in Java (EJBs e.g.) have to be serializable services always have to return serializable objects no matter if it
   * will be serialized or not. If a service method has no return type (void) then the method returns null. Service
   * methods also may return null as return value.
   */
  @Override
  public Serializable execute( Service pTargetService ) {
    // Execute service call.
    LocalizationAdminService lService = (LocalizationAdminService) pTargetService;
    // Trace service call.
    Trace lTrace = XFun.getTrace();
    lTrace.write(MessageConstants.EXECUTING_SERVICE_CALL, this.getCalledServiceMethod());
    long lStartTime = System.nanoTime();
    Serializable lResult = (Serializable) lService.getApplicationLocalization(serviceObjectID, loadStrategy);
    // Calculate duration of service call in milliseconds
    String lDuration = Long.toString((System.nanoTime() - lStartTime) / MILLISECONDS);
    // Trace result of service call.
    lTrace.write(MessageConstants.RETURNING_FROM_SERVICE_CALL, this.getCalledServiceMethod(), lDuration);
    return lResult;
  }

  /**
   * Method returns a method object describing the service method that will be called by this command object.
   *
   * @return {@link Method} Method object describing the called service method. The method never returns null.
   */
  @Override
  public final Method getServiceMethod( ) {
    return SERVICE_METHOD;
  }

  /**
   * Method returns all parameters that will be passed to the service.
   *
   * @return {@link Object} Object array with all parameters that will be passed to the service. The method may return
   * an empty array in case that the method has no parameters.
   */
  @Override
  public Object[] getParameters( ) {
    return parameters;
  }
}

/**
 * Generated command class for service method "getApplicationLocalization".
 */
final class GetApplicationLocalization_String_LocalizationLoadStrategy_LocalizationAdminService_Command
    extends Command {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for factor to convert nano seconds to milliseconds.
   */
  private static final int MILLISECONDS = 1000 * 1000;

  /**
   * Constant describes the service method that is called by this proxy class.
   */
  private static final Method SERVICE_METHOD;

  /**
   * Object array with all parameters that are passed to the service.
   */
  private final Object[] parameters;
  /**
   * Initializer is used to get the method object describing the called service method only once.
   */
  static {
    try {
      SERVICE_METHOD = LocalizationAdminService.class.getMethod("getApplicationLocalization", String.class,
          LocalizationLoadStrategy.class);
    }
    catch (NoSuchMethodException e) {
      throw new JEAFSystemException(MessageConstants.SERVICE_METHOD_DOES_NOT_EXIST, e,
          LocalizationAdminService.class.getName(),
          "getApplicationLocalization(String.class, LocalizationLoadStrategy.class)");
    }
  }

  /**
   * Attribute transports the method parameter "pApplicationID" to the service implementation via the service channel.
   */
  private final String applicationID;

  /**
   * Attribute transports the method parameter "pLoadStrategy" to the service implementation via the service channel.
   */
  private final LocalizationLoadStrategy loadStrategy;

  /**
   * Initialize object. All parameters from method "getApplicationLocalization" have to be passed as parameters to this
   * command object.
   *
   * @param pApplicationID String
   * @param pLoadStrategy LocalizationLoadStrategy
   */
  GetApplicationLocalization_String_LocalizationLoadStrategy_LocalizationAdminService_Command( String pApplicationID,
      LocalizationLoadStrategy pLoadStrategy ) {
    super(LocalizationAdminService.class);
    applicationID = pApplicationID;
    loadStrategy = pLoadStrategy;
    parameters = new Object[] { applicationID, loadStrategy };
  }

  /**
   * Method executes the service call represented by this command object via JEAFs service channel.
   *
   * @param pTargetService Reference to the service which should be called by this command. The parameter must not be
   * null.
   * @return Serializable Result object of the service call. Due to the fact that all returned objects of remote calls
   * in Java (EJBs e.g.) have to be serializable services always have to return serializable objects no matter if it
   * will be serialized or not. If a service method has no return type (void) then the method returns null. Service
   * methods also may return null as return value.
   */
  @Override
  public Serializable execute( Service pTargetService ) {
    // Execute service call.
    LocalizationAdminService lService = (LocalizationAdminService) pTargetService;
    // Trace service call.
    Trace lTrace = XFun.getTrace();
    lTrace.write(MessageConstants.EXECUTING_SERVICE_CALL, this.getCalledServiceMethod());
    long lStartTime = System.nanoTime();
    Serializable lResult = (Serializable) lService.getApplicationLocalization(applicationID, loadStrategy);
    // Calculate duration of service call in milliseconds
    String lDuration = Long.toString((System.nanoTime() - lStartTime) / MILLISECONDS);
    // Trace result of service call.
    lTrace.write(MessageConstants.RETURNING_FROM_SERVICE_CALL, this.getCalledServiceMethod(), lDuration);
    return lResult;
  }

  /**
   * Method returns a method object describing the service method that will be called by this command object.
   *
   * @return {@link Method} Method object describing the called service method. The method never returns null.
   */
  @Override
  public final Method getServiceMethod( ) {
    return SERVICE_METHOD;
  }

  /**
   * Method returns all parameters that will be passed to the service.
   *
   * @return {@link Object} Object array with all parameters that will be passed to the service. The method may return
   * an empty array in case that the method has no parameters.
   */
  @Override
  public Object[] getParameters( ) {
    return parameters;
  }
}

/**
 * Generated command class for service method "getAllApplicationLocalizations".
 */
final class GetAllApplicationLocalizations_LocalizationAdminService_Command extends Command {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for factor to convert nano seconds to milliseconds.
   */
  private static final int MILLISECONDS = 1000 * 1000;

  /**
   * Constant describes the service method that is called by this proxy class.
   */
  private static final Method SERVICE_METHOD;

  /**
   * Object array with all parameters that are passed to the service.
   */
  private final Object[] parameters;
  /**
   * Initializer is used to get the method object describing the called service method only once.
   */
  static {
    try {
      SERVICE_METHOD = LocalizationAdminService.class.getMethod("getAllApplicationLocalizations");
    }
    catch (NoSuchMethodException e) {
      throw new JEAFSystemException(MessageConstants.SERVICE_METHOD_DOES_NOT_EXIST, e,
          LocalizationAdminService.class.getName(), "getAllApplicationLocalizations(null)");
    }
  }

  /**
   * Initialize object. All parameters from method "getAllApplicationLocalizations" have to be passed as parameters to
   * this command object.
   *
   *
   */
  GetAllApplicationLocalizations_LocalizationAdminService_Command( ) {
    super(LocalizationAdminService.class);
    parameters = new Object[] {};
  }

  /**
   * Method executes the service call represented by this command object via JEAFs service channel.
   *
   * @param pTargetService Reference to the service which should be called by this command. The parameter must not be
   * null.
   * @return Serializable Result object of the service call. Due to the fact that all returned objects of remote calls
   * in Java (EJBs e.g.) have to be serializable services always have to return serializable objects no matter if it
   * will be serialized or not. If a service method has no return type (void) then the method returns null. Service
   * methods also may return null as return value.
   */
  @Override
  public Serializable execute( Service pTargetService ) {
    // Execute service call.
    LocalizationAdminService lService = (LocalizationAdminService) pTargetService;
    // Trace service call.
    Trace lTrace = XFun.getTrace();
    lTrace.write(MessageConstants.EXECUTING_SERVICE_CALL, this.getCalledServiceMethod());
    long lStartTime = System.nanoTime();
    Serializable lResult = (Serializable) lService.getAllApplicationLocalizations();
    // Calculate duration of service call in milliseconds
    String lDuration = Long.toString((System.nanoTime() - lStartTime) / MILLISECONDS);
    // Trace result of service call.
    lTrace.write(MessageConstants.RETURNING_FROM_SERVICE_CALL, this.getCalledServiceMethod(), lDuration);
    return lResult;
  }

  /**
   * Method returns a method object describing the service method that will be called by this command object.
   *
   * @return {@link Method} Method object describing the called service method. The method never returns null.
   */
  @Override
  public final Method getServiceMethod( ) {
    return SERVICE_METHOD;
  }

  /**
   * Method returns all parameters that will be passed to the service.
   *
   * @return {@link Object} Object array with all parameters that will be passed to the service. The method may return
   * an empty array in case that the method has no parameters.
   */
  @Override
  public Object[] getParameters( ) {
    return parameters;
  }
}

/**
 * Generated command class for service method "createLocalizationValidity".
 */
final class CreateLocalizationValidity_ApplicationLocalization_Period_String_LocalizationAdminService_Command
    extends Command {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for factor to convert nano seconds to milliseconds.
   */
  private static final int MILLISECONDS = 1000 * 1000;

  /**
   * Constant describes the service method that is called by this proxy class.
   */
  private static final Method SERVICE_METHOD;

  /**
   * Object array with all parameters that are passed to the service.
   */
  private final Object[] parameters;
  /**
   * Initializer is used to get the method object describing the called service method only once.
   */
  static {
    try {
      SERVICE_METHOD = LocalizationAdminService.class.getMethod("createLocalizationValidity",
          ApplicationLocalization.class, Period.class, String.class);
    }
    catch (NoSuchMethodException e) {
      throw new JEAFSystemException(MessageConstants.SERVICE_METHOD_DOES_NOT_EXIST, e,
          LocalizationAdminService.class.getName(),
          "createLocalizationValidity(ApplicationLocalization.class, Period.class, String.class)");
    }
  }

  /**
   * Attribute transports the method parameter "pApplicationLocalization" to the service implementation via the service
   * channel.
   */
  private final ApplicationLocalization applicationLocalization;

  /**
   * Attribute transports the method parameter "pValidity" to the service implementation via the service channel.
   */
  private final Period validity;

  /**
   * Attribute transports the method parameter "pDescription" to the service implementation via the service channel.
   */
  private final String description;

  /**
   * Initialize object. All parameters from method "createLocalizationValidity" have to be passed as parameters to this
   * command object.
   *
   * @param pApplicationLocalization ApplicationLocalization
   * @param pValidity Period
   * @param pDescription String
   */
  CreateLocalizationValidity_ApplicationLocalization_Period_String_LocalizationAdminService_Command(
      ApplicationLocalization pApplicationLocalization, Period pValidity, String pDescription ) {
    super(LocalizationAdminService.class);
    applicationLocalization = pApplicationLocalization;
    validity = pValidity;
    description = pDescription;
    parameters = new Object[] { applicationLocalization, validity, description };
  }

  /**
   * Method executes the service call represented by this command object via JEAFs service channel.
   *
   * @param pTargetService Reference to the service which should be called by this command. The parameter must not be
   * null.
   * @return Serializable Result object of the service call. Due to the fact that all returned objects of remote calls
   * in Java (EJBs e.g.) have to be serializable services always have to return serializable objects no matter if it
   * will be serialized or not. If a service method has no return type (void) then the method returns null. Service
   * methods also may return null as return value.
   */
  @Override
  public Serializable execute( Service pTargetService ) throws LocalizationApplicationException {
    // Execute service call.
    LocalizationAdminService lService = (LocalizationAdminService) pTargetService;
    // Trace service call.
    Trace lTrace = XFun.getTrace();
    lTrace.write(MessageConstants.EXECUTING_SERVICE_CALL, this.getCalledServiceMethod());
    long lStartTime = System.nanoTime();
    Serializable lResult =
        (Serializable) lService.createLocalizationValidity(applicationLocalization, validity, description);
    // Calculate duration of service call in milliseconds
    String lDuration = Long.toString((System.nanoTime() - lStartTime) / MILLISECONDS);
    // Trace result of service call.
    lTrace.write(MessageConstants.RETURNING_FROM_SERVICE_CALL, this.getCalledServiceMethod(), lDuration);
    return lResult;
  }

  /**
   * Method returns a method object describing the service method that will be called by this command object.
   *
   * @return {@link Method} Method object describing the called service method. The method never returns null.
   */
  @Override
  public final Method getServiceMethod( ) {
    return SERVICE_METHOD;
  }

  /**
   * Method returns all parameters that will be passed to the service.
   *
   * @return {@link Object} Object array with all parameters that will be passed to the service. The method may return
   * an empty array in case that the method has no parameters.
   */
  @Override
  public Object[] getParameters( ) {
    return parameters;
  }
}

/**
 * Generated command class for service method "updateLocalizationValidity".
 */
final class UpdateLocalizationValidity_LocalizationValidity_LocalizationAdminService_Command extends Command {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for factor to convert nano seconds to milliseconds.
   */
  private static final int MILLISECONDS = 1000 * 1000;

  /**
   * Constant describes the service method that is called by this proxy class.
   */
  private static final Method SERVICE_METHOD;

  /**
   * Object array with all parameters that are passed to the service.
   */
  private final Object[] parameters;
  /**
   * Initializer is used to get the method object describing the called service method only once.
   */
  static {
    try {
      SERVICE_METHOD =
          LocalizationAdminService.class.getMethod("updateLocalizationValidity", LocalizationValidity.class);
    }
    catch (NoSuchMethodException e) {
      throw new JEAFSystemException(MessageConstants.SERVICE_METHOD_DOES_NOT_EXIST, e,
          LocalizationAdminService.class.getName(), "updateLocalizationValidity(LocalizationValidity.class)");
    }
  }

  /**
   * Attribute transports the method parameter "pLocalizationValidity" to the service implementation via the service
   * channel.
   */
  private final LocalizationValidity localizationValidity;

  /**
   * Initialize object. All parameters from method "updateLocalizationValidity" have to be passed as parameters to this
   * command object.
   *
   * @param pLocalizationValidity LocalizationValidity
   */
  UpdateLocalizationValidity_LocalizationValidity_LocalizationAdminService_Command(
      LocalizationValidity pLocalizationValidity ) {
    super(LocalizationAdminService.class);
    localizationValidity = pLocalizationValidity;
    parameters = new Object[] { localizationValidity };
  }

  /**
   * Method executes the service call represented by this command object via JEAFs service channel.
   *
   * @param pTargetService Reference to the service which should be called by this command. The parameter must not be
   * null.
   * @return Serializable Result object of the service call. Due to the fact that all returned objects of remote calls
   * in Java (EJBs e.g.) have to be serializable services always have to return serializable objects no matter if it
   * will be serialized or not. If a service method has no return type (void) then the method returns null. Service
   * methods also may return null as return value.
   */
  @Override
  public Serializable execute( Service pTargetService ) {
    // Execute service call.
    LocalizationAdminService lService = (LocalizationAdminService) pTargetService;
    // Trace service call.
    Trace lTrace = XFun.getTrace();
    lTrace.write(MessageConstants.EXECUTING_SERVICE_CALL, this.getCalledServiceMethod());
    long lStartTime = System.nanoTime();
    lService.updateLocalizationValidity(localizationValidity);
    // Calculate duration of service call in milliseconds
    String lDuration = Long.toString((System.nanoTime() - lStartTime) / MILLISECONDS);
    // Trace result of service call.
    lTrace.write(MessageConstants.RETURNING_FROM_SERVICE_CALL, this.getCalledServiceMethod(), lDuration);
    // Method has no return type thus the method returns null.
    return null;
  }

  /**
   * Method returns a method object describing the service method that will be called by this command object.
   *
   * @return {@link Method} Method object describing the called service method. The method never returns null.
   */
  @Override
  public final Method getServiceMethod( ) {
    return SERVICE_METHOD;
  }

  /**
   * Method returns all parameters that will be passed to the service.
   *
   * @return {@link Object} Object array with all parameters that will be passed to the service. The method may return
   * an empty array in case that the method has no parameters.
   */
  @Override
  public Object[] getParameters( ) {
    return parameters;
  }
}

/**
 * Generated command class for service method "addMessageFolder".
 */
final class AddMessageFolder_MessageFolder_LocalizationValidity_LocalizationAdminService_Command extends Command {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for factor to convert nano seconds to milliseconds.
   */
  private static final int MILLISECONDS = 1000 * 1000;

  /**
   * Constant describes the service method that is called by this proxy class.
   */
  private static final Method SERVICE_METHOD;

  /**
   * Object array with all parameters that are passed to the service.
   */
  private final Object[] parameters;
  /**
   * Initializer is used to get the method object describing the called service method only once.
   */
  static {
    try {
      SERVICE_METHOD =
          LocalizationAdminService.class.getMethod("addMessageFolder", MessageFolder.class, LocalizationValidity.class);
    }
    catch (NoSuchMethodException e) {
      throw new JEAFSystemException(MessageConstants.SERVICE_METHOD_DOES_NOT_EXIST, e,
          LocalizationAdminService.class.getName(),
          "addMessageFolder(MessageFolder.class, LocalizationValidity.class)");
    }
  }

  /**
   * Attribute transports the method parameter "pFolder" to the service implementation via the service channel.
   */
  private final MessageFolder folder;

  /**
   * Attribute transports the method parameter "pLocalizationValidity" to the service implementation via the service
   * channel.
   */
  private final LocalizationValidity localizationValidity;

  /**
   * Initialize object. All parameters from method "addMessageFolder" have to be passed as parameters to this command
   * object.
   *
   * @param pFolder MessageFolder
   * @param pLocalizationValidity LocalizationValidity
   */
  AddMessageFolder_MessageFolder_LocalizationValidity_LocalizationAdminService_Command( MessageFolder pFolder,
      LocalizationValidity pLocalizationValidity ) {
    super(LocalizationAdminService.class);
    folder = pFolder;
    localizationValidity = pLocalizationValidity;
    parameters = new Object[] { folder, localizationValidity };
  }

  /**
   * Method executes the service call represented by this command object via JEAFs service channel.
   *
   * @param pTargetService Reference to the service which should be called by this command. The parameter must not be
   * null.
   * @return Serializable Result object of the service call. Due to the fact that all returned objects of remote calls
   * in Java (EJBs e.g.) have to be serializable services always have to return serializable objects no matter if it
   * will be serialized or not. If a service method has no return type (void) then the method returns null. Service
   * methods also may return null as return value.
   */
  @Override
  public Serializable execute( Service pTargetService ) {
    // Execute service call.
    LocalizationAdminService lService = (LocalizationAdminService) pTargetService;
    // Trace service call.
    Trace lTrace = XFun.getTrace();
    lTrace.write(MessageConstants.EXECUTING_SERVICE_CALL, this.getCalledServiceMethod());
    long lStartTime = System.nanoTime();
    Serializable lResult = (Serializable) lService.addMessageFolder(folder, localizationValidity);
    // Calculate duration of service call in milliseconds
    String lDuration = Long.toString((System.nanoTime() - lStartTime) / MILLISECONDS);
    // Trace result of service call.
    lTrace.write(MessageConstants.RETURNING_FROM_SERVICE_CALL, this.getCalledServiceMethod(), lDuration);
    return lResult;
  }

  /**
   * Method returns a method object describing the service method that will be called by this command object.
   *
   * @return {@link Method} Method object describing the called service method. The method never returns null.
   */
  @Override
  public final Method getServiceMethod( ) {
    return SERVICE_METHOD;
  }

  /**
   * Method returns all parameters that will be passed to the service.
   *
   * @return {@link Object} Object array with all parameters that will be passed to the service. The method may return
   * an empty array in case that the method has no parameters.
   */
  @Override
  public Object[] getParameters( ) {
    return parameters;
  }
}

/**
 * Generated command class for service method "addMessageFolder".
 */
final class AddMessageFolder_MessageFolder_MessageFolder_LocalizationAdminService_Command extends Command {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for factor to convert nano seconds to milliseconds.
   */
  private static final int MILLISECONDS = 1000 * 1000;

  /**
   * Constant describes the service method that is called by this proxy class.
   */
  private static final Method SERVICE_METHOD;

  /**
   * Object array with all parameters that are passed to the service.
   */
  private final Object[] parameters;
  /**
   * Initializer is used to get the method object describing the called service method only once.
   */
  static {
    try {
      SERVICE_METHOD =
          LocalizationAdminService.class.getMethod("addMessageFolder", MessageFolder.class, MessageFolder.class);
    }
    catch (NoSuchMethodException e) {
      throw new JEAFSystemException(MessageConstants.SERVICE_METHOD_DOES_NOT_EXIST, e,
          LocalizationAdminService.class.getName(), "addMessageFolder(MessageFolder.class, MessageFolder.class)");
    }
  }

  /**
   * Attribute transports the method parameter "pFolder" to the service implementation via the service channel.
   */
  private final MessageFolder folder;

  /**
   * Attribute transports the method parameter "pParentFolder" to the service implementation via the service channel.
   */
  private final MessageFolder parentFolder;

  /**
   * Initialize object. All parameters from method "addMessageFolder" have to be passed as parameters to this command
   * object.
   *
   * @param pFolder MessageFolder
   * @param pParentFolder MessageFolder
   */
  AddMessageFolder_MessageFolder_MessageFolder_LocalizationAdminService_Command( MessageFolder pFolder,
      MessageFolder pParentFolder ) {
    super(LocalizationAdminService.class);
    folder = pFolder;
    parentFolder = pParentFolder;
    parameters = new Object[] { folder, parentFolder };
  }

  /**
   * Method executes the service call represented by this command object via JEAFs service channel.
   *
   * @param pTargetService Reference to the service which should be called by this command. The parameter must not be
   * null.
   * @return Serializable Result object of the service call. Due to the fact that all returned objects of remote calls
   * in Java (EJBs e.g.) have to be serializable services always have to return serializable objects no matter if it
   * will be serialized or not. If a service method has no return type (void) then the method returns null. Service
   * methods also may return null as return value.
   */
  @Override
  public Serializable execute( Service pTargetService ) {
    // Execute service call.
    LocalizationAdminService lService = (LocalizationAdminService) pTargetService;
    // Trace service call.
    Trace lTrace = XFun.getTrace();
    lTrace.write(MessageConstants.EXECUTING_SERVICE_CALL, this.getCalledServiceMethod());
    long lStartTime = System.nanoTime();
    Serializable lResult = (Serializable) lService.addMessageFolder(folder, parentFolder);
    // Calculate duration of service call in milliseconds
    String lDuration = Long.toString((System.nanoTime() - lStartTime) / MILLISECONDS);
    // Trace result of service call.
    lTrace.write(MessageConstants.RETURNING_FROM_SERVICE_CALL, this.getCalledServiceMethod(), lDuration);
    return lResult;
  }

  /**
   * Method returns a method object describing the service method that will be called by this command object.
   *
   * @return {@link Method} Method object describing the called service method. The method never returns null.
   */
  @Override
  public final Method getServiceMethod( ) {
    return SERVICE_METHOD;
  }

  /**
   * Method returns all parameters that will be passed to the service.
   *
   * @return {@link Object} Object array with all parameters that will be passed to the service. The method may return
   * an empty array in case that the method has no parameters.
   */
  @Override
  public Object[] getParameters( ) {
    return parameters;
  }
}

/**
 * Generated command class for service method "addMessageDefinition".
 */
final class AddMessageDefinition_MessageDefinition_MessageFolder_LocalizationAdminService_Command extends Command {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for factor to convert nano seconds to milliseconds.
   */
  private static final int MILLISECONDS = 1000 * 1000;

  /**
   * Constant describes the service method that is called by this proxy class.
   */
  private static final Method SERVICE_METHOD;

  /**
   * Object array with all parameters that are passed to the service.
   */
  private final Object[] parameters;
  /**
   * Initializer is used to get the method object describing the called service method only once.
   */
  static {
    try {
      SERVICE_METHOD = LocalizationAdminService.class.getMethod("addMessageDefinition", MessageDefinition.class,
          MessageFolder.class);
    }
    catch (NoSuchMethodException e) {
      throw new JEAFSystemException(MessageConstants.SERVICE_METHOD_DOES_NOT_EXIST, e,
          LocalizationAdminService.class.getName(),
          "addMessageDefinition(MessageDefinition.class, MessageFolder.class)");
    }
  }

  /**
   * Attribute transports the method parameter "pMessageDefinition" to the service implementation via the service
   * channel.
   */
  private final MessageDefinition messageDefinition;

  /**
   * Attribute transports the method parameter "pFolder" to the service implementation via the service channel.
   */
  private final MessageFolder folder;

  /**
   * Initialize object. All parameters from method "addMessageDefinition" have to be passed as parameters to this
   * command object.
   *
   * @param pMessageDefinition MessageDefinition
   * @param pFolder MessageFolder
   */
  AddMessageDefinition_MessageDefinition_MessageFolder_LocalizationAdminService_Command(
      MessageDefinition pMessageDefinition, MessageFolder pFolder ) {
    super(LocalizationAdminService.class);
    messageDefinition = pMessageDefinition;
    folder = pFolder;
    parameters = new Object[] { messageDefinition, folder };
  }

  /**
   * Method executes the service call represented by this command object via JEAFs service channel.
   *
   * @param pTargetService Reference to the service which should be called by this command. The parameter must not be
   * null.
   * @return Serializable Result object of the service call. Due to the fact that all returned objects of remote calls
   * in Java (EJBs e.g.) have to be serializable services always have to return serializable objects no matter if it
   * will be serialized or not. If a service method has no return type (void) then the method returns null. Service
   * methods also may return null as return value.
   */
  @Override
  public Serializable execute( Service pTargetService ) {
    // Execute service call.
    LocalizationAdminService lService = (LocalizationAdminService) pTargetService;
    // Trace service call.
    Trace lTrace = XFun.getTrace();
    lTrace.write(MessageConstants.EXECUTING_SERVICE_CALL, this.getCalledServiceMethod());
    long lStartTime = System.nanoTime();
    Serializable lResult = (Serializable) lService.addMessageDefinition(messageDefinition, folder);
    // Calculate duration of service call in milliseconds
    String lDuration = Long.toString((System.nanoTime() - lStartTime) / MILLISECONDS);
    // Trace result of service call.
    lTrace.write(MessageConstants.RETURNING_FROM_SERVICE_CALL, this.getCalledServiceMethod(), lDuration);
    return lResult;
  }

  /**
   * Method returns a method object describing the service method that will be called by this command object.
   *
   * @return {@link Method} Method object describing the called service method. The method never returns null.
   */
  @Override
  public final Method getServiceMethod( ) {
    return SERVICE_METHOD;
  }

  /**
   * Method returns all parameters that will be passed to the service.
   *
   * @return {@link Object} Object array with all parameters that will be passed to the service. The method may return
   * an empty array in case that the method has no parameters.
   */
  @Override
  public Object[] getParameters( ) {
    return parameters;
  }
}

/**
 * Generated command class for service method "updateMessageDefinition".
 */
final class UpdateMessageDefinition_MessageDefinition_LocalizationAdminService_Command extends Command {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for factor to convert nano seconds to milliseconds.
   */
  private static final int MILLISECONDS = 1000 * 1000;

  /**
   * Constant describes the service method that is called by this proxy class.
   */
  private static final Method SERVICE_METHOD;

  /**
   * Object array with all parameters that are passed to the service.
   */
  private final Object[] parameters;
  /**
   * Initializer is used to get the method object describing the called service method only once.
   */
  static {
    try {
      SERVICE_METHOD = LocalizationAdminService.class.getMethod("updateMessageDefinition", MessageDefinition.class);
    }
    catch (NoSuchMethodException e) {
      throw new JEAFSystemException(MessageConstants.SERVICE_METHOD_DOES_NOT_EXIST, e,
          LocalizationAdminService.class.getName(), "updateMessageDefinition(MessageDefinition.class)");
    }
  }

  /**
   * Attribute transports the method parameter "pMessageDefinition" to the service implementation via the service
   * channel.
   */
  private final MessageDefinition messageDefinition;

  /**
   * Initialize object. All parameters from method "updateMessageDefinition" have to be passed as parameters to this
   * command object.
   *
   * @param pMessageDefinition MessageDefinition
   */
  UpdateMessageDefinition_MessageDefinition_LocalizationAdminService_Command( MessageDefinition pMessageDefinition ) {
    super(LocalizationAdminService.class);
    messageDefinition = pMessageDefinition;
    parameters = new Object[] { messageDefinition };
  }

  /**
   * Method executes the service call represented by this command object via JEAFs service channel.
   *
   * @param pTargetService Reference to the service which should be called by this command. The parameter must not be
   * null.
   * @return Serializable Result object of the service call. Due to the fact that all returned objects of remote calls
   * in Java (EJBs e.g.) have to be serializable services always have to return serializable objects no matter if it
   * will be serialized or not. If a service method has no return type (void) then the method returns null. Service
   * methods also may return null as return value.
   */
  @Override
  public Serializable execute( Service pTargetService ) {
    // Execute service call.
    LocalizationAdminService lService = (LocalizationAdminService) pTargetService;
    // Trace service call.
    Trace lTrace = XFun.getTrace();
    lTrace.write(MessageConstants.EXECUTING_SERVICE_CALL, this.getCalledServiceMethod());
    long lStartTime = System.nanoTime();
    lService.updateMessageDefinition(messageDefinition);
    // Calculate duration of service call in milliseconds
    String lDuration = Long.toString((System.nanoTime() - lStartTime) / MILLISECONDS);
    // Trace result of service call.
    lTrace.write(MessageConstants.RETURNING_FROM_SERVICE_CALL, this.getCalledServiceMethod(), lDuration);
    // Method has no return type thus the method returns null.
    return null;
  }

  /**
   * Method returns a method object describing the service method that will be called by this command object.
   *
   * @return {@link Method} Method object describing the called service method. The method never returns null.
   */
  @Override
  public final Method getServiceMethod( ) {
    return SERVICE_METHOD;
  }

  /**
   * Method returns all parameters that will be passed to the service.
   *
   * @return {@link Object} Object array with all parameters that will be passed to the service. The method may return
   * an empty array in case that the method has no parameters.
   */
  @Override
  public Object[] getParameters( ) {
    return parameters;
  }
}