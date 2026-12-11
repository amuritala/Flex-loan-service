
package com.techstackng.corebanking.stub;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AuthVamiRes complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AuthVamiRes"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="DOWNPAYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="CHEQBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AMOUNT_BLOCK_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AMENDPAST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ATMFACILITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NOTARYAUTO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PASSBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LIQDBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AUTOLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AUTOLIQRVPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PARTLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RETRIES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="TRKRECIALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="TRKRECIMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="SCHBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LOANTOVALUE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="RECALCANNUITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MORTGAGEG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="STOPDSBR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CPTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="UDEROLLBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ROLLOVERCOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="FULLYPAIDINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="MINUNPAIDDUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="TOTCONDONEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="ROLLOVRMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ROLLOVRTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MATNOTIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EMIFREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="MINEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="MAXEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="EMIFREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *         &lt;element name="SANCTION_CHECK_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LAST_SANCTION_CHECK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="ROLLCOMP" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="PROMOTIONS" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="OTHAPPLCNT" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="CLCOMPDET" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FORMULATYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                   &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPACCDET" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="COMPSCH" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="SCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="EMIAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="OVERDUEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
 *         &lt;element name="INSTLDETS" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="INSTLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="INSTLSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="PAIDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TOTAMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="TOTAMTSETT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="HOLIDAYPRD" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="COMPBAL" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="LCY_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="CLCHARGES" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                   &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHDETAILS" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
 *         &lt;element name="CLTAXES" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VALIDTILL" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="TAXAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="TAXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EXCHRATECUF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EXCHRATECUFLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="LOANAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="LOANTAXBASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CHGCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="LINKAGES" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="UDERTPLAN" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="COMMPREF" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="LAST_DSBR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="MATURITY_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="DSBR_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="PROPERTY" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="PNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="POWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="OMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="LMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="EVENTS" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="EVTNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EVTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="UDEDET" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="UDEVALS" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="MAINT_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *                             &lt;element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *         &lt;element name="UDFDETAILS" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="MISDETAILS" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TXNMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TXNMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TXNMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TXNMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TXNMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TXNMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TXNMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TXNMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TXNMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TXNMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UNTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COSTCOD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COSTCOD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COSTCOD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COSTCOD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COSTCOD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CUST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="REMARK" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="REMARK1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMARK2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMARK3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMARK4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMARK5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMARK6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMARK7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMARK8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMARK9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMARK10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="SETTLDETAILS" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMOUNT_TAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VERSION_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TAG_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACC_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CCY_RESTRICTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SETTLEMENT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PAY_RECEIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYMENT_BY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TRANSFER_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTRUMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTRUMENT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHANGE_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHANGE_RATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PARTY_INFO_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COVER_REQUIRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="NETTING_INDICATOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *                   &lt;element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *                   &lt;element name="EX_RATE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ERI_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ERI_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="RATE_CODE_PREFERRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SEND_MESG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MIN_EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="INTERPAY_GENERATED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLEARING_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GENERATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="IBAN_AC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ISSUING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYABLE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRINTED_STATIONARY_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROUTING_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS_TYPE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS_TYPE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS_TYPE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS_TYPE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS_TYPE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS_TYPE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OTHER_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="NETTING_ACROSS_MODULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="NETTING_REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COVER_BY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXT_PROD_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXT_STATION_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXT_SOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXT_CPTY_AC_PREFIX" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXT_PARTY_BIC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXT_PARTY_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXT_PARTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REQD_103" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REQD_103P" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AGREEMENT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="POST_ACCOUNTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="XREF_PC_CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXT_PARTY_CLG_NTWK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CUST_SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EXTERNAL_EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="SPREAD_DEFN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RTGS_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BANKING_PRIORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RTGS_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DSBR_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                   &lt;element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAIN_MSG_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COVER_MSG_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="ACCOUNT-EMI-CHG" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHGEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CHGEMIPCNT" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                   &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="ACCOUNT-HOLIDAY" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="IGNORE_HOLIDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MOVE_ACROSS_MONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SCHEDULE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CASCADE_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADHOC_HOL_TREATMENT_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="HOLIDAY_CHECK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="HOLIDAY_CHECK_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="HOLIDAY_DEFAULT_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CONSIDER_BRANCH_HOLIDAY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="HOLIDAY_CCY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="IGNORE_HOLIDAYS_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MOVE_ACROSS_MONTH_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="APPLY_FACILITY_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="APPLY_CONTRACT_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="APPLY_LOCAL_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SCHEDULE_MOVEMENT_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="APPLY_FACILITY_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="APPLY_CONTRACT_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="APPLY_LOCAL_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="HOLIDAY_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYMENT_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="HOLIDAY_CHK_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="IGNORE_HOLIDAYS_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MOVE_ACROSS_MONTH_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CASCADE_SCEDULES_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="HOLIDAY_CCY_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SCHEDULE_MOVEMENT_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
