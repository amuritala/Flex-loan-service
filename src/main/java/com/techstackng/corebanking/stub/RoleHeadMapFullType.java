
package com.techstackng.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RoleHeadMap-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RoleHeadMap-Full-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLASCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLASS_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Rth" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="MAPTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCROLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROLDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="HEADDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="Rth-Expr" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CONDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ACCHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Cvs-Condition" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RoleHeadMap-Full-Type", propOrder = {
    "prdcd",
    "prddesc",
    "clascd",
    "classdesc",
    "rth",
    "cvsCondition"
})
public class RoleHeadMapFullType {

    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "PRDDESC")
    protected String prddesc;
    @XmlElement(name = "CLASCD")
    protected String clascd;
    @XmlElement(name = "CLASS_DESC")
    protected String classdesc;
    @XmlElement(name = "Rth")
    protected List<RoleHeadMapFullType.Rth> rth;
    @XmlElement(name = "Cvs-Condition")
    protected RoleHeadMapFullType.CvsCondition cvsCondition;

    /**
     * Gets the value of the prdcd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCD() {
        return prdcd;
    }

    /**
     * Sets the value of the prdcd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCD(String value) {
        this.prdcd = value;
    }

    /**
     * Gets the value of the prddesc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDDESC() {
        return prddesc;
    }

    /**
     * Sets the value of the prddesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDDESC(String value) {
        this.prddesc = value;
    }

    /**
     * Gets the value of the clascd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASCD() {
        return clascd;
    }

    /**
     * Sets the value of the clascd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASCD(String value) {
        this.clascd = value;
    }

    /**
     * Gets the value of the classdesc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASSDESC() {
        return classdesc;
    }

    /**
     * Sets the value of the classdesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASSDESC(String value) {
        this.classdesc = value;
    }

    /**
     * Gets the value of the rth property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the rth property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRth().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RoleHeadMapFullType.Rth }
     * 
     * 
     */
    public List<RoleHeadMapFullType.Rth> getRth() {
        if (rth == null) {
            rth = new ArrayList<RoleHeadMapFullType.Rth>();
        }
        return this.rth;
    }

    /**
     * Gets the value of the cvsCondition property.
     * 
     * @return
     *     possible object is
     *     {@link RoleHeadMapFullType.CvsCondition }
     *     
     */
    public RoleHeadMapFullType.CvsCondition getCvsCondition() {
        return cvsCondition;
    }

    /**
     * Sets the value of the cvsCondition property.
     * 
     * @param value
     *     allowed object is
     *     {@link RoleHeadMapFullType.CvsCondition }
     *     
     */
    public void setCvsCondition(RoleHeadMapFullType.CvsCondition value) {
        this.cvsCondition = value;
    }


    /**
     * <p>Java class for anonymous complex type.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>
     * &lt;complexType&gt;
     *   &lt;complexContent&gt;
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *     &lt;/restriction&gt;
     *   &lt;/complexContent&gt;
     * &lt;/complexType&gt;
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class CvsCondition {


    }


    /**
     * <p>Java class for anonymous complex type.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>
     * &lt;complexType&gt;
     *   &lt;complexContent&gt;
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *       &lt;sequence&gt;
     *         &lt;element name="MAPTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCROLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROLDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="HEADDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="Rth-Expr" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CONDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ACCHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *       &lt;/sequence&gt;
     *     &lt;/restriction&gt;
     *   &lt;/complexContent&gt;
     * &lt;/complexType&gt;
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "maptyp",
        "accrole",
        "acchead",
        "roldesc",
        "headdesc",
        "rthExpr"
    })
    public static class Rth {

        @XmlElement(name = "MAPTYP")
        protected String maptyp;
        @XmlElement(name = "ACCROLE")
        protected String accrole;
        @XmlElement(name = "ACCHEAD")
        protected String acchead;
        @XmlElement(name = "ROLDESC")
        protected String roldesc;
        @XmlElement(name = "HEADDESC")
        protected String headdesc;
        @XmlElement(name = "Rth-Expr")
        protected List<RoleHeadMapFullType.Rth.RthExpr> rthExpr;

        /**
         * Gets the value of the maptyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAPTYP() {
            return maptyp;
        }

        /**
         * Sets the value of the maptyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAPTYP(String value) {
            this.maptyp = value;
        }

        /**
         * Gets the value of the accrole property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCROLE() {
            return accrole;
        }

        /**
         * Sets the value of the accrole property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCROLE(String value) {
            this.accrole = value;
        }

        /**
         * Gets the value of the acchead property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCHEAD() {
            return acchead;
        }

        /**
         * Sets the value of the acchead property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCHEAD(String value) {
            this.acchead = value;
        }

        /**
         * Gets the value of the roldesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLDESC() {
            return roldesc;
        }

        /**
         * Sets the value of the roldesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLDESC(String value) {
            this.roldesc = value;
        }

        /**
         * Gets the value of the headdesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHEADDESC() {
            return headdesc;
        }

        /**
         * Sets the value of the headdesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHEADDESC(String value) {
            this.headdesc = value;
        }

        /**
         * Gets the value of the rthExpr property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the rthExpr property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getRthExpr().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link RoleHeadMapFullType.Rth.RthExpr }
         * 
         * 
         */
        public List<RoleHeadMapFullType.Rth.RthExpr> getRthExpr() {
            if (rthExpr == null) {
                rthExpr = new ArrayList<RoleHeadMapFullType.Rth.RthExpr>();
            }
            return this.rthExpr;
        }


        /**
         * <p>Java class for anonymous complex type.
         * 
         * <p>The following schema fragment specifies the expected content contained within this class.
         * 
         * <pre>
         * &lt;complexType&gt;
         *   &lt;complexContent&gt;
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *       &lt;sequence&gt;
         *         &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CONDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ACCHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *       &lt;/sequence&gt;
         *     &lt;/restriction&gt;
         *   &lt;/complexContent&gt;
         * &lt;/complexType&gt;
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "exprline",
            "condition",
            "acchead"
        })
        public static class RthExpr {

            @XmlElement(name = "EXPRLINE")
            protected BigDecimal exprline;
            @XmlElement(name = "CONDITION")
            protected String condition;
            @XmlElement(name = "ACCHEAD")
            protected String acchead;

            /**
             * Gets the value of the exprline property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEXPRLINE() {
                return exprline;
            }

            /**
             * Sets the value of the exprline property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEXPRLINE(BigDecimal value) {
                this.exprline = value;
            }

            /**
             * Gets the value of the condition property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONDITION() {
                return condition;
            }

            /**
             * Sets the value of the condition property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONDITION(String value) {
                this.condition = value;
            }

            /**
             * Gets the value of the acchead property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCHEAD() {
                return acchead;
            }

            /**
             * Sets the value of the acchead property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCHEAD(String value) {
                this.acchead = value;
            }

        }

    }

}
