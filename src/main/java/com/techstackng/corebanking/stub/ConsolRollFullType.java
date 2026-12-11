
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
 * <p>Java class for ConsolRoll-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ConsolRoll-Full-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="CONSOL_TXN_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CUSTOMER_ID" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="ROLLOVER_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="ROLL_ACC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="UDE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MIS_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="UDF_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SETTLE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SCHEDULE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MATURITY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="HOLIDAY_PREF_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Clvws-Roll-Ude-Eff-Date" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="EFFECTIVE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Clvws-Roll-Ude-Values" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="UDE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UDE_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="RATE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RATE_USAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Clvws-Roll-Consol-Detail" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROLLOVER_AMT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRIVER_CONTRACT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROD_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Clvws-Account-Udf-Dat" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="LBL_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Clvws-Account-Udf-Num" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="LBL_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Clvws-Roll-Consol-Sttl-Dtl" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TRANSFER_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COVER_REQUIRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OUR_CORRESPONDENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INT_REIM_INST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INT_REIM_INST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INT_REIM_INST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INT_REIM_INST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RCVR_CORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RCVR_CORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RCVR_CORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RCVR_CORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACC_WITH_INSTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACC_WITH_INSTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACC_WITH_INSTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACC_WITH_INSTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYMENT_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYMENT_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYMENT_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYMENT_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDR_TO_RCVR_INFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDR_TO_RCVR_INFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDR_TO_RCVR_INFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDR_TO_RCVR_INFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDR_TO_RCVR_INFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDR_TO_RCVR_INFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_CUSTOMER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_CUSTOMER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_CUSTOMER3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_CUSTOMER4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ULT_BENEFICIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ULT_BENEFICIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ULT_BENEFICIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ULT_BENEFICIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGREP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGREP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Audit-Log" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHECKID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHECKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Sch-Basis" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="FRQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="NO_OF_INSTALLMENTS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="INST_START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="EMI_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Misdetails" type="{http://fcubs.ofss.com/service/FCUBSCLService}TxnMIS-Full-Type" minOccurs="0"/&gt;
 *         &lt;element name="Clvws-Account-Udf-Char" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LBL_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
@XmlType(name = "ConsolRoll-Full-Type", propOrder = {
    "consoltxnrefno",
    "branchcode",
    "customerid",
    "currency",
    "productcode",
    "rolloveramt",
    "valuedate",
    "rollaccno",
    "udebasis",
    "misbasis",
    "udfbasis",
    "settlebasis",
    "schedulebasis",
    "maturitydate",
    "settlementseqnum",
    "holidayprefbasis",
    "clvwsRollUdeEffDate",
    "clvwsRollUdeValues",
    "clvwsRollConsolDetail",
    "clvwsAccountUdfDat",
    "clvwsAccountUdfNum",
    "clvwsRollConsolSttlDtl",
    "auditLog",
    "schBasis",
    "misdetails",
    "clvwsAccountUdfChar"
})
public class ConsolRollFullType {

    @XmlElement(name = "CONSOL_TXN_REF_NO")
    protected String consoltxnrefno;
    @XmlElement(name = "BRANCH_CODE")
    protected String branchcode;
    @XmlElement(name = "CUSTOMER_ID", required = true)
    protected String customerid;
    @XmlElement(name = "CURRENCY", required = true)
    protected String currency;
    @XmlElement(name = "PRODUCT_CODE", required = true)
    protected String productcode;
    @XmlElement(name = "ROLLOVER_AMT")
    protected BigDecimal rolloveramt;
    @XmlElement(name = "VALUE_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valuedate;
    @XmlElement(name = "ROLL_ACC_NO")
    protected String rollaccno;
    @XmlElement(name = "UDE_BASIS")
    protected String udebasis;
    @XmlElement(name = "MIS_BASIS")
    protected String misbasis;
    @XmlElement(name = "UDF_BASIS")
    protected String udfbasis;
    @XmlElement(name = "SETTLE_BASIS")
    protected String settlebasis;
    @XmlElement(name = "SCHEDULE_BASIS")
    protected String schedulebasis;
    @XmlElement(name = "MATURITY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar maturitydate;
    @XmlElement(name = "SETTLEMENT_SEQ_NUM")
    protected BigDecimal settlementseqnum;
    @XmlElement(name = "HOLIDAY_PREF_BASIS")
    protected String holidayprefbasis;
    @XmlElement(name = "Clvws-Roll-Ude-Eff-Date")
    protected List<ConsolRollFullType.ClvwsRollUdeEffDate> clvwsRollUdeEffDate;
    @XmlElement(name = "Clvws-Roll-Ude-Values")
    protected List<ConsolRollFullType.ClvwsRollUdeValues> clvwsRollUdeValues;
    @XmlElement(name = "Clvws-Roll-Consol-Detail")
    protected List<ConsolRollFullType.ClvwsRollConsolDetail> clvwsRollConsolDetail;
    @XmlElement(name = "Clvws-Account-Udf-Dat")
    protected List<ConsolRollFullType.ClvwsAccountUdfDat> clvwsAccountUdfDat;
    @XmlElement(name = "Clvws-Account-Udf-Num")
    protected List<ConsolRollFullType.ClvwsAccountUdfNum> clvwsAccountUdfNum;
    @XmlElement(name = "Clvws-Roll-Consol-Sttl-Dtl")
    protected ConsolRollFullType.ClvwsRollConsolSttlDtl clvwsRollConsolSttlDtl;
    @XmlElement(name = "Audit-Log")
    protected ConsolRollFullType.AuditLog auditLog;
    @XmlElement(name = "Sch-Basis")
    protected ConsolRollFullType.SchBasis schBasis;
    @XmlElement(name = "Misdetails")
    protected TxnMISFullType misdetails;
    @XmlElement(name = "Clvws-Account-Udf-Char")
    protected List<ConsolRollFullType.ClvwsAccountUdfChar> clvwsAccountUdfChar;

    /**
     * Gets the value of the consoltxnrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONSOLTXNREFNO() {
        return consoltxnrefno;
    }

    /**
     * Sets the value of the consoltxnrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONSOLTXNREFNO(String value) {
        this.consoltxnrefno = value;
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
     * Gets the value of the currency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCURRENCY() {
        return currency;
    }

    /**
     * Sets the value of the currency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCURRENCY(String value) {
        this.currency = value;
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
     * Gets the value of the rolloveramt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getROLLOVERAMT() {
        return rolloveramt;
    }

    /**
     * Sets the value of the rolloveramt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setROLLOVERAMT(BigDecimal value) {
        this.rolloveramt = value;
    }

    /**
     * Gets the value of the valuedate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVALUEDATE() {
        return valuedate;
    }

    /**
     * Sets the value of the valuedate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVALUEDATE(XMLGregorianCalendar value) {
        this.valuedate = value;
    }

    /**
     * Gets the value of the rollaccno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLACCNO() {
        return rollaccno;
    }

    /**
     * Sets the value of the rollaccno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLACCNO(String value) {
        this.rollaccno = value;
    }

    /**
     * Gets the value of the udebasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEBASIS() {
        return udebasis;
    }

    /**
     * Sets the value of the udebasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEBASIS(String value) {
        this.udebasis = value;
    }

    /**
     * Gets the value of the misbasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMISBASIS() {
        return misbasis;
    }

    /**
     * Sets the value of the misbasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMISBASIS(String value) {
        this.misbasis = value;
    }

    /**
     * Gets the value of the udfbasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDFBASIS() {
        return udfbasis;
    }

    /**
     * Sets the value of the udfbasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDFBASIS(String value) {
        this.udfbasis = value;
    }

    /**
     * Gets the value of the settlebasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETTLEBASIS() {
        return settlebasis;
    }

    /**
     * Sets the value of the settlebasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETTLEBASIS(String value) {
        this.settlebasis = value;
    }

    /**
     * Gets the value of the schedulebasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCHEDULEBASIS() {
        return schedulebasis;
    }

    /**
     * Sets the value of the schedulebasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCHEDULEBASIS(String value) {
        this.schedulebasis = value;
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
     * Gets the value of the settlementseqnum property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSETTLEMENTSEQNUM() {
        return settlementseqnum;
    }

    /**
     * Sets the value of the settlementseqnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSETTLEMENTSEQNUM(BigDecimal value) {
        this.settlementseqnum = value;
    }

    /**
     * Gets the value of the holidayprefbasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLIDAYPREFBASIS() {
        return holidayprefbasis;
    }

    /**
     * Sets the value of the holidayprefbasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLIDAYPREFBASIS(String value) {
        this.holidayprefbasis = value;
    }

    /**
     * Gets the value of the clvwsRollUdeEffDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the clvwsRollUdeEffDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsRollUdeEffDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConsolRollFullType.ClvwsRollUdeEffDate }
     * 
     * 
     */
    public List<ConsolRollFullType.ClvwsRollUdeEffDate> getClvwsRollUdeEffDate() {
        if (clvwsRollUdeEffDate == null) {
            clvwsRollUdeEffDate = new ArrayList<ConsolRollFullType.ClvwsRollUdeEffDate>();
        }
        return this.clvwsRollUdeEffDate;
    }

    /**
     * Gets the value of the clvwsRollUdeValues property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the clvwsRollUdeValues property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsRollUdeValues().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConsolRollFullType.ClvwsRollUdeValues }
     * 
     * 
     */
    public List<ConsolRollFullType.ClvwsRollUdeValues> getClvwsRollUdeValues() {
        if (clvwsRollUdeValues == null) {
            clvwsRollUdeValues = new ArrayList<ConsolRollFullType.ClvwsRollUdeValues>();
        }
        return this.clvwsRollUdeValues;
    }

    /**
     * Gets the value of the clvwsRollConsolDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the clvwsRollConsolDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsRollConsolDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConsolRollFullType.ClvwsRollConsolDetail }
     * 
     * 
     */
    public List<ConsolRollFullType.ClvwsRollConsolDetail> getClvwsRollConsolDetail() {
        if (clvwsRollConsolDetail == null) {
            clvwsRollConsolDetail = new ArrayList<ConsolRollFullType.ClvwsRollConsolDetail>();
        }
        return this.clvwsRollConsolDetail;
    }

    /**
     * Gets the value of the clvwsAccountUdfDat property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the clvwsAccountUdfDat property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfDat().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConsolRollFullType.ClvwsAccountUdfDat }
     * 
     * 
     */
    public List<ConsolRollFullType.ClvwsAccountUdfDat> getClvwsAccountUdfDat() {
        if (clvwsAccountUdfDat == null) {
            clvwsAccountUdfDat = new ArrayList<ConsolRollFullType.ClvwsAccountUdfDat>();
        }
        return this.clvwsAccountUdfDat;
    }

    /**
     * Gets the value of the clvwsAccountUdfNum property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the clvwsAccountUdfNum property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfNum().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConsolRollFullType.ClvwsAccountUdfNum }
     * 
     * 
     */
    public List<ConsolRollFullType.ClvwsAccountUdfNum> getClvwsAccountUdfNum() {
        if (clvwsAccountUdfNum == null) {
            clvwsAccountUdfNum = new ArrayList<ConsolRollFullType.ClvwsAccountUdfNum>();
        }
        return this.clvwsAccountUdfNum;
    }

    /**
     * Gets the value of the clvwsRollConsolSttlDtl property.
     * 
     * @return
     *     possible object is
     *     {@link ConsolRollFullType.ClvwsRollConsolSttlDtl }
     *     
     */
    public ConsolRollFullType.ClvwsRollConsolSttlDtl getClvwsRollConsolSttlDtl() {
        return clvwsRollConsolSttlDtl;
    }

    /**
     * Sets the value of the clvwsRollConsolSttlDtl property.
     * 
     * @param value
     *     allowed object is
     *     {@link ConsolRollFullType.ClvwsRollConsolSttlDtl }
     *     
     */
    public void setClvwsRollConsolSttlDtl(ConsolRollFullType.ClvwsRollConsolSttlDtl value) {
        this.clvwsRollConsolSttlDtl = value;
    }

    /**
     * Gets the value of the auditLog property.
     * 
     * @return
     *     possible object is
     *     {@link ConsolRollFullType.AuditLog }
     *     
     */
    public ConsolRollFullType.AuditLog getAuditLog() {
        return auditLog;
    }

    /**
     * Sets the value of the auditLog property.
     * 
     * @param value
     *     allowed object is
     *     {@link ConsolRollFullType.AuditLog }
     *     
     */
    public void setAuditLog(ConsolRollFullType.AuditLog value) {
        this.auditLog = value;
    }

    /**
     * Gets the value of the schBasis property.
     * 
     * @return
     *     possible object is
     *     {@link ConsolRollFullType.SchBasis }
     *     
     */
    public ConsolRollFullType.SchBasis getSchBasis() {
        return schBasis;
    }

    /**
     * Sets the value of the schBasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link ConsolRollFullType.SchBasis }
     *     
     */
    public void setSchBasis(ConsolRollFullType.SchBasis value) {
        this.schBasis = value;
    }

    /**
     * Gets the value of the misdetails property.
     * 
     * @return
     *     possible object is
     *     {@link TxnMISFullType }
     *     
     */
    public TxnMISFullType getMisdetails() {
        return misdetails;
    }

    /**
     * Sets the value of the misdetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnMISFullType }
     *     
     */
    public void setMisdetails(TxnMISFullType value) {
        this.misdetails = value;
    }

    /**
     * Gets the value of the clvwsAccountUdfChar property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the clvwsAccountUdfChar property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfChar().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConsolRollFullType.ClvwsAccountUdfChar }
     * 
     * 
     */
    public List<ConsolRollFullType.ClvwsAccountUdfChar> getClvwsAccountUdfChar() {
        if (clvwsAccountUdfChar == null) {
            clvwsAccountUdfChar = new ArrayList<ConsolRollFullType.ClvwsAccountUdfChar>();
        }
        return this.clvwsAccountUdfChar;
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
     *         &lt;element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHECKID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHECKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "makerid",
        "makerdt",
        "checkid",
        "checkerdt",
        "authstat",
        "txnstat"
    })
    public static class AuditLog {

        @XmlElement(name = "MAKERID")
        protected String makerid;
        @XmlElement(name = "MAKERDT")
        protected String makerdt;
        @XmlElement(name = "CHECKID")
        protected String checkid;
        @XmlElement(name = "CHECKERDT")
        protected String checkerdt;
        @XmlElement(name = "AUTHSTAT")
        protected String authstat;
        @XmlElement(name = "TXNSTAT")
        protected String txnstat;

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
         * Gets the value of the makerdt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAKERDT() {
            return makerdt;
        }

        /**
         * Sets the value of the makerdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAKERDT(String value) {
            this.makerdt = value;
        }

        /**
         * Gets the value of the checkid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHECKID() {
            return checkid;
        }

        /**
         * Sets the value of the checkid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHECKID(String value) {
            this.checkid = value;
        }

        /**
         * Gets the value of the checkerdt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHECKERDT() {
            return checkerdt;
        }

        /**
         * Sets the value of the checkerdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHECKERDT(String value) {
            this.checkerdt = value;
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
     *         &lt;element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LBL_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "fieldchar1",
        "lblfieldchar"
    })
    public static class ClvwsAccountUdfChar {

        @XmlElement(name = "FIELD_CHAR_1")
        protected String fieldchar1;
        @XmlElement(name = "LBL_FIELD_CHAR")
        protected String lblfieldchar;

        /**
         * Gets the value of the fieldchar1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR1() {
            return fieldchar1;
        }

        /**
         * Sets the value of the fieldchar1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR1(String value) {
            this.fieldchar1 = value;
        }

        /**
         * Gets the value of the lblfieldchar property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLBLFIELDCHAR() {
            return lblfieldchar;
        }

        /**
         * Sets the value of the lblfieldchar property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLBLFIELDCHAR(String value) {
            this.lblfieldchar = value;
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
     *         &lt;element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="LBL_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "fielddate1",
        "lblfielddate"
    })
    public static class ClvwsAccountUdfDat {

        @XmlElement(name = "FIELD_DATE_1")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate1;
        @XmlElement(name = "LBL_FIELD_DATE")
        protected String lblfielddate;

        /**
         * Gets the value of the fielddate1 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE1() {
            return fielddate1;
        }

        /**
         * Sets the value of the fielddate1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE1(XMLGregorianCalendar value) {
            this.fielddate1 = value;
        }

        /**
         * Gets the value of the lblfielddate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLBLFIELDDATE() {
            return lblfielddate;
        }

        /**
         * Sets the value of the lblfielddate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLBLFIELDDATE(String value) {
            this.lblfielddate = value;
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
     *         &lt;element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="LBL_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "fieldnumber1",
        "lblfieldnum"
    })
    public static class ClvwsAccountUdfNum {

        @XmlElement(name = "FIELD_NUMBER_1")
        protected BigDecimal fieldnumber1;
        @XmlElement(name = "LBL_FIELD_NUM")
        protected String lblfieldnum;

        /**
         * Gets the value of the fieldnumber1 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER1() {
            return fieldnumber1;
        }

        /**
         * Sets the value of the fieldnumber1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER1(BigDecimal value) {
            this.fieldnumber1 = value;
        }

        /**
         * Gets the value of the lblfieldnum property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLBLFIELDNUM() {
            return lblfieldnum;
        }

        /**
         * Sets the value of the lblfieldnum property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLBLFIELDNUM(String value) {
            this.lblfieldnum = value;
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
     *         &lt;element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROLLOVER_AMT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRIVER_CONTRACT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROD_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "accountnumber",
        "rolloveramttype",
        "drivercontract",
        "prodcode"
    })
    public static class ClvwsRollConsolDetail {

        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;
        @XmlElement(name = "ROLLOVER_AMT_TYPE")
        protected String rolloveramttype;
        @XmlElement(name = "DRIVER_CONTRACT")
        protected String drivercontract;
        @XmlElement(name = "PROD_CODE")
        protected String prodcode;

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
         * Gets the value of the rolloveramttype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLOVERAMTTYPE() {
            return rolloveramttype;
        }

        /**
         * Sets the value of the rolloveramttype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLOVERAMTTYPE(String value) {
            this.rolloveramttype = value;
        }

        /**
         * Gets the value of the drivercontract property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRIVERCONTRACT() {
            return drivercontract;
        }

        /**
         * Sets the value of the drivercontract property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRIVERCONTRACT(String value) {
            this.drivercontract = value;
        }

        /**
         * Gets the value of the prodcode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODCODE() {
            return prodcode;
        }

        /**
         * Sets the value of the prodcode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODCODE(String value) {
            this.prodcode = value;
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
     *         &lt;element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TRANSFER_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COVER_REQUIRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OUR_CORRESPONDENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INT_REIM_INST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INT_REIM_INST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INT_REIM_INST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INT_REIM_INST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RCVR_CORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RCVR_CORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RCVR_CORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RCVR_CORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACC_WITH_INSTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACC_WITH_INSTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACC_WITH_INSTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACC_WITH_INSTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYMENT_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYMENT_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYMENT_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYMENT_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDR_TO_RCVR_INFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDR_TO_RCVR_INFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDR_TO_RCVR_INFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDR_TO_RCVR_INFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDR_TO_RCVR_INFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDR_TO_RCVR_INFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_CUSTOMER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_CUSTOMER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_CUSTOMER3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_CUSTOMER4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ULT_BENEFICIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ULT_BENEFICIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ULT_BENEFICIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ULT_BENEFICIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGREP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGREP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "account",
        "transfertype",
        "coverrequired",
        "ourcorrespondent",
        "receiver",
        "intreiminst1",
        "intreiminst2",
        "intreiminst3",
        "intreiminst4",
        "rcvrcorresp1",
        "rcvrcorresp2",
        "rcvrcorresp3",
        "rcvrcorresp4",
        "accwithinstn1",
        "accwithinstn2",
        "accwithinstn3",
        "accwithinstn4",
        "paymentdetails1",
        "paymentdetails2",
        "paymentdetails3",
        "paymentdetails4",
        "sndrtorcvrinfo1",
        "sndrtorcvrinfo2",
        "sndrtorcvrinfo3",
        "sndrtorcvrinfo4",
        "sndrtorcvrinfo5",
        "sndrtorcvrinfo6",
        "orderinginstitution1",
        "orderinginstitution2",
        "orderinginstitution3",
        "orderinginstitution4",
        "orderingcustomer1",
        "orderingcustomer2",
        "orderingcustomer3",
        "orderingcustomer4",
        "benefinstitution1",
        "benefinstitution2",
        "benefinstitution3",
        "benefinstitution4",
        "ultbeneficiary1",
        "ultbeneficiary2",
        "ultbeneficiary3",
        "ultbeneficiary4",
        "accwithinstn5",
        "benefinstitution5",
        "intermediary5",
        "intreiminst5",
        "orderingcustomer5",
        "orderinginstitution5",
        "rcvrcorresp5",
        "ultbeneficiary5",
        "benefinst1FORCOVER",
        "benefinst2FORCOVER",
        "benefinst3FORCOVER",
        "benefinst4FORCOVER",
        "benefinst5FORCOVER",
        "chargesdetails",
        "intermediary4",
        "intermediary1",
        "intermediary3",
        "intermediary2",
        "regrep1",
        "regrep2",
        "regrep3"
    })
    public static class ClvwsRollConsolSttlDtl {

        @XmlElement(name = "ACCOUNT")
        protected String account;
        @XmlElement(name = "TRANSFER_TYPE")
        protected String transfertype;
        @XmlElement(name = "COVER_REQUIRED")
        protected String coverrequired;
        @XmlElement(name = "OUR_CORRESPONDENT")
        protected String ourcorrespondent;
        @XmlElement(name = "RECEIVER")
        protected String receiver;
        @XmlElement(name = "INT_REIM_INST1")
        protected String intreiminst1;
        @XmlElement(name = "INT_REIM_INST2")
        protected String intreiminst2;
        @XmlElement(name = "INT_REIM_INST3")
        protected String intreiminst3;
        @XmlElement(name = "INT_REIM_INST4")
        protected String intreiminst4;
        @XmlElement(name = "RCVR_CORRESP1")
        protected String rcvrcorresp1;
        @XmlElement(name = "RCVR_CORRESP2")
        protected String rcvrcorresp2;
        @XmlElement(name = "RCVR_CORRESP3")
        protected String rcvrcorresp3;
        @XmlElement(name = "RCVR_CORRESP4")
        protected String rcvrcorresp4;
        @XmlElement(name = "ACC_WITH_INSTN1")
        protected String accwithinstn1;
        @XmlElement(name = "ACC_WITH_INSTN2")
        protected String accwithinstn2;
        @XmlElement(name = "ACC_WITH_INSTN3")
        protected String accwithinstn3;
        @XmlElement(name = "ACC_WITH_INSTN4")
        protected String accwithinstn4;
        @XmlElement(name = "PAYMENT_DETAILS1")
        protected String paymentdetails1;
        @XmlElement(name = "PAYMENT_DETAILS2")
        protected String paymentdetails2;
        @XmlElement(name = "PAYMENT_DETAILS3")
        protected String paymentdetails3;
        @XmlElement(name = "PAYMENT_DETAILS4")
        protected String paymentdetails4;
        @XmlElement(name = "SNDR_TO_RCVR_INFO1")
        protected String sndrtorcvrinfo1;
        @XmlElement(name = "SNDR_TO_RCVR_INFO2")
        protected String sndrtorcvrinfo2;
        @XmlElement(name = "SNDR_TO_RCVR_INFO3")
        protected String sndrtorcvrinfo3;
        @XmlElement(name = "SNDR_TO_RCVR_INFO4")
        protected String sndrtorcvrinfo4;
        @XmlElement(name = "SNDR_TO_RCVR_INFO5")
        protected String sndrtorcvrinfo5;
        @XmlElement(name = "SNDR_TO_RCVR_INFO6")
        protected String sndrtorcvrinfo6;
        @XmlElement(name = "ORDERING_INSTITUTION1")
        protected String orderinginstitution1;
        @XmlElement(name = "ORDERING_INSTITUTION2")
        protected String orderinginstitution2;
        @XmlElement(name = "ORDERING_INSTITUTION3")
        protected String orderinginstitution3;
        @XmlElement(name = "ORDERING_INSTITUTION4")
        protected String orderinginstitution4;
        @XmlElement(name = "ORDERING_CUSTOMER1")
        protected String orderingcustomer1;
        @XmlElement(name = "ORDERING_CUSTOMER2")
        protected String orderingcustomer2;
        @XmlElement(name = "ORDERING_CUSTOMER3")
        protected String orderingcustomer3;
        @XmlElement(name = "ORDERING_CUSTOMER4")
        protected String orderingcustomer4;
        @XmlElement(name = "BENEF_INSTITUTION1")
        protected String benefinstitution1;
        @XmlElement(name = "BENEF_INSTITUTION2")
        protected String benefinstitution2;
        @XmlElement(name = "BENEF_INSTITUTION3")
        protected String benefinstitution3;
        @XmlElement(name = "BENEF_INSTITUTION4")
        protected String benefinstitution4;
        @XmlElement(name = "ULT_BENEFICIARY1")
        protected String ultbeneficiary1;
        @XmlElement(name = "ULT_BENEFICIARY2")
        protected String ultbeneficiary2;
        @XmlElement(name = "ULT_BENEFICIARY3")
        protected String ultbeneficiary3;
        @XmlElement(name = "ULT_BENEFICIARY4")
        protected String ultbeneficiary4;
        @XmlElement(name = "ACC_WITH_INSTN5")
        protected String accwithinstn5;
        @XmlElement(name = "BENEF_INSTITUTION5")
        protected String benefinstitution5;
        @XmlElement(name = "INTERMEDIARY5")
        protected String intermediary5;
        @XmlElement(name = "INT_REIM_INST5")
        protected String intreiminst5;
        @XmlElement(name = "ORDERING_CUSTOMER5")
        protected String orderingcustomer5;
        @XmlElement(name = "ORDERING_INSTITUTION5")
        protected String orderinginstitution5;
        @XmlElement(name = "RCVR_CORRESP5")
        protected String rcvrcorresp5;
        @XmlElement(name = "ULT_BENEFICIARY5")
        protected String ultbeneficiary5;
        @XmlElement(name = "BENEF_INST1_FOR_COVER")
        protected String benefinst1FORCOVER;
        @XmlElement(name = "BENEF_INST2_FOR_COVER")
        protected String benefinst2FORCOVER;
        @XmlElement(name = "BENEF_INST3_FOR_COVER")
        protected String benefinst3FORCOVER;
        @XmlElement(name = "BENEF_INST4_FOR_COVER")
        protected String benefinst4FORCOVER;
        @XmlElement(name = "BENEF_INST5_FOR_COVER")
        protected String benefinst5FORCOVER;
        @XmlElement(name = "CHARGES_DETAILS")
        protected String chargesdetails;
        @XmlElement(name = "INTERMEDIARY4")
        protected String intermediary4;
        @XmlElement(name = "INTERMEDIARY1")
        protected String intermediary1;
        @XmlElement(name = "INTERMEDIARY3")
        protected String intermediary3;
        @XmlElement(name = "INTERMEDIARY2")
        protected String intermediary2;
        @XmlElement(name = "REGREP1")
        protected String regrep1;
        @XmlElement(name = "REGREP2")
        protected String regrep2;
        @XmlElement(name = "REGREP3")
        protected String regrep3;

        /**
         * Gets the value of the account property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCOUNT() {
            return account;
        }

        /**
         * Sets the value of the account property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCOUNT(String value) {
            this.account = value;
        }

        /**
         * Gets the value of the transfertype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSFERTYPE() {
            return transfertype;
        }

        /**
         * Sets the value of the transfertype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSFERTYPE(String value) {
            this.transfertype = value;
        }

        /**
         * Gets the value of the coverrequired property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOVERREQUIRED() {
            return coverrequired;
        }

        /**
         * Sets the value of the coverrequired property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOVERREQUIRED(String value) {
            this.coverrequired = value;
        }

        /**
         * Gets the value of the ourcorrespondent property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOURCORRESPONDENT() {
            return ourcorrespondent;
        }

        /**
         * Sets the value of the ourcorrespondent property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOURCORRESPONDENT(String value) {
            this.ourcorrespondent = value;
        }

        /**
         * Gets the value of the receiver property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRECEIVER() {
            return receiver;
        }

        /**
         * Sets the value of the receiver property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRECEIVER(String value) {
            this.receiver = value;
        }

        /**
         * Gets the value of the intreiminst1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTREIMINST1() {
            return intreiminst1;
        }

        /**
         * Sets the value of the intreiminst1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTREIMINST1(String value) {
            this.intreiminst1 = value;
        }

        /**
         * Gets the value of the intreiminst2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTREIMINST2() {
            return intreiminst2;
        }

        /**
         * Sets the value of the intreiminst2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTREIMINST2(String value) {
            this.intreiminst2 = value;
        }

        /**
         * Gets the value of the intreiminst3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTREIMINST3() {
            return intreiminst3;
        }

        /**
         * Sets the value of the intreiminst3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTREIMINST3(String value) {
            this.intreiminst3 = value;
        }

        /**
         * Gets the value of the intreiminst4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTREIMINST4() {
            return intreiminst4;
        }

        /**
         * Sets the value of the intreiminst4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTREIMINST4(String value) {
            this.intreiminst4 = value;
        }

        /**
         * Gets the value of the rcvrcorresp1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP1() {
            return rcvrcorresp1;
        }

        /**
         * Sets the value of the rcvrcorresp1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP1(String value) {
            this.rcvrcorresp1 = value;
        }

        /**
         * Gets the value of the rcvrcorresp2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP2() {
            return rcvrcorresp2;
        }

        /**
         * Sets the value of the rcvrcorresp2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP2(String value) {
            this.rcvrcorresp2 = value;
        }

        /**
         * Gets the value of the rcvrcorresp3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP3() {
            return rcvrcorresp3;
        }

        /**
         * Sets the value of the rcvrcorresp3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP3(String value) {
            this.rcvrcorresp3 = value;
        }

        /**
         * Gets the value of the rcvrcorresp4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP4() {
            return rcvrcorresp4;
        }

        /**
         * Sets the value of the rcvrcorresp4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP4(String value) {
            this.rcvrcorresp4 = value;
        }

        /**
         * Gets the value of the accwithinstn1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINSTN1() {
            return accwithinstn1;
        }

        /**
         * Sets the value of the accwithinstn1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINSTN1(String value) {
            this.accwithinstn1 = value;
        }

        /**
         * Gets the value of the accwithinstn2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINSTN2() {
            return accwithinstn2;
        }

        /**
         * Sets the value of the accwithinstn2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINSTN2(String value) {
            this.accwithinstn2 = value;
        }

        /**
         * Gets the value of the accwithinstn3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINSTN3() {
            return accwithinstn3;
        }

        /**
         * Sets the value of the accwithinstn3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINSTN3(String value) {
            this.accwithinstn3 = value;
        }

        /**
         * Gets the value of the accwithinstn4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINSTN4() {
            return accwithinstn4;
        }

        /**
         * Sets the value of the accwithinstn4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINSTN4(String value) {
            this.accwithinstn4 = value;
        }

        /**
         * Gets the value of the paymentdetails1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS1() {
            return paymentdetails1;
        }

        /**
         * Sets the value of the paymentdetails1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS1(String value) {
            this.paymentdetails1 = value;
        }

        /**
         * Gets the value of the paymentdetails2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS2() {
            return paymentdetails2;
        }

        /**
         * Sets the value of the paymentdetails2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS2(String value) {
            this.paymentdetails2 = value;
        }

        /**
         * Gets the value of the paymentdetails3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS3() {
            return paymentdetails3;
        }

        /**
         * Sets the value of the paymentdetails3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS3(String value) {
            this.paymentdetails3 = value;
        }

        /**
         * Gets the value of the paymentdetails4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS4() {
            return paymentdetails4;
        }

        /**
         * Sets the value of the paymentdetails4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS4(String value) {
            this.paymentdetails4 = value;
        }

        /**
         * Gets the value of the sndrtorcvrinfo1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO1() {
            return sndrtorcvrinfo1;
        }

        /**
         * Sets the value of the sndrtorcvrinfo1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO1(String value) {
            this.sndrtorcvrinfo1 = value;
        }

        /**
         * Gets the value of the sndrtorcvrinfo2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO2() {
            return sndrtorcvrinfo2;
        }

        /**
         * Sets the value of the sndrtorcvrinfo2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO2(String value) {
            this.sndrtorcvrinfo2 = value;
        }

        /**
         * Gets the value of the sndrtorcvrinfo3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO3() {
            return sndrtorcvrinfo3;
        }

        /**
         * Sets the value of the sndrtorcvrinfo3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO3(String value) {
            this.sndrtorcvrinfo3 = value;
        }

        /**
         * Gets the value of the sndrtorcvrinfo4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO4() {
            return sndrtorcvrinfo4;
        }

        /**
         * Sets the value of the sndrtorcvrinfo4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO4(String value) {
            this.sndrtorcvrinfo4 = value;
        }

        /**
         * Gets the value of the sndrtorcvrinfo5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO5() {
            return sndrtorcvrinfo5;
        }

        /**
         * Sets the value of the sndrtorcvrinfo5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO5(String value) {
            this.sndrtorcvrinfo5 = value;
        }

        /**
         * Gets the value of the sndrtorcvrinfo6 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO6() {
            return sndrtorcvrinfo6;
        }

        /**
         * Sets the value of the sndrtorcvrinfo6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO6(String value) {
            this.sndrtorcvrinfo6 = value;
        }

        /**
         * Gets the value of the orderinginstitution1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGINSTITUTION1() {
            return orderinginstitution1;
        }

        /**
         * Sets the value of the orderinginstitution1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGINSTITUTION1(String value) {
            this.orderinginstitution1 = value;
        }

        /**
         * Gets the value of the orderinginstitution2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGINSTITUTION2() {
            return orderinginstitution2;
        }

        /**
         * Sets the value of the orderinginstitution2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGINSTITUTION2(String value) {
            this.orderinginstitution2 = value;
        }

        /**
         * Gets the value of the orderinginstitution3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGINSTITUTION3() {
            return orderinginstitution3;
        }

        /**
         * Sets the value of the orderinginstitution3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGINSTITUTION3(String value) {
            this.orderinginstitution3 = value;
        }

        /**
         * Gets the value of the orderinginstitution4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGINSTITUTION4() {
            return orderinginstitution4;
        }

        /**
         * Sets the value of the orderinginstitution4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGINSTITUTION4(String value) {
            this.orderinginstitution4 = value;
        }

        /**
         * Gets the value of the orderingcustomer1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGCUSTOMER1() {
            return orderingcustomer1;
        }

        /**
         * Sets the value of the orderingcustomer1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGCUSTOMER1(String value) {
            this.orderingcustomer1 = value;
        }

        /**
         * Gets the value of the orderingcustomer2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGCUSTOMER2() {
            return orderingcustomer2;
        }

        /**
         * Sets the value of the orderingcustomer2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGCUSTOMER2(String value) {
            this.orderingcustomer2 = value;
        }

        /**
         * Gets the value of the orderingcustomer3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGCUSTOMER3() {
            return orderingcustomer3;
        }

        /**
         * Sets the value of the orderingcustomer3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGCUSTOMER3(String value) {
            this.orderingcustomer3 = value;
        }

        /**
         * Gets the value of the orderingcustomer4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGCUSTOMER4() {
            return orderingcustomer4;
        }

        /**
         * Sets the value of the orderingcustomer4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGCUSTOMER4(String value) {
            this.orderingcustomer4 = value;
        }

        /**
         * Gets the value of the benefinstitution1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINSTITUTION1() {
            return benefinstitution1;
        }

        /**
         * Sets the value of the benefinstitution1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINSTITUTION1(String value) {
            this.benefinstitution1 = value;
        }

        /**
         * Gets the value of the benefinstitution2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINSTITUTION2() {
            return benefinstitution2;
        }

        /**
         * Sets the value of the benefinstitution2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINSTITUTION2(String value) {
            this.benefinstitution2 = value;
        }

        /**
         * Gets the value of the benefinstitution3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINSTITUTION3() {
            return benefinstitution3;
        }

        /**
         * Sets the value of the benefinstitution3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINSTITUTION3(String value) {
            this.benefinstitution3 = value;
        }

        /**
         * Gets the value of the benefinstitution4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINSTITUTION4() {
            return benefinstitution4;
        }

        /**
         * Sets the value of the benefinstitution4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINSTITUTION4(String value) {
            this.benefinstitution4 = value;
        }

        /**
         * Gets the value of the ultbeneficiary1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENEFICIARY1() {
            return ultbeneficiary1;
        }

        /**
         * Sets the value of the ultbeneficiary1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENEFICIARY1(String value) {
            this.ultbeneficiary1 = value;
        }

        /**
         * Gets the value of the ultbeneficiary2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENEFICIARY2() {
            return ultbeneficiary2;
        }

        /**
         * Sets the value of the ultbeneficiary2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENEFICIARY2(String value) {
            this.ultbeneficiary2 = value;
        }

        /**
         * Gets the value of the ultbeneficiary3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENEFICIARY3() {
            return ultbeneficiary3;
        }

        /**
         * Sets the value of the ultbeneficiary3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENEFICIARY3(String value) {
            this.ultbeneficiary3 = value;
        }

        /**
         * Gets the value of the ultbeneficiary4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENEFICIARY4() {
            return ultbeneficiary4;
        }

        /**
         * Sets the value of the ultbeneficiary4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENEFICIARY4(String value) {
            this.ultbeneficiary4 = value;
        }

        /**
         * Gets the value of the accwithinstn5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINSTN5() {
            return accwithinstn5;
        }

        /**
         * Sets the value of the accwithinstn5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINSTN5(String value) {
            this.accwithinstn5 = value;
        }

        /**
         * Gets the value of the benefinstitution5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINSTITUTION5() {
            return benefinstitution5;
        }

        /**
         * Sets the value of the benefinstitution5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINSTITUTION5(String value) {
            this.benefinstitution5 = value;
        }

        /**
         * Gets the value of the intermediary5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY5() {
            return intermediary5;
        }

        /**
         * Sets the value of the intermediary5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY5(String value) {
            this.intermediary5 = value;
        }

        /**
         * Gets the value of the intreiminst5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTREIMINST5() {
            return intreiminst5;
        }

        /**
         * Sets the value of the intreiminst5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTREIMINST5(String value) {
            this.intreiminst5 = value;
        }

        /**
         * Gets the value of the orderingcustomer5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGCUSTOMER5() {
            return orderingcustomer5;
        }

        /**
         * Sets the value of the orderingcustomer5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGCUSTOMER5(String value) {
            this.orderingcustomer5 = value;
        }

        /**
         * Gets the value of the orderinginstitution5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGINSTITUTION5() {
            return orderinginstitution5;
        }

        /**
         * Sets the value of the orderinginstitution5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGINSTITUTION5(String value) {
            this.orderinginstitution5 = value;
        }

        /**
         * Gets the value of the rcvrcorresp5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP5() {
            return rcvrcorresp5;
        }

        /**
         * Sets the value of the rcvrcorresp5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP5(String value) {
            this.rcvrcorresp5 = value;
        }

        /**
         * Gets the value of the ultbeneficiary5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENEFICIARY5() {
            return ultbeneficiary5;
        }

        /**
         * Sets the value of the ultbeneficiary5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENEFICIARY5(String value) {
            this.ultbeneficiary5 = value;
        }

        /**
         * Gets the value of the benefinst1FORCOVER property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINST1FORCOVER() {
            return benefinst1FORCOVER;
        }

        /**
         * Sets the value of the benefinst1FORCOVER property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINST1FORCOVER(String value) {
            this.benefinst1FORCOVER = value;
        }

        /**
         * Gets the value of the benefinst2FORCOVER property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINST2FORCOVER() {
            return benefinst2FORCOVER;
        }

        /**
         * Sets the value of the benefinst2FORCOVER property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINST2FORCOVER(String value) {
            this.benefinst2FORCOVER = value;
        }

        /**
         * Gets the value of the benefinst3FORCOVER property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINST3FORCOVER() {
            return benefinst3FORCOVER;
        }

        /**
         * Sets the value of the benefinst3FORCOVER property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINST3FORCOVER(String value) {
            this.benefinst3FORCOVER = value;
        }

        /**
         * Gets the value of the benefinst4FORCOVER property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINST4FORCOVER() {
            return benefinst4FORCOVER;
        }

        /**
         * Sets the value of the benefinst4FORCOVER property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINST4FORCOVER(String value) {
            this.benefinst4FORCOVER = value;
        }

        /**
         * Gets the value of the benefinst5FORCOVER property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINST5FORCOVER() {
            return benefinst5FORCOVER;
        }

        /**
         * Sets the value of the benefinst5FORCOVER property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINST5FORCOVER(String value) {
            this.benefinst5FORCOVER = value;
        }

        /**
         * Gets the value of the chargesdetails property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARGESDETAILS() {
            return chargesdetails;
        }

        /**
         * Sets the value of the chargesdetails property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARGESDETAILS(String value) {
            this.chargesdetails = value;
        }

        /**
         * Gets the value of the intermediary4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY4() {
            return intermediary4;
        }

        /**
         * Sets the value of the intermediary4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY4(String value) {
            this.intermediary4 = value;
        }

        /**
         * Gets the value of the intermediary1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY1() {
            return intermediary1;
        }

        /**
         * Sets the value of the intermediary1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY1(String value) {
            this.intermediary1 = value;
        }

        /**
         * Gets the value of the intermediary3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY3() {
            return intermediary3;
        }

        /**
         * Sets the value of the intermediary3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY3(String value) {
            this.intermediary3 = value;
        }

        /**
         * Gets the value of the intermediary2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY2() {
            return intermediary2;
        }

        /**
         * Sets the value of the intermediary2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY2(String value) {
            this.intermediary2 = value;
        }

        /**
         * Gets the value of the regrep1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGREP1() {
            return regrep1;
        }

        /**
         * Sets the value of the regrep1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGREP1(String value) {
            this.regrep1 = value;
        }

        /**
         * Gets the value of the regrep2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGREP2() {
            return regrep2;
        }

        /**
         * Sets the value of the regrep2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGREP2(String value) {
            this.regrep2 = value;
        }

        /**
         * Gets the value of the regrep3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGREP3() {
            return regrep3;
        }

        /**
         * Sets the value of the regrep3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGREP3(String value) {
            this.regrep3 = value;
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
     *         &lt;element name="EFFECTIVE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "effectivedate"
    })
    public static class ClvwsRollUdeEffDate {

        @XmlElement(name = "EFFECTIVE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effectivedate;

        /**
         * Gets the value of the effectivedate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFECTIVEDATE() {
            return effectivedate;
        }

        /**
         * Sets the value of the effectivedate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFECTIVEDATE(XMLGregorianCalendar value) {
            this.effectivedate = value;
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
     *         &lt;element name="UDE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UDE_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="RATE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RATE_USAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "udeid",
        "udevalue",
        "ratecode",
        "rateusage",
        "tdbranch",
        "ratebasis"
    })
    public static class ClvwsRollUdeValues {

        @XmlElement(name = "UDE_ID")
        protected String udeid;
        @XmlElement(name = "UDE_VALUE")
        protected BigDecimal udevalue;
        @XmlElement(name = "RATE_CODE")
        protected String ratecode;
        @XmlElement(name = "RATE_USAGE")
        protected String rateusage;
        @XmlElement(name = "TD_BRANCH")
        protected String tdbranch;
        @XmlElement(name = "RATE_BASIS")
        protected String ratebasis;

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
         * Gets the value of the ratecode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATECODE() {
            return ratecode;
        }

        /**
         * Sets the value of the ratecode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATECODE(String value) {
            this.ratecode = value;
        }

        /**
         * Gets the value of the rateusage property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATEUSAGE() {
            return rateusage;
        }

        /**
         * Sets the value of the rateusage property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATEUSAGE(String value) {
            this.rateusage = value;
        }

        /**
         * Gets the value of the tdbranch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTDBRANCH() {
            return tdbranch;
        }

        /**
         * Sets the value of the tdbranch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTDBRANCH(String value) {
            this.tdbranch = value;
        }

        /**
         * Gets the value of the ratebasis property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATEBASIS() {
            return ratebasis;
        }

        /**
         * Sets the value of the ratebasis property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATEBASIS(String value) {
            this.ratebasis = value;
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
     *         &lt;element name="FRQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="NO_OF_INSTALLMENTS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="INST_START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="EMI_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "frqunit",
        "frequency",
        "noofinstallments",
        "inststartdate",
        "emiamount",
        "duedateson"
    })
    public static class SchBasis {

        @XmlElement(name = "FRQUNIT")
        protected String frqunit;
        @XmlElement(name = "FREQUENCY")
        protected BigDecimal frequency;
        @XmlElement(name = "NO_OF_INSTALLMENTS")
        protected BigDecimal noofinstallments;
        @XmlElement(name = "INST_START_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar inststartdate;
        @XmlElement(name = "EMI_AMOUNT")
        protected BigDecimal emiamount;
        @XmlElement(name = "DUE_DATES_ON")
        protected BigDecimal duedateson;

        /**
         * Gets the value of the frqunit property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFRQUNIT() {
            return frqunit;
        }

        /**
         * Sets the value of the frqunit property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFRQUNIT(String value) {
            this.frqunit = value;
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
         * Gets the value of the noofinstallments property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOOFINSTALLMENTS() {
            return noofinstallments;
        }

        /**
         * Sets the value of the noofinstallments property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOOFINSTALLMENTS(BigDecimal value) {
            this.noofinstallments = value;
        }

        /**
         * Gets the value of the inststartdate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getINSTSTARTDATE() {
            return inststartdate;
        }

        /**
         * Sets the value of the inststartdate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setINSTSTARTDATE(XMLGregorianCalendar value) {
            this.inststartdate = value;
        }

        /**
         * Gets the value of the emiamount property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEMIAMOUNT() {
            return emiamount;
        }

        /**
         * Sets the value of the emiamount property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEMIAMOUNT(BigDecimal value) {
            this.emiamount = value;
        }

        /**
         * Gets the value of the duedateson property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDUEDATESON() {
            return duedateson;
        }

        /**
         * Sets the value of the duedateson property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDUEDATESON(BigDecimal value) {
            this.duedateson = value;
        }

    }

}
