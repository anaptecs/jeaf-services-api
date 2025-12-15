/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import java.util.Set;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;

public class Company extends Partner {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "registrationNumber".
   */
  public static final String REGISTRATIONNUMBER = "registrationNumber";

  /**
   * Constant for the name of attribute "taxNumber".
   */
  public static final String TAXNUMBER = "taxNumber";

  /**
   * Constant for the name of attribute "legalForm".
   */
  public static final String LEGALFORM = "legalForm";

  private String registrationNumber;

  private String taxNumber;

  private LegalForm legalForm;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected Company( ) {
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected Company( Builder pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    registrationNumber = pBuilder.registrationNumber;
    taxNumber = pBuilder.taxNumber;
    legalForm = pBuilder.legalForm;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new Company objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>Company</code>.
   */
  public static class Builder extends Partner.Builder {
    private String registrationNumber;

    private String taxNumber;

    private LegalForm legalForm;

    /**
     * Use {@link Company#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
      super();
    }

    /**
     * Use {@link Company#builder(Company)} instead of private constructor to create new builder.
     */
    protected Builder( Company pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setRegistrationNumber(pObject.registrationNumber);
        this.setTaxNumber(pObject.taxNumber);
        this.setLegalForm(pObject.legalForm);
      }
    }

    /**
     * Method sets the identifier for the object created using the builder. The reference may be null since an id is not
     * mandatory.
     */
    @Override
    public Builder setID( ObjectIdentity<?> pObjectID ) {
      super.setID(pObjectID);
      return this;
    }

    /**
     * Method sets attribute {@link #name}.<br/>
     *
     * @param pName Value to which {@link #name} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setName( String pName ) {
      // Call super class implementation.
      super.setName(pName);
      return this;
    }

    /**
     * Method sets association {@link #addresses}.<br/>
     *
     * @param pAddresses Collection to which {@link #addresses} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setAddresses( Set<Address> pAddresses ) {
      // Call super class implementation.
      super.setAddresses(pAddresses);
      return this;
    }

    /**
     * Method adds the passed objects to association {@link #addresses}.<br/>
     *
     * @param pAddresses Array of objects that should be added to {@link #addresses}. The parameter may be null.
     * @return {@link Builder} Instance of this builder to support chaining. Method never returns null.
     */
    public Builder addToAddresses( Address... pAddresses ) {
      // Call super class implementation.
      super.addToAddresses(pAddresses);
      return this;
    }

    /**
     * Method sets association {@link #mainAddress}.<br/>
     *
     * @param pMainAddress Value to which {@link #mainAddress} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setMainAddress( PostalAddress pMainAddress ) {
      // Call super class implementation.
      super.setMainAddress(pMainAddress);
      return this;
    }

    /**
     * Method sets association {@link #mainEMailAddress}.<br/>
     *
     * @param pMainEMailAddress Value to which {@link #mainEMailAddress} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setMainEMailAddress( CommunicationAddress pMainEMailAddress ) {
      // Call super class implementation.
      super.setMainEMailAddress(pMainEMailAddress);
      return this;
    }

    /**
     * Method sets attribute {@link #registrationNumber}.<br/>
     *
     * @param pRegistrationNumber Value to which {@link #registrationNumber} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setRegistrationNumber( String pRegistrationNumber ) {
      // Assign value to attribute
      registrationNumber = pRegistrationNumber;
      return this;
    }

    /**
     * Method sets attribute {@link #taxNumber}.<br/>
     *
     * @param pTaxNumber Value to which {@link #taxNumber} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setTaxNumber( String pTaxNumber ) {
      // Assign value to attribute
      taxNumber = pTaxNumber;
      return this;
    }

    /**
     * Method sets association {@link #legalForm}.<br/>
     *
     * @param pLegalForm Value to which {@link #legalForm} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setLegalForm( LegalForm pLegalForm ) {
      legalForm = pLegalForm;
      return this;
    }

    /**
     * Method creates a new instance of class Company. The object will be initialized with the values of the builder.
     *
     * @return Company Created object. The method never returns null.
     */
    public Company build( ) {
      return new Company(this);
    }

    /**
     * Method creates a new validated instance of class Company. The object will be initialized with the values of the
     * builder and validated afterwards.
     *
     * @return Company Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public Company buildValidated( ) throws ConstraintViolationException {
      Company lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns attribute {@link #registrationNumber}.<br/>
   *
   * @return {@link String} Value to which {@link #registrationNumber} is set.
   */
  public String getRegistrationNumber( ) {
    return registrationNumber;
  }

  /**
   * Method sets attribute {@link #registrationNumber}.<br/>
   *
   * @param pRegistrationNumber Value to which {@link #registrationNumber} should be set.
   */
  public void setRegistrationNumber( String pRegistrationNumber ) {
    // Assign value to attribute
    registrationNumber = pRegistrationNumber;
  }

  /**
   * Method returns attribute {@link #taxNumber}.<br/>
   *
   * @return {@link String} Value to which {@link #taxNumber} is set.
   */
  public String getTaxNumber( ) {
    return taxNumber;
  }

  /**
   * Method sets attribute {@link #taxNumber}.<br/>
   *
   * @param pTaxNumber Value to which {@link #taxNumber} should be set.
   */
  public void setTaxNumber( String pTaxNumber ) {
    // Assign value to attribute
    taxNumber = pTaxNumber;
  }

  /**
   * Method returns association {@link #legalForm}.<br/>
   *
   * @return {@link LegalForm} Value to which {@link #legalForm} is set.
   */
  public LegalForm getLegalForm( ) {
    return legalForm;
  }

  /**
   * Method sets association {@link #legalForm}.<br/>
   *
   * @param pLegalForm Value to which {@link #legalForm} should be set.
   */
  public void setLegalForm( LegalForm pLegalForm ) {
    // pLegalForm must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pLegalForm, "pLegalForm");
    legalForm = pLegalForm;
  }

  /**
   * Method unsets {@link #legalForm}.
   */
  public final void unsetLegalForm( ) {
    legalForm = null;
  }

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
    lBuilder.append("registrationNumber: ");
    lBuilder.append(registrationNumber);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("taxNumber: ");
    lBuilder.append(taxNumber);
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
   * @return {@link Builder} New builder that can be used to create new Company objects. The method never returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}