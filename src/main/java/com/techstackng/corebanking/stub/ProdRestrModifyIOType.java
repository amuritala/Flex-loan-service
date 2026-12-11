
package com.techstackng.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProdRestr-Modify-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProdRestr-Modify-IO-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="PRDCODE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="BRN_REST_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CATG_RES_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CCY_REST_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Branch-List" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRNDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Cust-List" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CUSNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CUSDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Ccy-List" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="BGTDLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CCYDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAXLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="MINLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Category-List" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="CUSCATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Brn-Ccy-Class" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="CLASSCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Category-Class" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="CLASCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Ccy-Balances" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ATM_CASH_LIMIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CCYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EMI_ROUND_UPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EMI_ROUND_UP_DOWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="IRR_DENOM_DCOUNT_MTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="IRR_NUMER_DCOUNT_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="NEG_RESIDUE_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="RESIDUAL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
@XmlType(name = "ProdRestr-Modify-IO-Type", propOrder = {
    "prdcode",
    "brnrestlist",
    "catgreslist",
    "ccyrestlist",
    "maker",
    "makerstamp",
    "branchList",
    "custList",
    "ccyList",
    "categoryList",
    "brnCcyClass",
    "categoryClass",
    "ccyBalances"
})
public class ProdRestrModifyIOType {

    @XmlElement(name = "PRDCODE", required = true)
    protected String prdcode;
    @XmlElement(name = "BRN_REST_LIST")
    protected String brnrestlist;
    @XmlElement(name = "CATG_RES_LIST")
    protected String catgreslist;
    @XmlElement(name = "CCY_REST_LIST")
    protected String ccyrestlist;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;
    @XmlElement(name = "Branch-List")
    protected List<ProdRestrModifyIOType.BranchList> branchList;
    @XmlElement(name = "Cust-List")
    protected List<ProdRestrModifyIOType.CustList> custList;
    @XmlElement(name = "Ccy-List")
    protected List<ProdRestrModifyIOType.CcyList> ccyList;
    @XmlElement(name = "Category-List")
    protected List<ProdRestrModifyIOType.CategoryList> categoryList;
    @XmlElement(name = "Brn-Ccy-Class")
    protected ProdRestrModifyIOType.BrnCcyClass brnCcyClass;
    @XmlElement(name = "Category-Class")
    protected ProdRestrModifyIOType.CategoryClass categoryClass;
    @XmlElement(name = "Ccy-Balances")
    protected List<ProdRestrModifyIOType.CcyBalances> ccyBalances;

    /**
     * Gets the value of the prdcode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCODE() {
        return prdcode;
    }

    /**
     * Sets the value of the prdcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCODE(String value) {
        this.prdcode = value;
    }

    /**
     * Gets the value of the brnrestlist property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRNRESTLIST() {
        return brnrestlist;
    }

    /**
     * Sets the value of the brnrestlist property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRNRESTLIST(String value) {
        this.brnrestlist = value;
    }

    /**
     * Gets the value of the catgreslist property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCATGRESLIST() {
        return catgreslist;
    }

    /**
     * Sets the value of the catgreslist property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCATGRESLIST(String value) {
        this.catgreslist = value;
    }

    /**
     * Gets the value of the ccyrestlist property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCYRESTLIST() {
        return ccyrestlist;
    }

    /**
     * Sets the value of the ccyrestlist property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCYRESTLIST(String value) {
        this.ccyrestlist = value;
    }

    /**
     * Gets the value of the maker property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKER() {
        return maker;
    }

    /**
     * Sets the value of the maker property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKER(String value) {
        this.maker = value;
    }

    /**
     * Gets the value of the makerstamp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERSTAMP() {
        return makerstamp;
    }

    /**
     * Sets the value of the makerstamp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERSTAMP(String value) {
        this.makerstamp = value;
    }

    /**
     * Gets the value of the branchList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the branchList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBranchList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdRestrModifyIOType.BranchList }
     * 
     * 
     */
    public List<ProdRestrModifyIOType.BranchList> getBranchList() {
        if (branchList == null) {
            branchList = new ArrayList<ProdRestrModifyIOType.BranchList>();
        }
        return this.branchList;
    }

    /**
     * Gets the value of the custList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the custList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCustList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdRestrModifyIOType.CustList }
     * 
     * 
     */
    public List<ProdRestrModifyIOType.CustList> getCustList() {
        if (custList == null) {
            custList = new ArrayList<ProdRestrModifyIOType.CustList>();
        }
        return this.custList;
    }

    /**
     * Gets the value of the ccyList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the ccyList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCcyList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdRestrModifyIOType.CcyList }
     * 
     * 
     */
    public List<ProdRestrModifyIOType.CcyList> getCcyList() {
        if (ccyList == null) {
            ccyList = new ArrayList<ProdRestrModifyIOType.CcyList>();
        }
        return this.ccyList;
    }

