/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import java.util.List;

import com.anaptecs.jeaf.core.api.Service;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.xfun.types.Period;

/**
 * The LocalizationAdminService is part of JEAF's dynamic multi language support. Therefore the service provides methods
 * to change localized messages at runtime.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public interface LocalizationAdminService extends Service {
  /**
   * Method creates a new application localization from the passed object. Any objects that may be referenced by the
   * passed object will be ignored.
   *
   * @param pApplication ApplicationLocalization object that contains all the localized messages of the application. The
   * parameter must not be null.
   * @return {@link ApplicationLocalization} Application localization that was created from the passed object. The
   * method also returns all depending objects. The method never returns null.
   */
  ApplicationLocalization createApplicationLocalization( ApplicationLocalization pApplication )
    throws LocalizationApplicationException;

  /**
   * Method returns the message definitions of all application localizations that are currently valid (depending on the
   * validity period). This method is intended to be used to update the message repository with the current
   * localizations at runtime.
   *
   * @return {@link List<MessageDefinition>} List with all valid message definitions. The method never returns null.
   */
  List<MessageDefinition> getAllMessageDefinitions( );

  /**
   * Method returns the application localization for the passed service object id.
   *
   * @param pServiceObjectID ID of the application localization that should be returned. The parameter must not be null.
   * @param pLoadStrategy Parameter defines which dependent objects of an application localization should also be
   * loaded. The parameter may be null. In this case no dependent objects will be loaded.
   * @return {@link ApplicationLocalization} Application localization for the passed service object id. The method never
   * returns null.
   */
  ApplicationLocalization getApplicationLocalization( ServiceObjectID pServiceObjectID,
      LocalizationLoadStrategy pLoadStrategy );

  /**
   * Method returns all localization data for the application with the passed id. If the application has localizations
   * for more than one validity period the data for all validity periods will be returned.
   *
   * @param pApplicationID ID of the applications whose localization data should be returned. The parameter must not be
   * null.
   * @param pLoadStrategy Parameter defines which dependent objects of an application localization should also be
   * loaded. The parameter may be null. In this case no dependent objects will be loaded.
   * @return {@link ApplicationLocalization} Application localization for the application with the passed ID. The method
   * returns null, if no application localization could be found.
   */
  ApplicationLocalization getApplicationLocalization( String pApplicationID, LocalizationLoadStrategy pLoadStrategy );

  /**
   * Method returns the localization data of all applications. If an application has localizations for more than one
   * validity period the data for all validity periods will be returned.
   *
   * @return {@link List<ApplicationLocalization>} List with the localization data of all applications. The method never
   * returns null.
   */
  List<ApplicationLocalization> getAllApplicationLocalizations( );

  /**
   * Method creates an new validity period for the passed application with the passed dates. The caller has to take care
   * that the new period does not overlap with existing periods. When creating an new validity period all existing
   * message folders and its messages will be cloned. If more than one validity period exists for an application the
   * current will be used (if there is no current one an exception will be thrown).
   *
   * @param pApplicationLocalization Application for which a new validity period should be created. The parameter must
   * not be null.
   * @param pValidity Validity period of the new period. The new period must not overlap with existing periods and must
   * not be null.
   * @param pDescription Description of the localization validity. The parameter may be null.
   * @return {@link LocalizationValidity} Created localization validity from the passed data. The method never returns
   * null.
   */
  LocalizationValidity createLocalizationValidity( ApplicationLocalization pApplicationLocalization, Period pValidity,
      String pDescription )
    throws LocalizationApplicationException;

  /**
   * Method updates the passed validity period. The method does not update any message folders or message definitions.
   * The validity period to update must already exist.
   *
   * @param pLocalizationValidity Localization validity that should be updated to the values of this object. The
   * parameter must not be null.
   */
  void updateLocalizationValidity( LocalizationValidity pLocalizationValidity );

  /**
   * Method adds the passed message folder to the passed validity period. If the message folder also contains message
   * definitions they will be added too.
   *
   * @param pFolder Object describing the message folder that should be created. The parameter must not be null.
   * @param pLocalizationValidity Localization validity to which the passed message folder should be added. The
   * parameter must not be null.
   * @return {@link MessageFolder} Message folder that was created from the passed data and added to the passed
   * localization validity. The method never returns null.
   */
  MessageFolder addMessageFolder( MessageFolder pFolder, LocalizationValidity pLocalizationValidity );

  /**
   * Method adds the passed message folder to the passed parent message folder. If the message folder also contains
   * message definitions they will be added too.
   *
   * @param pFolder Object describing the message folder that should be created. The parameter must not be null.
   * @param pParentFolder Message folder to which the passed message folder should be added as child. The parameter must
   * not be null.
   * @return {@link MessageFolder} Message folder that was created from the passed objects. The method never returns
   * null.
   */
  MessageFolder addMessageFolder( MessageFolder pFolder, MessageFolder pParentFolder );

  /**
   * Method adds the passed message definition to the passed message folder.
   *
   * @param pMessageDefinition Message definition that should be added. The messageID and its name must be unique within
   * the validity period to which it belongs. The parameter must not be null.
   * @param pFolder Message folder to which the new message definition should be added. The parameter must not be null
   * and the message folder must already exist.
   * @return {@link MessageDefinition} Message definition that was created from the passed object. The method never
   * returns null.
   */
  MessageDefinition addMessageDefinition( MessageDefinition pMessageDefinition, MessageFolder pFolder );

  /**
   * Method updates an existing message definition to the passed values. Thereby the messageID and the name can not be
   * changed. Changes to these attributes will be ignored.
   *
   * @param pMessageDefinition Object describing the message definition that should be updated. The parameter must not
   * be null.
   */
  void updateMessageDefinition( MessageDefinition pMessageDefinition );
}