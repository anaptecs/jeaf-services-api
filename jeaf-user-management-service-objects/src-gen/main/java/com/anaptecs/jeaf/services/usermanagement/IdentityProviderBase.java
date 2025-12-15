/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObject;
import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.Identifiable;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

/**
 * Class defines the context information that may be required to access an identity provider.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public abstract class IdentityProviderBase implements ServiceObject, Identifiable<ServiceObjectID> {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "name".
   */
  public static final String NAME = "name";

  /**
   * Constant for the name of attribute "providerURL".
   */
  public static final String PROVIDERURL = "providerURL";

  /**
   * Constant for the name of attribute "searchBase".
   */
  public static final String SEARCHBASE = "searchBase";

  /**
   * Constant for the name of attribute "domain".
   */
  public static final String DOMAIN = "domain";

  /**
   * Constant for the name of attribute "user".
   */
  public static final String USER = "user";

  /**
   * Constant for the name of attribute "password".
   */
  public static final String PASSWORD = "password";

  /**
   * Constant for the name of attribute "connectTimeout".
   */
  public static final String CONNECTTIMEOUT = "connectTimeout";

  /**
   * Constant for the name of attribute "readTimeout".
   */
  public static final String READTIMEOUT = "readTimeout";

  /**
   * Constant for the name of attribute "acceptAllCertificates".
   */
  public static final String ACCEPTALLCERTIFICATES = "acceptAllCertificates";

  /**
   * Constant for the name of attribute "defaultLoginProvider".
   */
  public static final String DEFAULTLOGINPROVIDER = "defaultLoginProvider";

  /**
   * Constant for the name of attribute "requestParameters".
   */
  public static final String REQUESTPARAMETERS = "requestParameters";

  /**
   * Constant for the name of attribute "defaultDirectoryService".
   */
  public static final String DEFAULTDIRECTORYSERVICE = "defaultDirectoryService";

  /**
   * Constant for the name of attribute "providerCertificate".
   */
  public static final String PROVIDERCERTIFICATE = "providerCertificate";

  /**
   * Constant for the name of attribute "implementation".
   */
  public static final String IMPLEMENTATION = "implementation";

  /**
   * Constant for the name of attribute "disableValidityCheck".
   */
  public static final String DISABLEVALIDITYCHECK = "disableValidityCheck";

  /**
   * Constant for the name of attribute "clientSecret".
   */
  public static final String CLIENTSECRET = "clientSecret";

  /**
   * Constant for the name of attribute "allowEMailLogin".
   */
  public static final String ALLOWEMAILLOGIN = "allowEMailLogin";

  /**
   * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
   */
  private final ServiceObjectID objectID;

  private String name;

  /**
   * URL of the server of the identity provider e.g. &quot;ldaps://cloud.weeasy.de&quot;
   */
  private String providerURL;

  /**
   * Optional attribute defines the search base for accessing identities. This attribute is required in case of ldap
   * based identity providers.
   */
  private String searchBase;

  /**
   * Domain to which the identity provider server belongs to.
   */
  private String domain;

  /**
   * Technical user that should be used to access the identity provider. The attribute may be null.
   */
  private String user;

  private String password;

  /**
   * Connection timeout when trying to access the identity provider. The attribute may be null.
   */
  private Integer connectTimeout;

  /**
   * Read timeout for queries using the identity provider. The attribute may be null.
   */
  private Integer readTimeout;

  /**
   * If attribute is set to true then all SSL certificates are accepted not matter if they are valid or not. This
   * feature is intended to be used in non production environments.
   */
  private Boolean acceptAllCertificates;

  private Boolean defaultLoginProvider;

  /**
   * List with all request parameters that should be passed to the identity provider on authentication requests.
   */
  private List<IdpRequestParameter> requestParameters;

  private Boolean defaultDirectoryService;

  /**
   * Certificate of the identity provider.
   */
  private String providerCertificate;

  private IdentityProviderImplementationType implementation;

  /**
   * Flag allows to disable validity checks inside SAML identity providers. This flag is intended to be used for test
   * purposes only.
   */
  private Boolean disableValidityCheck;

  /**
   * Client secret is used in case of OAuth.
   */
  private String clientSecret;

  /**
   * true if login with the email address is allowed, otherwise false.
   */
  private Boolean allowEMailLogin;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected IdentityProviderBase( ) {
    objectID = null;
    requestParameters = new ArrayList<>();
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected IdentityProviderBase( BuilderBase pBuilder ) {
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
    name = pBuilder.name;
    providerURL = pBuilder.providerURL;
    searchBase = pBuilder.searchBase;
    domain = pBuilder.domain;
    user = pBuilder.user;
    password = pBuilder.password;
    connectTimeout = pBuilder.connectTimeout;
    readTimeout = pBuilder.readTimeout;
    acceptAllCertificates = pBuilder.acceptAllCertificates;
    defaultLoginProvider = pBuilder.defaultLoginProvider;
    requestParameters = (pBuilder.requestParameters == null) ? new ArrayList<>() : pBuilder.requestParameters;
    defaultDirectoryService = pBuilder.defaultDirectoryService;
    providerCertificate = pBuilder.providerCertificate;
    implementation = pBuilder.implementation;
    disableValidityCheck = pBuilder.disableValidityCheck;
    clientSecret = pBuilder.clientSecret;
    allowEMailLogin = pBuilder.allowEMailLogin;
  }

  /**
   * Class implements builder to create a new instance of class IdentityProvider. As the class has read only attributes
   * or associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static abstract class BuilderBase {
    /**
     * Reference to the identifier of this object. The reference may be null since an id is not mandatory.
     */
    private ObjectIdentity<?> objectID;

    private String name;

    /**
     * URL of the server of the identity provider e.g. &quot;ldaps://cloud.weeasy.de&quot;
     */
    private String providerURL;

    /**
     * Optional attribute defines the search base for accessing identities. This attribute is required in case of ldap
     * based identity providers.
     */
    private String searchBase;

    /**
     * Domain to which the identity provider server belongs to.
     */
    private String domain;

    /**
     * Technical user that should be used to access the identity provider. The attribute may be null.
     */
    private String user;

    private String password;

    /**
     * Connection timeout when trying to access the identity provider. The attribute may be null.
     */
    private Integer connectTimeout;

    /**
     * Read timeout for queries using the identity provider. The attribute may be null.
     */
    private Integer readTimeout;

    /**
     * If attribute is set to true then all SSL certificates are accepted not matter if they are valid or not. This
     * feature is intended to be used in non production environments.
     */
    private Boolean acceptAllCertificates;

    private Boolean defaultLoginProvider;

    /**
     * List with all request parameters that should be passed to the identity provider on authentication requests.
     */
    private List<IdpRequestParameter> requestParameters;

    private Boolean defaultDirectoryService;

    /**
     * Certificate of the identity provider.
     */
    private String providerCertificate;

    private IdentityProviderImplementationType implementation;

    /**
     * Flag allows to disable validity checks inside SAML identity providers. This flag is intended to be used for test
     * purposes only.
     */
    private Boolean disableValidityCheck;

    /**
     * Client secret is used in case of OAuth.
     */
    private String clientSecret;

    /**
     * true if login with the email address is allowed, otherwise false.
     */
    private Boolean allowEMailLogin;

    /**
     * Use {@link IdentityProvider.builder()} instead of protected constructor to create new builder.
     */
    protected BuilderBase( ) {
    }

    /**
     * Use {@link IdentityProvider.builder(IdentityProvider)} instead of protected constructor to create new builder.
     */
    protected BuilderBase( IdentityProviderBase pObject ) {
      if (pObject != null) {
        // Read attribute values from passed object.
        objectID = pObject.objectID;
        this.setName(pObject.name);
        this.setProviderURL(pObject.providerURL);
        this.setSearchBase(pObject.searchBase);
        this.setDomain(pObject.domain);
        this.setUser(pObject.user);
        this.setPassword(pObject.password);
        this.setConnectTimeout(pObject.connectTimeout);
        this.setReadTimeout(pObject.readTimeout);
        this.setAcceptAllCertificates(pObject.acceptAllCertificates);
        this.setDefaultLoginProvider(pObject.defaultLoginProvider);
        this.setRequestParameters(pObject.requestParameters);
        this.setDefaultDirectoryService(pObject.defaultDirectoryService);
        this.setProviderCertificate(pObject.providerCertificate);
        this.setImplementation(pObject.implementation);
        this.setDisableValidityCheck(pObject.disableValidityCheck);
        this.setClientSecret(pObject.clientSecret);
        this.setAllowEMailLogin(pObject.allowEMailLogin);
      }
    }

    /**
     * Method sets the identifier for the object created using the builder. The reference may be null since an id is not
     * mandatory.
     */
    public BuilderBase setID( ObjectIdentity<?> pObjectID ) {
      objectID = pObjectID;
      return this;
    }

    /**
     * Method sets attribute {@link #name}.<br/>
     *
     * @param pName Value to which {@link #name} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setName( String pName ) {
      // Assign value to attribute
      name = pName;
      return this;
    }

    /**
     * Method sets attribute {@link #providerURL}.<br/>
     *
     * @param pProviderURL Value to which {@link #providerURL} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setProviderURL( String pProviderURL ) {
      // Assign value to attribute
      providerURL = pProviderURL;
      return this;
    }

    /**
     * Method sets attribute {@link #searchBase}.<br/>
     *
     * @param pSearchBase Value to which {@link #searchBase} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setSearchBase( String pSearchBase ) {
      // Assign value to attribute
      searchBase = pSearchBase;
      return this;
    }

    /**
     * Method sets attribute {@link #domain}.<br/>
     *
     * @param pDomain Value to which {@link #domain} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setDomain( String pDomain ) {
      // Assign value to attribute
      domain = pDomain;
      return this;
    }

    /**
     * Method sets attribute {@link #user}.<br/>
     *
     * @param pUser Value to which {@link #user} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setUser( String pUser ) {
      // Assign value to attribute
      user = pUser;
      return this;
    }

    /**
     * Method sets attribute {@link #password}.<br/>
     *
     * @param pPassword Value to which {@link #password} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setPassword( String pPassword ) {
      // Assign value to attribute
      password = pPassword;
      return this;
    }

    /**
     * Method sets attribute {@link #connectTimeout}.<br/>
     *
     * @param pConnectTimeout Value to which {@link #connectTimeout} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setConnectTimeout( Integer pConnectTimeout ) {
      // Assign value to attribute
      connectTimeout = pConnectTimeout;
      return this;
    }

    /**
     * Method sets attribute {@link #readTimeout}.<br/>
     *
     * @param pReadTimeout Value to which {@link #readTimeout} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setReadTimeout( Integer pReadTimeout ) {
      // Assign value to attribute
      readTimeout = pReadTimeout;
      return this;
    }

    /**
     * Method sets attribute {@link #acceptAllCertificates}.<br/>
     *
     * @param pAcceptAllCertificates Value to which {@link #acceptAllCertificates} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setAcceptAllCertificates( Boolean pAcceptAllCertificates ) {
      // Assign value to attribute
      acceptAllCertificates = pAcceptAllCertificates;
      return this;
    }

    /**
     * Method sets attribute {@link #defaultLoginProvider}.<br/>
     *
     * @param pDefaultLoginProvider Value to which {@link #defaultLoginProvider} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setDefaultLoginProvider( Boolean pDefaultLoginProvider ) {
      // Assign value to attribute
      defaultLoginProvider = pDefaultLoginProvider;
      return this;
    }

    /**
     * Method sets association {@link #requestParameters}.<br/>
     *
     * @param pRequestParameters Collection to which {@link #requestParameters} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setRequestParameters( List<IdpRequestParameter> pRequestParameters ) {
      // To ensure immutability we have to copy the content of the passed collection.
      if (pRequestParameters != null) {
        requestParameters = new ArrayList<IdpRequestParameter>(pRequestParameters);
      }
      else {
        requestParameters = null;
      }
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #requestParameters}.<br/>
     *
     * @param pRequestParameters Array of objects that should be added to {@link #requestParameters}. The parameter may
     * be null.
     * @return {@link BuilderBase} Instance of this builder to support chaining. Method never returns null.
     */
    public BuilderBase addToRequestParameters( IdpRequestParameter... pRequestParameters ) {
      if (pRequestParameters != null) {
        if (requestParameters == null) {
          requestParameters = new ArrayList<IdpRequestParameter>();
        }
        requestParameters.addAll(Arrays.asList(pRequestParameters));
      }
      return this;
    }

    /**
     * Method sets attribute {@link #defaultDirectoryService}.<br/>
     *
     * @param pDefaultDirectoryService Value to which {@link #defaultDirectoryService} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setDefaultDirectoryService( Boolean pDefaultDirectoryService ) {
      // Assign value to attribute
      defaultDirectoryService = pDefaultDirectoryService;
      return this;
    }

    /**
     * Method sets attribute {@link #providerCertificate}.<br/>
     *
     * @param pProviderCertificate Value to which {@link #providerCertificate} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setProviderCertificate( String pProviderCertificate ) {
      // Assign value to attribute
      providerCertificate = pProviderCertificate;
      return this;
    }

    /**
     * Method sets association {@link #implementation}.<br/>
     *
     * @param pImplementation Value to which {@link #implementation} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setImplementation( IdentityProviderImplementationType pImplementation ) {
      implementation = pImplementation;
      return this;
    }

    /**
     * Method sets attribute {@link #disableValidityCheck}.<br/>
     *
     * @param pDisableValidityCheck Value to which {@link #disableValidityCheck} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setDisableValidityCheck( Boolean pDisableValidityCheck ) {
      // Assign value to attribute
      disableValidityCheck = pDisableValidityCheck;
      return this;
    }

    /**
     * Method sets attribute {@link #clientSecret}.<br/>
     *
     * @param pClientSecret Value to which {@link #clientSecret} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setClientSecret( String pClientSecret ) {
      // Assign value to attribute
      clientSecret = pClientSecret;
      return this;
    }

    /**
     * Method sets attribute {@link #allowEMailLogin}.<br/>
     *
     * @param pAllowEMailLogin Value to which {@link #allowEMailLogin} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setAllowEMailLogin( Boolean pAllowEMailLogin ) {
      // Assign value to attribute
      allowEMailLogin = pAllowEMailLogin;
      return this;
    }

    /**
     * Method creates a new instance of class IdentityProvider. The object will be initialized with the values of the
     * builder.
     *
     * @return IdentityProvider Created object. The method never returns null.
     */
    public IdentityProvider build( ) {
      return new IdentityProvider(this);
    }

    /**
     * Method creates a new validated instance of class IdentityProvider. The object will be initialized with the values
     * of the builder and validated afterwards.
     *
     * @return IdentityProvider Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public IdentityProvider buildValidated( ) throws ConstraintViolationException {
      IdentityProvider lPOJO = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lPOJO);
      return lPOJO;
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
   * Method returns attribute {@link #name}.<br/>
   *
   * @return {@link String} Value to which {@link #name} is set.
   */
  public String getName( ) {
    return name;
  }

  /**
   * Method sets attribute {@link #name}.<br/>
   *
   * @param pName Value to which {@link #name} should be set.
   */
  public void setName( String pName ) {
    // Assign value to attribute
    name = pName;
  }

  /**
   * Method returns attribute {@link #providerURL}.<br/>
   * URL of the server of the identity provider e.g. &quot;ldaps://cloud.weeasy.de&quot;
   *
   * @return {@link String} Value to which {@link #providerURL} is set.
   */
  public String getProviderURL( ) {
    return providerURL;
  }

  /**
   * Method sets attribute {@link #providerURL}.<br/>
   * URL of the server of the identity provider e.g. &quot;ldaps://cloud.weeasy.de&quot;
   *
   * @param pProviderURL Value to which {@link #providerURL} should be set.
   */
  public void setProviderURL( String pProviderURL ) {
    // Assign value to attribute
    providerURL = pProviderURL;
  }

  /**
   * Method returns attribute {@link #searchBase}.<br/>
   * Optional attribute defines the search base for accessing identities. This attribute is required in case of ldap
   * based identity providers.
   *
   * @return {@link String} Value to which {@link #searchBase} is set.
   */
  public String getSearchBase( ) {
    return searchBase;
  }

  /**
   * Method sets attribute {@link #searchBase}.<br/>
   * Optional attribute defines the search base for accessing identities. This attribute is required in case of ldap
   * based identity providers.
   *
   * @param pSearchBase Value to which {@link #searchBase} should be set.
   */
  public void setSearchBase( String pSearchBase ) {
    // Assign value to attribute
    searchBase = pSearchBase;
  }

  /**
   * Method returns attribute {@link #domain}.<br/>
   * Domain to which the identity provider server belongs to.
   *
   * @return {@link String} Value to which {@link #domain} is set.
   */
  public String getDomain( ) {
    return domain;
  }

  /**
   * Method sets attribute {@link #domain}.<br/>
   * Domain to which the identity provider server belongs to.
   *
   * @param pDomain Value to which {@link #domain} should be set.
   */
  public void setDomain( String pDomain ) {
    // Assign value to attribute
    domain = pDomain;
  }

  /**
   * Method returns attribute {@link #user}.<br/>
   * Technical user that should be used to access the identity provider. The attribute may be null.
   *
   * @return {@link String} Value to which {@link #user} is set.
   */
  public String getUser( ) {
    return user;
  }

  /**
   * Method sets attribute {@link #user}.<br/>
   * Technical user that should be used to access the identity provider. The attribute may be null.
   *
   * @param pUser Value to which {@link #user} should be set.
   */
  public void setUser( String pUser ) {
    // Assign value to attribute
    user = pUser;
  }

  /**
   * Method returns attribute {@link #password}.<br/>
   *
   * @return {@link String} Value to which {@link #password} is set.
   */
  public String getPassword( ) {
    return password;
  }

  /**
   * Method sets attribute {@link #password}.<br/>
   *
   * @param pPassword Value to which {@link #password} should be set.
   */
  public void setPassword( String pPassword ) {
    // Assign value to attribute
    password = pPassword;
  }

  /**
   * Method returns attribute {@link #connectTimeout}.<br/>
   * Connection timeout when trying to access the identity provider. The attribute may be null.
   *
   * @return {@link Integer} Value to which {@link #connectTimeout} is set.
   */
  public Integer getConnectTimeout( ) {
    return connectTimeout;
  }

  /**
   * Method sets attribute {@link #connectTimeout}.<br/>
   * Connection timeout when trying to access the identity provider. The attribute may be null.
   *
   * @param pConnectTimeout Value to which {@link #connectTimeout} should be set.
   */
  public void setConnectTimeout( Integer pConnectTimeout ) {
    // Assign value to attribute
    connectTimeout = pConnectTimeout;
  }

  /**
   * Method returns attribute {@link #readTimeout}.<br/>
   * Read timeout for queries using the identity provider. The attribute may be null.
   *
   * @return {@link Integer} Value to which {@link #readTimeout} is set.
   */
  public Integer getReadTimeout( ) {
    return readTimeout;
  }

  /**
   * Method sets attribute {@link #readTimeout}.<br/>
   * Read timeout for queries using the identity provider. The attribute may be null.
   *
   * @param pReadTimeout Value to which {@link #readTimeout} should be set.
   */
  public void setReadTimeout( Integer pReadTimeout ) {
    // Assign value to attribute
    readTimeout = pReadTimeout;
  }

  /**
   * Method returns attribute {@link #acceptAllCertificates}.<br/>
   * If attribute is set to true then all SSL certificates are accepted not matter if they are valid or not. This
   * feature is intended to be used in non production environments.
   *
   * @return {@link Boolean} Value to which {@link #acceptAllCertificates} is set.
   */
  public Boolean getAcceptAllCertificates( ) {
    return acceptAllCertificates;
  }

  /**
   * Method sets attribute {@link #acceptAllCertificates}.<br/>
   * If attribute is set to true then all SSL certificates are accepted not matter if they are valid or not. This
   * feature is intended to be used in non production environments.
   *
   * @param pAcceptAllCertificates Value to which {@link #acceptAllCertificates} should be set.
   */
  public void setAcceptAllCertificates( Boolean pAcceptAllCertificates ) {
    // Assign value to attribute
    acceptAllCertificates = pAcceptAllCertificates;
  }

  /**
   * Method returns attribute {@link #defaultLoginProvider}.<br/>
   *
   * @return {@link Boolean} Value to which {@link #defaultLoginProvider} is set.
   */
  public Boolean getDefaultLoginProvider( ) {
    return defaultLoginProvider;
  }

  /**
   * Method sets attribute {@link #defaultLoginProvider}.<br/>
   *
   * @param pDefaultLoginProvider Value to which {@link #defaultLoginProvider} should be set.
   */
  public void setDefaultLoginProvider( Boolean pDefaultLoginProvider ) {
    // Assign value to attribute
    defaultLoginProvider = pDefaultLoginProvider;
  }

  /**
   * Method returns association {@link #requestParameters}.<br/>
   * List with all request parameters that should be passed to the identity provider on authentication requests.
   *
   * @return {@link List<IdpRequestParameter>} Value to which {@link #requestParameters} is set. The method never
   * returns null and the returned collection is unmodifiable.
   */
  public List<IdpRequestParameter> getRequestParameters( ) {
    // Return all IdpRequestParameter objects as unmodifiable collection.
    return Collections.unmodifiableList(requestParameters);
  }

  /**
   * Method adds the passed object to {@link #requestParameters}.
   *
   * @param pRequestParameters Object that should be added to {@link #requestParameters}. The parameter must not be
   * null.
   */
  public void addToRequestParameters( IdpRequestParameter pRequestParameters ) {
    // Check parameter "pRequestParameters" for invalid value null.
    Check.checkInvalidParameterNull(pRequestParameters, "pRequestParameters");
    // Add passed object to collection of associated IdpRequestParameter objects.
    requestParameters.add(pRequestParameters);
  }

  /**
   * Method adds all passed objects to {@link #requestParameters}.
   *
   * @param pRequestParameters Collection with all objects that should be added to {@link #requestParameters}. The
   * parameter must not be null.
   */
  public void addToRequestParameters( Collection<IdpRequestParameter> pRequestParameters ) {
    // Check parameter "pRequestParameters" for invalid value null.
    Check.checkInvalidParameterNull(pRequestParameters, "pRequestParameters");
    // Add all passed objects.
    for (IdpRequestParameter lNextObject : pRequestParameters) {
      this.addToRequestParameters(lNextObject);
    }
  }

  /**
   * Method removes the passed object from {@link #requestParameters}.<br/>
   *
   * @param pRequestParameters Object that should be removed from {@link #requestParameters}. The parameter must not be
   * null.
   */
  public void removeFromRequestParameters( IdpRequestParameter pRequestParameters ) {
    // Check parameter for invalid value null.
    Check.checkInvalidParameterNull(pRequestParameters, "pRequestParameters");
    // Remove passed object from collection of associated IdpRequestParameter objects.
    requestParameters.remove(pRequestParameters);
  }

  /**
   * Method removes all objects from {@link #requestParameters}.
   */
  public void clearRequestParameters( ) {
    // Remove all objects from association "requestParameters".
    requestParameters.clear();
  }

  /**
   * Method returns attribute {@link #defaultDirectoryService}.<br/>
   *
   * @return {@link Boolean} Value to which {@link #defaultDirectoryService} is set.
   */
  public Boolean getDefaultDirectoryService( ) {
    return defaultDirectoryService;
  }

  /**
   * Method sets attribute {@link #defaultDirectoryService}.<br/>
   *
   * @param pDefaultDirectoryService Value to which {@link #defaultDirectoryService} should be set.
   */
  public void setDefaultDirectoryService( Boolean pDefaultDirectoryService ) {
    // Assign value to attribute
    defaultDirectoryService = pDefaultDirectoryService;
  }

  /**
   * Method returns attribute {@link #providerCertificate}.<br/>
   * Certificate of the identity provider.
   *
   * @return {@link String} Value to which {@link #providerCertificate} is set.
   */
  public String getProviderCertificate( ) {
    return providerCertificate;
  }

  /**
   * Method sets attribute {@link #providerCertificate}.<br/>
   * Certificate of the identity provider.
   *
   * @param pProviderCertificate Value to which {@link #providerCertificate} should be set.
   */
  public void setProviderCertificate( String pProviderCertificate ) {
    // Assign value to attribute
    providerCertificate = pProviderCertificate;
  }

  /**
   * Method returns association {@link #implementation}.<br/>
   *
   * @return {@link IdentityProviderImplementationType} Value to which {@link #implementation} is set.
   */
  public IdentityProviderImplementationType getImplementation( ) {
    return implementation;
  }

  /**
   * Method sets association {@link #implementation}.<br/>
   *
   * @param pImplementation Value to which {@link #implementation} should be set.
   */
  public void setImplementation( IdentityProviderImplementationType pImplementation ) {
    // pImplementation must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pImplementation, "pImplementation");
    implementation = pImplementation;
  }

  /**
   * Method unsets {@link #implementation}.
   */
  public final void unsetImplementation( ) {
    implementation = null;
  }

  /**
   * Method returns attribute {@link #disableValidityCheck}.<br/>
   * Flag allows to disable validity checks inside SAML identity providers. This flag is intended to be used for test
   * purposes only.
   *
   * @return {@link Boolean} Value to which {@link #disableValidityCheck} is set.
   */
  public Boolean getDisableValidityCheck( ) {
    return disableValidityCheck;
  }

  /**
   * Method sets attribute {@link #disableValidityCheck}.<br/>
   * Flag allows to disable validity checks inside SAML identity providers. This flag is intended to be used for test
   * purposes only.
   *
   * @param pDisableValidityCheck Value to which {@link #disableValidityCheck} should be set.
   */
  public void setDisableValidityCheck( Boolean pDisableValidityCheck ) {
    // Assign value to attribute
    disableValidityCheck = pDisableValidityCheck;
  }

  /**
   * Method returns attribute {@link #clientSecret}.<br/>
   * Client secret is used in case of OAuth.
   *
   * @return {@link String} Value to which {@link #clientSecret} is set.
   */
  public String getClientSecret( ) {
    return clientSecret;
  }

  /**
   * Method sets attribute {@link #clientSecret}.<br/>
   * Client secret is used in case of OAuth.
   *
   * @param pClientSecret Value to which {@link #clientSecret} should be set.
   */
  public void setClientSecret( String pClientSecret ) {
    // Assign value to attribute
    clientSecret = pClientSecret;
  }

  /**
   * Method returns attribute {@link #allowEMailLogin}.<br/>
   * true if login with the email address is allowed, otherwise false.
   *
   * @return {@link Boolean} Value to which {@link #allowEMailLogin} is set.
   */
  public Boolean getAllowEMailLogin( ) {
    return allowEMailLogin;
  }

  /**
   * Method sets attribute {@link #allowEMailLogin}.<br/>
   * true if login with the email address is allowed, otherwise false.
   *
   * @param pAllowEMailLogin Value to which {@link #allowEMailLogin} should be set.
   */
  public void setAllowEMailLogin( Boolean pAllowEMailLogin ) {
    // Assign value to attribute
    allowEMailLogin = pAllowEMailLogin;
  }

  /**
   * Method returns the login protocol that is used for this identity provider. This depends on the identity provider
   * implementation.
   *
   * @return {@link LoginProtocol} Login protocol that should be used for this identity provider. The method never
   * returns null.
   */
  public abstract LoginProtocol getLoginProtocol( );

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
    lBuilder.append("name: ");
    lBuilder.append(name);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("providerURL: ");
    lBuilder.append(providerURL);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("searchBase: ");
    lBuilder.append(searchBase);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("domain: ");
    lBuilder.append(domain);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("user: ");
    lBuilder.append(user);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("password: ");
    lBuilder.append(password);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("connectTimeout: ");
    lBuilder.append(connectTimeout);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("readTimeout: ");
    lBuilder.append(readTimeout);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("acceptAllCertificates: ");
    lBuilder.append(acceptAllCertificates);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("defaultLoginProvider: ");
    lBuilder.append(defaultLoginProvider);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("defaultDirectoryService: ");
    lBuilder.append(defaultDirectoryService);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("providerCertificate: ");
    lBuilder.append(providerCertificate);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("disableValidityCheck: ");
    lBuilder.append(disableValidityCheck);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("clientSecret: ");
    lBuilder.append(clientSecret);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("allowEMailLogin: ");
    lBuilder.append(allowEMailLogin);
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
   * @return {@link Builder} New builder that can be used to create new IdentityProvider objects. The method never
   * returns null.
   */
  public IdentityProvider.Builder toBuilder( ) {
    return new IdentityProvider.Builder((IdentityProvider) this);
  }
}