    /**
     * Gets the value of the categoryList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the categoryList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCategoryList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdRestrModifyIOType.CategoryList }
     * 
     * 
     */
    public List<ProdRestrModifyIOType.CategoryList> getCategoryList() {
        if (categoryList == null) {
            categoryList = new ArrayList<ProdRestrModifyIOType.CategoryList>();
        }
        return this.categoryList;
    }

    /**
     * Gets the value of the brnCcyClass property.
     * 
     * @return
     *     possible object is
     *     {@link ProdRestrModifyIOType.BrnCcyClass }
     *     
     */
    public ProdRestrModifyIOType.BrnCcyClass getBrnCcyClass() {
        return brnCcyClass;
    }

    /**
     * Sets the value of the brnCcyClass property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProdRestrModifyIOType.BrnCcyClass }
     *     
     */
    public void setBrnCcyClass(ProdRestrModifyIOType.BrnCcyClass value) {
        this.brnCcyClass = value;
    }

    /**
     * Gets the value of the categoryClass property.
     * 
     * @return
     *     possible object is
     *     {@link ProdRestrModifyIOType.CategoryClass }
     *     
     */
    public ProdRestrModifyIOType.CategoryClass getCategoryClass() {
        return categoryClass;
    }

    /**
     * Sets the value of the categoryClass property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProdRestrModifyIOType.CategoryClass }
     *     
     */
    public void setCategoryClass(ProdRestrModifyIOType.CategoryClass value) {
        this.categoryClass = value;
    }

