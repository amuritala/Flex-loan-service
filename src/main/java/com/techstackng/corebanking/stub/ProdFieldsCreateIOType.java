
package com.techstackng.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProdFields-Create-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProdFields-Create-IO-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="Product-Udf-Char" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *                   &lt;element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Product-Udf-Num" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *                   &lt;element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Product-Udf-Dt" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *                   &lt;element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
@XmlType(name = "ProdFields-Create-IO-Type", propOrder = {
    "prdcd",
    "productUdfChar",
    "productUdfNum",
    "productUdfDt"
})
public class ProdFieldsCreateIOType {

    @XmlElement(name = "PRDCD", required = true)
    protected String prdcd;
    @XmlElement(name = "Product-Udf-Char")
    protected List<ProdFieldsCreateIOType.ProductUdfChar> productUdfChar;
    @XmlElement(name = "Product-Udf-Num")
    protected List<ProdFieldsCreateIOType.ProductUdfNum> productUdfNum;
    @XmlElement(name = "Product-Udf-Dt")
    protected List<ProdFieldsCreateIOType.ProductUdfDt> productUdfDt;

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
     * Gets the value of the productUdfChar property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the productUdfChar property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductUdfChar().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdFieldsCreateIOType.ProductUdfChar }
     * 
     * 
     */
    public List<ProdFieldsCreateIOType.ProductUdfChar> getProductUdfChar() {
        if (productUdfChar == null) {
            productUdfChar = new ArrayList<ProdFieldsCreateIOType.ProductUdfChar>();
        }
        return this.productUdfChar;
    }

    /**
     * Gets the value of the productUdfNum property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the productUdfNum property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductUdfNum().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdFieldsCreateIOType.ProductUdfNum }
     * 
     * 
     */
    public List<ProdFieldsCreateIOType.ProductUdfNum> getProductUdfNum() {
        if (productUdfNum == null) {
            productUdfNum = new ArrayList<ProdFieldsCreateIOType.ProductUdfNum>();
        }
        return this.productUdfNum;
    }

    /**
     * Gets the value of the productUdfDt property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the productUdfDt property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductUdfDt().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdFieldsCreateIOType.ProductUdfDt }
     * 
     * 
     */
    public List<ProdFieldsCreateIOType.ProductUdfDt> getProductUdfDt() {
        if (productUdfDt == null) {
            productUdfDt = new ArrayList<ProdFieldsCreateIOType.ProductUdfDt>();
        }
        return this.productUdfDt;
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
     *         &lt;element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
     *         &lt;element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "fldname",
        "fldno",
        "flddesc"
    })
    public static class ProductUdfChar {

        @XmlElement(name = "FLDNAME")
        protected String fldname;
        @XmlElement(name = "FLDNO", required = true)
        protected BigDecimal fldno;
        @XmlElement(name = "FLDDESC")
        protected String flddesc;

        /**
         * Gets the value of the fldname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDNAME() {
            return fldname;
        }

        /**
         * Sets the value of the fldname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDNAME(String value) {
            this.fldname = value;
        }

        /**
         * Gets the value of the fldno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNO() {
            return fldno;
        }

        /**
         * Sets the value of the fldno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNO(BigDecimal value) {
            this.fldno = value;
        }

        /**
         * Gets the value of the flddesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDDESC() {
            return flddesc;
        }

        /**
         * Sets the value of the flddesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDDESC(String value) {
            this.flddesc = value;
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
     *         &lt;element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
     *         &lt;element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "fldname",
        "fldno",
        "flddesc"
    })
    public static class ProductUdfDt {

        @XmlElement(name = "FLDNAME")
        protected String fldname;
        @XmlElement(name = "FLDNO", required = true)
        protected BigDecimal fldno;
        @XmlElement(name = "FLDDESC")
        protected String flddesc;

        /**
         * Gets the value of the fldname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDNAME() {
            return fldname;
        }

        /**
         * Sets the value of the fldname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDNAME(String value) {
            this.fldname = value;
        }

        /**
         * Gets the value of the fldno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNO() {
            return fldno;
        }

        /**
         * Sets the value of the fldno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNO(BigDecimal value) {
            this.fldno = value;
        }

        /**
         * Gets the value of the flddesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDDESC() {
            return flddesc;
        }

        /**
         * Sets the value of the flddesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDDESC(String value) {
            this.flddesc = value;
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
     *         &lt;element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
     *         &lt;element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "fldname",
        "fldno",
        "flddesc"
    })
    public static class ProductUdfNum {

        @XmlElement(name = "FLDNAME")
        protected String fldname;
        @XmlElement(name = "FLDNO", required = true)
        protected BigDecimal fldno;
        @XmlElement(name = "FLDDESC")
        protected String flddesc;

        /**
         * Gets the value of the fldname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDNAME() {
            return fldname;
        }

        /**
         * Sets the value of the fldname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDNAME(String value) {
            this.fldname = value;
        }

        /**
         * Gets the value of the fldno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNO() {
            return fldno;
        }

        /**
         * Sets the value of the fldno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNO(BigDecimal value) {
            this.fldno = value;
        }

        /**
         * Gets the value of the flddesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDDESC() {
            return flddesc;
        }

        /**
         * Sets the value of the flddesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDDESC(String value) {
            this.flddesc = value;
        }

    }

}
