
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
 * <p>Java class for CLDPINSM-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CLDPINSM-Full-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ACTIVATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *         &lt;element name="DUE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="CLEARING_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CPTY_AC_NO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="CPTY_BANKCODE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="CPTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CRDTR_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="TXN_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SAVINGS_TXN_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ACCOUNT_NUM" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="TXTIBANACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CUST_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CUST_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="END_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="FIRST_GEN_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="INSTR_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NEXT_GEN_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SOURCE_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="BANKCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="INSTR_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="DEBITOR_IBAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="HOST_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="DISPATCH_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="NETWORK_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MODNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Account_Sch" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCRUED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMT_WAVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CMP_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EMI_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="SCH_DUE_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="SCH_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="SCH_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="SCH_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORIG_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ACC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
@XmlType(name = "CLDPINSM-Full-Type", propOrder = {
    "activationdate",
    "dueamount",
    "clearingbrn",
    "cptyacno",
    "cptybankcode",
    "cptyname",
    "crdtrid",
    "txnbrn",
    "savingstxnccy",
    "accountnum",
    "txtibanacno",
    "custname",
    "custno",
    "enddate",
    "firstgendt",
    "instrrefno",
    "nextgendt",
    "remarks",
    "sourcecode",
    "bankcode",
    "accbrn",
    "instrdate",
    "debitoriban",
    "hostcode",
    "dispatchdays",
    "networkcode",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "modno",
    "txnstat",
    "authstat",
    "accountSch"
})
public class CLDPINSMFullType {