    /**
     * Gets the value of the ccyBalances property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the ccyBalances property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCcyBalances().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdRestrModifyIOType.CcyBalances }
     * 
     * 
     */
    public List<ProdRestrModifyIOType.CcyBalances> getCcyBalances() {
        if (ccyBalances == null) {
            ccyBalances = new ArrayList<ProdRestrModifyIOType.CcyBalances>();
        }
        return this.ccyBalances;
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
     *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BRNDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "brn",
        "brndesc"
    })
    public static class BranchList {

        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "BRNDESC")
        protected String brndesc;

        /**
         * Gets the value of the brn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Sets the value of the brn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Gets the value of the brndesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRNDESC() {
            return brndesc;
        }

        /**
         * Sets the value of the brndesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRNDESC(String value) {
            this.brndesc = value;
        }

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
     *         &lt;element name="CLASSCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "classcode"
    })
    public static class BrnCcyClass {

        @XmlElement(name = "CLASSCODE")
        protected String classcode;

        /**
         * Gets the value of the classcode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLASSCODE() {
            return classcode;
        }

        /**
         * Sets the value of the classcode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLASSCODE(String value) {
            this.classcode = value;
        }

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
     *         &lt;element name="CLASCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "clascd"
    })
    public static class CategoryClass {

        @XmlElement(name = "CLASCD")
        protected String clascd;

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
     *         &lt;element name="CUSCATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "cuscatdes",
        "prdcd"
    })
    public static class CategoryList {

        @XmlElement(name = "CUSCATDES")
        protected String cuscatdes;
        @XmlElement(name = "PRDCD")
        protected String prdcd;

        /**
         * Gets the value of the cuscatdes property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSCATDES() {
            return cuscatdes;
        }

        /**
         * Sets the value of the cuscatdes property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSCATDES(String value) {
            this.cuscatdes = value;
        }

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
     *         &lt;element name="ATM_CASH_LIMIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CCYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EMI_ROUND_UPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EMI_ROUND_UP_DOWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="IRR_DENOM_DCOUNT_MTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="IRR_NUMER_DCOUNT_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="NEG_RESIDUE_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="RESIDUAL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "atmcashlimit",
        "ccycd",
        "emiroundupto",
        "emiroundupdown",
        "irrdenomdcountmth",
        "irrnumerdcountmeth",
        "negresidueamt",
        "residualamount"
    })
    public static class CcyBalances {

        @XmlElement(name = "ATM_CASH_LIMIT")
        protected BigDecimal atmcashlimit;
        @XmlElement(name = "CCYCD")
        protected String ccycd;
        @XmlElement(name = "EMI_ROUND_UPTO")
        protected BigDecimal emiroundupto;
        @XmlElement(name = "EMI_ROUND_UP_DOWN")
        protected String emiroundupdown;
        @XmlElement(name = "IRR_DENOM_DCOUNT_MTH")
        protected String irrdenomdcountmth;
        @XmlElement(name = "IRR_NUMER_DCOUNT_METH")
        protected String irrnumerdcountmeth;
        @XmlElement(name = "NEG_RESIDUE_AMT")
        protected BigDecimal negresidueamt;
        @XmlElement(name = "RESIDUAL_AMOUNT")
        protected BigDecimal residualamount;

        /**
         * Gets the value of the atmcashlimit property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getATMCASHLIMIT() {
            return atmcashlimit;
        }

        /**
         * Sets the value of the atmcashlimit property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setATMCASHLIMIT(BigDecimal value) {
            this.atmcashlimit = value;
        }

        /**
         * Gets the value of the ccycd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCYCD() {
            return ccycd;
        }

        /**
         * Sets the value of the ccycd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCYCD(String value) {
            this.ccycd = value;
        }

        /**
         * Gets the value of the emiroundupto property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEMIROUNDUPTO() {
            return emiroundupto;
        }

        /**
         * Sets the value of the emiroundupto property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEMIROUNDUPTO(BigDecimal value) {
            this.emiroundupto = value;
        }

        /**
         * Gets the value of the emiroundupdown property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEMIROUNDUPDOWN() {
            return emiroundupdown;
        }

        /**
         * Sets the value of the emiroundupdown property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEMIROUNDUPDOWN(String value) {
            this.emiroundupdown = value;
        }

        /**
         * Gets the value of the irrdenomdcountmth property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIRRDENOMDCOUNTMTH() {
            return irrdenomdcountmth;
        }

        /**
         * Sets the value of the irrdenomdcountmth property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIRRDENOMDCOUNTMTH(String value) {
            this.irrdenomdcountmth = value;
        }

        /**
         * Gets the value of the irrnumerdcountmeth property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIRRNUMERDCOUNTMETH() {
            return irrnumerdcountmeth;
        }

        /**
         * Sets the value of the irrnumerdcountmeth property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIRRNUMERDCOUNTMETH(String value) {
            this.irrnumerdcountmeth = value;
        }

        /**
         * Gets the value of the negresidueamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNEGRESIDUEAMT() {
            return negresidueamt;
        }

        /**
         * Sets the value of the negresidueamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNEGRESIDUEAMT(BigDecimal value) {
            this.negresidueamt = value;
        }

        /**
         * Gets the value of the residualamount property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRESIDUALAMOUNT() {
            return residualamount;
        }

        /**
         * Sets the value of the residualamount property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRESIDUALAMOUNT(BigDecimal value) {
            this.residualamount = value;
        }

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
     *         &lt;element name="BGTDLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CCYDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAXLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="MINLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "bgtdlccy",
        "ccydesc",
        "maxlnamt",
        "minlnamt"
    })
    public static class CcyList {

        @XmlElement(name = "BGTDLCCY")
        protected String bgtdlccy;
        @XmlElement(name = "CCYDESC")
        protected String ccydesc;
        @XmlElement(name = "MAXLNAMT")
        protected BigDecimal maxlnamt;
        @XmlElement(name = "MINLNAMT")
        protected BigDecimal minlnamt;

        /**
         * Gets the value of the bgtdlccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBGTDLCCY() {
            return bgtdlccy;
        }

        /**
         * Sets the value of the bgtdlccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBGTDLCCY(String value) {
            this.bgtdlccy = value;
        }

        /**
         * Gets the value of the ccydesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCYDESC() {
            return ccydesc;
        }

        /**
         * Sets the value of the ccydesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCYDESC(String value) {
            this.ccydesc = value;
        }

        /**
         * Gets the value of the maxlnamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXLNAMT() {
            return maxlnamt;
        }

        /**
         * Sets the value of the maxlnamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXLNAMT(BigDecimal value) {
            this.maxlnamt = value;
        }

        /**
         * Gets the value of the minlnamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMINLNAMT() {
            return minlnamt;
        }

        /**
         * Sets the value of the minlnamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMINLNAMT(BigDecimal value) {
            this.minlnamt = value;
        }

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
     *         &lt;element name="ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CUSNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CUSDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "allowed",
        "cusno",
        "cusdes"
    })
    public static class CustList {

        @XmlElement(name = "ALLOWED")
        protected String allowed;
        @XmlElement(name = "CUSNO")
        protected String cusno;
        @XmlElement(name = "CUSDES")
        protected String cusdes;

        /**
         * Gets the value of the allowed property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALLOWED() {
            return allowed;
        }

        /**
         * Sets the value of the allowed property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALLOWED(String value) {
            this.allowed = value;
        }

        /**
         * Gets the value of the cusno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSNO() {
            return cusno;
        }

        /**
         * Sets the value of the cusno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSNO(String value) {
            this.cusno = value;
        }

        /**
         * Gets the value of the cusdes property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSDES() {
            return cusdes;
        }

        /**
         * Sets the value of the cusdes property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSDES(String value) {
            this.cusdes = value;
        }

    }

}
