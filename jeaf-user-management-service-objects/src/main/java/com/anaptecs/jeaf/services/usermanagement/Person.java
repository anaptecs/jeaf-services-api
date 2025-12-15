/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 * 
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import com.anaptecs.jeaf.tools.api.date.DateTools;

/**
 * Class represents a person. As a person may be part of an organizational structure this class is a subclass of class
 * OrganizationalElement which is the base class for all organizational elements.
 * 
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */

public class Person extends PersonBase {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Initialize object. Nothing special to do.
   */
  protected Person( Person.BuilderBase pBuilder ) {
    super(pBuilder);
  }

  /**
   * Class implements builder to create a new instance of class Person. As the class has readonly attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static class Builder extends Person.BuilderBase {
    /**
     * Use {@link #newBuilder()} instead of protected constructor to create new builder.
     */
    protected Builder( ) {
    }

    /**
     * Use {@link #newBuilder(Person)} instead of protected constructor to create new builder.
     */
    protected Builder( Person pObject ) {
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
    public static Builder newBuilder( Person pObject ) {
      return new Builder(pObject);
    }
  }

  /**
   * This method returns the age in years of the represented person.
   * 
   * @return {@link Integer} Age of the represented person. The age is calculated with the current date as basis. The
   * method never returns null.
   * 
   */
  @Override
  public Integer getAge( ) {
    GregorianCalendar lNow = new GregorianCalendar();

    int lYears = lNow.get(Calendar.YEAR);
    int lDays = lNow.get(Calendar.DAY_OF_YEAR);

    // getting the instance of the Calendar object, which holds the birthday
    Date lDateOfBirth = this.getDateOfBirth();

    // calculate Age
    int lAge = 0;
    if (lDateOfBirth != null) {
      Calendar lCalendar = DateTools.getDateTools().toCalendar(getDateOfBirth());
      lAge = lYears - lCalendar.get(Calendar.YEAR);
      if (lDays < lCalendar.get(Calendar.DAY_OF_YEAR)) {
        lAge--;
      }
    }
    return Integer.valueOf(lAge);
  }
}