@XmlType(name = "AuthVamiRes", propOrder = {
    "accno",
    "brn",
    "isavail",
    "ccy",
    "amount",
    "netamt",
    "exchrt",
    "prd",
    "prdcat",
    "custname",
    "bookdt",
    "valdt",
    "matdt",
    "downpayamt",
    "origstdt",
    "cheqbook",
    "amountblockflag",
    "amendpast",
    "atmfacility",
    "notaryauto",
    "passbook",
    "liqdback",
    "autoliq",
    "autoliqrvpmnt",
    "partliq",
    "retries",
    "trkrecialiq",
    "trkrecimliq",
    "splamt",
    "schbasis",
    "loantovalue",
    "recalcannuity",
    "mortgageg",
    "stopdsbr",
    "cpty",
    "uderollbasis",
    "rollovercount",
    "fullypaidinstcnt",
    "minunpaidduedate",
    "totcondoneamt",
    "rollovrmode",
    "rollovrtype",
    "matnotind",
    "remarks",
    "emifreq",
    "minemi",
    "maxemi",
    "emifrequnit",
    "enddate",
    "settlementseqnum",
    "sanctioncheckstatus",
    "lastsanctioncheckdate",
    "rollcomp",
    "promotions",
    "othapplcnt",
    "clcompdet",
    "instldets",
    "holidayprd",
    "compbal",
    "clcharges",
    "cltaxes",
    "linkages",
    "udertplan",
    "commpref",
    "property",
    "events",
    "udedet",
    "udfdetails",
    "misdetails",
    "remark",
    "settldetails",
    "accountemichg",
    "accountholiday"
})
public class AuthVamiRes {

    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "ISAVAIL", required = true)
    protected String isavail;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "AMOUNT")
    protected BigDecimal amount;
    @XmlElement(name = "NETAMT")
    protected BigDecimal netamt;
    @XmlElement(name = "EXCHRT")
    protected BigDecimal exchrt;
    @XmlElement(name = "PRD")
    protected String prd;
    @XmlElement(name = "PRDCAT")
    protected String prdcat;
    @XmlElement(name = "CUSTNAME")
    protected String custname;
    @XmlElement(name = "BOOKDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar bookdt;
    @XmlElement(name = "VALDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "MATDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar matdt;
    @XmlElement(name = "DOWNPAYAMT")
    protected BigDecimal downpayamt;
    @XmlElement(name = "ORIGSTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar origstdt;
    @XmlElement(name = "CHEQBOOK")
    protected String cheqbook;
    @XmlElement(name = "AMOUNT_BLOCK_FLAG")
    protected String amountblockflag;
    @XmlElement(name = "AMENDPAST")
    protected String amendpast;
    @XmlElement(name = "ATMFACILITY")
    protected String atmfacility;
    @XmlElement(name = "NOTARYAUTO")
    protected String notaryauto;
    @XmlElement(name = "PASSBOOK")
    protected String passbook;
    @XmlElement(name = "LIQDBACK")
    protected String liqdback;
    @XmlElement(name = "AUTOLIQ")
    protected String autoliq;
    @XmlElement(name = "AUTOLIQRVPMNT")
    protected String autoliqrvpmnt;
    @XmlElement(name = "PARTLIQ")
    protected String partliq;
    @XmlElement(name = "RETRIES")
    protected String retries;
    @XmlElement(name = "TRKRECIALIQ")
    protected String trkrecialiq;
    @XmlElement(name = "TRKRECIMLIQ")
    protected String trkrecimliq;
    @XmlElement(name = "SPLAMT")
    protected BigDecimal splamt;
    @XmlElement(name = "SCHBASIS")
    protected String schbasis;
    @XmlElement(name = "LOANTOVALUE")
    protected BigInteger loantovalue;
    @XmlElement(name = "RECALCANNUITY")
    protected String recalcannuity;
    @XmlElement(name = "MORTGAGEG")
    protected String mortgageg;
    @XmlElement(name = "STOPDSBR")
    protected String stopdsbr;
    @XmlElement(name = "CPTY")
    protected String cpty;
    @XmlElement(name = "UDEROLLBASIS")
    protected String uderollbasis;
    @XmlElement(name = "ROLLOVERCOUNT")
    protected BigDecimal rollovercount;
    @XmlElement(name = "FULLYPAIDINSTCNT")
    protected BigDecimal fullypaidinstcnt;
    @XmlElement(name = "MINUNPAIDDUEDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar minunpaidduedate;
    @XmlElement(name = "TOTCONDONEAMT")
    protected BigDecimal totcondoneamt;
    @XmlElement(name = "ROLLOVRMODE")
    protected String rollovrmode;
    @XmlElement(name = "ROLLOVRTYPE")
    protected String rollovrtype;
    @XmlElement(name = "MATNOTIND")
    protected String matnotind;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "EMIFREQ")
    protected BigInteger emifreq;
    @XmlElement(name = "MINEMI")
    protected BigDecimal minemi;
    @XmlElement(name = "MAXEMI")
    protected BigDecimal maxemi;
    @XmlElement(name = "EMIFREQUNIT")
    protected String emifrequnit;
    @XmlElement(name = "ENDDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar enddate;
    @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
    protected BigInteger settlementseqnum;
    @XmlElement(name = "SANCTION_CHECK_STATUS")
    protected String sanctioncheckstatus;
    @XmlElement(name = "LAST_SANCTION_CHECK_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lastsanctioncheckdate;
    @XmlElement(name = "ROLLCOMP")
    protected List<AuthVamiRes.ROLLCOMP> rollcomp;
    @XmlElement(name = "PROMOTIONS")
    protected List<AuthVamiRes.PROMOTIONS> promotions;
    @XmlElement(name = "OTHAPPLCNT")
    protected List<AuthVamiRes.OTHAPPLCNT> othapplcnt;
    @XmlElement(name = "CLCOMPDET")
    protected List<AuthVamiRes.CLCOMPDET> clcompdet;
    @XmlElement(name = "INSTLDETS")
    protected List<AuthVamiRes.INSTLDETS> instldets;
    @XmlElement(name = "HOLIDAYPRD")
    protected List<AuthVamiRes.HOLIDAYPRD> holidayprd;
    @XmlElement(name = "COMPBAL")
    protected List<AuthVamiRes.COMPBAL> compbal;
    @XmlElement(name = "CLCHARGES")
    protected List<AuthVamiRes.CLCHARGES> clcharges;
    @XmlElement(name = "CLTAXES")
    protected List<AuthVamiRes.CLTAXES> cltaxes;
    @XmlElement(name = "LINKAGES")
    protected List<AuthVamiRes.LINKAGES> linkages;
    @XmlElement(name = "UDERTPLAN")
    protected List<AuthVamiRes.UDERTPLAN> udertplan;
    @XmlElement(name = "COMMPREF")
    protected List<AuthVamiRes.COMMPREF> commpref;
    @XmlElement(name = "PROPERTY")
    protected List<AuthVamiRes.PROPERTY> property;
    @XmlElement(name = "EVENTS")
    protected List<AuthVamiRes.EVENTS> events;
    @XmlElement(name = "UDEDET")
    protected List<AuthVamiRes.UDEDET> udedet;
    @XmlElement(name = "UDFDETAILS")
    protected List<AuthVamiRes.UDFDETAILS> udfdetails;
    @XmlElement(name = "MISDETAILS")
    protected List<AuthVamiRes.MISDETAILS> misdetails;
    @XmlElement(name = "REMARK")
    protected List<AuthVamiRes.REMARK> remark;
    @XmlElement(name = "SETTLDETAILS")
    protected AuthVamiRes.SETTLDETAILS settldetails;
    @XmlElement(name = "ACCOUNT-EMI-CHG")
    protected AuthVamiRes.ACCOUNTEMICHG accountemichg;
    @XmlElement(name = "ACCOUNT-HOLIDAY")
    protected AuthVamiRes.ACCOUNTHOLIDAY accountholiday;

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
     * Gets the value of the isavail property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getISAVAIL() {
        return isavail;
    }

    /**
     * Sets the value of the isavail property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setISAVAIL(String value) {
        this.isavail = value;
    }

    /**
     * Gets the value of the ccy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCY() {
        return ccy;
    }

    /**
     * Sets the value of the ccy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCY(String value) {
        this.ccy = value;
    }

    /**
     * Gets the value of the amount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMOUNT() {
        return amount;
    }

    /**
     * Sets the value of the amount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMOUNT(BigDecimal value) {
        this.amount = value;
    }

    /**
     * Gets the value of the netamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNETAMT() {
        return netamt;
    }

    /**
     * Sets the value of the netamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNETAMT(BigDecimal value) {
        this.netamt = value;
    }

    /**
     * Gets the value of the exchrt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getEXCHRT() {
        return exchrt;
    }

    /**
     * Sets the value of the exchrt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setEXCHRT(BigDecimal value) {
        this.exchrt = value;
    }

    /**
     * Gets the value of the prd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRD() {
        return prd;
    }

    /**
     * Sets the value of the prd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRD(String value) {
        this.prd = value;
    }

    /**
     * Gets the value of the prdcat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCAT() {
        return prdcat;
    }

    /**
     * Sets the value of the prdcat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCAT(String value) {
        this.prdcat = value;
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
     * Gets the value of the bookdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getBOOKDT() {
        return bookdt;
    }

    /**
     * Sets the value of the bookdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setBOOKDT(XMLGregorianCalendar value) {
        this.bookdt = value;
    }

    /**
     * Gets the value of the valdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVALDT() {
        return valdt;
    }

    /**
     * Sets the value of the valdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVALDT(XMLGregorianCalendar value) {
        this.valdt = value;
    }

    /**
     * Gets the value of the matdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMATDT() {
        return matdt;
    }

    /**
     * Sets the value of the matdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMATDT(XMLGregorianCalendar value) {
        this.matdt = value;
    }

    /**
     * Gets the value of the downpayamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDOWNPAYAMT() {
        return downpayamt;
    }

    /**
     * Sets the value of the downpayamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDOWNPAYAMT(BigDecimal value) {
        this.downpayamt = value;
    }

    /**
     * Gets the value of the origstdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getORIGSTDT() {
        return origstdt;
    }

    /**
     * Sets the value of the origstdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setORIGSTDT(XMLGregorianCalendar value) {
        this.origstdt = value;
    }

    /**
     * Gets the value of the cheqbook property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHEQBOOK() {
        return cheqbook;
    }

    /**
     * Sets the value of the cheqbook property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHEQBOOK(String value) {
        this.cheqbook = value;
    }

    /**
     * Gets the value of the amountblockflag property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMOUNTBLOCKFLAG() {
        return amountblockflag;
    }

    /**
     * Sets the value of the amountblockflag property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMOUNTBLOCKFLAG(String value) {
        this.amountblockflag = value;
    }

    /**
     * Gets the value of the amendpast property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMENDPAST() {
        return amendpast;
    }

    /**
     * Sets the value of the amendpast property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMENDPAST(String value) {
        this.amendpast = value;
    }

    /**
     * Gets the value of the atmfacility property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getATMFACILITY() {
        return atmfacility;
    }

    /**
     * Sets the value of the atmfacility property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setATMFACILITY(String value) {
        this.atmfacility = value;
    }

    /**
     * Gets the value of the notaryauto property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNOTARYAUTO() {
        return notaryauto;
    }

    /**
     * Sets the value of the notaryauto property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNOTARYAUTO(String value) {
        this.notaryauto = value;
    }

    /**
     * Gets the value of the passbook property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPASSBOOK() {
        return passbook;
    }

    /**
     * Sets the value of the passbook property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPASSBOOK(String value) {
        this.passbook = value;
    }

    /**
     * Gets the value of the liqdback property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQDBACK() {
        return liqdback;
    }

    /**
     * Sets the value of the liqdback property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQDBACK(String value) {
        this.liqdback = value;
    }

    /**
     * Gets the value of the autoliq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOLIQ() {
        return autoliq;
    }

    /**
     * Sets the value of the autoliq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOLIQ(String value) {
        this.autoliq = value;
    }

    /**
     * Gets the value of the autoliqrvpmnt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOLIQRVPMNT() {
        return autoliqrvpmnt;
    }

    /**
     * Sets the value of the autoliqrvpmnt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOLIQRVPMNT(String value) {
        this.autoliqrvpmnt = value;
    }

    /**
     * Gets the value of the partliq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARTLIQ() {
        return partliq;
    }

    /**
     * Sets the value of the partliq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARTLIQ(String value) {
        this.partliq = value;
    }

    /**
     * Gets the value of the retries property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRETRIES() {
        return retries;
    }

    /**
     * Sets the value of the retries property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRETRIES(String value) {
        this.retries = value;
    }

    /**
     * Gets the value of the trkrecialiq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRKRECIALIQ() {
        return trkrecialiq;
    }

    /**
     * Sets the value of the trkrecialiq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRKRECIALIQ(String value) {
        this.trkrecialiq = value;
    }

    /**
     * Gets the value of the trkrecimliq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRKRECIMLIQ() {
        return trkrecimliq;
    }

    /**
     * Sets the value of the trkrecimliq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRKRECIMLIQ(String value) {
        this.trkrecimliq = value;
    }

    /**
     * Gets the value of the splamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSPLAMT() {
        return splamt;
    }

    /**
     * Sets the value of the splamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSPLAMT(BigDecimal value) {
        this.splamt = value;
    }

    /**
     * Gets the value of the schbasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCHBASIS() {
        return schbasis;
    }

    /**
     * Sets the value of the schbasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCHBASIS(String value) {
        this.schbasis = value;
    }

    /**
     * Gets the value of the loantovalue property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getLOANTOVALUE() {
        return loantovalue;
    }

    /**
     * Sets the value of the loantovalue property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setLOANTOVALUE(BigInteger value) {
        this.loantovalue = value;
    }

    /**
     * Gets the value of the recalcannuity property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRECALCANNUITY() {
        return recalcannuity;
    }

    /**
     * Sets the value of the recalcannuity property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRECALCANNUITY(String value) {
        this.recalcannuity = value;
    }

    /**
     * Gets the value of the mortgageg property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMORTGAGEG() {
        return mortgageg;
    }

    /**
     * Sets the value of the mortgageg property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMORTGAGEG(String value) {
        this.mortgageg = value;
    }

    /**
     * Gets the value of the stopdsbr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTOPDSBR() {
        return stopdsbr;
    }

    /**
     * Sets the value of the stopdsbr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTOPDSBR(String value) {
        this.stopdsbr = value;
    }

    /**
     * Gets the value of the cpty property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTY() {
        return cpty;
    }

    /**
     * Sets the value of the cpty property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTY(String value) {
        this.cpty = value;
    }

    /**
     * Gets the value of the uderollbasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEROLLBASIS() {
        return uderollbasis;
    }

    /**
     * Sets the value of the uderollbasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEROLLBASIS(String value) {
        this.uderollbasis = value;
    }

    /**
     * Gets the value of the rollovercount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getROLLOVERCOUNT() {
        return rollovercount;
    }

    /**
     * Sets the value of the rollovercount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setROLLOVERCOUNT(BigDecimal value) {
        this.rollovercount = value;
    }

    /**
     * Gets the value of the fullypaidinstcnt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFULLYPAIDINSTCNT() {
        return fullypaidinstcnt;
    }

    /**
     * Sets the value of the fullypaidinstcnt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFULLYPAIDINSTCNT(BigDecimal value) {
        this.fullypaidinstcnt = value;
    }

    /**
     * Gets the value of the minunpaidduedate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMINUNPAIDDUEDATE() {
        return minunpaidduedate;
    }

    /**
     * Sets the value of the minunpaidduedate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMINUNPAIDDUEDATE(XMLGregorianCalendar value) {
        this.minunpaidduedate = value;
    }

    /**
     * Gets the value of the totcondoneamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTCONDONEAMT() {
        return totcondoneamt;
    }

    /**
     * Sets the value of the totcondoneamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTCONDONEAMT(BigDecimal value) {
        this.totcondoneamt = value;
    }

    /**
     * Gets the value of the rollovrmode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLOVRMODE() {
        return rollovrmode;
    }

    /**
     * Sets the value of the rollovrmode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLOVRMODE(String value) {
        this.rollovrmode = value;
    }

    /**
     * Gets the value of the rollovrtype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLOVRTYPE() {
        return rollovrtype;
    }

    /**
     * Sets the value of the rollovrtype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLOVRTYPE(String value) {
        this.rollovrtype = value;
    }

    /**
     * Gets the value of the matnotind property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMATNOTIND() {
        return matnotind;
    }

    /**
     * Sets the value of the matnotind property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMATNOTIND(String value) {
        this.matnotind = value;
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
     * Gets the value of the emifreq property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getEMIFREQ() {
        return emifreq;
    }

    /**
     * Sets the value of the emifreq property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setEMIFREQ(BigInteger value) {
        this.emifreq = value;
    }

    /**
     * Gets the value of the minemi property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMINEMI() {
        return minemi;
    }

    /**
     * Sets the value of the minemi property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMINEMI(BigDecimal value) {
        this.minemi = value;
    }

    /**
     * Gets the value of the maxemi property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXEMI() {
        return maxemi;
    }

    /**
     * Sets the value of the maxemi property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXEMI(BigDecimal value) {
        this.maxemi = value;
    }

    /**
     * Gets the value of the emifrequnit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEMIFREQUNIT() {
        return emifrequnit;
    }

    /**
     * Sets the value of the emifrequnit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEMIFREQUNIT(String value) {
        this.emifrequnit = value;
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
     * Gets the value of the settlementseqnum property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getSETTLEMENTSEQNUM() {
        return settlementseqnum;
    }

    /**
     * Sets the value of the settlementseqnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setSETTLEMENTSEQNUM(BigInteger value) {
        this.settlementseqnum = value;
    }

    /**
     * Gets the value of the sanctioncheckstatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSANCTIONCHECKSTATUS() {
        return sanctioncheckstatus;
    }

    /**
     * Sets the value of the sanctioncheckstatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSANCTIONCHECKSTATUS(String value) {
        this.sanctioncheckstatus = value;
    }

    /**
     * Gets the value of the lastsanctioncheckdate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLASTSANCTIONCHECKDATE() {
        return lastsanctioncheckdate;
    }

    /**
     * Sets the value of the lastsanctioncheckdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLASTSANCTIONCHECKDATE(XMLGregorianCalendar value) {
        this.lastsanctioncheckdate = value;
    }

    /**
     * Gets the value of the rollcomp property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the rollcomp property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getROLLCOMP().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.ROLLCOMP }
     * 
     * 
     */
    public List<AuthVamiRes.ROLLCOMP> getROLLCOMP() {
        if (rollcomp == null) {
            rollcomp = new ArrayList<AuthVamiRes.ROLLCOMP>();
        }
        return this.rollcomp;
    }

    /**
     * Gets the value of the promotions property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the promotions property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPROMOTIONS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.PROMOTIONS }
     * 
     * 
     */
    public List<AuthVamiRes.PROMOTIONS> getPROMOTIONS() {
        if (promotions == null) {
            promotions = new ArrayList<AuthVamiRes.PROMOTIONS>();
        }
        return this.promotions;
    }

    /**
     * Gets the value of the othapplcnt property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the othapplcnt property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOTHAPPLCNT().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.OTHAPPLCNT }
     * 
     * 
     */
    public List<AuthVamiRes.OTHAPPLCNT> getOTHAPPLCNT() {
        if (othapplcnt == null) {
            othapplcnt = new ArrayList<AuthVamiRes.OTHAPPLCNT>();
        }
        return this.othapplcnt;
    }

    /**
     * Gets the value of the clcompdet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the clcompdet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCLCOMPDET().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.CLCOMPDET }
     * 
     * 
     */
    public List<AuthVamiRes.CLCOMPDET> getCLCOMPDET() {
        if (clcompdet == null) {
            clcompdet = new ArrayList<AuthVamiRes.CLCOMPDET>();
        }
        return this.clcompdet;
    }

    /**
     * Gets the value of the instldets property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the instldets property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getINSTLDETS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.INSTLDETS }
     * 
     * 
     */
    public List<AuthVamiRes.INSTLDETS> getINSTLDETS() {
        if (instldets == null) {
            instldets = new ArrayList<AuthVamiRes.INSTLDETS>();
        }
        return this.instldets;
    }

    /**
     * Gets the value of the holidayprd property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the holidayprd property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getHOLIDAYPRD().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.HOLIDAYPRD }
     * 
     * 
     */
    public List<AuthVamiRes.HOLIDAYPRD> getHOLIDAYPRD() {
        if (holidayprd == null) {
            holidayprd = new ArrayList<AuthVamiRes.HOLIDAYPRD>();
        }
        return this.holidayprd;
    }

    /**
     * Gets the value of the compbal property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the compbal property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCOMPBAL().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.COMPBAL }
     * 
     * 
     */
    public List<AuthVamiRes.COMPBAL> getCOMPBAL() {
        if (compbal == null) {
            compbal = new ArrayList<AuthVamiRes.COMPBAL>();
        }
        return this.compbal;
    }

    /**
     * Gets the value of the clcharges property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the clcharges property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCLCHARGES().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.CLCHARGES }
     * 
     * 
     */
    public List<AuthVamiRes.CLCHARGES> getCLCHARGES() {
        if (clcharges == null) {
            clcharges = new ArrayList<AuthVamiRes.CLCHARGES>();
        }
        return this.clcharges;
    }

    /**
     * Gets the value of the cltaxes property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the cltaxes property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCLTAXES().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.CLTAXES }
     * 
     * 
     */
    public List<AuthVamiRes.CLTAXES> getCLTAXES() {
        if (cltaxes == null) {
            cltaxes = new ArrayList<AuthVamiRes.CLTAXES>();
        }
        return this.cltaxes;
    }

    /**
     * Gets the value of the linkages property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the linkages property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLINKAGES().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.LINKAGES }
     * 
     * 
     */
    public List<AuthVamiRes.LINKAGES> getLINKAGES() {
        if (linkages == null) {
            linkages = new ArrayList<AuthVamiRes.LINKAGES>();
        }
        return this.linkages;
    }

    /**
     * Gets the value of the udertplan property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the udertplan property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDERTPLAN().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.UDERTPLAN }
     * 
     * 
     */
    public List<AuthVamiRes.UDERTPLAN> getUDERTPLAN() {
        if (udertplan == null) {
            udertplan = new ArrayList<AuthVamiRes.UDERTPLAN>();
        }
        return this.udertplan;
    }

    /**
     * Gets the value of the commpref property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the commpref property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCOMMPREF().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.COMMPREF }
     * 
     * 
     */
    public List<AuthVamiRes.COMMPREF> getCOMMPREF() {
        if (commpref == null) {
            commpref = new ArrayList<AuthVamiRes.COMMPREF>();
        }
        return this.commpref;
    }

    /**
     * Gets the value of the property property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the property property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPROPERTY().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.PROPERTY }
     * 
     * 
     */
    public List<AuthVamiRes.PROPERTY> getPROPERTY() {
        if (property == null) {
            property = new ArrayList<AuthVamiRes.PROPERTY>();
        }
        return this.property;
    }

    /**
     * Gets the value of the events property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the events property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEVENTS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.EVENTS }
     * 
     * 
     */
    public List<AuthVamiRes.EVENTS> getEVENTS() {
        if (events == null) {
            events = new ArrayList<AuthVamiRes.EVENTS>();
        }
        return this.events;
    }

    /**
     * Gets the value of the udedet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the udedet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDEDET().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.UDEDET }
     * 
     * 
     */
    public List<AuthVamiRes.UDEDET> getUDEDET() {
        if (udedet == null) {
            udedet = new ArrayList<AuthVamiRes.UDEDET>();
        }
        return this.udedet;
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
     * {@link AuthVamiRes.UDFDETAILS }
     * 
     * 
     */
    public List<AuthVamiRes.UDFDETAILS> getUDFDETAILS() {
        if (udfdetails == null) {
            udfdetails = new ArrayList<AuthVamiRes.UDFDETAILS>();
        }
        return this.udfdetails;
    }

    /**
     * Gets the value of the misdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the misdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMISDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.MISDETAILS }
     * 
     * 
     */
    public List<AuthVamiRes.MISDETAILS> getMISDETAILS() {
        if (misdetails == null) {
            misdetails = new ArrayList<AuthVamiRes.MISDETAILS>();
        }
        return this.misdetails;
    }

    /**
     * Gets the value of the remark property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the remark property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getREMARK().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthVamiRes.REMARK }
     * 
     * 
     */
    public List<AuthVamiRes.REMARK> getREMARK() {
        if (remark == null) {
            remark = new ArrayList<AuthVamiRes.REMARK>();
        }
        return this.remark;
    }

    /**
     * Gets the value of the settldetails property.
     * 
     * @return
     *     possible object is
     *     {@link AuthVamiRes.SETTLDETAILS }
     *     
     */
    public AuthVamiRes.SETTLDETAILS getSETTLDETAILS() {
        return settldetails;
    }

    /**
     * Sets the value of the settldetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link AuthVamiRes.SETTLDETAILS }
     *     
     */
    public void setSETTLDETAILS(AuthVamiRes.SETTLDETAILS value) {
        this.settldetails = value;
    }

    /**
     * Gets the value of the accountemichg property.
     * 
     * @return
     *     possible object is
     *     {@link AuthVamiRes.ACCOUNTEMICHG }
     *     
     */
    public AuthVamiRes.ACCOUNTEMICHG getACCOUNTEMICHG() {
        return accountemichg;
    }

    /**
     * Sets the value of the accountemichg property.
     * 
     * @param value
     *     allowed object is
     *     {@link AuthVamiRes.ACCOUNTEMICHG }
     *     
     */
    public void setACCOUNTEMICHG(AuthVamiRes.ACCOUNTEMICHG value) {
        this.accountemichg = value;
    }

    /**
     * Gets the value of the accountholiday property.
     * 
     * @return
     *     possible object is
     *     {@link AuthVamiRes.ACCOUNTHOLIDAY }
     *     
     */
    public AuthVamiRes.ACCOUNTHOLIDAY getACCOUNTHOLIDAY() {
        return accountholiday;
    }

    /**
     * Sets the value of the accountholiday property.
     * 
     * @param value
     *     allowed object is
     *     {@link AuthVamiRes.ACCOUNTHOLIDAY }
     *     
     */
    public void setACCOUNTHOLIDAY(AuthVamiRes.ACCOUNTHOLIDAY value) {
        this.accountholiday = value;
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
     *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHGEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CHGEMIPCNT" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *         &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "accno",
        "brn",
        "chgemiamt",
        "chgemipcnt",
        "effdt"
    })
    public static class ACCOUNTEMICHG {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "CHGEMIAMT")
        protected BigDecimal chgemiamt;
        @XmlElement(name = "CHGEMIPCNT")
        protected BigInteger chgemipcnt;
        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;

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
         * Gets the value of the chgemiamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCHGEMIAMT() {
            return chgemiamt;
        }

        /**
         * Sets the value of the chgemiamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCHGEMIAMT(BigDecimal value) {
            this.chgemiamt = value;
        }

        /**
         * Gets the value of the chgemipcnt property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getCHGEMIPCNT() {
            return chgemipcnt;
        }

        /**
         * Sets the value of the chgemipcnt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setCHGEMIPCNT(BigInteger value) {
            this.chgemipcnt = value;
        }

        /**
         * Gets the value of the effdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDT() {
            return effdt;
        }

        /**
         * Sets the value of the effdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDT(XMLGregorianCalendar value) {
            this.effdt = value;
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
     *         &lt;element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="IGNORE_HOLIDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MOVE_ACROSS_MONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SCHEDULE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CASCADE_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADHOC_HOL_TREATMENT_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="HOLIDAY_CHECK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="HOLIDAY_CHECK_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="HOLIDAY_DEFAULT_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CONSIDER_BRANCH_HOLIDAY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="HOLIDAY_CCY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="IGNORE_HOLIDAYS_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MOVE_ACROSS_MONTH_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="APPLY_FACILITY_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="APPLY_CONTRACT_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="APPLY_LOCAL_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SCHEDULE_MOVEMENT_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="APPLY_FACILITY_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="APPLY_CONTRACT_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="APPLY_LOCAL_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="HOLIDAY_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYMENT_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="HOLIDAY_CHK_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="IGNORE_HOLIDAYS_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MOVE_ACROSS_MONTH_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CASCADE_SCEDULES_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="HOLIDAY_CCY_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SCHEDULE_MOVEMENT_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "branchcode",
        "ignoreholidays",
        "moveacrossmonth",
        "schedulemovement",
        "cascadeschedules",
        "adhocholtreatmentreqd",
        "holidaycheck",
        "holidaycheckmat",
        "holidaydefaultbasis",
        "considerbranchholidaysch",
        "holidayccysch",
        "ignoreholidaysmatvaldt",
        "moveacrossmonthmatvaldt",
        "applyfacilityholccy",
        "applycontractholccy",
        "applylocalholccy",
        "schedulemovementmatvaldt",
        "applyfacilityholccymat",
        "applycontractholccymat",
        "applylocalholccymat",
        "holidayccymat",
        "modulecode",
        "paymentsch",
        "holidaychkrev",
        "ignoreholidaysrev",
        "moveacrossmonthrev",
        "cascadescedulesrev",
        "holidayccyrev",
        "schedulemovementrev"
    })
    public static class ACCOUNTHOLIDAY {

        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;
        @XmlElement(name = "BRANCH_CODE")
        protected String branchcode;
        @XmlElement(name = "IGNORE_HOLIDAYS")
        protected String ignoreholidays;
        @XmlElement(name = "MOVE_ACROSS_MONTH")
        protected String moveacrossmonth;
        @XmlElement(name = "SCHEDULE_MOVEMENT")
        protected String schedulemovement;
        @XmlElement(name = "CASCADE_SCHEDULES")
        protected String cascadeschedules;
        @XmlElement(name = "ADHOC_HOL_TREATMENT_REQD")
        protected String adhocholtreatmentreqd;
        @XmlElement(name = "HOLIDAY_CHECK")
        protected String holidaycheck;
        @XmlElement(name = "HOLIDAY_CHECK_MAT")
        protected String holidaycheckmat;
        @XmlElement(name = "HOLIDAY_DEFAULT_BASIS")
        protected String holidaydefaultbasis;
        @XmlElement(name = "CONSIDER_BRANCH_HOLIDAY_SCH")
        protected String considerbranchholidaysch;
        @XmlElement(name = "HOLIDAY_CCY_SCH")
        protected String holidayccysch;
        @XmlElement(name = "IGNORE_HOLIDAYS_MAT_VAL_DT")
        protected String ignoreholidaysmatvaldt;
        @XmlElement(name = "MOVE_ACROSS_MONTH_MAT_VAL_DT")
        protected String moveacrossmonthmatvaldt;
        @XmlElement(name = "APPLY_FACILITY_HOL_CCY")
        protected String applyfacilityholccy;
        @XmlElement(name = "APPLY_CONTRACT_HOL_CCY")
        protected String applycontractholccy;
        @XmlElement(name = "APPLY_LOCAL_HOL_CCY")
        protected String applylocalholccy;
        @XmlElement(name = "SCHEDULE_MOVEMENT_MAT_VAL_DT")
        protected String schedulemovementmatvaldt;
        @XmlElement(name = "APPLY_FACILITY_HOL_CCY_MAT")
        protected String applyfacilityholccymat;
        @XmlElement(name = "APPLY_CONTRACT_HOL_CCY_MAT")
        protected String applycontractholccymat;
        @XmlElement(name = "APPLY_LOCAL_HOL_CCY_MAT")
        protected String applylocalholccymat;
        @XmlElement(name = "HOLIDAY_CCY_MAT")
        protected String holidayccymat;
        @XmlElement(name = "MODULE_CODE")
        protected String modulecode;
        @XmlElement(name = "PAYMENT_SCH")
        protected String paymentsch;
        @XmlElement(name = "HOLIDAY_CHK_REV")
        protected String holidaychkrev;
        @XmlElement(name = "IGNORE_HOLIDAYS_REV")
        protected String ignoreholidaysrev;
        @XmlElement(name = "MOVE_ACROSS_MONTH_REV")
        protected String moveacrossmonthrev;
        @XmlElement(name = "CASCADE_SCEDULES_REV")
        protected String cascadescedulesrev;
        @XmlElement(name = "HOLIDAY_CCY_REV")
        protected String holidayccyrev;
        @XmlElement(name = "SCHEDULE_MOVEMENT_REV")
        protected String schedulemovementrev;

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
         * Gets the value of the ignoreholidays property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIGNOREHOLIDAYS() {
            return ignoreholidays;
        }

        /**
         * Sets the value of the ignoreholidays property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIGNOREHOLIDAYS(String value) {
            this.ignoreholidays = value;
        }

        /**
         * Gets the value of the moveacrossmonth property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMOVEACROSSMONTH() {
            return moveacrossmonth;
        }

        /**
         * Sets the value of the moveacrossmonth property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMOVEACROSSMONTH(String value) {
            this.moveacrossmonth = value;
        }

        /**
         * Gets the value of the schedulemovement property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHEDULEMOVEMENT() {
            return schedulemovement;
        }

        /**
         * Sets the value of the schedulemovement property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHEDULEMOVEMENT(String value) {
            this.schedulemovement = value;
        }

        /**
         * Gets the value of the cascadeschedules property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCASCADESCHEDULES() {
            return cascadeschedules;
        }

        /**
         * Sets the value of the cascadeschedules property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCASCADESCHEDULES(String value) {
            this.cascadeschedules = value;
        }

        /**
         * Gets the value of the adhocholtreatmentreqd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADHOCHOLTREATMENTREQD() {
            return adhocholtreatmentreqd;
        }

        /**
         * Sets the value of the adhocholtreatmentreqd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADHOCHOLTREATMENTREQD(String value) {
            this.adhocholtreatmentreqd = value;
        }

        /**
         * Gets the value of the holidaycheck property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCHECK() {
            return holidaycheck;
        }

        /**
         * Sets the value of the holidaycheck property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCHECK(String value) {
            this.holidaycheck = value;
        }

        /**
         * Gets the value of the holidaycheckmat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCHECKMAT() {
            return holidaycheckmat;
        }

        /**
         * Sets the value of the holidaycheckmat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCHECKMAT(String value) {
            this.holidaycheckmat = value;
        }

        /**
         * Gets the value of the holidaydefaultbasis property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYDEFAULTBASIS() {
            return holidaydefaultbasis;
        }

        /**
         * Sets the value of the holidaydefaultbasis property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYDEFAULTBASIS(String value) {
            this.holidaydefaultbasis = value;
        }

        /**
         * Gets the value of the considerbranchholidaysch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONSIDERBRANCHHOLIDAYSCH() {
            return considerbranchholidaysch;
        }

        /**
         * Sets the value of the considerbranchholidaysch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONSIDERBRANCHHOLIDAYSCH(String value) {
            this.considerbranchholidaysch = value;
        }

        /**
         * Gets the value of the holidayccysch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCCYSCH() {
            return holidayccysch;
        }

        /**
         * Sets the value of the holidayccysch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCCYSCH(String value) {
            this.holidayccysch = value;
        }

        /**
         * Gets the value of the ignoreholidaysmatvaldt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIGNOREHOLIDAYSMATVALDT() {
            return ignoreholidaysmatvaldt;
        }

        /**
         * Sets the value of the ignoreholidaysmatvaldt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIGNOREHOLIDAYSMATVALDT(String value) {
            this.ignoreholidaysmatvaldt = value;
        }

        /**
         * Gets the value of the moveacrossmonthmatvaldt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMOVEACROSSMONTHMATVALDT() {
            return moveacrossmonthmatvaldt;
        }

        /**
         * Sets the value of the moveacrossmonthmatvaldt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMOVEACROSSMONTHMATVALDT(String value) {
            this.moveacrossmonthmatvaldt = value;
        }

        /**
         * Gets the value of the applyfacilityholccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYFACILITYHOLCCY() {
            return applyfacilityholccy;
        }

        /**
         * Sets the value of the applyfacilityholccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYFACILITYHOLCCY(String value) {
            this.applyfacilityholccy = value;
        }

        /**
         * Gets the value of the applycontractholccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYCONTRACTHOLCCY() {
            return applycontractholccy;
        }

        /**
         * Sets the value of the applycontractholccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYCONTRACTHOLCCY(String value) {
            this.applycontractholccy = value;
        }

        /**
         * Gets the value of the applylocalholccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYLOCALHOLCCY() {
            return applylocalholccy;
        }

        /**
         * Sets the value of the applylocalholccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYLOCALHOLCCY(String value) {
            this.applylocalholccy = value;
        }

        /**
         * Gets the value of the schedulemovementmatvaldt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHEDULEMOVEMENTMATVALDT() {
            return schedulemovementmatvaldt;
        }

        /**
         * Sets the value of the schedulemovementmatvaldt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHEDULEMOVEMENTMATVALDT(String value) {
            this.schedulemovementmatvaldt = value;
        }

        /**
         * Gets the value of the applyfacilityholccymat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYFACILITYHOLCCYMAT() {
            return applyfacilityholccymat;
        }

        /**
         * Sets the value of the applyfacilityholccymat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYFACILITYHOLCCYMAT(String value) {
            this.applyfacilityholccymat = value;
        }

        /**
         * Gets the value of the applycontractholccymat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYCONTRACTHOLCCYMAT() {
            return applycontractholccymat;
        }

        /**
         * Sets the value of the applycontractholccymat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYCONTRACTHOLCCYMAT(String value) {
            this.applycontractholccymat = value;
        }

        /**
         * Gets the value of the applylocalholccymat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYLOCALHOLCCYMAT() {
            return applylocalholccymat;
        }

        /**
         * Sets the value of the applylocalholccymat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYLOCALHOLCCYMAT(String value) {
            this.applylocalholccymat = value;
        }

        /**
         * Gets the value of the holidayccymat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCCYMAT() {
            return holidayccymat;
        }

        /**
         * Sets the value of the holidayccymat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCCYMAT(String value) {
            this.holidayccymat = value;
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
         * Gets the value of the paymentsch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTSCH() {
            return paymentsch;
        }

        /**
         * Sets the value of the paymentsch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTSCH(String value) {
            this.paymentsch = value;
        }

        /**
         * Gets the value of the holidaychkrev property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCHKREV() {
            return holidaychkrev;
        }

        /**
         * Sets the value of the holidaychkrev property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCHKREV(String value) {
            this.holidaychkrev = value;
        }

        /**
         * Gets the value of the ignoreholidaysrev property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIGNOREHOLIDAYSREV() {
            return ignoreholidaysrev;
        }

        /**
         * Sets the value of the ignoreholidaysrev property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIGNOREHOLIDAYSREV(String value) {
            this.ignoreholidaysrev = value;
        }

        /**
         * Gets the value of the moveacrossmonthrev property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMOVEACROSSMONTHREV() {
            return moveacrossmonthrev;
        }

        /**
         * Sets the value of the moveacrossmonthrev property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMOVEACROSSMONTHREV(String value) {
            this.moveacrossmonthrev = value;
        }

        /**
         * Gets the value of the cascadescedulesrev property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCASCADESCEDULESREV() {
            return cascadescedulesrev;
        }

        /**
         * Sets the value of the cascadescedulesrev property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCASCADESCEDULESREV(String value) {
            this.cascadescedulesrev = value;
        }

        /**
         * Gets the value of the holidayccyrev property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCCYREV() {
            return holidayccyrev;
        }

        /**
         * Sets the value of the holidayccyrev property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCCYREV(String value) {
            this.holidayccyrev = value;
        }

        /**
         * Gets the value of the schedulemovementrev property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHEDULEMOVEMENTREV() {
            return schedulemovementrev;
        }

        /**
         * Sets the value of the schedulemovementrev property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHEDULEMOVEMENTREV(String value) {
            this.schedulemovementrev = value;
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
     *         &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *         &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHDETAILS" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "compname",
        "chgccy",
        "drpaymtmode",
        "crpaymtmode",
        "draccbrn",
        "craccbrn",
        "drprdacc",
        "crprdacc",
        "settlementseqnum",
        "exponentialflag",
        "chdetails"
    })
    public static class CLCHARGES {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "CHGCCY")
        protected String chgccy;
        @XmlElement(name = "DRPAYMTMODE")
        protected String drpaymtmode;
        @XmlElement(name = "CRPAYMTMODE")
        protected String crpaymtmode;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "DRPRDACC")
        protected String drprdacc;
        @XmlElement(name = "CRPRDACC")
        protected String crprdacc;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
        protected BigInteger settlementseqnum;
        @XmlElement(name = "EXPONENTIAL_FLAG")
        protected String exponentialflag;
        @XmlElement(name = "CHDETAILS")
        protected List<AuthVamiRes.CLCHARGES.CHDETAILS> chdetails;

        /**
         * Gets the value of the compname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNAME() {
            return compname;
        }

        /**
         * Sets the value of the compname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNAME(String value) {
            this.compname = value;
        }

        /**
         * Gets the value of the chgccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGCCY() {
            return chgccy;
        }

        /**
         * Sets the value of the chgccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGCCY(String value) {
            this.chgccy = value;
        }

        /**
         * Gets the value of the drpaymtmode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMTMODE() {
            return drpaymtmode;
        }

        /**
         * Sets the value of the drpaymtmode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMTMODE(String value) {
            this.drpaymtmode = value;
        }

        /**
         * Gets the value of the crpaymtmode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMTMODE() {
            return crpaymtmode;
        }

        /**
         * Sets the value of the crpaymtmode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMTMODE(String value) {
            this.crpaymtmode = value;
        }

        /**
         * Gets the value of the draccbrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRACCBRN() {
            return draccbrn;
        }

        /**
         * Sets the value of the draccbrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRACCBRN(String value) {
            this.draccbrn = value;
        }

        /**
         * Gets the value of the craccbrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRACCBRN() {
            return craccbrn;
        }

        /**
         * Sets the value of the craccbrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRACCBRN(String value) {
            this.craccbrn = value;
        }

        /**
         * Gets the value of the drprdacc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPRDACC() {
            return drprdacc;
        }

        /**
         * Sets the value of the drprdacc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPRDACC(String value) {
            this.drprdacc = value;
        }

        /**
         * Gets the value of the crprdacc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPRDACC() {
            return crprdacc;
        }

        /**
         * Sets the value of the crprdacc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPRDACC(String value) {
            this.crprdacc = value;
        }

        /**
         * Gets the value of the settlementseqnum property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getSETTLEMENTSEQNUM() {
            return settlementseqnum;
        }

        /**
         * Sets the value of the settlementseqnum property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setSETTLEMENTSEQNUM(BigInteger value) {
            this.settlementseqnum = value;
        }

        /**
         * Gets the value of the exponentialflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXPONENTIALFLAG() {
            return exponentialflag;
        }

        /**
         * Sets the value of the exponentialflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXPONENTIALFLAG(String value) {
            this.exponentialflag = value;
        }

        /**
         * Gets the value of the chdetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the chdetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCHDETAILS().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthVamiRes.CLCHARGES.CHDETAILS }
         * 
         * 
         */
        public List<AuthVamiRes.CLCHARGES.CHDETAILS> getCHDETAILS() {
            if (chdetails == null) {
                chdetails = new ArrayList<AuthVamiRes.CLCHARGES.CHDETAILS>();
            }
            return this.chdetails;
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
         *         &lt;element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
            "evtcd",
            "compname",
            "chgccy",
            "amtdue",
            "duedate"
        })
        public static class CHDETAILS {

            @XmlElement(name = "EVTCD")
            protected String evtcd;
            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "CHGCCY")
            protected String chgccy;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "DUEDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar duedate;

            /**
             * Gets the value of the evtcd property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEVTCD() {
                return evtcd;
            }

            /**
             * Sets the value of the evtcd property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEVTCD(String value) {
                this.evtcd = value;
            }

            /**
             * Gets the value of the compname property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPNAME() {
                return compname;
            }

            /**
             * Sets the value of the compname property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPNAME(String value) {
                this.compname = value;
            }

            /**
             * Gets the value of the chgccy property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHGCCY() {
                return chgccy;
            }

            /**
             * Sets the value of the chgccy property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHGCCY(String value) {
                this.chgccy = value;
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
             * Gets the value of the duedate property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDUEDATE() {
                return duedate;
            }

            /**
             * Sets the value of the duedate property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDUEDATE(XMLGregorianCalendar value) {
                this.duedate = value;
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
     *         &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FORMULATYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *         &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPACCDET" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="COMPSCH" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="SCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="EMIAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="OVERDUEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "compname",
        "compdesc",
        "comptype",
        "formulatyp",
        "daysmth",
        "daysyear",
        "maincompflag",
        "capitalized",
        "penalbasiscomp",
        "splintflag",
        "splintamt",
        "waiverflag",
        "sttlmtccy",
        "drpaymtmode",
        "crpaymtmode",
        "draccbrn",
        "craccbrn",
        "drprdacc",
        "crprdacc",
        "settlementseqnum",
        "exponentialflag",
        "compaccdet",
        "compsch",
        "schedule"
    })
    public static class CLCOMPDET {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "COMPDESC")
        protected String compdesc;
        @XmlElement(name = "COMPTYPE")
        protected String comptype;
        @XmlElement(name = "FORMULATYP")
        protected String formulatyp;
        @XmlElement(name = "DAYSMTH")
        protected String daysmth;
        @XmlElement(name = "DAYSYEAR")
        protected String daysyear;
        @XmlElement(name = "MAINCOMPFLAG")
        protected String maincompflag;
        @XmlElement(name = "CAPITALIZED")
        protected String capitalized;
        @XmlElement(name = "PENALBASISCOMP")
        protected String penalbasiscomp;
        @XmlElement(name = "SPLINTFLAG")
        protected String splintflag;
        @XmlElement(name = "SPLINTAMT")
        protected BigDecimal splintamt;
        @XmlElement(name = "WAIVERFLAG")
        protected String waiverflag;
        @XmlElement(name = "STTLMTCCY")
        protected String sttlmtccy;
        @XmlElement(name = "DRPAYMTMODE")
        protected String drpaymtmode;
        @XmlElement(name = "CRPAYMTMODE")
        protected String crpaymtmode;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "DRPRDACC")
        protected String drprdacc;
        @XmlElement(name = "CRPRDACC")
        protected String crprdacc;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
        protected BigInteger settlementseqnum;
        @XmlElement(name = "EXPONENTIAL_FLAG")
        protected String exponentialflag;
        @XmlElement(name = "COMPACCDET")
        protected List<AuthVamiRes.CLCOMPDET.COMPACCDET> compaccdet;
        @XmlElement(name = "COMPSCH")
        protected List<AuthVamiRes.CLCOMPDET.COMPSCH> compsch;
        @XmlElement(name = "SCHEDULE")
        protected List<AuthVamiRes.CLCOMPDET.SCHEDULE> schedule;

        /**
         * Gets the value of the compname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNAME() {
            return compname;
        }

        /**
         * Sets the value of the compname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNAME(String value) {
            this.compname = value;
        }

        /**
         * Gets the value of the compdesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPDESC() {
            return compdesc;
        }

        /**
         * Sets the value of the compdesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPDESC(String value) {
            this.compdesc = value;
        }

        /**
         * Gets the value of the comptype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPTYPE() {
            return comptype;
        }

        /**
         * Sets the value of the comptype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPTYPE(String value) {
            this.comptype = value;
        }

        /**
         * Gets the value of the formulatyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFORMULATYP() {
            return formulatyp;
        }

        /**
         * Sets the value of the formulatyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFORMULATYP(String value) {
            this.formulatyp = value;
        }

        /**
         * Gets the value of the daysmth property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDAYSMTH() {
            return daysmth;
        }

        /**
         * Sets the value of the daysmth property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDAYSMTH(String value) {
            this.daysmth = value;
        }

        /**
         * Gets the value of the daysyear property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDAYSYEAR() {
            return daysyear;
        }

        /**
         * Sets the value of the daysyear property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDAYSYEAR(String value) {
            this.daysyear = value;
        }

        /**
         * Gets the value of the maincompflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCOMPFLAG() {
            return maincompflag;
        }

        /**
         * Sets the value of the maincompflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCOMPFLAG(String value) {
            this.maincompflag = value;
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
         * Gets the value of the penalbasiscomp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPENALBASISCOMP() {
            return penalbasiscomp;
        }

        /**
         * Sets the value of the penalbasiscomp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPENALBASISCOMP(String value) {
            this.penalbasiscomp = value;
        }

        /**
         * Gets the value of the splintflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPLINTFLAG() {
            return splintflag;
        }

        /**
         * Sets the value of the splintflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPLINTFLAG(String value) {
            this.splintflag = value;
        }

        /**
         * Gets the value of the splintamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSPLINTAMT() {
            return splintamt;
        }

        /**
         * Sets the value of the splintamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSPLINTAMT(BigDecimal value) {
            this.splintamt = value;
        }

        /**
         * Gets the value of the waiverflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVERFLAG() {
            return waiverflag;
        }

        /**
         * Sets the value of the waiverflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVERFLAG(String value) {
            this.waiverflag = value;
        }

        /**
         * Gets the value of the sttlmtccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLMTCCY() {
            return sttlmtccy;
        }

        /**
         * Sets the value of the sttlmtccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLMTCCY(String value) {
            this.sttlmtccy = value;
        }

        /**
         * Gets the value of the drpaymtmode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMTMODE() {
            return drpaymtmode;
        }

        /**
         * Sets the value of the drpaymtmode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMTMODE(String value) {
            this.drpaymtmode = value;
        }

        /**
         * Gets the value of the crpaymtmode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMTMODE() {
            return crpaymtmode;
        }

        /**
         * Sets the value of the crpaymtmode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMTMODE(String value) {
            this.crpaymtmode = value;
        }

        /**
         * Gets the value of the draccbrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRACCBRN() {
            return draccbrn;
        }

        /**
         * Sets the value of the draccbrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRACCBRN(String value) {
            this.draccbrn = value;
        }

        /**
         * Gets the value of the craccbrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRACCBRN() {
            return craccbrn;
        }

        /**
         * Sets the value of the craccbrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRACCBRN(String value) {
            this.craccbrn = value;
        }

        /**
         * Gets the value of the drprdacc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPRDACC() {
            return drprdacc;
        }

        /**
         * Sets the value of the drprdacc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPRDACC(String value) {
            this.drprdacc = value;
        }

        /**
         * Gets the value of the crprdacc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPRDACC() {
            return crprdacc;
        }

        /**
         * Sets the value of the crprdacc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPRDACC(String value) {
            this.crprdacc = value;
        }

        /**
         * Gets the value of the settlementseqnum property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getSETTLEMENTSEQNUM() {
            return settlementseqnum;
        }

        /**
         * Sets the value of the settlementseqnum property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setSETTLEMENTSEQNUM(BigInteger value) {
            this.settlementseqnum = value;
        }

        /**
         * Gets the value of the exponentialflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXPONENTIALFLAG() {
            return exponentialflag;
        }

        /**
         * Sets the value of the exponentialflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXPONENTIALFLAG(String value) {
            this.exponentialflag = value;
        }

        /**
         * Gets the value of the compaccdet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the compaccdet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMPACCDET().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthVamiRes.CLCOMPDET.COMPACCDET }
         * 
         * 
         */
        public List<AuthVamiRes.CLCOMPDET.COMPACCDET> getCOMPACCDET() {
            if (compaccdet == null) {
                compaccdet = new ArrayList<AuthVamiRes.CLCOMPDET.COMPACCDET>();
            }
            return this.compaccdet;
        }

        /**
         * Gets the value of the compsch property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the compsch property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMPSCH().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthVamiRes.CLCOMPDET.COMPSCH }
         * 
         * 
         */
        public List<AuthVamiRes.CLCOMPDET.COMPSCH> getCOMPSCH() {
            if (compsch == null) {
                compsch = new ArrayList<AuthVamiRes.CLCOMPDET.COMPSCH>();
            }
            return this.compsch;
        }

        /**
         * Gets the value of the schedule property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the schedule property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getSCHEDULE().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthVamiRes.CLCOMPDET.SCHEDULE }
         * 
         * 
         */
        public List<AuthVamiRes.CLCOMPDET.SCHEDULE> getSCHEDULE() {
            if (schedule == null) {
                schedule = new ArrayList<AuthVamiRes.CLCOMPDET.SCHEDULE>();
            }
            return this.schedule;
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
         *         &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "schduedt",
            "gracedays"
        })
        public static class COMPACCDET {

            @XmlElement(name = "SCHDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "GRACEDAYS")
            protected BigDecimal gracedays;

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
             * Gets the value of the gracedays property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getGRACEDAYS() {
                return gracedays;
            }

            /**
             * Sets the value of the gracedays property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setGRACEDAYS(BigDecimal value) {
                this.gracedays = value;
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
         *         &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
            "schtype",
            "schflag",
            "formula",
            "firstduedt",
            "noofsch",
            "freq",
            "unit",
            "enddt",
            "amount",
            "capitalized",
            "waiverflag",
            "schstdt"
        })
        public static class COMPSCH {

            @XmlElement(name = "SCHTYPE")
            protected String schtype;
            @XmlElement(name = "SCHFLAG")
            protected String schflag;
            @XmlElement(name = "FORMULA")
            protected String formula;
            @XmlElement(name = "FIRSTDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar firstduedt;
            @XmlElement(name = "NOOFSCH")
            protected BigDecimal noofsch;
            @XmlElement(name = "FREQ")
            protected BigDecimal freq;
            @XmlElement(name = "UNIT")
            protected String unit;
            @XmlElement(name = "ENDDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar enddt;
            @XmlElement(name = "AMOUNT")
            protected BigDecimal amount;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "WAIVERFLAG")
            protected String waiverflag;
            @XmlElement(name = "SCHSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdt;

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
             * Gets the value of the schflag property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHFLAG() {
                return schflag;
            }

            /**
             * Sets the value of the schflag property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHFLAG(String value) {
                this.schflag = value;
            }

            /**
             * Gets the value of the formula property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFORMULA() {
                return formula;
            }

            /**
             * Sets the value of the formula property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFORMULA(String value) {
                this.formula = value;
            }

            /**
             * Gets the value of the firstduedt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getFIRSTDUEDT() {
                return firstduedt;
            }

            /**
             * Sets the value of the firstduedt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setFIRSTDUEDT(XMLGregorianCalendar value) {
                this.firstduedt = value;
            }

            /**
             * Gets the value of the noofsch property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getNOOFSCH() {
                return noofsch;
            }

            /**
             * Sets the value of the noofsch property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setNOOFSCH(BigDecimal value) {
                this.noofsch = value;
            }

            /**
             * Gets the value of the freq property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getFREQ() {
                return freq;
            }

            /**
             * Sets the value of the freq property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setFREQ(BigDecimal value) {
                this.freq = value;
            }

            /**
             * Gets the value of the unit property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUNIT() {
                return unit;
            }

            /**
             * Sets the value of the unit property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUNIT(String value) {
                this.unit = value;
            }

            /**
             * Gets the value of the enddt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getENDDT() {
                return enddt;
            }

            /**
             * Sets the value of the enddt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setENDDT(XMLGregorianCalendar value) {
                this.enddt = value;
            }

            /**
             * Gets the value of the amount property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMOUNT() {
                return amount;
            }

            /**
             * Sets the value of the amount property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMOUNT(BigDecimal value) {
                this.amount = value;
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
             * Gets the value of the waiverflag property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLAG() {
                return waiverflag;
            }

            /**
             * Sets the value of the waiverflag property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLAG(String value) {
                this.waiverflag = value;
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
         *         &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="EMIAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="OVERDUEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "duedate",
            "amtdue",
            "amtlcy",
            "amtsett",
            "emiamt",
            "emiamtlcy",
            "accramt",
            "amtreadjusted",
            "iscap",
            "iswaive",
            "gracedays",
            "schstatus",
            "overduedays"
        })
        public static class SCHEDULE {

            @XmlElement(name = "DUEDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar duedate;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTLCY")
            protected BigDecimal amtlcy;
            @XmlElement(name = "AMTSETT")
            protected BigDecimal amtsett;
            @XmlElement(name = "EMIAMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "EMIAMTLCY")
            protected BigDecimal emiamtlcy;
            @XmlElement(name = "ACCRAMT")
            protected BigDecimal accramt;
            @XmlElement(name = "AMTREADJUSTED")
            protected BigDecimal amtreadjusted;
            @XmlElement(name = "ISCAP")
            protected String iscap;
            @XmlElement(name = "ISWAIVE")
            protected String iswaive;
            @XmlElement(name = "GRACEDAYS")
            protected BigDecimal gracedays;
            @XmlElement(name = "SCHSTATUS")
            protected String schstatus;
            @XmlElement(name = "OVERDUEDAYS")
            protected BigDecimal overduedays;

            /**
             * Gets the value of the duedate property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDUEDATE() {
                return duedate;
            }

            /**
             * Sets the value of the duedate property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDUEDATE(XMLGregorianCalendar value) {
                this.duedate = value;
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
             * Gets the value of the amtlcy property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTLCY() {
                return amtlcy;
            }

            /**
             * Sets the value of the amtlcy property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTLCY(BigDecimal value) {
                this.amtlcy = value;
            }

            /**
             * Gets the value of the amtsett property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETT() {
                return amtsett;
            }

            /**
             * Sets the value of the amtsett property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETT(BigDecimal value) {
                this.amtsett = value;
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
             * Gets the value of the emiamtlcy property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMIAMTLCY() {
                return emiamtlcy;
            }

            /**
             * Sets the value of the emiamtlcy property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMIAMTLCY(BigDecimal value) {
                this.emiamtlcy = value;
            }

            /**
             * Gets the value of the accramt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCRAMT() {
                return accramt;
            }

            /**
             * Sets the value of the accramt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCRAMT(BigDecimal value) {
                this.accramt = value;
            }

            /**
             * Gets the value of the amtreadjusted property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTREADJUSTED() {
                return amtreadjusted;
            }

            /**
             * Sets the value of the amtreadjusted property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTREADJUSTED(BigDecimal value) {
                this.amtreadjusted = value;
            }

            /**
             * Gets the value of the iscap property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getISCAP() {
                return iscap;
            }

            /**
             * Sets the value of the iscap property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setISCAP(String value) {
                this.iscap = value;
            }

            /**
             * Gets the value of the iswaive property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getISWAIVE() {
                return iswaive;
            }

            /**
             * Sets the value of the iswaive property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setISWAIVE(String value) {
                this.iswaive = value;
            }

            /**
             * Gets the value of the gracedays property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getGRACEDAYS() {
                return gracedays;
            }

            /**
             * Sets the value of the gracedays property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setGRACEDAYS(BigDecimal value) {
                this.gracedays = value;
            }

            /**
             * Gets the value of the schstatus property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHSTATUS() {
                return schstatus;
            }

            /**
             * Sets the value of the schstatus property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHSTATUS(String value) {
                this.schstatus = value;
            }

            /**
             * Gets the value of the overduedays property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getOVERDUEDAYS() {
                return overduedays;
            }

            /**
             * Sets the value of the overduedays property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setOVERDUEDAYS(BigDecimal value) {
                this.overduedays = value;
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
     *         &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VALIDTILL" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="TAXAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="TAXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EXCHRATECUF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EXCHRATECUFLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="LOANAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="LOANTAXBASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CHGCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "compname",
        "validtill",
        "basisamt",
        "taxamt",
        "taxrate",
        "exchratecuf",
        "exchratecuflcy",
        "evtcd",
        "esn",
        "months",
        "capitalized",
        "amtlcy",
        "amount",
        "loanamt",
        "loantaxbasisamt",
        "chgcomp"
    })
    public static class CLTAXES {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "VALIDTILL")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar validtill;
        @XmlElement(name = "BASISAMT")
        protected BigDecimal basisamt;
        @XmlElement(name = "TAXAMT")
        protected BigDecimal taxamt;
        @XmlElement(name = "TAXRATE")
        protected BigDecimal taxrate;
        @XmlElement(name = "EXCHRATECUF")
        protected BigDecimal exchratecuf;
        @XmlElement(name = "EXCHRATECUFLCY")
        protected BigDecimal exchratecuflcy;
        @XmlElement(name = "EVTCD")
        protected String evtcd;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "MONTHS")
        protected BigDecimal months;
        @XmlElement(name = "CAPITALIZED")
        protected String capitalized;
        @XmlElement(name = "AMTLCY")
        protected BigDecimal amtlcy;
        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "LOANAMT")
        protected BigDecimal loanamt;
        @XmlElement(name = "LOANTAXBASISAMT")
        protected BigDecimal loantaxbasisamt;
        @XmlElement(name = "CHGCOMP")
        protected String chgcomp;

        /**
         * Gets the value of the compname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNAME() {
            return compname;
        }

        /**
         * Sets the value of the compname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNAME(String value) {
            this.compname = value;
        }

        /**
         * Gets the value of the validtill property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getVALIDTILL() {
            return validtill;
        }

        /**
         * Sets the value of the validtill property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setVALIDTILL(XMLGregorianCalendar value) {
            this.validtill = value;
        }

        /**
         * Gets the value of the basisamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBASISAMT() {
            return basisamt;
        }

        /**
         * Sets the value of the basisamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBASISAMT(BigDecimal value) {
            this.basisamt = value;
        }

        /**
         * Gets the value of the taxamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTAXAMT() {
            return taxamt;
        }

        /**
         * Sets the value of the taxamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTAXAMT(BigDecimal value) {
            this.taxamt = value;
        }

        /**
         * Gets the value of the taxrate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTAXRATE() {
            return taxrate;
        }

        /**
         * Sets the value of the taxrate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTAXRATE(BigDecimal value) {
            this.taxrate = value;
        }

        /**
         * Gets the value of the exchratecuf property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRATECUF() {
            return exchratecuf;
        }

        /**
         * Sets the value of the exchratecuf property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRATECUF(BigDecimal value) {
            this.exchratecuf = value;
        }

        /**
         * Gets the value of the exchratecuflcy property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRATECUFLCY() {
            return exchratecuflcy;
        }

        /**
         * Sets the value of the exchratecuflcy property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRATECUFLCY(BigDecimal value) {
            this.exchratecuflcy = value;
        }

        /**
         * Gets the value of the evtcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVTCD() {
            return evtcd;
        }

        /**
         * Sets the value of the evtcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVTCD(String value) {
            this.evtcd = value;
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
         * Gets the value of the months property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMONTHS() {
            return months;
        }

        /**
         * Sets the value of the months property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMONTHS(BigDecimal value) {
            this.months = value;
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
         * Gets the value of the amtlcy property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTLCY() {
            return amtlcy;
        }

        /**
         * Sets the value of the amtlcy property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTLCY(BigDecimal value) {
            this.amtlcy = value;
        }

        /**
         * Gets the value of the amount property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMOUNT() {
            return amount;
        }

        /**
         * Sets the value of the amount property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMOUNT(BigDecimal value) {
            this.amount = value;
        }

        /**
         * Gets the value of the loanamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOANAMT() {
            return loanamt;
        }

        /**
         * Sets the value of the loanamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOANAMT(BigDecimal value) {
            this.loanamt = value;
        }

        /**
         * Gets the value of the loantaxbasisamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOANTAXBASISAMT() {
            return loantaxbasisamt;
        }

        /**
         * Sets the value of the loantaxbasisamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOANTAXBASISAMT(BigDecimal value) {
            this.loantaxbasisamt = value;
        }

        /**
         * Gets the value of the chgcomp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGCOMP() {
            return chgcomp;
        }

        /**
         * Sets the value of the chgcomp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGCOMP(String value) {
            this.chgcomp = value;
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
     *         &lt;element name="LAST_DSBR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="MATURITY_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="DSBR_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "lastdsbrdt",
        "maturitydt",
        "dsbrflag"
    })
    public static class COMMPREF {

        @XmlElement(name = "LAST_DSBR_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lastdsbrdt;
        @XmlElement(name = "MATURITY_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar maturitydt;
        @XmlElement(name = "DSBR_FLAG")
        protected String dsbrflag;

        /**
         * Gets the value of the lastdsbrdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLASTDSBRDT() {
            return lastdsbrdt;
        }

        /**
         * Sets the value of the lastdsbrdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLASTDSBRDT(XMLGregorianCalendar value) {
            this.lastdsbrdt = value;
        }

        /**
         * Gets the value of the maturitydt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMATURITYDT() {
            return maturitydt;
        }

        /**
         * Sets the value of the maturitydt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMATURITYDT(XMLGregorianCalendar value) {
            this.maturitydt = value;
        }

        /**
         * Gets the value of the dsbrflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDSBRFLAG() {
            return dsbrflag;
        }

        /**
         * Sets the value of the dsbrflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDSBRFLAG(String value) {
            this.dsbrflag = value;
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
     *         &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="LCY_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "compname",
        "balance",
        "valdt",
        "lcybal"
    })
    public static class COMPBAL {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "BALANCE")
        protected BigDecimal balance;
        @XmlElement(name = "VALDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "LCY_BAL")
        protected BigDecimal lcybal;

        /**
         * Gets the value of the compname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNAME() {
            return compname;
        }

        /**
         * Sets the value of the compname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNAME(String value) {
            this.compname = value;
        }

        /**
         * Gets the value of the balance property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBALANCE() {
            return balance;
        }

        /**
         * Sets the value of the balance property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBALANCE(BigDecimal value) {
            this.balance = value;
        }

        /**
         * Gets the value of the valdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getVALDT() {
            return valdt;
        }

        /**
         * Sets the value of the valdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setVALDT(XMLGregorianCalendar value) {
            this.valdt = value;
        }

        /**
         * Gets the value of the lcybal property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLCYBAL() {
            return lcybal;
        }

        /**
         * Sets the value of the lcybal property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLCYBAL(BigDecimal value) {
            this.lcybal = value;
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
     *         &lt;element name="EVTNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EVTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "evtno",
        "evtdt",
        "evtcd"
    })
    public static class EVENTS {

        @XmlElement(name = "EVTNO")
        protected BigDecimal evtno;
        @XmlElement(name = "EVTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar evtdt;
        @XmlElement(name = "EVTCD")
        protected String evtcd;

        /**
         * Gets the value of the evtno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVTNO() {
            return evtno;
        }

        /**
         * Sets the value of the evtno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVTNO(BigDecimal value) {
            this.evtno = value;
        }

        /**
         * Gets the value of the evtdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEVTDT() {
            return evtdt;
        }

        /**
         * Sets the value of the evtdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEVTDT(XMLGregorianCalendar value) {
            this.evtdt = value;
        }

        /**
         * Gets the value of the evtcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVTCD() {
            return evtcd;
        }

        /**
         * Sets the value of the evtcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVTCD(String value) {
            this.evtcd = value;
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
     *         &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "schduedt",
        "period"
    })
    public static class HOLIDAYPRD {

        @XmlElement(name = "SCHDUEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar schduedt;
        @XmlElement(name = "PERIOD")
        protected String period;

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
         * Gets the value of the period property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPERIOD() {
            return period;
        }

        /**
         * Sets the value of the period property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPERIOD(String value) {
            this.period = value;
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
     *         &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="INSTLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="INSTLSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="PAIDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TOTAMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="TOTAMTSETT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "duedate",
        "instlno",
        "instlstatus",
        "paiddt",
        "paidstatus",
        "totamtsett",
        "totamtsettlcy",
        "emiamt"
    })
    public static class INSTLDETS {

        @XmlElement(name = "DUEDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar duedate;
        @XmlElement(name = "INSTLNO")
        protected BigDecimal instlno;
        @XmlElement(name = "INSTLSTATUS")
        protected String instlstatus;
        @XmlElement(name = "PAIDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar paiddt;
        @XmlElement(name = "PAIDSTATUS")
        protected String paidstatus;
        @XmlElement(name = "TOTAMTSETT")
        protected BigDecimal totamtsett;
        @XmlElement(name = "TOTAMTSETT_LCY")
        protected BigDecimal totamtsettlcy;
        @XmlElement(name = "EMIAMT")
        protected BigDecimal emiamt;

        /**
         * Gets the value of the duedate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDUEDATE() {
            return duedate;
        }

        /**
         * Sets the value of the duedate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDUEDATE(XMLGregorianCalendar value) {
            this.duedate = value;
        }

        /**
         * Gets the value of the instlno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSTLNO() {
            return instlno;
        }

        /**
         * Sets the value of the instlno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSTLNO(BigDecimal value) {
            this.instlno = value;
        }

        /**
         * Gets the value of the instlstatus property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTLSTATUS() {
            return instlstatus;
        }

        /**
         * Sets the value of the instlstatus property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTLSTATUS(String value) {
            this.instlstatus = value;
        }

        /**
         * Gets the value of the paiddt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPAIDDT() {
            return paiddt;
        }

        /**
         * Sets the value of the paiddt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPAIDDT(XMLGregorianCalendar value) {
            this.paiddt = value;
        }

        /**
         * Gets the value of the paidstatus property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAIDSTATUS() {
            return paidstatus;
        }

        /**
         * Sets the value of the paidstatus property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAIDSTATUS(String value) {
            this.paidstatus = value;
        }

        /**
         * Gets the value of the totamtsett property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTSETT() {
            return totamtsett;
        }

        /**
         * Sets the value of the totamtsett property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTSETT(BigDecimal value) {
            this.totamtsett = value;
        }

        /**
         * Gets the value of the totamtsettlcy property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTSETTLCY() {
            return totamtsettlcy;
        }

        /**
         * Sets the value of the totamtsettlcy property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTSETTLCY(BigDecimal value) {
            this.totamtsettlcy = value;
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
     *         &lt;element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "linktype",
        "linkrefno",
        "linkamt"
    })
    public static class LINKAGES {

        @XmlElement(name = "LINKTYPE")
        protected String linktype;
        @XmlElement(name = "LINKREFNO")
        protected String linkrefno;
        @XmlElement(name = "LINKAMT")
        protected BigDecimal linkamt;

        /**
         * Gets the value of the linktype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKTYPE() {
            return linktype;
        }

        /**
         * Sets the value of the linktype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKTYPE(String value) {
            this.linktype = value;
        }

        /**
         * Gets the value of the linkrefno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKREFNO() {
            return linkrefno;
        }

        /**
         * Sets the value of the linkrefno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKREFNO(String value) {
            this.linkrefno = value;
        }

        /**
         * Gets the value of the linkamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKAMT() {
            return linkamt;
        }

        /**
         * Sets the value of the linkamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKAMT(BigDecimal value) {
            this.linkamt = value;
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
     *         &lt;element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TXNMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TXNMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TXNMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TXNMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TXNMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TXNMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TXNMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TXNMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TXNMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TXNMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UNTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COSTCOD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COSTCOD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COSTCOD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COSTCOD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COSTCOD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CUST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "rtflag",
        "poolcd",
        "procflg",
        "refrt",
        "refrttype",
        "calcmeth",
        "ccy",
        "refrtcd",
        "refrtsprd",
        "relacc",
        "relref",
        "misgrp",
        "misgrptxn",
        "mishd",
        "misgrpcomp",
        "txnmis1",
        "txnmis2",
        "txnmis3",
        "txnmis4",
        "txnmis5",
        "txnmis6",
        "txnmis7",
        "txnmis8",
        "txnmis9",
        "txnmis10",
        "untype",
        "compmis1",
        "compmis2",
        "compmis3",
        "compmis4",
        "compmis5",
        "compmis6",
        "compmis7",
        "compmis8",
        "compmis9",
        "compmis10",
        "costcod1",
        "costcod2",
        "costcod3",
        "costcod4",
        "costcod5",
        "cust",
        "fundmis1",
        "fundmis2",
        "fundmis3",
        "fundmis4",
        "fundmis5",
        "fundmis6",
        "fundmis7",
        "fundmis8",
        "fundmis9",
        "fundmis10"
    })
    public static class MISDETAILS {

        @XmlElement(name = "RTFLAG")
        protected String rtflag;
        @XmlElement(name = "POOLCD")
        protected String poolcd;
        @XmlElement(name = "PROCFLG")
        protected String procflg;
        @XmlElement(name = "REFRT")
        protected BigDecimal refrt;
        @XmlElement(name = "REFRTTYPE")
        protected String refrttype;
        @XmlElement(name = "CALCMETH")
        protected String calcmeth;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "REFRTCD")
        protected String refrtcd;
        @XmlElement(name = "REFRTSPRD")
        protected BigDecimal refrtsprd;
        @XmlElement(name = "RELACC")
        protected String relacc;
        @XmlElement(name = "RELREF")
        protected String relref;
        @XmlElement(name = "MISGRP")
        protected String misgrp;
        @XmlElement(name = "MISGRPTXN")
        protected String misgrptxn;
        @XmlElement(name = "MISHD")
        protected String mishd;
        @XmlElement(name = "MISGRPCOMP")
        protected String misgrpcomp;
        @XmlElement(name = "TXNMIS1")
        protected String txnmis1;
        @XmlElement(name = "TXNMIS2")
        protected String txnmis2;
        @XmlElement(name = "TXNMIS3")
        protected String txnmis3;
        @XmlElement(name = "TXNMIS4")
        protected String txnmis4;
        @XmlElement(name = "TXNMIS5")
        protected String txnmis5;
        @XmlElement(name = "TXNMIS6")
        protected String txnmis6;
        @XmlElement(name = "TXNMIS7")
        protected String txnmis7;
        @XmlElement(name = "TXNMIS8")
        protected String txnmis8;
        @XmlElement(name = "TXNMIS9")
        protected String txnmis9;
        @XmlElement(name = "TXNMIS10")
        protected String txnmis10;
        @XmlElement(name = "UNTYPE")
        protected String untype;
        @XmlElement(name = "COMPMIS1")
        protected String compmis1;
        @XmlElement(name = "COMPMIS2")
        protected String compmis2;
        @XmlElement(name = "COMPMIS3")
        protected String compmis3;
        @XmlElement(name = "COMPMIS4")
        protected String compmis4;
        @XmlElement(name = "COMPMIS5")
        protected String compmis5;
        @XmlElement(name = "COMPMIS6")
        protected String compmis6;
        @XmlElement(name = "COMPMIS7")
        protected String compmis7;
        @XmlElement(name = "COMPMIS8")
        protected String compmis8;
        @XmlElement(name = "COMPMIS9")
        protected String compmis9;
        @XmlElement(name = "COMPMIS10")
        protected String compmis10;
        @XmlElement(name = "COSTCOD1")
        protected String costcod1;
        @XmlElement(name = "COSTCOD2")
        protected String costcod2;
        @XmlElement(name = "COSTCOD3")
        protected String costcod3;
        @XmlElement(name = "COSTCOD4")
        protected String costcod4;
        @XmlElement(name = "COSTCOD5")
        protected String costcod5;
        @XmlElement(name = "CUST")
        protected String cust;
        @XmlElement(name = "FUNDMIS1")
        protected String fundmis1;
        @XmlElement(name = "FUNDMIS2")
        protected String fundmis2;
        @XmlElement(name = "FUNDMIS3")
        protected String fundmis3;
        @XmlElement(name = "FUNDMIS4")
        protected String fundmis4;
        @XmlElement(name = "FUNDMIS5")
        protected String fundmis5;
        @XmlElement(name = "FUNDMIS6")
        protected String fundmis6;
        @XmlElement(name = "FUNDMIS7")
        protected String fundmis7;
        @XmlElement(name = "FUNDMIS8")
        protected String fundmis8;
        @XmlElement(name = "FUNDMIS9")
        protected String fundmis9;
        @XmlElement(name = "FUNDMIS10")
        protected String fundmis10;

        /**
         * Gets the value of the rtflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRTFLAG() {
            return rtflag;
        }

        /**
         * Sets the value of the rtflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRTFLAG(String value) {
            this.rtflag = value;
        }

        /**
         * Gets the value of the poolcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPOOLCD() {
            return poolcd;
        }

        /**
         * Sets the value of the poolcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPOOLCD(String value) {
            this.poolcd = value;
        }

        /**
         * Gets the value of the procflg property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROCFLG() {
            return procflg;
        }

        /**
         * Sets the value of the procflg property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROCFLG(String value) {
            this.procflg = value;
        }

        /**
         * Gets the value of the refrt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREFRT() {
            return refrt;
        }

        /**
         * Sets the value of the refrt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREFRT(BigDecimal value) {
            this.refrt = value;
        }

        /**
         * Gets the value of the refrttype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREFRTTYPE() {
            return refrttype;
        }

        /**
         * Sets the value of the refrttype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREFRTTYPE(String value) {
            this.refrttype = value;
        }

        /**
         * Gets the value of the calcmeth property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCALCMETH() {
            return calcmeth;
        }

        /**
         * Sets the value of the calcmeth property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCALCMETH(String value) {
            this.calcmeth = value;
        }

        /**
         * Gets the value of the ccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCY() {
            return ccy;
        }

        /**
         * Sets the value of the ccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCY(String value) {
            this.ccy = value;
        }

        /**
         * Gets the value of the refrtcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREFRTCD() {
            return refrtcd;
        }

        /**
         * Sets the value of the refrtcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREFRTCD(String value) {
            this.refrtcd = value;
        }

        /**
         * Gets the value of the refrtsprd property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREFRTSPRD() {
            return refrtsprd;
        }

        /**
         * Sets the value of the refrtsprd property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREFRTSPRD(BigDecimal value) {
            this.refrtsprd = value;
        }

        /**
         * Gets the value of the relacc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRELACC() {
            return relacc;
        }

        /**
         * Sets the value of the relacc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRELACC(String value) {
            this.relacc = value;
        }

        /**
         * Gets the value of the relref property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRELREF() {
            return relref;
        }

        /**
         * Sets the value of the relref property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRELREF(String value) {
            this.relref = value;
        }

        /**
         * Gets the value of the misgrp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMISGRP() {
            return misgrp;
        }

        /**
         * Sets the value of the misgrp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMISGRP(String value) {
            this.misgrp = value;
        }

        /**
         * Gets the value of the misgrptxn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMISGRPTXN() {
            return misgrptxn;
        }

        /**
         * Sets the value of the misgrptxn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMISGRPTXN(String value) {
            this.misgrptxn = value;
        }

        /**
         * Gets the value of the mishd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMISHD() {
            return mishd;
        }

        /**
         * Sets the value of the mishd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMISHD(String value) {
            this.mishd = value;
        }

        /**
         * Gets the value of the misgrpcomp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMISGRPCOMP() {
            return misgrpcomp;
        }

        /**
         * Sets the value of the misgrpcomp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMISGRPCOMP(String value) {
            this.misgrpcomp = value;
        }

        /**
         * Gets the value of the txnmis1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS1() {
            return txnmis1;
        }

        /**
         * Sets the value of the txnmis1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS1(String value) {
            this.txnmis1 = value;
        }

        /**
         * Gets the value of the txnmis2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS2() {
            return txnmis2;
        }

        /**
         * Sets the value of the txnmis2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS2(String value) {
            this.txnmis2 = value;
        }

        /**
         * Gets the value of the txnmis3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS3() {
            return txnmis3;
        }

        /**
         * Sets the value of the txnmis3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS3(String value) {
            this.txnmis3 = value;
        }

        /**
         * Gets the value of the txnmis4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS4() {
            return txnmis4;
        }

        /**
         * Sets the value of the txnmis4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS4(String value) {
            this.txnmis4 = value;
        }

        /**
         * Gets the value of the txnmis5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS5() {
            return txnmis5;
        }

        /**
         * Sets the value of the txnmis5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS5(String value) {
            this.txnmis5 = value;
        }

        /**
         * Gets the value of the txnmis6 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS6() {
            return txnmis6;
        }

        /**
         * Sets the value of the txnmis6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS6(String value) {
            this.txnmis6 = value;
        }

        /**
         * Gets the value of the txnmis7 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS7() {
            return txnmis7;
        }

        /**
         * Sets the value of the txnmis7 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS7(String value) {
            this.txnmis7 = value;
        }

        /**
         * Gets the value of the txnmis8 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS8() {
            return txnmis8;
        }

        /**
         * Sets the value of the txnmis8 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS8(String value) {
            this.txnmis8 = value;
        }

        /**
         * Gets the value of the txnmis9 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS9() {
            return txnmis9;
        }

        /**
         * Sets the value of the txnmis9 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS9(String value) {
            this.txnmis9 = value;
        }

        /**
         * Gets the value of the txnmis10 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS10() {
            return txnmis10;
        }

        /**
         * Sets the value of the txnmis10 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS10(String value) {
            this.txnmis10 = value;
        }

        /**
         * Gets the value of the untype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUNTYPE() {
            return untype;
        }

        /**
         * Sets the value of the untype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUNTYPE(String value) {
            this.untype = value;
        }

        /**
         * Gets the value of the compmis1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS1() {
            return compmis1;
        }

        /**
         * Sets the value of the compmis1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS1(String value) {
            this.compmis1 = value;
        }

        /**
         * Gets the value of the compmis2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS2() {
            return compmis2;
        }

        /**
         * Sets the value of the compmis2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS2(String value) {
            this.compmis2 = value;
        }

        /**
         * Gets the value of the compmis3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS3() {
            return compmis3;
        }

        /**
         * Sets the value of the compmis3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS3(String value) {
            this.compmis3 = value;
        }

        /**
         * Gets the value of the compmis4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS4() {
            return compmis4;
        }

        /**
         * Sets the value of the compmis4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS4(String value) {
            this.compmis4 = value;
        }

        /**
         * Gets the value of the compmis5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS5() {
            return compmis5;
        }

        /**
         * Sets the value of the compmis5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS5(String value) {
            this.compmis5 = value;
        }

        /**
         * Gets the value of the compmis6 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS6() {
            return compmis6;
        }

        /**
         * Sets the value of the compmis6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS6(String value) {
            this.compmis6 = value;
        }

        /**
         * Gets the value of the compmis7 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS7() {
            return compmis7;
        }

        /**
         * Sets the value of the compmis7 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS7(String value) {
            this.compmis7 = value;
        }

        /**
         * Gets the value of the compmis8 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS8() {
            return compmis8;
        }

        /**
         * Sets the value of the compmis8 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS8(String value) {
            this.compmis8 = value;
        }

        /**
         * Gets the value of the compmis9 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS9() {
            return compmis9;
        }

        /**
         * Sets the value of the compmis9 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS9(String value) {
            this.compmis9 = value;
        }

        /**
         * Gets the value of the compmis10 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS10() {
            return compmis10;
        }

        /**
         * Sets the value of the compmis10 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS10(String value) {
            this.compmis10 = value;
        }

        /**
         * Gets the value of the costcod1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOSTCOD1() {
            return costcod1;
        }

        /**
         * Sets the value of the costcod1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOSTCOD1(String value) {
            this.costcod1 = value;
        }

        /**
         * Gets the value of the costcod2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOSTCOD2() {
            return costcod2;
        }

        /**
         * Sets the value of the costcod2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOSTCOD2(String value) {
            this.costcod2 = value;
        }

        /**
         * Gets the value of the costcod3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOSTCOD3() {
            return costcod3;
        }

        /**
         * Sets the value of the costcod3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOSTCOD3(String value) {
            this.costcod3 = value;
        }

        /**
         * Gets the value of the costcod4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOSTCOD4() {
            return costcod4;
        }

        /**
         * Sets the value of the costcod4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOSTCOD4(String value) {
            this.costcod4 = value;
        }

        /**
         * Gets the value of the costcod5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOSTCOD5() {
            return costcod5;
        }

        /**
         * Sets the value of the costcod5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOSTCOD5(String value) {
            this.costcod5 = value;
        }

        /**
         * Gets the value of the cust property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUST() {
            return cust;
        }

        /**
         * Sets the value of the cust property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUST(String value) {
            this.cust = value;
        }

        /**
         * Gets the value of the fundmis1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS1() {
            return fundmis1;
        }

        /**
         * Sets the value of the fundmis1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS1(String value) {
            this.fundmis1 = value;
        }

        /**
         * Gets the value of the fundmis2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS2() {
            return fundmis2;
        }

        /**
         * Sets the value of the fundmis2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS2(String value) {
            this.fundmis2 = value;
        }

        /**
         * Gets the value of the fundmis3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS3() {
            return fundmis3;
        }

        /**
         * Sets the value of the fundmis3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS3(String value) {
            this.fundmis3 = value;
        }

        /**
         * Gets the value of the fundmis4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS4() {
            return fundmis4;
        }

        /**
         * Sets the value of the fundmis4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS4(String value) {
            this.fundmis4 = value;
        }

        /**
         * Gets the value of the fundmis5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS5() {
            return fundmis5;
        }

        /**
         * Sets the value of the fundmis5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS5(String value) {
            this.fundmis5 = value;
        }

        /**
         * Gets the value of the fundmis6 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS6() {
            return fundmis6;
        }

        /**
         * Sets the value of the fundmis6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS6(String value) {
            this.fundmis6 = value;
        }

        /**
         * Gets the value of the fundmis7 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS7() {
            return fundmis7;
        }

        /**
         * Sets the value of the fundmis7 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS7(String value) {
            this.fundmis7 = value;
        }

        /**
         * Gets the value of the fundmis8 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS8() {
            return fundmis8;
        }

        /**
         * Sets the value of the fundmis8 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS8(String value) {
            this.fundmis8 = value;
        }

        /**
         * Gets the value of the fundmis9 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS9() {
            return fundmis9;
        }

        /**
         * Sets the value of the fundmis9 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS9(String value) {
            this.fundmis9 = value;
        }

        /**
         * Gets the value of the fundmis10 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS10() {
            return fundmis10;
        }

        /**
         * Sets the value of the fundmis10 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS10(String value) {
            this.fundmis10 = value;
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
     *         &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "custid",
        "custname",
        "resp",
        "liabpercnt",
        "liabamt",
        "effdt"
    })
    public static class OTHAPPLCNT {

        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "RESP")
        protected String resp;
        @XmlElement(name = "LIABPERCNT")
        protected BigDecimal liabpercnt;
        @XmlElement(name = "LIABAMT")
        protected BigDecimal liabamt;
        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;

        /**
         * Gets the value of the custid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTID() {
            return custid;
        }

        /**
         * Sets the value of the custid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTID(String value) {
            this.custid = value;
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
         * Gets the value of the resp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRESP() {
            return resp;
        }

        /**
         * Sets the value of the resp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRESP(String value) {
            this.resp = value;
        }

        /**
         * Gets the value of the liabpercnt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIABPERCNT() {
            return liabpercnt;
        }

        /**
         * Sets the value of the liabpercnt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIABPERCNT(BigDecimal value) {
            this.liabpercnt = value;
        }

        /**
         * Gets the value of the liabamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIABAMT() {
            return liabamt;
        }

        /**
         * Sets the value of the liabamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIABAMT(BigDecimal value) {
            this.liabamt = value;
        }

        /**
         * Gets the value of the effdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDT() {
            return effdt;
        }

        /**
         * Sets the value of the effdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDT(XMLGregorianCalendar value) {
            this.effdt = value;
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
     *         &lt;element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "prtyp",
        "prid",
        "benefcif",
        "priority"
    })
    public static class PROMOTIONS {

        @XmlElement(name = "PRTYP")
        protected String prtyp;
        @XmlElement(name = "PRID")
        protected String prid;
        @XmlElement(name = "BENEFCIF")
        protected String benefcif;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;

        /**
         * Gets the value of the prtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTYP() {
            return prtyp;
        }

        /**
         * Sets the value of the prtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTYP(String value) {
            this.prtyp = value;
        }

        /**
         * Gets the value of the prid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRID() {
            return prid;
        }

        /**
         * Sets the value of the prid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRID(String value) {
            this.prid = value;
        }

        /**
         * Gets the value of the benefcif property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFCIF() {
            return benefcif;
        }

        /**
         * Sets the value of the benefcif property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFCIF(String value) {
            this.benefcif = value;
        }

        /**
         * Gets the value of the priority property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPRIORITY() {
            return priority;
        }

        /**
         * Sets the value of the priority property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPRIORITY(BigDecimal value) {
            this.priority = value;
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
     *         &lt;element name="PNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="POWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="OMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="LMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "pname",
        "ptype",
        "paddress1",
        "paddress2",
        "paddress3",
        "paddress4",
        "country",
        "powner",
        "page",
        "pvalue",
        "omargin",
        "lmargin",
        "vccy"
    })
    public static class PROPERTY {

        @XmlElement(name = "PNAME")
        protected String pname;
        @XmlElement(name = "PTYPE")
        protected String ptype;
        @XmlElement(name = "PADDRESS1")
        protected String paddress1;
        @XmlElement(name = "PADDRESS2")
        protected String paddress2;
        @XmlElement(name = "PADDRESS3")
        protected String paddress3;
        @XmlElement(name = "PADDRESS4")
        protected String paddress4;
        @XmlElement(name = "COUNTRY")
        protected String country;
        @XmlElement(name = "POWNER")
        protected String powner;
        @XmlElement(name = "PAGE")
        protected BigDecimal page;
        @XmlElement(name = "PVALUE")
        protected BigDecimal pvalue;
        @XmlElement(name = "OMARGIN")
        protected BigDecimal omargin;
        @XmlElement(name = "LMARGIN")
        protected BigDecimal lmargin;
        @XmlElement(name = "VCCY")
        protected String vccy;

        /**
         * Gets the value of the pname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPNAME() {
            return pname;
        }

        /**
         * Sets the value of the pname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPNAME(String value) {
            this.pname = value;
        }

        /**
         * Gets the value of the ptype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPTYPE() {
            return ptype;
        }

        /**
         * Sets the value of the ptype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPTYPE(String value) {
            this.ptype = value;
        }

        /**
         * Gets the value of the paddress1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPADDRESS1() {
            return paddress1;
        }

        /**
         * Sets the value of the paddress1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPADDRESS1(String value) {
            this.paddress1 = value;
        }

        /**
         * Gets the value of the paddress2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPADDRESS2() {
            return paddress2;
        }

        /**
         * Sets the value of the paddress2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPADDRESS2(String value) {
            this.paddress2 = value;
        }

        /**
         * Gets the value of the paddress3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPADDRESS3() {
            return paddress3;
        }

        /**
         * Sets the value of the paddress3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPADDRESS3(String value) {
            this.paddress3 = value;
        }

        /**
         * Gets the value of the paddress4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPADDRESS4() {
            return paddress4;
        }

        /**
         * Sets the value of the paddress4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPADDRESS4(String value) {
            this.paddress4 = value;
        }

        /**
         * Gets the value of the country property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRY() {
            return country;
        }

        /**
         * Sets the value of the country property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRY(String value) {
            this.country = value;
        }

        /**
         * Gets the value of the powner property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPOWNER() {
            return powner;
        }

        /**
         * Sets the value of the powner property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPOWNER(String value) {
            this.powner = value;
        }

        /**
         * Gets the value of the page property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPAGE() {
            return page;
        }

        /**
         * Sets the value of the page property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPAGE(BigDecimal value) {
            this.page = value;
        }

        /**
         * Gets the value of the pvalue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPVALUE() {
            return pvalue;
        }

        /**
         * Sets the value of the pvalue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPVALUE(BigDecimal value) {
            this.pvalue = value;
        }

        /**
         * Gets the value of the omargin property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOMARGIN() {
            return omargin;
        }

        /**
         * Sets the value of the omargin property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOMARGIN(BigDecimal value) {
            this.omargin = value;
        }

        /**
         * Gets the value of the lmargin property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLMARGIN() {
            return lmargin;
        }

        /**
         * Sets the value of the lmargin property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLMARGIN(BigDecimal value) {
            this.lmargin = value;
        }

        /**
         * Gets the value of the vccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVCCY() {
            return vccy;
        }

        /**
         * Sets the value of the vccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVCCY(String value) {
            this.vccy = value;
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
     *         &lt;element name="REMARK1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMARK2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMARK3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMARK4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMARK5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMARK6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMARK7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMARK8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMARK9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMARK10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "remark1",
        "remark2",
        "remark3",
        "remark4",
        "remark5",
        "remark6",
        "remark7",
        "remark8",
        "remark9",
        "remark10",
        "esn"
    })
    public static class REMARK {

        @XmlElement(name = "REMARK1")
        protected String remark1;
        @XmlElement(name = "REMARK2")
        protected String remark2;
        @XmlElement(name = "REMARK3")
        protected String remark3;
        @XmlElement(name = "REMARK4")
        protected String remark4;
        @XmlElement(name = "REMARK5")
        protected String remark5;
        @XmlElement(name = "REMARK6")
        protected String remark6;
        @XmlElement(name = "REMARK7")
        protected String remark7;
        @XmlElement(name = "REMARK8")
        protected String remark8;
        @XmlElement(name = "REMARK9")
        protected String remark9;
        @XmlElement(name = "REMARK10")
        protected String remark10;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;

        /**
         * Gets the value of the remark1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK1() {
            return remark1;
        }

        /**
         * Sets the value of the remark1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK1(String value) {
            this.remark1 = value;
        }

        /**
         * Gets the value of the remark2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK2() {
            return remark2;
        }

        /**
         * Sets the value of the remark2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK2(String value) {
            this.remark2 = value;
        }

        /**
         * Gets the value of the remark3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK3() {
            return remark3;
        }

        /**
         * Sets the value of the remark3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK3(String value) {
            this.remark3 = value;
        }

        /**
         * Gets the value of the remark4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK4() {
            return remark4;
        }

        /**
         * Sets the value of the remark4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK4(String value) {
            this.remark4 = value;
        }

        /**
         * Gets the value of the remark5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK5() {
            return remark5;
        }

        /**
         * Sets the value of the remark5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK5(String value) {
            this.remark5 = value;
        }

        /**
         * Gets the value of the remark6 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK6() {
            return remark6;
        }

        /**
         * Sets the value of the remark6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK6(String value) {
            this.remark6 = value;
        }

        /**
         * Gets the value of the remark7 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK7() {
            return remark7;
        }

        /**
         * Sets the value of the remark7 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK7(String value) {
            this.remark7 = value;
        }

        /**
         * Gets the value of the remark8 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK8() {
            return remark8;
        }

        /**
         * Sets the value of the remark8 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK8(String value) {
            this.remark8 = value;
        }

        /**
         * Gets the value of the remark9 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK9() {
            return remark9;
        }

        /**
         * Sets the value of the remark9 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK9(String value) {
            this.remark9 = value;
        }

        /**
         * Gets the value of the remark10 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK10() {
            return remark10;
        }

        /**
         * Sets the value of the remark10 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK10(String value) {
            this.remark10 = value;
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
     *         &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "compname"
    })
    public static class ROLLCOMP {

        @XmlElement(name = "COMPNAME")
        protected String compname;

        /**
         * Gets the value of the compname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNAME() {
            return compname;
        }

        /**
         * Sets the value of the compname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNAME(String value) {
            this.compname = value;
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
     *         &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMOUNT_TAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VERSION_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TAG_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACC_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CCY_RESTRICTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SETTLEMENT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PAY_RECEIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYMENT_BY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TRANSFER_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTRUMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTRUMENT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHANGE_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHANGE_RATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PARTY_INFO_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COVER_REQUIRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="NETTING_INDICATOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="EX_RATE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ERI_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ERI_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="RATE_CODE_PREFERRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SEND_MESG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MIN_EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="INTERPAY_GENERATED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLEARING_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GENERATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="IBAN_AC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ISSUING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYABLE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRINTED_STATIONARY_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROUTING_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS_TYPE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS_TYPE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS_TYPE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS_TYPE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS_TYPE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS_TYPE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OTHER_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="NETTING_ACROSS_MODULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="NETTING_REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COVER_BY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXT_PROD_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXT_STATION_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXT_SOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXT_CPTY_AC_PREFIX" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXT_PARTY_BIC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXT_PARTY_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXT_PARTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REQD_103" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REQD_103P" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AGREEMENT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="POST_ACCOUNTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="XREF_PC_CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXT_PARTY_CLG_NTWK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CUST_SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EXTERNAL_EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="SPREAD_DEFN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RTGS_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BANKING_PRIORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RTGS_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DSBR_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *         &lt;element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAIN_MSG_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COVER_MSG_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "eventseqno",
        "amounttag",
        "versionflag",
        "tagccy",
        "accbranch",
        "account",
        "accccy",
        "ccyrestriction",
        "exrate",
        "valuedate",
        "settlementamt",
        "payreceive",
        "paymentby",
        "transfertype",
        "instrumenttype",
        "instrumentno",
        "changeac",
        "changerate",
        "partyinfoallowed",
        "coverrequired",
        "nettingindicator",
        "chargesdetails",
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
        "intermediary1",
        "intermediary2",
        "intermediary3",
        "intermediary4",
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
        "exrateflag",
        "ericcy",
        "eriamount",
        "ratecodepreferred",
        "accwithinstn5",
        "benefinstitution5",
        "intermediary5",
        "intreiminst5",
        "orderingcustomer5",
        "orderinginstitution5",
        "rcvrcorresp5",
        "ultbeneficiary5",
        "sendmesg",
        "mineventseqno",
        "interpaygenerated",
        "benefinst1FORCOVER",
        "benefinst2FORCOVER",
        "benefinst3FORCOVER",
        "benefinst4FORCOVER",
        "benefinst5FORCOVER",
        "clearingnetwork",
        "generationdate",
        "ibanacno",
        "issuingbank",
        "payablebranch",
        "printedstationaryno",
        "routingno",
        "otherdetails5",
        "otherdetails6",
        "otherdetailstype1",
        "otherdetailstype2",
        "otherdetailstype3",
        "otherdetailstype4",
        "otherdetailstype5",
        "otherdetailstype6",
        "status",
        "otherdetails1",
        "otherdetails2",
        "otherdetails3",
        "otherdetails4",
        "nettingacrossmodules",
        "nettingreferenceno",
        "coverby",
        "extprodcategory",
        "extstationid",
        "extsource",
        "extcptyacprefix",
        "extpartybic",
        "extpartyaccount",
        "extpartyname",
        "reqd103",
        "reqd103P",
        "agreementid",
        "postaccounting",
        "xrefpccontractrefno",
        "extpartyclgntwk",
        "custspread",
        "externalexrate",
        "spreaddefn",
        "rtgspayment",
        "bankingpriority",
        "rtgsnetwork",
        "dsbrduedate",
        "splitseqno",
        "netdebits",
        "mainmsgref",
        "covermsgref"
    })
    public static class SETTLDETAILS {

        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "AMOUNT_TAG")
        protected String amounttag;
        @XmlElement(name = "VERSION_FLAG")
        protected String versionflag;
        @XmlElement(name = "TAG_CCY")
        protected String tagccy;
        @XmlElement(name = "ACC_BRANCH")
        protected String accbranch;
        @XmlElement(name = "ACCOUNT")
        protected String account;
        @XmlElement(name = "ACC_CCY")
        protected String accccy;
        @XmlElement(name = "CCY_RESTRICTION")
        protected String ccyrestriction;
        @XmlElement(name = "EX_RATE")
        protected BigDecimal exrate;
        @XmlElement(name = "VALUE_DATE")
        protected String valuedate;
        @XmlElement(name = "SETTLEMENT_AMT")
        protected BigDecimal settlementamt;
        @XmlElement(name = "PAY_RECEIVE")
        protected String payreceive;
        @XmlElement(name = "PAYMENT_BY")
        protected String paymentby;
        @XmlElement(name = "TRANSFER_TYPE")
        protected String transfertype;
        @XmlElement(name = "INSTRUMENT_TYPE")
        protected String instrumenttype;
        @XmlElement(name = "INSTRUMENT_NO")
        protected String instrumentno;
        @XmlElement(name = "CHANGE_AC")
        protected String changeac;
        @XmlElement(name = "CHANGE_RATE")
        protected String changerate;
        @XmlElement(name = "PARTY_INFO_ALLOWED")
        protected String partyinfoallowed;
        @XmlElement(name = "COVER_REQUIRED")
        protected String coverrequired;
        @XmlElement(name = "NETTING_INDICATOR")
        protected String nettingindicator;
        @XmlElement(name = "CHARGES_DETAILS")
        protected String chargesdetails;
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
        @XmlElement(name = "INTERMEDIARY1")
        protected String intermediary1;
        @XmlElement(name = "INTERMEDIARY2")
        protected String intermediary2;
        @XmlElement(name = "INTERMEDIARY3")
        protected String intermediary3;
        @XmlElement(name = "INTERMEDIARY4")
        protected String intermediary4;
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
        @XmlElement(name = "EX_RATE_FLAG")
        protected String exrateflag;
        @XmlElement(name = "ERI_CCY")
        protected String ericcy;
        @XmlElement(name = "ERI_AMOUNT")
        protected BigDecimal eriamount;
        @XmlElement(name = "RATE_CODE_PREFERRED")
        protected String ratecodepreferred;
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
        @XmlElement(name = "SEND_MESG")
        protected String sendmesg;
        @XmlElement(name = "MIN_EVENT_SEQ_NO")
        protected BigDecimal mineventseqno;
        @XmlElement(name = "INTERPAY_GENERATED")
        protected String interpaygenerated;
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
        @XmlElement(name = "CLEARING_NETWORK")
        protected String clearingnetwork;
        @XmlElement(name = "GENERATION_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar generationdate;
        @XmlElement(name = "IBAN_AC_NO")
        protected String ibanacno;
        @XmlElement(name = "ISSUING_BANK")
        protected String issuingbank;
        @XmlElement(name = "PAYABLE_BRANCH")
        protected String payablebranch;
        @XmlElement(name = "PRINTED_STATIONARY_NO")
        protected String printedstationaryno;
        @XmlElement(name = "ROUTING_NO")
        protected String routingno;
        @XmlElement(name = "OTHER_DETAILS5")
        protected String otherdetails5;
        @XmlElement(name = "OTHER_DETAILS6")
        protected String otherdetails6;
        @XmlElement(name = "OTHER_DETAILS_TYPE1")
        protected String otherdetailstype1;
        @XmlElement(name = "OTHER_DETAILS_TYPE2")
        protected String otherdetailstype2;
        @XmlElement(name = "OTHER_DETAILS_TYPE3")
        protected String otherdetailstype3;
        @XmlElement(name = "OTHER_DETAILS_TYPE4")
        protected String otherdetailstype4;
        @XmlElement(name = "OTHER_DETAILS_TYPE5")
        protected String otherdetailstype5;
        @XmlElement(name = "OTHER_DETAILS_TYPE6")
        protected String otherdetailstype6;
        @XmlElement(name = "STATUS")
        protected String status;
        @XmlElement(name = "OTHER_DETAILS1")
        protected String otherdetails1;
        @XmlElement(name = "OTHER_DETAILS2")
        protected String otherdetails2;
        @XmlElement(name = "OTHER_DETAILS3")
        protected String otherdetails3;
        @XmlElement(name = "OTHER_DETAILS4")
        protected String otherdetails4;
        @XmlElement(name = "NETTING_ACROSS_MODULES")
        protected String nettingacrossmodules;
        @XmlElement(name = "NETTING_REFERENCE_NO")
        protected String nettingreferenceno;
        @XmlElement(name = "COVER_BY")
        protected String coverby;
        @XmlElement(name = "EXT_PROD_CATEGORY")
        protected String extprodcategory;
        @XmlElement(name = "EXT_STATION_ID")
        protected String extstationid;
        @XmlElement(name = "EXT_SOURCE")
        protected String extsource;
        @XmlElement(name = "EXT_CPTY_AC_PREFIX")
        protected String extcptyacprefix;
        @XmlElement(name = "EXT_PARTY_BIC")
        protected String extpartybic;
        @XmlElement(name = "EXT_PARTY_ACCOUNT")
        protected String extpartyaccount;
        @XmlElement(name = "EXT_PARTY_NAME")
        protected String extpartyname;
        @XmlElement(name = "REQD_103")
        protected String reqd103;
        @XmlElement(name = "REQD_103P")
        protected String reqd103P;
        @XmlElement(name = "AGREEMENT_ID")
        protected String agreementid;
        @XmlElement(name = "POST_ACCOUNTING")
        protected String postaccounting;
        @XmlElement(name = "XREF_PC_CONTRACT_REF_NO")
        protected String xrefpccontractrefno;
        @XmlElement(name = "EXT_PARTY_CLG_NTWK")
        protected String extpartyclgntwk;
        @XmlElement(name = "CUST_SPREAD")
        protected BigDecimal custspread;
        @XmlElement(name = "EXTERNAL_EX_RATE")
        protected BigDecimal externalexrate;
        @XmlElement(name = "SPREAD_DEFN")
        protected String spreaddefn;
        @XmlElement(name = "RTGS_PAYMENT")
        protected String rtgspayment;
        @XmlElement(name = "BANKING_PRIORITY")
        protected String bankingpriority;
        @XmlElement(name = "RTGS_NETWORK")
        protected String rtgsnetwork;
        @XmlElement(name = "DSBR_DUE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar dsbrduedate;
        @XmlElement(name = "SPLIT_SEQ_NO", required = true)
        protected BigInteger splitseqno;
        @XmlElement(name = "NET_DEBITS")
        protected String netdebits;
        @XmlElement(name = "MAIN_MSG_REF")
        protected String mainmsgref;
        @XmlElement(name = "COVER_MSG_REF")
        protected String covermsgref;

        /**
         * Gets the value of the eventseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVENTSEQNO() {
            return eventseqno;
        }

        /**
         * Sets the value of the eventseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVENTSEQNO(BigDecimal value) {
            this.eventseqno = value;
        }

        /**
         * Gets the value of the amounttag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMOUNTTAG() {
            return amounttag;
        }

        /**
         * Sets the value of the amounttag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMOUNTTAG(String value) {
            this.amounttag = value;
        }

        /**
         * Gets the value of the versionflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVERSIONFLAG() {
            return versionflag;
        }

        /**
         * Sets the value of the versionflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVERSIONFLAG(String value) {
            this.versionflag = value;
        }

        /**
         * Gets the value of the tagccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTAGCCY() {
            return tagccy;
        }

        /**
         * Sets the value of the tagccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTAGCCY(String value) {
            this.tagccy = value;
        }

        /**
         * Gets the value of the accbranch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCBRANCH() {
            return accbranch;
        }

        /**
         * Sets the value of the accbranch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCBRANCH(String value) {
            this.accbranch = value;
        }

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
         * Gets the value of the accccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCCCY() {
            return accccy;
        }

        /**
         * Sets the value of the accccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCCCY(String value) {
            this.accccy = value;
        }

        /**
         * Gets the value of the ccyrestriction property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCYRESTRICTION() {
            return ccyrestriction;
        }

        /**
         * Sets the value of the ccyrestriction property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCYRESTRICTION(String value) {
            this.ccyrestriction = value;
        }

        /**
         * Gets the value of the exrate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXRATE() {
            return exrate;
        }

        /**
         * Sets the value of the exrate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXRATE(BigDecimal value) {
            this.exrate = value;
        }

        /**
         * Gets the value of the valuedate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALUEDATE() {
            return valuedate;
        }

        /**
         * Sets the value of the valuedate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALUEDATE(String value) {
            this.valuedate = value;
        }

        /**
         * Gets the value of the settlementamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEMENTAMT() {
            return settlementamt;
        }

        /**
         * Sets the value of the settlementamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEMENTAMT(BigDecimal value) {
            this.settlementamt = value;
        }

        /**
         * Gets the value of the payreceive property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYRECEIVE() {
            return payreceive;
        }

        /**
         * Sets the value of the payreceive property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYRECEIVE(String value) {
            this.payreceive = value;
        }

        /**
         * Gets the value of the paymentby property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTBY() {
            return paymentby;
        }

        /**
         * Sets the value of the paymentby property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTBY(String value) {
            this.paymentby = value;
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
         * Gets the value of the instrumenttype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUMENTTYPE() {
            return instrumenttype;
        }

        /**
         * Sets the value of the instrumenttype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUMENTTYPE(String value) {
            this.instrumenttype = value;
        }

        /**
         * Gets the value of the instrumentno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUMENTNO() {
            return instrumentno;
        }

        /**
         * Sets the value of the instrumentno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUMENTNO(String value) {
            this.instrumentno = value;
        }

        /**
         * Gets the value of the changeac property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHANGEAC() {
            return changeac;
        }

        /**
         * Sets the value of the changeac property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHANGEAC(String value) {
            this.changeac = value;
        }

        /**
         * Gets the value of the changerate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHANGERATE() {
            return changerate;
        }

        /**
         * Sets the value of the changerate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHANGERATE(String value) {
            this.changerate = value;
        }

        /**
         * Gets the value of the partyinfoallowed property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYINFOALLOWED() {
            return partyinfoallowed;
        }

        /**
         * Sets the value of the partyinfoallowed property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYINFOALLOWED(String value) {
            this.partyinfoallowed = value;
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
         * Gets the value of the nettingindicator property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNETTINGINDICATOR() {
            return nettingindicator;
        }

        /**
         * Sets the value of the nettingindicator property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNETTINGINDICATOR(String value) {
            this.nettingindicator = value;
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
         * Gets the value of the exrateflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXRATEFLAG() {
            return exrateflag;
        }

        /**
         * Sets the value of the exrateflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXRATEFLAG(String value) {
            this.exrateflag = value;
        }

        /**
         * Gets the value of the ericcy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getERICCY() {
            return ericcy;
        }

        /**
         * Sets the value of the ericcy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setERICCY(String value) {
            this.ericcy = value;
        }

        /**
         * Gets the value of the eriamount property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getERIAMOUNT() {
            return eriamount;
        }

        /**
         * Sets the value of the eriamount property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setERIAMOUNT(BigDecimal value) {
            this.eriamount = value;
        }

        /**
         * Gets the value of the ratecodepreferred property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATECODEPREFERRED() {
            return ratecodepreferred;
        }

        /**
         * Sets the value of the ratecodepreferred property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATECODEPREFERRED(String value) {
            this.ratecodepreferred = value;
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
         * Gets the value of the sendmesg property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSENDMESG() {
            return sendmesg;
        }

        /**
         * Sets the value of the sendmesg property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSENDMESG(String value) {
            this.sendmesg = value;
        }

        /**
         * Gets the value of the mineventseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMINEVENTSEQNO() {
            return mineventseqno;
        }

        /**
         * Sets the value of the mineventseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMINEVENTSEQNO(BigDecimal value) {
            this.mineventseqno = value;
        }

        /**
         * Gets the value of the interpaygenerated property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERPAYGENERATED() {
            return interpaygenerated;
        }

        /**
         * Sets the value of the interpaygenerated property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERPAYGENERATED(String value) {
            this.interpaygenerated = value;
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
         * Gets the value of the clearingnetwork property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLEARINGNETWORK() {
            return clearingnetwork;
        }

        /**
         * Sets the value of the clearingnetwork property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLEARINGNETWORK(String value) {
            this.clearingnetwork = value;
        }

        /**
         * Gets the value of the generationdate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getGENERATIONDATE() {
            return generationdate;
        }

        /**
         * Sets the value of the generationdate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setGENERATIONDATE(XMLGregorianCalendar value) {
            this.generationdate = value;
        }

        /**
         * Gets the value of the ibanacno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIBANACNO() {
            return ibanacno;
        }

        /**
         * Sets the value of the ibanacno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIBANACNO(String value) {
            this.ibanacno = value;
        }

        /**
         * Gets the value of the issuingbank property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISSUINGBANK() {
            return issuingbank;
        }

        /**
         * Sets the value of the issuingbank property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISSUINGBANK(String value) {
            this.issuingbank = value;
        }

        /**
         * Gets the value of the payablebranch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYABLEBRANCH() {
            return payablebranch;
        }

        /**
         * Sets the value of the payablebranch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYABLEBRANCH(String value) {
            this.payablebranch = value;
        }

        /**
         * Gets the value of the printedstationaryno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRINTEDSTATIONARYNO() {
            return printedstationaryno;
        }

        /**
         * Sets the value of the printedstationaryno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRINTEDSTATIONARYNO(String value) {
            this.printedstationaryno = value;
        }

        /**
         * Gets the value of the routingno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNO() {
            return routingno;
        }

        /**
         * Sets the value of the routingno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNO(String value) {
            this.routingno = value;
        }

        /**
         * Gets the value of the otherdetails5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS5() {
            return otherdetails5;
        }

        /**
         * Sets the value of the otherdetails5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS5(String value) {
            this.otherdetails5 = value;
        }

        /**
         * Gets the value of the otherdetails6 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS6() {
            return otherdetails6;
        }

        /**
         * Sets the value of the otherdetails6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS6(String value) {
            this.otherdetails6 = value;
        }

        /**
         * Gets the value of the otherdetailstype1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE1() {
            return otherdetailstype1;
        }

        /**
         * Sets the value of the otherdetailstype1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE1(String value) {
            this.otherdetailstype1 = value;
        }

        /**
         * Gets the value of the otherdetailstype2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE2() {
            return otherdetailstype2;
        }

        /**
         * Sets the value of the otherdetailstype2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE2(String value) {
            this.otherdetailstype2 = value;
        }

        /**
         * Gets the value of the otherdetailstype3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE3() {
            return otherdetailstype3;
        }

        /**
         * Sets the value of the otherdetailstype3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE3(String value) {
            this.otherdetailstype3 = value;
        }

        /**
         * Gets the value of the otherdetailstype4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE4() {
            return otherdetailstype4;
        }

        /**
         * Sets the value of the otherdetailstype4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE4(String value) {
            this.otherdetailstype4 = value;
        }

        /**
         * Gets the value of the otherdetailstype5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE5() {
            return otherdetailstype5;
        }

        /**
         * Sets the value of the otherdetailstype5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE5(String value) {
            this.otherdetailstype5 = value;
        }

        /**
         * Gets the value of the otherdetailstype6 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE6() {
            return otherdetailstype6;
        }

        /**
         * Sets the value of the otherdetailstype6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE6(String value) {
            this.otherdetailstype6 = value;
        }

        /**
         * Gets the value of the status property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATUS() {
            return status;
        }

        /**
         * Sets the value of the status property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATUS(String value) {
            this.status = value;
        }

        /**
         * Gets the value of the otherdetails1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS1() {
            return otherdetails1;
        }

        /**
         * Sets the value of the otherdetails1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS1(String value) {
            this.otherdetails1 = value;
        }

        /**
         * Gets the value of the otherdetails2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS2() {
            return otherdetails2;
        }

        /**
         * Sets the value of the otherdetails2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS2(String value) {
            this.otherdetails2 = value;
        }

        /**
         * Gets the value of the otherdetails3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS3() {
            return otherdetails3;
        }

        /**
         * Sets the value of the otherdetails3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS3(String value) {
            this.otherdetails3 = value;
        }

        /**
         * Gets the value of the otherdetails4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS4() {
            return otherdetails4;
        }

        /**
         * Sets the value of the otherdetails4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS4(String value) {
            this.otherdetails4 = value;
        }

        /**
         * Gets the value of the nettingacrossmodules property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNETTINGACROSSMODULES() {
            return nettingacrossmodules;
        }

        /**
         * Sets the value of the nettingacrossmodules property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNETTINGACROSSMODULES(String value) {
            this.nettingacrossmodules = value;
        }

        /**
         * Gets the value of the nettingreferenceno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNETTINGREFERENCENO() {
            return nettingreferenceno;
        }

        /**
         * Sets the value of the nettingreferenceno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNETTINGREFERENCENO(String value) {
            this.nettingreferenceno = value;
        }

        /**
         * Gets the value of the coverby property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOVERBY() {
            return coverby;
        }

        /**
         * Sets the value of the coverby property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOVERBY(String value) {
            this.coverby = value;
        }

        /**
         * Gets the value of the extprodcategory property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPRODCATEGORY() {
            return extprodcategory;
        }

        /**
         * Sets the value of the extprodcategory property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPRODCATEGORY(String value) {
            this.extprodcategory = value;
        }

        /**
         * Gets the value of the extstationid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTSTATIONID() {
            return extstationid;
        }

        /**
         * Sets the value of the extstationid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTSTATIONID(String value) {
            this.extstationid = value;
        }

        /**
         * Gets the value of the extsource property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTSOURCE() {
            return extsource;
        }

        /**
         * Sets the value of the extsource property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTSOURCE(String value) {
            this.extsource = value;
        }

        /**
         * Gets the value of the extcptyacprefix property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTCPTYACPREFIX() {
            return extcptyacprefix;
        }

        /**
         * Sets the value of the extcptyacprefix property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTCPTYACPREFIX(String value) {
            this.extcptyacprefix = value;
        }

        /**
         * Gets the value of the extpartybic property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPARTYBIC() {
            return extpartybic;
        }

        /**
         * Sets the value of the extpartybic property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPARTYBIC(String value) {
            this.extpartybic = value;
        }

        /**
         * Gets the value of the extpartyaccount property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPARTYACCOUNT() {
            return extpartyaccount;
        }

        /**
         * Sets the value of the extpartyaccount property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPARTYACCOUNT(String value) {
            this.extpartyaccount = value;
        }

        /**
         * Gets the value of the extpartyname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPARTYNAME() {
            return extpartyname;
        }

        /**
         * Sets the value of the extpartyname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPARTYNAME(String value) {
            this.extpartyname = value;
        }

        /**
         * Gets the value of the reqd103 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREQD103() {
            return reqd103;
        }

        /**
         * Sets the value of the reqd103 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREQD103(String value) {
            this.reqd103 = value;
        }

        /**
         * Gets the value of the reqd103P property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREQD103P() {
            return reqd103P;
        }

        /**
         * Sets the value of the reqd103P property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREQD103P(String value) {
            this.reqd103P = value;
        }

        /**
         * Gets the value of the agreementid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAGREEMENTID() {
            return agreementid;
        }

        /**
         * Sets the value of the agreementid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAGREEMENTID(String value) {
            this.agreementid = value;
        }

        /**
         * Gets the value of the postaccounting property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPOSTACCOUNTING() {
            return postaccounting;
        }

        /**
         * Sets the value of the postaccounting property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPOSTACCOUNTING(String value) {
            this.postaccounting = value;
        }

        /**
         * Gets the value of the xrefpccontractrefno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getXREFPCCONTRACTREFNO() {
            return xrefpccontractrefno;
        }

        /**
         * Sets the value of the xrefpccontractrefno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setXREFPCCONTRACTREFNO(String value) {
            this.xrefpccontractrefno = value;
        }

        /**
         * Gets the value of the extpartyclgntwk property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPARTYCLGNTWK() {
            return extpartyclgntwk;
        }

        /**
         * Sets the value of the extpartyclgntwk property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPARTYCLGNTWK(String value) {
            this.extpartyclgntwk = value;
        }

        /**
         * Gets the value of the custspread property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCUSTSPREAD() {
            return custspread;
        }

        /**
         * Sets the value of the custspread property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCUSTSPREAD(BigDecimal value) {
            this.custspread = value;
        }

        /**
         * Gets the value of the externalexrate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXTERNALEXRATE() {
            return externalexrate;
        }

        /**
         * Sets the value of the externalexrate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXTERNALEXRATE(BigDecimal value) {
            this.externalexrate = value;
        }

        /**
         * Gets the value of the spreaddefn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPREADDEFN() {
            return spreaddefn;
        }

        /**
         * Sets the value of the spreaddefn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPREADDEFN(String value) {
            this.spreaddefn = value;
        }

        /**
         * Gets the value of the rtgspayment property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRTGSPAYMENT() {
            return rtgspayment;
        }

        /**
         * Sets the value of the rtgspayment property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRTGSPAYMENT(String value) {
            this.rtgspayment = value;
        }

        /**
         * Gets the value of the bankingpriority property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBANKINGPRIORITY() {
            return bankingpriority;
        }

        /**
         * Sets the value of the bankingpriority property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBANKINGPRIORITY(String value) {
            this.bankingpriority = value;
        }

        /**
         * Gets the value of the rtgsnetwork property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRTGSNETWORK() {
            return rtgsnetwork;
        }

        /**
         * Sets the value of the rtgsnetwork property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRTGSNETWORK(String value) {
            this.rtgsnetwork = value;
        }

        /**
         * Gets the value of the dsbrduedate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDSBRDUEDATE() {
            return dsbrduedate;
        }

        /**
         * Sets the value of the dsbrduedate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDSBRDUEDATE(XMLGregorianCalendar value) {
            this.dsbrduedate = value;
        }

        /**
         * Gets the value of the splitseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getSPLITSEQNO() {
            return splitseqno;
        }

        /**
         * Sets the value of the splitseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setSPLITSEQNO(BigInteger value) {
            this.splitseqno = value;
        }

        /**
         * Gets the value of the netdebits property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNETDEBITS() {
            return netdebits;
        }

        /**
         * Sets the value of the netdebits property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNETDEBITS(String value) {
            this.netdebits = value;
        }

        /**
         * Gets the value of the mainmsgref property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINMSGREF() {
            return mainmsgref;
        }

        /**
         * Sets the value of the mainmsgref property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINMSGREF(String value) {
            this.mainmsgref = value;
        }

        /**
         * Gets the value of the covermsgref property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOVERMSGREF() {
            return covermsgref;
        }

        /**
         * Sets the value of the covermsgref property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOVERMSGREF(String value) {
            this.covermsgref = value;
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
     *         &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="UDEVALS" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="MAINT_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
     *                   &lt;element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "effdt",
        "udevals"
    })
    public static class UDEDET {

        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "UDEVALS")
        protected List<AuthVamiRes.UDEDET.UDEVALS> udevals;

        /**
         * Gets the value of the effdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDT() {
            return effdt;
        }

        /**
         * Sets the value of the effdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDT(XMLGregorianCalendar value) {
            this.effdt = value;
        }

        /**
         * Gets the value of the udevals property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the udevals property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUDEVALS().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthVamiRes.UDEDET.UDEVALS }
         * 
         * 
         */
        public List<AuthVamiRes.UDEDET.UDEVALS> getUDEVALS() {
            if (udevals == null) {
                udevals = new ArrayList<AuthVamiRes.UDEDET.UDEVALS>();
            }
            return this.udevals;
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
         *         &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="MAINT_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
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
            "udeval",
            "ratecd",
            "tdbranch",
            "ratetyp",
            "codeuse",
            "resolval",
            "maintvalue",
            "ratebasis"
        })
        public static class UDEVALS {

            @XmlElement(name = "UDEID")
            protected String udeid;
            @XmlElement(name = "UDEVAL")
            protected BigDecimal udeval;
            @XmlElement(name = "RATECD")
            protected String ratecd;
            @XmlElement(name = "TD_BRANCH")
            protected String tdbranch;
            @XmlElement(name = "RATETYP")
            protected String ratetyp;
            @XmlElement(name = "CODEUSE")
            protected String codeuse;
            @XmlElement(name = "RESOLVAL")
            protected BigDecimal resolval;
            @XmlElement(name = "MAINT_VALUE", required = true)
            protected BigDecimal maintvalue;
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
             * Gets the value of the udeval property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getUDEVAL() {
                return udeval;
            }

            /**
             * Sets the value of the udeval property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setUDEVAL(BigDecimal value) {
                this.udeval = value;
            }

            /**
             * Gets the value of the ratecd property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATECD() {
                return ratecd;
            }

            /**
             * Sets the value of the ratecd property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATECD(String value) {
                this.ratecd = value;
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
             * Gets the value of the ratetyp property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATETYP() {
                return ratetyp;
            }

            /**
             * Sets the value of the ratetyp property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATETYP(String value) {
                this.ratetyp = value;
            }

            /**
             * Gets the value of the codeuse property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCODEUSE() {
                return codeuse;
            }

            /**
             * Sets the value of the codeuse property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCODEUSE(String value) {
                this.codeuse = value;
            }

            /**
             * Gets the value of the resolval property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRESOLVAL() {
                return resolval;
            }

            /**
             * Sets the value of the resolval property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRESOLVAL(BigDecimal value) {
                this.resolval = value;
            }

            /**
             * Gets the value of the maintvalue property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMAINTVALUE() {
                return maintvalue;
            }

            /**
             * Sets the value of the maintvalue property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMAINTVALUE(BigDecimal value) {
                this.maintvalue = value;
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
     *         &lt;element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "periodstdt",
        "periodenddt"
    })
    public static class UDERTPLAN {

        @XmlElement(name = "PERIOD_ST_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar periodstdt;
        @XmlElement(name = "PERIOD_END_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar periodenddt;

        /**
         * Gets the value of the periodstdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPERIODSTDT() {
            return periodstdt;
        }

        /**
         * Sets the value of the periodstdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPERIODSTDT(XMLGregorianCalendar value) {
            this.periodstdt = value;
        }

        /**
         * Gets the value of the periodenddt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPERIODENDDT() {
            return periodenddt;
        }

        /**
         * Sets the value of the periodenddt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPERIODENDDT(XMLGregorianCalendar value) {
            this.periodenddt = value;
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
     *         &lt;element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "fieldname",
        "fieldvalue"
    })
    public static class UDFDETAILS {

        @XmlElement(name = "FIELD_NAME")
        protected String fieldname;
        @XmlElement(name = "FIELD_VALUE")
        protected String fieldvalue;

        /**
         * Gets the value of the fieldname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDNAME() {
            return fieldname;
        }

        /**
         * Sets the value of the fieldname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDNAME(String value) {
            this.fieldname = value;
        }

        /**
         * Gets the value of the fieldvalue property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDVALUE() {
            return fieldvalue;
        }

        /**
         * Sets the value of the fieldvalue property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDVALUE(String value) {
            this.fieldvalue = value;
        }

    }

}
