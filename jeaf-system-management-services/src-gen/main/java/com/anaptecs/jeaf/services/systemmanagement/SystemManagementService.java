/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import java.util.Set;

import com.anaptecs.jeaf.core.api.Service;
import com.anaptecs.jeaf.xfun.api.health.HealthCheckResult;

/**
 * System Management Service provides methods to check the system's status. Therefore the service provides several
 * methods to access and check the system's components, services and service providers.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public interface SystemManagementService extends Service {
  /**
   * This method performs checks on all provided {@link ServiceInfo} objects of all {@link ComponentInfo} objects.<br/>
   * <br/>
   * @return <tt>Set</tt> of objects containing the results of the checks. The method may return an empty <tt>Set</tt>
   * but must not return null.
   *
   * @return {@link Set<HealthCheckResult>}
   */
  Set<HealthCheckResult> checkAllComponents( );

  /**
   * This method performs checks on the provided {@link ServiceInfo} objects of the passed {@link ComponentInfo}
   * object.<br/>
   * <br/>
   * @param pComponentInfo {@link ComponentInfo} whose available {@link ServiceInfo}<tt>s'</tt> states should be
   * checked. The passed parameter must not be null.<br/>
   * @return <tt>Set</tt> of objects containing the results of the checks. The method may return an empty <tt>Set</tt>
   * but must not return null.
   *
   * @param pComponentInfo
   * @return {@link Set<HealthCheckResult>}
   */
  Set<HealthCheckResult> checkComponent( ComponentInfo pComponentInfo );

  /**
   * This method performs checks on all {@link ServiceProviderInfo} objects.<br/>
   * <br/>
   * @return <tt>Set</tt> of objects containing the result of the checks. The method may return an empty <tt>Set</tt>
   * but must not return null.
   *
   * @return {@link Set<HealthCheckResult>}
   */
  Set<HealthCheckResult> checkAllServiceProviders( );

  /**
   * This method performs internal checks on the passed {@link ServiceInfo} object using <tt>LifecycleManager</tt>.<br/>
   * <br/>
   * @param pServiceInfo {@link ServiceInfo} whose state should be checked. The passed parameter must not be null.<br/>
   * @return {@link CheckResult} Object describing the result of the check. The method may return null. This means that
   * the service does not implement any checks.
   *
   * @param pServiceInfo
   * @return {@link HealthCheckResult}
   */
  HealthCheckResult checkService( ServiceInfo pServiceInfo );

  /**
   * This method performs internal checks on the passed {@link ServiceProviderInfo} object using
   * <tt>LifecycleManager</tt>.<br/>
   * <br/>
   * @param pServiceProviderInfo <tt>ServiceProvider</tt> that will be checked. The passed parameter must not be
   * null.<br/>
   * @return {@link CheckResult} object containing the result of the check.
   *
   * @param pServiceProviderInfo
   * @return {@link HealthCheckResult}
   */
  HealthCheckResult checkServiceProvider( ServiceProviderInfo pServiceProviderInfo );

  /**
   * This method gets all active {@link Component} objects from the <tt>LifecycleManager</tt> and transfers their
   * contents into {@link ComponentInfo} objects.<br/>
   * <br/>
   * @return <tt>Set</tt> containing {@link ComponentInfo} objects. The method will return an empty <tt>Set</tt> if no
   * active <tt>Components</tt> were found but must not return null.
   *
   * @return {@link Set<ComponentInfo>}
   */
  Set<ComponentInfo> getAllActiveComponents( );

  /**
   * This method gets all available {@link ServiceProvider} objects from the <tt>LifecycleManager</tt> and transfers
   * their contents into {@link ServiceProviderInfo} objects.<br/>
   * <br/>
   * @return <tt>Set</tt> containing {@link ServiceProviderInfo} objects. The method will return an empty <tt>Set</tt>
   * if no available <tt>ServiceProviders</tt> were found but must not return null.
   *
   * @return {@link Set<ServiceProviderInfo>}
   */
  Set<ServiceProviderInfo> getAllAvailableServiceProviders( );

  /**
   * This method gets all available {@link Service} objects from the <tt>LifecycleManager</tt> and transfers their
   * contents into {@link ServiceInfo} objects.<br/>
   * <br/>
   * @return <tt>Set</tt> containing {@link ServiceInfo} objects. The method will return an empty <tt>Set</tt> if no
   * available <tt>Services</tt> were found but must not return null.
   *
   * @return {@link Set<ServiceInfo>}
   */
  Set<ServiceInfo> getAllAvailableServices( );
}