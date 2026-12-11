
package com.techstackng.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Promotions-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Promotions-Full-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="PROMOTION_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PROMOTION_START_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *         &lt;element name="PROMOTION_END_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="MINTENR" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="MAXTENR" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="STDTENOR" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="TENORUNT" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="MINLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="MAXLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MODNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Cltms-Promotion-Holiday-Perds" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="HOLPERD" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Cltms-Promotion-Components" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHAR_FIELD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHAR_FIELD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAIN_COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPONENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHAR_FIELD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="Cltms-Promotion-Schedules" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                             &lt;element name="STARTREFERNCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *                             &lt;element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                             &lt;element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="NO_OF_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *                             &lt;element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                             &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *         &lt;element name="Cltms-Promotion-Ude-Values" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UDEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="MAXUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="MINUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="UDFDETAILS" type="{http://fcubs.ofss.com/service/FCUBSCLService}UDFDETAILSType2" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Promotions-Full-Type", propOrder = {
    "promotioncode",
    "promotiondesc",
    "promotionstartdate",
    "promotionenddate",
    "mintenr",
    "maxtenr",
    "stdtenor",
    "tenorunt",
    "minlnamt",
    "maxlnamt",
    "productcode",
    "modulecode",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "modno",
    "txnstat",
    "authstat",
    "cltmsPromotionHolidayPerds",
    "cltmsPromotionComponents",
    "cltmsPromotionUdeValues",
    "udfdetails"
})
public class PromotionsFullType {

    @XmlElement(name = "PROMOTION_CODE", required = true)
    protected String promotioncode;
    @XmlElement(name = "PROMOTION_DESC")
    protected String promotiondesc;
    @XmlElement(name = "PROMOTION_START_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar promotionstartdate;
    @XmlElement(name = "PROMOTION_END_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar promotionenddate;
    @XmlElement(name = "MINTENR", required = true)
    protected BigDecimal mintenr;
    @XmlElement(name = "MAXTENR", required = true)
    protected BigDecimal maxtenr;
    @XmlElement(name = "STDTENOR", required = true)
    protected BigDecimal stdtenor;
    @XmlElement(name = "TENORUNT", required = true)
    protected String tenorunt;
    @XmlElement(name = "MINLNAMT")
    protected BigDecimal minlnamt;
    @XmlElement(name = "MAXLNAMT")
    protected BigDecimal maxlnamt;
    @XmlElement(name = "PRODUCT_CODE", required = true)
    protected String productcode;
    @XmlElement(name = "MODULE_CODE", required = true)
    protected String modulecode;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;
    @XmlElement(name = "CHECKER")
    protected String checker;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "MODNO")
    protected BigDecimal modno;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "Cltms-Promotion-Holiday-Perds")
    protected List<PromotionsFullType.CltmsPromotionHolidayPerds> cltmsPromotionHolidayPerds;
    @XmlElement(name = "Cltms-Promotion-Components")
    protected List<PromotionsFullType.CltmsPromotionComponents> cltmsPromotionComponents;
    @XmlElement(name = "Cltms-Promotion-Ude-Values")
    protected List<PromotionsFullType.CltmsPromotionUdeValues> cltmsPromotionUdeValues;
    @XmlElement(name = "UDFDETAILS")
    protected List<UDFDETAILSType2> udfdetails;

