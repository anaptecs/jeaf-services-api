
/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 * 
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import com.anaptecs.jeaf.tools.api.Tools;
import com.anaptecs.jeaf.tools.api.string.StringTools;

/**
 * The User Info Object collects all necessary information about a user account, such as the first name etc.
 * 
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */

public class UserInfo extends UserInfoBase {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Initialize object. Nothing special to do.
   */
  protected UserInfo( UserInfo.BuilderBase pBuilder ) {
    super(pBuilder);
  }

  /**
   * Class implements builder to create a new instance of class UserInfo. As the class has readonly attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static class Builder extends UserInfo.BuilderBase {
    /**
     * Use {@link #newBuilder()} instead of protected constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link #newBuilder(UserInfo)} instead of protected constructor to create new builder.
     */
    protected Builder( UserInfo pObject ) {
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
    public static Builder newBuilder( UserInfo pObject ) {
      return new Builder(pObject);
    }
  }

  /**
   * Method returns the display name of the user that is represented by this object. This is either the combination of
   * first and last name or the user's login name.
   * 
   * @return {@link String} Human readable representation of the name of the user. The method never returns null.
   */
  @Override
  public String getDisplayName( ) {
    // Get string tools
    StringTools lStringTools = Tools.getStringTools();

    // First and last name are set.
    String lDisplayName;
    if (lStringTools.isRealString(this.getFirstName()) == true && lStringTools.isRealString(this.getName()) == true) {
      StringBuffer lBuffer = new StringBuffer(this.getFirstName().length() + 1 + this.getName().length());
      lBuffer.append(this.getFirstName());
      lBuffer.append(" ");
      lBuffer.append(this.getName());
      lDisplayName = lBuffer.toString();
    }
    // Company name is set.
    else if (lStringTools.isRealString(this.getCompanyName()) == true) {
      lDisplayName = this.getCompanyName();
    }
    // As default we use the login name
    else {
      lDisplayName = this.getLoginName();
    }

    // Return display name of user.
    return lDisplayName;
  }
}
