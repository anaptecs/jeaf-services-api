/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 * 
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import com.anaptecs.jeaf.xfun.api.checks.Assert;

/**
 * Class defines the context information that may be required to access an identity provider.
 * 
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */

public class IdentityProvider extends IdentityProviderBase {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Initialize object. Nothing special to do.
   */
  protected IdentityProvider( IdentityProvider.BuilderBase pBuilder ) {
    super(pBuilder);
  }

  /**
   * Class implements builder to create a new instance of class IdentityProvider. As the class has readonly attributes
   * or associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static class Builder extends IdentityProvider.BuilderBase {
    /**
     * Use {@link #newBuilder()} instead of protected constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link #newBuilder(IdentityProvider)} instead of protected constructor to create new builder.
     */
    protected Builder( IdentityProvider pObject ) {
      super(pObject);
    }

    /**
     * Method returns a new builder.
     * 
     * @return {@link Builder} New builder that can be used to create new ImmutablePOJOParent objects.
     */
    public static Builder newBuilder( ) {
      return new Builder();
    }

    /**
     * Method creates a new builder and initialize it with the data from the passed object.
     * 
     * @param pObject Object that should be used to initialize the builder. The parameter may be null.
     * @return {@link Builder} New builder that can be used to create new POJOWithIDnMethod objects. The method never
     * returns null.
     */
    public static Builder newBuilder( IdentityProvider pObject ) {
      return new Builder(pObject);
    }
  }

  /**
   * Method returns the login protocol that is used for this identity provider. This depends on the identity provider
   * implementation.
   * 
   * @return {@link LoginProtocol} Login protocol that should be used for this identity provider. The method never
   * returns null.
   */
  @Override
  public LoginProtocol getLoginProtocol( ) {
    LoginProtocol lLoginProtocol;
    IdentityProviderImplementationType lImplementationType = this.getImplementation();
    switch (lImplementationType) {
      case ActiveDirectory:
        lLoginProtocol = LoginProtocol.JAAS;
        break;

      case UserManagement:
        lLoginProtocol = LoginProtocol.JAAS;
        break;

      case OAuth:
        lLoginProtocol = LoginProtocol.JAAS;
        break;

      default:
        lLoginProtocol = null;
        Assert.unexpectedEnumLiteral(lImplementationType);
    }
    return lLoginProtocol;
  }
}
