package com.anaptecs.jeaf.services.systemmanagement;

import com.anaptecs.jeaf.xfun.annotations.MessageResource;
import com.anaptecs.jeaf.xfun.api.XFun;
import com.anaptecs.jeaf.xfun.api.errorhandling.ErrorCode;
import com.anaptecs.jeaf.xfun.api.messages.MessageRepository;

/**
 * Class contains all constants for messages of project JEAF System Management Services.
 *
 * @author JEAF Development Team
 * @version 1.0
 */
@MessageResource(path = "SystemManagementMessages.xml")
public final class SystemManagementMessages {
  /**
   * Constant for XML file that contains all messages that are defined within this class.
   */
  private static final String MESSAGE_RESOURCE = "SystemManagementMessages.xml";

  /**
   * Exceptions with this error code are thrown if a requested db property is not defined.
   */
  public static final ErrorCode COMPONENT_NOT_DEFINED;

  /**
   * Exceptions with this error code are thrown if a requested db property is not defined.
   */
  public static final ErrorCode PROPERTY_NOT_DEFINED;

  /**
   * Exceptions with this error code are thrown if a requested property already exists for a component.
   */
  public static final ErrorCode PROPERTY_ALREADY_EXISTS;

  /**
   * Exceptions with this error code are thrown if a requested db property is not defined.
   */
  public static final ErrorCode APPLICATION_LOCALIZATION_ALREADY_EXISTS;

  /**
   * Exceptions with this error code are thrown if a new validity period overlaps with an existing one.
   */
  public static final ErrorCode VALIDITY_PERIODS_OVERLAP;
  /**
   * Static initializer contains initialization for all generated constants.
   */
  static {
    MessageRepository lRepository = XFun.getMessageRepository();
    lRepository.loadResource(MESSAGE_RESOURCE);
    // Handle all info messages.
    // Handle all messages for errors.
    COMPONENT_NOT_DEFINED = lRepository.getErrorCode(4100);
    PROPERTY_NOT_DEFINED = lRepository.getErrorCode(4101);
    PROPERTY_ALREADY_EXISTS = lRepository.getErrorCode(4102);
    APPLICATION_LOCALIZATION_ALREADY_EXISTS = lRepository.getErrorCode(4103);
    VALIDITY_PERIODS_OVERLAP = lRepository.getErrorCode(4104);
    // Handle all localized strings.
  }

  /**
   * Constructor is private to ensure that no instances of this class will be created.
   */
  private SystemManagementMessages( ) {
    // Nothing to do.
  }
}