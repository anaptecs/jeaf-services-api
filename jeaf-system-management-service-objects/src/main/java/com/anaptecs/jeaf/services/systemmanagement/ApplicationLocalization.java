/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 * 
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.systemmanagement;

import java.util.Set;

/**
 * Object contains all localizations for the represented application. As the message definitions of an application may
 * change from time to time e.g. caused by a new release of the application as set of message definitions always has a
 * validity period and thus there can be more than one validity period. Message definitions can be grouped within
 * message folders to ease their administration.
 * 
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */

public class ApplicationLocalization extends ApplicationLocalizationBase {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Initialize object. Nothing special to do.
   */
  protected ApplicationLocalization( ApplicationLocalization.BuilderBase pBuilder ) {
    super(pBuilder);
  }

  /**
   * Class implements builder to create a new instance of class ApplicationLocalization. As the class has readonly
   * attributes or associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static class Builder extends ApplicationLocalization.BuilderBase {
    /**
     * Use {@link #newBuilder()} instead of protected constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link #newBuilder(ApplicationLocalization)} instead of protected constructor to create new builder.
     */
    protected Builder( ApplicationLocalization pObject ) {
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
    public static Builder newBuilder( ApplicationLocalization pObject ) {
      return new Builder(pObject);
    }
  }

  /**
   * Method returns the message folders of the validity period that is currently valid.
   * 
   * @return {@link MessageFolder} All directly associated message folders of the validity period that is currently
   * valid. The method never returns null.
   * 
   */
  @Override
  public Set<MessageFolder> getCurrentlyValidMessageFolders( ) {
    return null;
  }
}
