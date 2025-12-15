/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 * 
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

/**
 * This is the base class for all permissions. The class does not define which permission concept is used (class /
 * objects based authorizations or role based). This is defined by the class' subclasses. All permissions support a
 * concept called inheritance. If inheritance is enabled for a permission, the permission will be derived to all child
 * elements in the organization hierarchy.
 * 
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */

public class Permission extends PermissionBase {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Default constructor is only intended to be used for deserialization as many frameworks required that. For "normal"
   * object creation builder should be used instead.
   */
  protected Permission( ) {
    // Nothing to do.
  }

  /**
   * Initialize object. Nothing special to do.
   */
  protected Permission( Permission.BuilderBase pBuilder ) {
    super(pBuilder);
  }

  /**
   * Class implements builder to create a new instance of class Permission. As the class has readonly attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static class Builder extends Permission.BuilderBase {
    /**
     * Use {@link #newBuilder()} instead of protected constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link #newBuilder(Permission)} instead of protected constructor to create new builder.
     */
    protected Builder( Permission pObject ) {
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
    public static Builder newBuilder( Permission pObject ) {
      return new Builder(pObject);
    }
  }

  /**
   * Method checks if the permission is currently valid. Valid means that the current point of time is within the
   * defined validity period of the permission.
   * 
   * @return {@link Boolean} Method returns true if the permission is currently valid and false in all other cases.
   */
  @Override
  public boolean isCurrentlyValid( ) {
    return this.getValidity().isNowEnclosed();
  }
}
