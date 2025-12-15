/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.Date;
import java.util.Locale;
import java.util.Set;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;
import com.anaptecs.jeaf.xfun.types.Gender;

/**
 * Class represents a person. As a person may be part of an organizational structure this class is a subclass of class
 * OrganizationalElement which is the base class for all organizational elements.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public abstract class PersonBase extends Partner {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "firstName".
   */
  public static final String FIRSTNAME = "firstName";

  /**
   * Constant for the name of attribute "dateOfBirth".
   */
  public static final String DATEOFBIRTH = "dateOfBirth";

  /**
   * Constant for the name of attribute "language".
   */
  public static final String LANGUAGE = "language";

  /**
   * Constant for the name of attribute "gender".
   */
  public static final String GENDER = "gender";

  /**
   * Constant for the name of attribute "image".
   */
  public static final String IMAGE = "image";

  /**
   * First name of the represented person.
   */
  private String firstName;

  /**
   * Date of birth of the represented person.
   */
  private Date dateOfBirth;

  /**
   * Default language of the represented person. This information e.g. can be used to show the user interface in the
   * language of the user.
   */
  private Locale language;

  /**
   * Gender of the represented person.
   */
  private Gender gender;

  /**
   * An image of the represented person.
   */
  private byte[] image;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected PersonBase( ) {
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected PersonBase( BuilderBase pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    firstName = pBuilder.firstName;
    dateOfBirth = pBuilder.dateOfBirth;
    language = pBuilder.language;
    gender = pBuilder.gender;
    image = pBuilder.image;
  }

  /**
   * Class implements builder to create a new instance of class Person. As the class has read only attributes or
   * associations instances can not be created directly. Instead this builder class has to be used.
   */
  public static abstract class BuilderBase extends Partner.Builder {
    /**
     * First name of the represented person.
     */
    private String firstName;

    /**
     * Date of birth of the represented person.
     */
    private Date dateOfBirth;

    /**
     * Default language of the represented person. This information e.g. can be used to show the user interface in the
     * language of the user.
     */
    private Locale language;

    /**
     * Gender of the represented person.
     */
    private Gender gender;

    /**
     * An image of the represented person.
     */
    private byte[] image;

    /**
     * Use {@link Person.builder()} instead of protected constructor to create new builder.
     */
    protected BuilderBase( ) {
      super();
    }

    /**
     * Use {@link Person.builder(Person)} instead of protected constructor to create new builder.
     */
    protected BuilderBase( PersonBase pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setFirstName(pObject.firstName);
        this.setDateOfBirth(pObject.dateOfBirth);
        this.setLanguage(pObject.language);
        this.setGender(pObject.gender);
        this.setImage(pObject.image);
      }
    }

    /**
     * Method sets the identifier for the object created using the builder. The reference may be null since an id is not
     * mandatory.
     */
    @Override
    public BuilderBase setID( ObjectIdentity<?> pObjectID ) {
      super.setID(pObjectID);
      return this;
    }

    /**
     * Method sets attribute {@link #name}.<br/>
     *
     * @param pName Value to which {@link #name} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public BuilderBase setName( String pName ) {
      // Call super class implementation.
      super.setName(pName);
      return this;
    }

    /**
     * Method sets association {@link #addresses}.<br/>
     *
     * @param pAddresses Collection to which {@link #addresses} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public BuilderBase setAddresses( Set<Address> pAddresses ) {
      // Call super class implementation.
      super.setAddresses(pAddresses);
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #addresses}.<br/>
     *
     * @param pAddresses Array of objects that should be added to {@link #addresses}. The parameter may be null.
     * @return {@link BuilderBase} Instance of this builder to support chaining. Method never returns null.
     */
    public BuilderBase addToAddresses( Address... pAddresses ) {
      // Call super class implementation.
      super.addToAddresses(pAddresses);
      return this;
    }

    /**
     * Method sets association {@link #mainAddress}.<br/>
     *
     * @param pMainAddress Value to which {@link #mainAddress} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public BuilderBase setMainAddress( PostalAddress pMainAddress ) {
      // Call super class implementation.
      super.setMainAddress(pMainAddress);
      return this;
    }

    /**
     * Method sets association {@link #mainEMailAddress}.<br/>
     *
     * @param pMainEMailAddress Value to which {@link #mainEMailAddress} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public BuilderBase setMainEMailAddress( CommunicationAddress pMainEMailAddress ) {
      // Call super class implementation.
      super.setMainEMailAddress(pMainEMailAddress);
      return this;
    }

    /**
     * Method sets attribute {@link #firstName}.<br/>
     *
     * @param pFirstName Value to which {@link #firstName} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setFirstName( String pFirstName ) {
      // Assign value to attribute
      firstName = pFirstName;
      return this;
    }

    /**
     * Method sets attribute {@link #dateOfBirth}.<br/>
     *
     * @param pDateOfBirth Value to which {@link #dateOfBirth} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setDateOfBirth( Date pDateOfBirth ) {
      // Assign value to attribute
      dateOfBirth = pDateOfBirth;
      return this;
    }

    /**
     * Method sets attribute {@link #language}.<br/>
     *
     * @param pLanguage Value to which {@link #language} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setLanguage( Locale pLanguage ) {
      // Assign value to attribute
      language = pLanguage;
      return this;
    }

    /**
     * Method sets attribute {@link #gender}.<br/>
     *
     * @param pGender Value to which {@link #gender} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setGender( Gender pGender ) {
      // Assign value to attribute
      gender = pGender;
      return this;
    }

    /**
     * Method sets attribute {@link #image}.<br/>
     *
     * @param pImage Value to which {@link #image} should be set.
     * @return {@link BuilderBase} Instance of this builder to support chaining setters. Method never returns null.
     */
    public BuilderBase setImage( byte[] pImage ) {
      // Assign value to attribute
      if (pImage != null) {
        image = new byte[pImage.length];
        System.arraycopy(pImage, 0, image, 0, pImage.length);
      }
      else {
        image = null;
      }
      return this;
    }

    /**
     * Method creates a new instance of class Person. The object will be initialized with the values of the builder.
     *
     * @return Person Created object. The method never returns null.
     */
    public Person build( ) {
      return new Person(this);
    }

    /**
     * Method creates a new validated instance of class Person. The object will be initialized with the values of the
     * builder and validated afterwards.
     *
     * @return Person Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public Person buildValidated( ) throws ConstraintViolationException {
      Person lPOJO = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lPOJO);
      return lPOJO;
    }
  }

  /**
   * Method returns attribute {@link #firstName}.<br/>
   * First name of the represented person.
   *
   * @return {@link String} Value to which {@link #firstName} is set.
   */
  public String getFirstName( ) {
    return firstName;
  }

  /**
   * Method sets attribute {@link #firstName}.<br/>
   * First name of the represented person.
   *
   * @param pFirstName Value to which {@link #firstName} should be set.
   */
  public void setFirstName( String pFirstName ) {
    // Assign value to attribute
    firstName = pFirstName;
  }

  /**
   * Method returns attribute {@link #dateOfBirth}.<br/>
   * Date of birth of the represented person.
   *
   * @return {@link Date} Value to which {@link #dateOfBirth} is set.
   */
  public Date getDateOfBirth( ) {
    return dateOfBirth;
  }

  /**
   * Method sets attribute {@link #dateOfBirth}.<br/>
   * Date of birth of the represented person.
   *
   * @param pDateOfBirth Value to which {@link #dateOfBirth} should be set.
   */
  public void setDateOfBirth( Date pDateOfBirth ) {
    // Assign value to attribute
    dateOfBirth = pDateOfBirth;
  }

  /**
   * Method returns attribute {@link #language}.<br/>
   * Default language of the represented person. This information e.g. can be used to show the user interface in the
   * language of the user.
   *
   * @return {@link Locale} Value to which {@link #language} is set.
   */
  public Locale getLanguage( ) {
    return language;
  }

  /**
   * Method sets attribute {@link #language}.<br/>
   * Default language of the represented person. This information e.g. can be used to show the user interface in the
   * language of the user.
   *
   * @param pLanguage Value to which {@link #language} should be set.
   */
  public void setLanguage( Locale pLanguage ) {
    // Assign value to attribute
    language = pLanguage;
  }

  /**
   * Method returns attribute {@link #gender}.<br/>
   * Gender of the represented person.
   *
   * @return {@link Gender} Value to which {@link #gender} is set.
   */
  public Gender getGender( ) {
    return gender;
  }

  /**
   * Method sets attribute {@link #gender}.<br/>
   * Gender of the represented person.
   *
   * @param pGender Value to which {@link #gender} should be set.
   */
  public void setGender( Gender pGender ) {
    // Assign value to attribute
    gender = pGender;
  }

  /**
   * Method returns attribute {@link #image}.<br/>
   * An image of the represented person.
   *
   * @return byte[] Value to which {@link #image} is set.
   */
  public byte[] getImage( ) {
    byte[] lReturnValue;
    if (image != null) {
      lReturnValue = new byte[image.length];
      System.arraycopy(image, 0, lReturnValue, 0, image.length);
    }
    else {
      lReturnValue = null;
    }
    return lReturnValue;
  }

  /**
   * Method sets attribute {@link #image}.<br/>
   * An image of the represented person.
   *
   * @param pImage Value to which {@link #image} should be set.
   */
  public void setImage( byte[] pImage ) {
    // Assign value to attribute
    if (pImage != null) {
      image = new byte[pImage.length];
      System.arraycopy(pImage, 0, image, 0, pImage.length);
    }
    else {
      image = null;
    }
  }

  /**
   * This method returns the age in years of the represented person.
   *
   * @return {@link Integer} Age of the represented person. The age is calculated with the current date as basis. The
   * method never returns null.
   */
  public abstract Integer getAge( );

  /**
   * Method returns a StringBuilder that can be used to create a String representation of this object. The returned
   * StringBuilder also takes care about attributes of super classes.
   *
   * @return {@link StringBuilder} StringBuilder representing this object. The method never returns null.
   */
  @Override
  public StringBuilder toStringBuilder( String pIndent ) {
    StringBuilder lBuilder = super.toStringBuilder(pIndent);
    lBuilder.append(pIndent);
    lBuilder.append("firstName: ");
    lBuilder.append(firstName);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("dateOfBirth: ");
    lBuilder.append(dateOfBirth);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("language: ");
    lBuilder.append(language);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("gender: ");
    lBuilder.append(gender);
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
   * @return {@link Builder} New builder that can be used to create new Person objects. The method never returns null.
   */
  public Person.Builder toBuilder( ) {
    return new Person.Builder((Person) this);
  }
}