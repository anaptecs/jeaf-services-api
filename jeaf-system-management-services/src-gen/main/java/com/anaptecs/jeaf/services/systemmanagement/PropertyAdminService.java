/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import java.util.Set;

import com.anaptecs.jeaf.core.api.Service;
import com.anaptecs.jeaf.xfun.api.common.ComponentID;

/**
 * PropertyAdminService provides methods to manage the properties of JEAF Components. Therefore the service provides
 * several methods to access and change the settings for a component and its properties. In order to provide a dynamic
 * property feature that will survive reboots of the systems, all information about a component and its properties will
 * be stored in a database.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public interface PropertyAdminService extends Service {
  /**
   * Method returns the ComponentInfo object for the passed ComponentID object.<br/>
   * <br/>
   * @param pComponentID ComponentID of the Component whose ComponentInfo object should be returned. The parameter must
   * not be null.<br/>
   * @return ComponentInfo object for the passed ComponentID. The method returns null if no ComponentInfo could be
   * found.
   *
   * @param pComponentID ComponentID of the component whose component info object should be returned. The parameter must
   * not be null.
   * @return {@link ComponentInfo}
   */
  ComponentInfo getComponentInfo( ComponentID pComponentID );

  /**
   * Method creates an new ComponentInfo object. Besides the object itself the method also creates new persistent
   * properties for every Property object that belongs to the ComponentInfo object.<br/>
   * <br/>
   * @param pComponentInfo ComponentInfo object whose attributes and properties will be saved. The parameter must not be
   * null.<br/>
   * @return ComponentInfo object describing the created object in the database. This object is not the same as the one
   * that was passed to the method. The passed ComponentInfo object should not be used any longer since its data was not
   * updated. The method never returns null.
   *
   * @param pComponentInfo Component info object whose attributes and properties will be saved. The parameter must not
   * be null.
   * @return {@link ComponentInfo}
   */
  ComponentInfo createComponentInfo( ComponentInfo pComponentInfo );

  /**
   * Method returns all ComponentInfo objects that can be found within the database.<br/>
   * <br/>
   * @return Set of all ComponentInfo objects that can be found. The method never returns null. In case that no objects
   * can be found the returned Set is empty.
   *
   * @return {@link Set<ComponentInfo>} All ComponentInfo objects that could be found. The method never returns null. In
   * case that no objects could be found the returned set is empty.
   */
  Set<ComponentInfo> getAllComponentInfos( );

  /**
   * Method updates the passed ComponentInfo object in the database to the values of the passed object. The method does
   * not change any properties of the component.<br/>
   * <br/>
   * @param pComponentInfo ComponentInfo object whose data should be used to update the ComponentInfo in the database.
   * The passed ComponentInfo has to be retrieved using the Service's Method <code>getComponentInfo(...)</code>. The
   * parameter must not be null and must have a valid service object id.<br/>
   * @return ComponentInfo object describing the updated object in the database. This object is not the same as the one
   * that was passed to the method. The passed ComponentInfo object should not be used any longer since its data was not
   * updated. The method never returns null.
   *
   * @param pComponentInfo ComponentInfo object whose data should be used to update the component info in the database.
   * The passed component info has to be retrieved using the service's method <code>getComponentInfo(...)</code>. The
   * parameter must not be null and must have a valid service object id.
   * @return {@link ComponentInfo}
   */
  ComponentInfo updateComponentInfo( ComponentInfo pComponentInfo );

  /**
   * Method removes the passed ComponentInfo object and all its properties from the database.<br/>
   * <br/>
   * @param pComponentInfo ComponentInfo object that should be removed from the database. The parameter must not be null
   * and must have a valid ServiceObjectID.
   *
   * @param pComponentInfo ComponentInfo object that should be removed from the database. The parameter must not be null
   * and must have a valid service object id.
   */
  void deleteComponentInfo( ComponentInfo pComponentInfo );

  /**
   * Method creates a new Property for the passed ComponentInfo.<br/>
   * <br/>
   * @throws PropertyApplicationException if a Property with the same name already exists for the passed
   * ComponentInfo.<br/>
   * @param pProperty Object describing the new Property for the passed ComponentInfo. The parameter must not be
   * null.<br/>
   * @param pComponentInfo Object describing the ComponentInfo to which the new Property should be added. The parameter
   * must not be null and it has to have a valid ServiceObjectID.<br/>
   * @return Property object describing the created object in the database. This object is not the same as the one that
   * was passed to the method. The passed Property and ComponentInfo object should not be used any longer since its data
   * was not updated. The method never returns null.
   *
   * @param pProperty Object describing the new property for the passed component. The parameter must not be null.
   * @param pComponentInfo Object describing the component to which the new property should be added. The parameter must
   * not be null and it has to have a valid service object id.
   * @return {@link Property}
   */
  Property createProperty( Property pProperty, ComponentInfo pComponentInfo ) throws PropertyApplicationException;

  /**
   * Method updates the Property that is represented by this service object.<br/>
   * <br/>
   * @param pProperty Object describing the new values to which the Property should be updated. The parameter must not
   * be null and must have a valid ServiceObjectID.<br/>
   * @return Property object describing the updated object in the database. This object is not the same as the one that
   * was passed to the method. The passed Property object should not be used any longer since its data was not updated.
   * The method never returns null.
   *
   * @param pProperty Object describing the new values to which the property should be updates. The parameter must not
   * be null and must have a valid service object id.
   * @return {@link Property} Property object describing the updated object in the database. This object is not the same
   * as the one that was passed to the method. The passed Property object should not be used any longer since its data
   * was not updated. The method never returns null.
   */
  Property updateProperty( Property pProperty );

  /**
   * Method removes the passed Property from the database.<br/>
   * <br/>
   * @param pProperty Object describing the Property that should be removed from the database. The parameter must not be
   * null and must have a valid ServiceObjectID.
   *
   * @param pProperty Object describing the property that should be removed from the database. The parameter must not be
   * null and must have a valid service object id.
   */
  void deleteProperty( Property pProperty );
}