    @XmlElement(name = "ACTIVATION_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar activationdate;
    @XmlElement(name = "DUE_AMOUNT")
    protected BigDecimal dueamount;
    @XmlElement(name = "CLEARING_BRN")
    protected String clearingbrn;
    @XmlElement(name = "CPTY_AC_NO", required = true)
    protected String cptyacno;
    @XmlElement(name = "CPTY_BANKCODE", required = true)
    protected String cptybankcode;
    @XmlElement(name = "CPTY_NAME")
    protected String cptyname;
    @XmlElement(name = "CRDTR_ID")
    protected String crdtrid;
    @XmlElement(name = "TXN_BRN")
    protected String txnbrn;
    @XmlElement(name = "SAVINGS_TXN_CCY")
    protected String savingstxnccy;
    @XmlElement(name = "ACCOUNT_NUM", required = true)
    protected String accountnum;
    @XmlElement(name = "TXTIBANACNO")
    protected String txtibanacno;
    @XmlElement(name = "CUST_NAME")
    protected String custname;
    @XmlElement(name = "CUST_NO")
    protected String custno;
    @XmlElement(name = "END_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar enddate;
    @XmlElement(name = "FIRST_GEN_DT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar firstgendt;
    @XmlElement(name = "INSTR_REF_NO")
    protected String instrrefno;
    @XmlElement(name = "NEXT_GEN_DT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar nextgendt;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "SOURCE_CODE", required = true)
    protected String sourcecode;
    @XmlElement(name = "BANKCODE")
    protected String bankcode;
    @XmlElement(name = "ACC_BRN")
    protected String accbrn;
    @XmlElement(name = "INSTR_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar instrdate;
    @XmlElement(name = "DEBITOR_IBAN")
    protected String debitoriban;
    @XmlElement(name = "HOST_CODE", required = true)
    protected String hostcode;
    @XmlElement(name = "DISPATCH_DAYS")
    protected BigDecimal dispatchdays;
    @XmlElement(name = "NETWORK_CODE")
    protected String networkcode;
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
    @XmlElement(name = "Account_Sch")
    protected List<CLDPINSMFullType.AccountSch> accountSch;

    /**
     * Gets the value of the activationdate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getACTIVATIONDATE() {
        return activationdate;
    }

    /**
     * Sets the value of the activationdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setACTIVATIONDATE(XMLGregorianCalendar value) {
        this.activationdate = value;
    }

    /**
     * Gets the value of the dueamount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDUEAMOUNT() {
        return dueamount;
    }

    /**
     * Sets the value of the dueamount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDUEAMOUNT(BigDecimal value) {
        this.dueamount = value;
    }

    /**
     * Gets the value of the clearingbrn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLEARINGBRN() {
        return clearingbrn;
    }

    /**
     * Sets the value of the clearingbrn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLEARINGBRN(String value) {
        this.clearingbrn = value;
    }

    /**
     * Gets the value of the cptyacno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTYACNO() {
        return cptyacno;
    }

    /**
     * Sets the value of the cptyacno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTYACNO(String value) {
        this.cptyacno = value;
    }

    /**
     * Gets the value of the cptybankcode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTYBANKCODE() {
        return cptybankcode;
    }

    /**
     * Sets the value of the cptybankcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTYBANKCODE(String value) {
        this.cptybankcode = value;
    }

    /**
     * Gets the value of the cptyname property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTYNAME() {
        return cptyname;
    }

    /**
     * Sets the value of the cptyname property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTYNAME(String value) {
        this.cptyname = value;
    }

    /**
     * Gets the value of the crdtrid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRDTRID() {
        return crdtrid;
    }

    /**
     * Sets the value of the crdtrid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRDTRID(String value) {
        this.crdtrid = value;
    }

    /**
     * Gets the value of the txnbrn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNBRN() {
        return txnbrn;
    }

    /**
     * Sets the value of the txnbrn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNBRN(String value) {
        this.txnbrn = value;
    }

    /**
     * Gets the value of the savingstxnccy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSAVINGSTXNCCY() {
        return savingstxnccy;
    }

    /**
     * Sets the value of the savingstxnccy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSAVINGSTXNCCY(String value) {
        this.savingstxnccy = value;
    }

    /**
     * Gets the value of the accountnum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCOUNTNUM() {
        return accountnum;
    }

    /**
     * Sets the value of the accountnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCOUNTNUM(String value) {
        this.accountnum = value;
    }

    /**
     * Gets the value of the txtibanacno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXTIBANACNO() {
        return txtibanacno;
    }

    /**
     * Sets the value of the txtibanacno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXTIBANACNO(String value) {
        this.txtibanacno = value;
    }

    /**
     * Gets the value of the custname property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTNAME() {
        return custname;
    }

    /**
     * Sets the value of the custname property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTNAME(String value) {
        this.custname = value;
    }

    /**
     * Gets the value of the custno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTNO() {
        return custno;
    }

    /**
     * Sets the value of the custno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTNO(String value) {
        this.custno = value;
    }

    /**
     * Gets the value of the enddate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getENDDATE() {
        return enddate;
    }

    /**
     * Sets the value of the enddate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setENDDATE(XMLGregorianCalendar value) {
        this.enddate = value;
    }

    /**
     * Gets the value of the firstgendt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFIRSTGENDT() {
        return firstgendt;
    }

    /**
     * Sets the value of the firstgendt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFIRSTGENDT(XMLGregorianCalendar value) {
        this.firstgendt = value;
    }

    /**
     * Gets the value of the instrrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINSTRREFNO() {
        return instrrefno;
    }

    /**
     * Sets the value of the instrrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINSTRREFNO(String value) {
        this.instrrefno = value;
    }

    /**
     * Gets the value of the nextgendt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNEXTGENDT() {
        return nextgendt;
    }

    /**
     * Sets the value of the nextgendt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNEXTGENDT(XMLGregorianCalendar value) {
        this.nextgendt = value;
    }

    /**
     * Gets the value of the remarks property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREMARKS() {
        return remarks;
    }

    /**
     * Sets the value of the remarks property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREMARKS(String value) {
        this.remarks = value;
    }

    /**
     * Gets the value of the sourcecode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSOURCECODE() {
        return sourcecode;
    }

    /**
     * Sets the value of the sourcecode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSOURCECODE(String value) {
        this.sourcecode = value;
    }

    /**
     * Gets the value of the bankcode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBANKCODE() {
        return bankcode;
    }

    /**
     * Sets the value of the bankcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBANKCODE(String value) {
        this.bankcode = value;
    }

    /**
     * Gets the value of the accbrn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCBRN() {
        return accbrn;
    }

    /**
     * Sets the value of the accbrn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCBRN(String value) {
        this.accbrn = value;
    }

    /**
     * Gets the value of the instrdate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getINSTRDATE() {
        return instrdate;
    }

    /**
     * Sets the value of the instrdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setINSTRDATE(XMLGregorianCalendar value) {
        this.instrdate = value;
    }

    /**
     * Gets the value of the debitoriban property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDEBITORIBAN() {
        return debitoriban;
    }

    /**
     * Sets the value of the debitoriban property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDEBITORIBAN(String value) {
        this.debitoriban = value;
    }

    /**
     * Gets the value of the hostcode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOSTCODE() {
        return hostcode;
    }

    /**
     * Sets the value of the hostcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOSTCODE(String value) {
        this.hostcode = value;
    }

    /**
     * Gets the value of the dispatchdays property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDISPATCHDAYS() {
        return dispatchdays;
    }

    /**
     * Sets the value of the dispatchdays property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDISPATCHDAYS(BigDecimal value) {
        this.dispatchdays = value;
    }

    /**
     * Gets the value of the networkcode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNETWORKCODE() {
        return networkcode;
    }

    /**
     * Sets the value of the networkcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNETWORKCODE(String value) {
        this.networkcode = value;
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
     * Gets the value of the accountSch property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the accountSch property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccountSch().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLDPINSMFullType.AccountSch }
     * 
     * 
     */
    public List<CLDPINSMFullType.AccountSch> getAccountSch() {
        if (accountSch == null) {
            accountSch = new ArrayList<CLDPINSMFullType.AccountSch>();
        }
        return this.accountSch;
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
     *         &lt;element name="ACCRUED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMT_WAVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CMP_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EMI_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="SCH_DUE_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="SCH_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="SCH_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="SCH_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORIG_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ACC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "accruedamount",
        "amtdue",
        "amtoverdue",
        "amtreadj",
        "amtsettled",
        "amtwavd",
        "cmpname",
        "emiamt",
        "schduedt",
        "schnum",
        "schstdt",
        "schtype",
        "origamtdue",
        "accno",
        "branchcode"
    })
    public static class AccountSch {

        @XmlElement(name = "ACCRUED_AMOUNT")
        protected BigDecimal accruedamount;
        @XmlElement(name = "AMT_DUE")
        protected BigDecimal amtdue;
        @XmlElement(name = "AMT_OVERDUE")
        protected BigDecimal amtoverdue;
        @XmlElement(name = "AMTREADJ")
        protected BigDecimal amtreadj;
        @XmlElement(name = "AMTSETTLED")
        protected BigDecimal amtsettled;
        @XmlElement(name = "AMT_WAVD")
        protected BigDecimal amtwavd;
        @XmlElement(name = "CMP_NAME")
        protected String cmpname;
        @XmlElement(name = "EMI_AMT")
        protected BigDecimal emiamt;
        @XmlElement(name = "SCH_DUE_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar schduedt;
        @XmlElement(name = "SCH_NUM")
        protected BigDecimal schnum;
        @XmlElement(name = "SCH_ST_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar schstdt;
        @XmlElement(name = "SCH_TYPE")
        protected String schtype;
        @XmlElement(name = "ORIG_AMT_DUE")
        protected BigDecimal origamtdue;
        @XmlElement(name = "ACC_NO")
        protected String accno;
        @XmlElement(name = "BRANCH_CODE")
        protected String branchcode;

        /**
         * Gets the value of the accruedamount property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getACCRUEDAMOUNT() {
            return accruedamount;
        }

        /**
         * Sets the value of the accruedamount property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setACCRUEDAMOUNT(BigDecimal value) {
            this.accruedamount = value;
        }

        /**
         * Gets the value of the amtdue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTDUE() {
            return amtdue;
        }

        /**
         * Sets the value of the amtdue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTDUE(BigDecimal value) {
            this.amtdue = value;
        }

        /**
         * Gets the value of the amtoverdue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTOVERDUE() {
            return amtoverdue;
        }

        /**
         * Sets the value of the amtoverdue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTOVERDUE(BigDecimal value) {
            this.amtoverdue = value;
        }

        /**
         * Gets the value of the amtreadj property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTREADJ() {
            return amtreadj;
        }

        /**
         * Sets the value of the amtreadj property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTREADJ(BigDecimal value) {
            this.amtreadj = value;
        }

        /**
         * Gets the value of the amtsettled property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTSETTLED() {
            return amtsettled;
        }

        /**
         * Sets the value of the amtsettled property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTSETTLED(BigDecimal value) {
            this.amtsettled = value;
        }

        /**
         * Gets the value of the amtwavd property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTWAVD() {
            return amtwavd;
        }

        /**
         * Sets the value of the amtwavd property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTWAVD(BigDecimal value) {
            this.amtwavd = value;
        }

        /**
         * Gets the value of the cmpname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPNAME() {
            return cmpname;
        }

        /**
         * Sets the value of the cmpname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPNAME(String value) {
            this.cmpname = value;
        }

        /**
         * Gets the value of the emiamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEMIAMT() {
            return emiamt;
        }

        /**
         * Sets the value of the emiamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEMIAMT(BigDecimal value) {
            this.emiamt = value;
        }

        /**
         * Gets the value of the schduedt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSCHDUEDT() {
            return schduedt;
        }

        /**
         * Sets the value of the schduedt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSCHDUEDT(XMLGregorianCalendar value) {
            this.schduedt = value;
        }

        /**
         * Gets the value of the schnum property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSCHNUM() {
            return schnum;
        }

        /**
         * Sets the value of the schnum property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSCHNUM(BigDecimal value) {
            this.schnum = value;
        }

        /**
         * Gets the value of the schstdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSCHSTDT() {
            return schstdt;
        }

        /**
         * Sets the value of the schstdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSCHSTDT(XMLGregorianCalendar value) {
            this.schstdt = value;
        }

        /**
         * Gets the value of the schtype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHTYPE() {
            return schtype;
        }

        /**
         * Sets the value of the schtype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHTYPE(String value) {
            this.schtype = value;
        }

        /**
         * Gets the value of the origamtdue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getORIGAMTDUE() {
            return origamtdue;
        }

        /**
         * Sets the value of the origamtdue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setORIGAMTDUE(BigDecimal value) {
            this.origamtdue = value;
        }

        /**
         * Gets the value of the accno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Sets the value of the accno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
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

    }

}
