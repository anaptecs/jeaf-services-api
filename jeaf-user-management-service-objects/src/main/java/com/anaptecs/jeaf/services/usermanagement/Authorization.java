/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 * 
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

/**
 * An authorization defines the period of time for which an authorization type is assigned to a role definition.
 * 
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */

public class Authorization extends AuthorizationBase {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Initialize object. Nothing special to do.
   */
  protected Authorization( Authorization.BuilderBase pBuilder ) {
    super(pBuilder);
  }

  /**
   * Class implements builder to create a new instance of class Authorization. As the class has readonly attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static class Builder extends Authorization.BuilderBase {
    /**
     * Use {@link #newBuilder()} instead of protected constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link #newBuilder(Authorization)} instead of protected constructor to create new builder.
     */
    protected Builder( Authorization pObject ) {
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
    public static Builder newBuilder( Authorization pObject ) {
      return new Builder(pObject);
    }
  }

  /**
   * Method checks if the authorization is currently valid. Valid means that the current point of time is within the
   * defined validity period of the authorization.
   * 
   * 
   * @return {@link Boolean} Method returns true if this authorization is currently valid and false in all other cases.
   * 
   */
  @Override
  public boolean isCurrentlyValid( ) {
    return this.getValidity().isNowEnclosed();
  }
}