    /**
     * Gets the value of the promotioncode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROMOTIONCODE() {
        return promotioncode;
    }

    /**
     * Sets the value of the promotioncode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROMOTIONCODE(String value) {
        this.promotioncode = value;
    }

    /**
     * Gets the value of the promotiondesc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROMOTIONDESC() {
        return promotiondesc;
    }

    /**
     * Sets the value of the promotiondesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROMOTIONDESC(String value) {
        this.promotiondesc = value;
    }

    /**
     * Gets the value of the promotionstartdate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPROMOTIONSTARTDATE() {
        return promotionstartdate;
    }

    /**
     * Sets the value of the promotionstartdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPROMOTIONSTARTDATE(XMLGregorianCalendar value) {
        this.promotionstartdate = value;
    }

    /**
     * Gets the value of the promotionenddate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPROMOTIONENDDATE() {
        return promotionenddate;
    }

    /**
     * Sets the value of the promotionenddate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPROMOTIONENDDATE(XMLGregorianCalendar value) {
        this.promotionenddate = value;
    }

    /**
     * Gets the value of the mintenr property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMINTENR() {
        return mintenr;
    }

    /**
     * Sets the value of the mintenr property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMINTENR(BigDecimal value) {
        this.mintenr = value;
    }

    /**
     * Gets the value of the maxtenr property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXTENR() {
        return maxtenr;
    }

    /**
     * Sets the value of the maxtenr property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXTENR(BigDecimal value) {
        this.maxtenr = value;
    }

    /**
     * Gets the value of the stdtenor property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSTDTENOR() {
        return stdtenor;
    }

    /**
     * Sets the value of the stdtenor property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSTDTENOR(BigDecimal value) {
        this.stdtenor = value;
    }

    /**
     * Gets the value of the tenorunt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTENORUNT() {
        return tenorunt;
    }

    /**
     * Sets the value of the tenorunt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTENORUNT(String value) {
        this.tenorunt = value;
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
     * Gets the value of the productcode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTCODE() {
        return productcode;
    }

    /**
     * Sets the value of the productcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTCODE(String value) {
        this.productcode = value;
    }

    /**
     * Gets the value of the modulecode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMODULECODE() {
        return modulecode;
    }

    /**
     * Sets the value of the modulecode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMODULECODE(String value) {
        this.modulecode = value;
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
     * Gets the value of the checker property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKER() {
        return checker;
    }

    /**
     * Sets the value of the checker property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKER(String value) {
        this.checker = value;
    }

    /**
     * Gets the value of the checkerstamp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKERSTAMP() {
        return checkerstamp;
    }

    /**
     * Sets the value of the checkerstamp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKERSTAMP(String value) {
        this.checkerstamp = value;
    }

    /**
     * Gets the value of the modno property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMODNO() {
        return modno;
    }

    /**
     * Sets the value of the modno property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMODNO(BigDecimal value) {
        this.modno = value;
    }

    /**
     * Gets the value of the txnstat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNSTAT() {
        return txnstat;
    }

    /**
     * Sets the value of the txnstat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNSTAT(String value) {
        this.txnstat = value;
    }

    /**
     * Gets the value of the authstat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTAT() {
        return authstat;
    }

    /**
     * Sets the value of the authstat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTAT(String value) {
        this.authstat = value;
    }

    /**
     * Gets the value of the cltmsPromotionHolidayPerds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the cltmsPromotionHolidayPerds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCltmsPromotionHolidayPerds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PromotionsFullType.CltmsPromotionHolidayPerds }
     * 
     * 
     */
    public List<PromotionsFullType.CltmsPromotionHolidayPerds> getCltmsPromotionHolidayPerds() {
        if (cltmsPromotionHolidayPerds == null) {
            cltmsPromotionHolidayPerds = new ArrayList<PromotionsFullType.CltmsPromotionHolidayPerds>();
        }
        return this.cltmsPromotionHolidayPerds;
    }

    /**
     * Gets the value of the cltmsPromotionComponents property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the cltmsPromotionComponents property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCltmsPromotionComponents().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PromotionsFullType.CltmsPromotionComponents }
     * 
     * 
     */
    public List<PromotionsFullType.CltmsPromotionComponents> getCltmsPromotionComponents() {
        if (cltmsPromotionComponents == null) {
            cltmsPromotionComponents = new ArrayList<PromotionsFullType.CltmsPromotionComponents>();
        }
        return this.cltmsPromotionComponents;
    }

