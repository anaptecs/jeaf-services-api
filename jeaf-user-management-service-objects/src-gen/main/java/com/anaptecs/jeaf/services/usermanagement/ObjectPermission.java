/*
 * anaptecs GmbH, Ricarda-Huch-Str. 71, 72760 Reutlingen, Germany
 *
 * Copyright 2004 - 2019. All rights reserved.
 */
package com.anaptecs.jeaf.services.usermanagement;

import javax.validation.ConstraintViolationException;

import com.anaptecs.jeaf.core.api.ServiceObjectID;
import com.anaptecs.jeaf.tools.api.validation.ValidationTools;
import com.anaptecs.jeaf.xfun.api.checks.Check;
import com.anaptecs.jeaf.xfun.api.common.ObjectIdentity;
import com.anaptecs.jeaf.xfun.types.Period;

/**
 * An object permission is a permission that defines how user accounts may access all objects of one type or a single
 * object. Thus object permissions can be used to set up a fine grained authorization mechanism that defines the access
 * privileges to data on an object or class basis.
 *
 * @author JEAF Generator
 * @version JEAF Release 1.4.x
 */
public class ObjectPermission extends Permission {
  /**
   * Default serial version uid.
   */
  private static final long serialVersionUID = 1L;

  /**
   * Constant for the name of attribute "accessPrivilege".
   */
  public static final String ACCESSPRIVILEGE = "accessPrivilege";

  /**
   * Constant for the name of attribute "referencedObjectID".
   */
  public static final String REFERENCEDOBJECTID = "referencedObjectID";

  /**
   * Constant for the name of attribute "clazz".
   */
  public static final String CLAZZ = "clazz";

  /**
   * Access privilege that is defined for this permission. The reference must not be null.
   */
  private ObjectAccessPrivilege accessPrivilege;

  /**
   * ID of the service object for which this permission is valid. As object permissions may also handle all objects of a
   * class in combination with a customer specific authorization check algorithm the referenced object ID may be null.
   */
  private ServiceObjectID referencedObjectID;

  /**
   * Class for which the object permission is valid. The attribute must not be null.
   */
  private Class<?> clazz;

  /**
   * Default constructor is only intended to be used for deserialization by tools like Jackson for JSON. For "normal"
   * object creation builder should be used instead.
   */
  protected ObjectPermission( ) {
  }

  /**
   * Initialize object using the passed builder.
   *
   * @param pBuilder Builder that should be used to initialize this object. The parameter must not be null.
   */
  protected ObjectPermission( Builder pBuilder ) {
    // Call constructor of super class.
    super(pBuilder);
    // Read attribute values from builder.
    accessPrivilege = pBuilder.accessPrivilege;
    referencedObjectID = pBuilder.referencedObjectID;
    clazz = pBuilder.clazz;
  }

  /**
   * Method returns a new builder.
   *
   * @return {@link Builder} New builder that can be used to create new ObjectPermission objects.
   */
  public static Builder builder( ) {
    return new Builder();
  }

  /**
   * Class implements builder to create a new instance of class <code>ObjectPermission</code>.
   */
  public static class Builder extends Permission.Builder {
    /**
     * Access privilege that is defined for this permission. The reference must not be null.
     */
    private ObjectAccessPrivilege accessPrivilege;

    /**
     * ID of the service object for which this permission is valid. As object permissions may also handle all objects of
     * a class in combination with a customer specific authorization check algorithm the referenced object ID may be
     * null.
     */
    private ServiceObjectID referencedObjectID;

    /**
     * Class for which the object permission is valid. The attribute must not be null.
     */
    private Class<?> clazz;

    /**
     * Use {@link ObjectPermission#builder()} instead of private constructor to create new builder.
     */
    protected Builder( ) {
      super();
    }

