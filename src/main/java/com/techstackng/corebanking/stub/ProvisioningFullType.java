
package com.techstackng.corebanking.stub;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Provisioning-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Provisioning-Full-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ACC_CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MATURITY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="CUSTOMER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="USERREFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="DERIVED_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PRINC_OUTSTAND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="CUSTOMER_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="USER_DEFINED_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ACCT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="CHECKER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MAKER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PROV_TOBEAPPLIED" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="PROV_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *         &lt;element name="AUTH_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="INT_REM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="APPLIED_TILL_DATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="COMP_CCY" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="PROV_CALC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="MAKER_DT_STAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PROV_COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Provisioning-Full-Type", propOrder = {
    "accountnumber",
    "modulecode",
    "acccurrency",
    "maturitydate",
    "customerid",
    "userrefnum",
    "derivedstat",
    "princoutstand",
    "customername",
    "productcode",
    "esn",
    "branchcode",
    "userdefinedstatus",
    "acctvaldt",
    "checkerid",
    "makerid",
    "checkerstamp",
    "provtobeapplied",
    "provdate",
    "authstat",
    "intrem",
    "appliedtilldate",
    "compccy",
    "provcalc",
    "makerdtstamp",
    "provcomponent"
})
public class ProvisioningFullType {

    @XmlElement(name = "ACCOUNT_NUMBER", required = true)
    protected String accountnumber;
    @XmlElement(name = "MODULE_CODE")
    protected String modulecode;
    @XmlElement(name = "ACC_CURRENCY")
    protected String acccurrency;
    @XmlElement(name = "MATURITY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar maturitydate;
    @XmlElement(name = "CUSTOMER_ID")
    protected String customerid;
    @XmlElement(name = "USERREFNUM")
    protected String userrefnum;
    @XmlElement(name = "DERIVED_STAT")
    protected String derivedstat;
    @XmlElement(name = "PRINC_OUTSTAND")
    protected BigDecimal princoutstand;
    @XmlElement(name = "CUSTOMER_NAME")
    protected String customername;
    @XmlElement(name = "PRODUCT_CODE")
    protected String productcode;
    @XmlElement(name = "ESN", required = true)
    protected BigDecimal esn;
    @XmlElement(name = "BRANCH_CODE")
    protected String branchcode;
    @XmlElement(name = "USER_DEFINED_STATUS")
    protected String userdefinedstatus;
    @XmlElement(name = "ACCT_VAL_DT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar acctvaldt;
    @XmlElement(name = "CHECKER_ID")
    protected String checkerid;
    @XmlElement(name = "MAKER_ID")
    protected String makerid;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "PROV_TOBEAPPLIED", required = true)
    protected BigDecimal provtobeapplied;
    @XmlElement(name = "PROV_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar provdate;
    @XmlElement(name = "AUTH_STAT")
    protected String authstat;
    @XmlElement(name = "INT_REM")
    protected String intrem;
    @XmlElement(name = "APPLIED_TILL_DATE")
    protected BigDecimal appliedtilldate;
    @XmlElement(name = "COMP_CCY", required = true)
    protected String compccy;
    @XmlElement(name = "PROV_CALC")
    protected BigDecimal provcalc;
    @XmlElement(name = "MAKER_DT_STAMP")
    protected String makerdtstamp;
    @XmlElement(name = "PROV_COMPONENT", required = true)
    protected String provcomponent;

    /**
     * Gets the value of the accountnumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCOUNTNUMBER() {
        return accountnumber;
    }

    /**
     * Sets the value of the accountnumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCOUNTNUMBER(String value) {
        this.accountnumber = value;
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
     * Gets the value of the acccurrency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCCURRENCY() {
        return acccurrency;
    }

    /**
     * Sets the value of the acccurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCCURRENCY(String value) {
        this.acccurrency = value;
    }

    /**
     * Gets the value of the maturitydate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMATURITYDATE() {
        return maturitydate;
    }

    /**
     * Sets the value of the maturitydate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMATURITYDATE(XMLGregorianCalendar value) {
        this.maturitydate = value;
    }

    /**
     * Gets the value of the customerid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTOMERID() {
        return customerid;
    }

    /**
     * Sets the value of the customerid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTOMERID(String value) {
        this.customerid = value;
    }

    /**
     * Gets the value of the userrefnum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERREFNUM() {
        return userrefnum;
    }

    /**
     * Sets the value of the userrefnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERREFNUM(String value) {
        this.userrefnum = value;
    }

    /**
     * Gets the value of the derivedstat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDERIVEDSTAT() {
        return derivedstat;
    }

    /**
     * Sets the value of the derivedstat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDERIVEDSTAT(String value) {
        this.derivedstat = value;
    }

    /**
     * Gets the value of the princoutstand property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPRINCOUTSTAND() {
        return princoutstand;
    }

    /**
     * Sets the value of the princoutstand property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPRINCOUTSTAND(BigDecimal value) {
        this.princoutstand = value;
    }

    /**
     * Gets the value of the customername property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTOMERNAME() {
        return customername;
    }

    /**
     * Sets the value of the customername property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTOMERNAME(String value) {
        this.customername = value;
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
     * Gets the value of the esn property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getESN() {
        return esn;
    }

    /**
     * Sets the value of the esn property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setESN(BigDecimal value) {
        this.esn = value;
    }

    /**
     * Gets the value of the branchcode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRANCHCODE() {
        return branchcode;
    }

    /**
     * Sets the value of the branchcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRANCHCODE(String value) {
        this.branchcode = value;
    }

    /**
     * Gets the value of the userdefinedstatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERDEFINEDSTATUS() {
        return userdefinedstatus;
    }

    /**
     * Sets the value of the userdefinedstatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERDEFINEDSTATUS(String value) {
        this.userdefinedstatus = value;
    }

    /**
     * Gets the value of the acctvaldt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getACCTVALDT() {
        return acctvaldt;
    }

    /**
     * Sets the value of the acctvaldt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setACCTVALDT(XMLGregorianCalendar value) {
        this.acctvaldt = value;
    }

    /**
     * Gets the value of the checkerid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKERID() {
        return checkerid;
    }

    /**
     * Sets the value of the checkerid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKERID(String value) {
        this.checkerid = value;
    }

    /**
     * Gets the value of the makerid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERID() {
        return makerid;
    }

    /**
     * Sets the value of the makerid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERID(String value) {
        this.makerid = value;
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
     * Gets the value of the provtobeapplied property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPROVTOBEAPPLIED() {
        return provtobeapplied;
    }

    /**
     * Sets the value of the provtobeapplied property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPROVTOBEAPPLIED(BigDecimal value) {
        this.provtobeapplied = value;
    }

    /**
     * Gets the value of the provdate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPROVDATE() {
        return provdate;
    }

    /**
     * Sets the value of the provdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPROVDATE(XMLGregorianCalendar value) {
        this.provdate = value;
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
     * Gets the value of the intrem property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTREM() {
        return intrem;
    }

    /**
     * Sets the value of the intrem property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTREM(String value) {
        this.intrem = value;
    }

    /**
     * Gets the value of the appliedtilldate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAPPLIEDTILLDATE() {
        return appliedtilldate;
    }

    /**
     * Sets the value of the appliedtilldate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAPPLIEDTILLDATE(BigDecimal value) {
        this.appliedtilldate = value;
    }

    /**
     * Gets the value of the compccy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMPCCY() {
        return compccy;
    }

    /**
     * Sets the value of the compccy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMPCCY(String value) {
        this.compccy = value;
    }

    /**
     * Gets the value of the provcalc property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPROVCALC() {
        return provcalc;
    }

    /**
     * Sets the value of the provcalc property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPROVCALC(BigDecimal value) {
        this.provcalc = value;
    }

    /**
     * Gets the value of the makerdtstamp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERDTSTAMP() {
        return makerdtstamp;
    }

    /**
     * Sets the value of the makerdtstamp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERDTSTAMP(String value) {
        this.makerdtstamp = value;
    }

    /**
     * Gets the value of the provcomponent property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROVCOMPONENT() {
        return provcomponent;
    }

    /**
     * Sets the value of the provcomponent property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROVCOMPONENT(String value) {
        this.provcomponent = value;
    }

}