    /**
     * Gets the value of the cltmsPromotionUdeValues property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the cltmsPromotionUdeValues property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCltmsPromotionUdeValues().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PromotionsFullType.CltmsPromotionUdeValues }
     * 
     * 
     */
    public List<PromotionsFullType.CltmsPromotionUdeValues> getCltmsPromotionUdeValues() {
        if (cltmsPromotionUdeValues == null) {
            cltmsPromotionUdeValues = new ArrayList<PromotionsFullType.CltmsPromotionUdeValues>();
        }
        return this.cltmsPromotionUdeValues;
    }

    /**
     * Gets the value of the udfdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the udfdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDFDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link UDFDETAILSType2 }
     * 
     * 
     */
    public List<UDFDETAILSType2> getUDFDETAILS() {
        if (udfdetails == null) {
            udfdetails = new ArrayList<UDFDETAILSType2>();
        }
        return this.udfdetails;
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
     *         &lt;element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHAR_FIELD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHAR_FIELD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAIN_COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPONENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHAR_FIELD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="Cltms-Promotion-Schedules" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *                   &lt;element name="STARTREFERNCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
     *                   &lt;element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *                   &lt;element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="NO_OF_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
     *                   &lt;element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "componentname",
        "charfield1",
        "charfield2",
        "maincomponent",
        "componenttype",
        "charfield5",
        "cltmsPromotionSchedules"
    })
    public static class CltmsPromotionComponents {

        @XmlElement(name = "COMPONENT_NAME")
        protected String componentname;
        @XmlElement(name = "CHAR_FIELD1")
        protected String charfield1;
        @XmlElement(name = "CHAR_FIELD2")
        protected String charfield2;
        @XmlElement(name = "MAIN_COMPONENT")
        protected String maincomponent;
        @XmlElement(name = "COMPONENT_TYPE")
        protected String componenttype;
        @XmlElement(name = "CHAR_FIELD5")
        protected String charfield5;
        @XmlElement(name = "Cltms-Promotion-Schedules")
        protected List<PromotionsFullType.CltmsPromotionComponents.CltmsPromotionSchedules> cltmsPromotionSchedules;

        /**
         * Gets the value of the componentname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPONENTNAME() {
            return componentname;
        }

        /**
         * Sets the value of the componentname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPONENTNAME(String value) {
            this.componentname = value;
        }

        /**
         * Gets the value of the charfield1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARFIELD1() {
            return charfield1;
        }

        /**
         * Sets the value of the charfield1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARFIELD1(String value) {
            this.charfield1 = value;
        }

        /**
         * Gets the value of the charfield2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARFIELD2() {
            return charfield2;
        }

        /**
         * Sets the value of the charfield2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARFIELD2(String value) {
            this.charfield2 = value;
        }

        /**
         * Gets the value of the maincomponent property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCOMPONENT() {
            return maincomponent;
        }

        /**
         * Sets the value of the maincomponent property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCOMPONENT(String value) {
            this.maincomponent = value;
        }

        /**
         * Gets the value of the componenttype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPONENTTYPE() {
            return componenttype;
        }

        /**
         * Sets the value of the componenttype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPONENTTYPE(String value) {
            this.componenttype = value;
        }

        /**
         * Gets the value of the charfield5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARFIELD5() {
            return charfield5;
        }

        /**
         * Sets the value of the charfield5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARFIELD5(String value) {
            this.charfield5 = value;
        }

        /**
         * Gets the value of the cltmsPromotionSchedules property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the cltmsPromotionSchedules property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCltmsPromotionSchedules().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link PromotionsFullType.CltmsPromotionComponents.CltmsPromotionSchedules }
         * 
         * 
         */
        public List<PromotionsFullType.CltmsPromotionComponents.CltmsPromotionSchedules> getCltmsPromotionSchedules() {
            if (cltmsPromotionSchedules == null) {
                cltmsPromotionSchedules = new ArrayList<PromotionsFullType.CltmsPromotionComponents.CltmsPromotionSchedules>();
            }
            return this.cltmsPromotionSchedules;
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
         *         &lt;element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
         *         &lt;element name="STARTREFERNCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
         *         &lt;element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
         *         &lt;element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="NO_OF_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
         *         &lt;element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
         *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "promotioncode",
            "componentname",
            "scheduletype",
            "startrefernce",
            "frequency",
            "frequencyunit",
            "startday",
            "startdate",
            "startmonth",
            "noofschedules",
            "seqno",
            "scheduleflag",
            "capitalized",
            "productcode",
            "formulaname"
        })
        public static class CltmsPromotionSchedules {

            @XmlElement(name = "PROMOTION_CODE")
            protected String promotioncode;
            @XmlElement(name = "COMPONENT_NAME")
            protected String componentname;
            @XmlElement(name = "SCHEDULE_TYPE", required = true)
            protected String scheduletype;
            @XmlElement(name = "STARTREFERNCE")
            protected String startrefernce;
            @XmlElement(name = "FREQUENCY", required = true)
            protected BigDecimal frequency;
            @XmlElement(name = "FREQUENCYUNIT", required = true)
            protected String frequencyunit;
            @XmlElement(name = "STARTDAY")
            protected String startday;
            @XmlElement(name = "START_DATE")
            protected BigDecimal startdate;
            @XmlElement(name = "START_MONTH")
            protected BigDecimal startmonth;
            @XmlElement(name = "NO_OF_SCHEDULES")
            protected BigDecimal noofschedules;
            @XmlElement(name = "SEQ_NO", required = true)
            protected BigDecimal seqno;
            @XmlElement(name = "SCHEDULE_FLAG", required = true)
            protected String scheduleflag;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "PRODUCT_CODE")
            protected String productcode;
            @XmlElement(name = "FORMULA_NAME")
            protected String formulaname;

            /**
             * Gets the value of the promotioncode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPROMOTIONCODE() {
                return promotioncode;
            }

            /**
             * Sets the value of the promotioncode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPROMOTIONCODE(String value) {
                this.promotioncode = value;
            }

            /**
             * Gets the value of the componentname property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPONENTNAME() {
                return componentname;
            }

            /**
             * Sets the value of the componentname property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPONENTNAME(String value) {
                this.componentname = value;
            }

            /**
             * Gets the value of the scheduletype property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHEDULETYPE() {
                return scheduletype;
            }

            /**
             * Sets the value of the scheduletype property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHEDULETYPE(String value) {
                this.scheduletype = value;
            }

            /**
             * Gets the value of the startrefernce property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTARTREFERNCE() {
                return startrefernce;
            }

            /**
             * Sets the value of the startrefernce property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTARTREFERNCE(String value) {
                this.startrefernce = value;
            }

            /**
             * Gets the value of the frequency property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getFREQUENCY() {
                return frequency;
            }

            /**
             * Sets the value of the frequency property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setFREQUENCY(BigDecimal value) {
                this.frequency = value;
            }

            /**
             * Gets the value of the frequencyunit property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFREQUENCYUNIT() {
                return frequencyunit;
            }

            /**
             * Sets the value of the frequencyunit property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFREQUENCYUNIT(String value) {
                this.frequencyunit = value;
            }

            /**
             * Gets the value of the startday property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTARTDAY() {
                return startday;
            }

            /**
             * Sets the value of the startday property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTARTDAY(String value) {
                this.startday = value;
            }

            /**
             * Gets the value of the startdate property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSTARTDATE() {
                return startdate;
            }

            /**
             * Sets the value of the startdate property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSTARTDATE(BigDecimal value) {
                this.startdate = value;
            }

            /**
             * Gets the value of the startmonth property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSTARTMONTH() {
                return startmonth;
            }

            /**
             * Sets the value of the startmonth property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSTARTMONTH(BigDecimal value) {
                this.startmonth = value;
            }

            /**
             * Gets the value of the noofschedules property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getNOOFSCHEDULES() {
                return noofschedules;
            }

            /**
             * Sets the value of the noofschedules property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setNOOFSCHEDULES(BigDecimal value) {
                this.noofschedules = value;
            }

            /**
             * Gets the value of the seqno property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSEQNO() {
                return seqno;
            }

            /**
             * Sets the value of the seqno property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSEQNO(BigDecimal value) {
                this.seqno = value;
            }

            /**
             * Gets the value of the scheduleflag property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHEDULEFLAG() {
                return scheduleflag;
            }

            /**
             * Sets the value of the scheduleflag property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHEDULEFLAG(String value) {
                this.scheduleflag = value;
            }

            /**
             * Gets the value of the capitalized property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCAPITALIZED() {
                return capitalized;
            }

            /**
             * Sets the value of the capitalized property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCAPITALIZED(String value) {
                this.capitalized = value;
            }

            /**
             * Gets the value of the productcode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRODUCTCODE() {
                return productcode;
            }

            /**
             * Sets the value of the productcode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRODUCTCODE(String value) {
                this.productcode = value;
            }

            /**
             * Gets the value of the formulaname property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFORMULANAME() {
                return formulaname;
            }

            /**
             * Sets the value of the formulaname property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFORMULANAME(String value) {
                this.formulaname = value;
            }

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
     *         &lt;element name="HOLPERD" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "holperd",
        "productcode"
    })
    public static class CltmsPromotionHolidayPerds {

        @XmlElement(name = "HOLPERD", required = true)
        protected String holperd;
        @XmlElement(name = "PRODUCT_CODE")
        protected String productcode;

        /**
         * Gets the value of the holperd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLPERD() {
            return holperd;
        }

        /**
         * Sets the value of the holperd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLPERD(String value) {
            this.holperd = value;
        }

        /**
         * Gets the value of the productcode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODUCTCODE() {
            return productcode;
        }

        /**
         * Sets the value of the productcode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODUCTCODE(String value) {
            this.productcode = value;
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
     *         &lt;element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UDEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="MAXUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="MINUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "promotioncode",
        "udeid",
        "udevalue",
        "maxudeval",
        "minudeval",
        "productcode"
    })
    public static class CltmsPromotionUdeValues {

        @XmlElement(name = "PROMOTION_CODE")
        protected String promotioncode;
        @XmlElement(name = "UDEID")
        protected String udeid;
        @XmlElement(name = "UDEVALUE")
        protected BigDecimal udevalue;
        @XmlElement(name = "MAXUDEVAL")
        protected BigDecimal maxudeval;
        @XmlElement(name = "MINUDEVAL")
        protected BigDecimal minudeval;
        @XmlElement(name = "PRODUCT_CODE")
        protected String productcode;

        /**
         * Gets the value of the promotioncode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROMOTIONCODE() {
            return promotioncode;
        }

        /**
         * Sets the value of the promotioncode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROMOTIONCODE(String value) {
            this.promotioncode = value;
        }

        /**
         * Gets the value of the udeid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDEID() {
            return udeid;
        }

        /**
         * Sets the value of the udeid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDEID(String value) {
            this.udeid = value;
        }

        /**
         * Gets the value of the udevalue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUDEVALUE() {
            return udevalue;
        }

        /**
         * Sets the value of the udevalue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUDEVALUE(BigDecimal value) {
            this.udevalue = value;
        }

        /**
         * Gets the value of the maxudeval property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXUDEVAL() {
            return maxudeval;
        }

        /**
         * Sets the value of the maxudeval property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXUDEVAL(BigDecimal value) {
            this.maxudeval = value;
        }

        /**
         * Gets the value of the minudeval property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMINUDEVAL() {
            return minudeval;
        }

        /**
         * Sets the value of the minudeval property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMINUDEVAL(BigDecimal value) {
            this.minudeval = value;
        }

        /**
         * Gets the value of the productcode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODUCTCODE() {
            return productcode;
        }

        /**
         * Sets the value of the productcode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODUCTCODE(String value) {
            this.productcode = value;
        }

    }

}