    /**
     * Use {@link ObjectPermission#builder(ObjectPermission)} instead of private constructor to create new builder.
     */
    protected Builder( ObjectPermission pObject ) {
      super(pObject);
      if (pObject != null) {
        // Read attribute values from passed object.
        this.setAccessPrivilege(pObject.accessPrivilege);
        this.setReferencedObjectID(pObject.referencedObjectID);
        this.setClazz(pObject.clazz);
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
     * Method sets attribute {@link #inheritable}.<br/>
     *
     * @param pInheritable Value to which {@link #inheritable} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setInheritable( Boolean pInheritable ) {
      // Call super class implementation.
      super.setInheritable(pInheritable);
      return this;
    }

    /**
     * Method sets attribute {@link #validity}.<br/>
     *
     * @param pValidity Value to which {@link #validity} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setValidity( Period pValidity ) {
      // Call super class implementation.
      super.setValidity(pValidity);
      return this;
    }

    /**
     * Method sets attribute {@link #comment}.<br/>
     *
     * @param pComment Value to which {@link #comment} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    @Override
    public Builder setComment( String pComment ) {
      // Call super class implementation.
      super.setComment(pComment);
      return this;
    }

    /**
     * Method sets association {@link #accessPrivilege}.<br/>
     *
     * @param pAccessPrivilege Value to which {@link #accessPrivilege} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setAccessPrivilege( ObjectAccessPrivilege pAccessPrivilege ) {
      accessPrivilege = pAccessPrivilege;
      return this;
    }

    /**
     * Method sets attribute {@link #referencedObjectID}.<br/>
     *
     * @param pReferencedObjectID Value to which {@link #referencedObjectID} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setReferencedObjectID( ServiceObjectID pReferencedObjectID ) {
      // Assign value to attribute
      referencedObjectID = pReferencedObjectID;
      return this;
    }

    /**
     * Method sets attribute {@link #clazz}.<br/>
     *
     * @param pClazz Value to which {@link #clazz} should be set.
     * @return {@link Builder} Instance of this builder to support chaining setters. Method never returns null.
     */
    public Builder setClazz( Class<?> pClazz ) {
      // Assign value to attribute
      clazz = pClazz;
      return this;
    }

    /**
     * Method creates a new instance of class ObjectPermission. The object will be initialized with the values of the
     * builder.
     *
     * @return ObjectPermission Created object. The method never returns null.
     */
    public ObjectPermission build( ) {
      return new ObjectPermission(this);
    }

    /**
     * Method creates a new validated instance of class ObjectPermission. The object will be initialized with the values
     * of the builder and validated afterwards.
     *
     * @return ObjectPermission Created and validated object. The method never returns null.
     * @throws ConstraintViolationException in case that one or more validations for the created object failed.
     */
    public ObjectPermission buildValidated( ) throws ConstraintViolationException {
      ObjectPermission lObject = this.build();
      ValidationTools.getValidationTools().enforceObjectValidation(lObject);
      return lObject;
    }
  }

  /**
   * Method returns association {@link #accessPrivilege}.<br/>
   * Access privilege that is defined for this permission. The reference must not be null.
   *
   * @return {@link ObjectAccessPrivilege} Value to which {@link #accessPrivilege} is set.
   */
  public ObjectAccessPrivilege getAccessPrivilege( ) {
    return accessPrivilege;
  }

  /**
   * Method sets association {@link #accessPrivilege}.<br/>
   * Access privilege that is defined for this permission. The reference must not be null.
   *
   * @param pAccessPrivilege Value to which {@link #accessPrivilege} should be set.
   */
  public void setAccessPrivilege( ObjectAccessPrivilege pAccessPrivilege ) {
    // pAccessPrivilege must not be null. To unset an association the unset method has to be called.
    Check.checkInvalidParameterNull(pAccessPrivilege, "pAccessPrivilege");
    accessPrivilege = pAccessPrivilege;
  }

  /**
   * Method unsets {@link #accessPrivilege}.
   */
  public final void unsetAccessPrivilege( ) {
    accessPrivilege = null;
  }

  /**
   * Method returns attribute {@link #referencedObjectID}.<br/>
   * ID of the service object for which this permission is valid. As object permissions may also handle all objects of a
   * class in combination with a customer specific authorization check algorithm the referenced object ID may be null.
   *
   * @return {@link ServiceObjectID} Value to which {@link #referencedObjectID} is set.
   */
  public ServiceObjectID getReferencedObjectID( ) {
    return referencedObjectID;
  }

  /**
   * Method sets attribute {@link #referencedObjectID}.<br/>
   * ID of the service object for which this permission is valid. As object permissions may also handle all objects of a
   * class in combination with a customer specific authorization check algorithm the referenced object ID may be null.
   *
   * @param pReferencedObjectID Value to which {@link #referencedObjectID} should be set.
   */
  public void setReferencedObjectID( ServiceObjectID pReferencedObjectID ) {
    // Assign value to attribute
    referencedObjectID = pReferencedObjectID;
  }

  /**
   * Method returns attribute {@link #clazz}.<br/>
   * Class for which the object permission is valid. The attribute must not be null.
   *
   * @return {@link Class<?>} Value to which {@link #clazz} is set.
   */
  public Class<?> getClazz( ) {
    return clazz;
  }

  /**
   * Method sets attribute {@link #clazz}.<br/>
   * Class for which the object permission is valid. The attribute must not be null.
   *
   * @param pClazz Value to which {@link #clazz} should be set.
   */
  public void setClazz( Class<?> pClazz ) {
    // Assign value to attribute
    clazz = pClazz;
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
    lBuilder.append("referencedObjectID: ");
    lBuilder.append(referencedObjectID);
    lBuilder.append(System.lineSeparator());
    lBuilder.append(pIndent);
    lBuilder.append("clazz: ");
    lBuilder.append(clazz);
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
   * @return {@link Builder} New builder that can be used to create new ObjectPermission objects. The method never
   * returns null.
   */
  public Builder toBuilder( ) {
    return new Builder(this);
  }
}