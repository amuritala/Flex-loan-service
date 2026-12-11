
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
 * <p>Java class for Product-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Product-Full-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="PRDSLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PRDRMRKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PRDSTRTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="PRDGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NRMLRTVARI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="MAXRTVARI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="RTCODEPRFERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RATE_INDICATOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RATETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NORMVAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="MAXVAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="LIQMOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PARLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ALIQ_REV_PMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RETAUTO_LIQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="UDEUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RPWNDTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="RPWNDUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="DSBRMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="DRENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CRENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MINTEN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="STDTEN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="MAXTEN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="TENUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ROLLBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AUTOMROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="UDEROLLBAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ROLLWINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="VAMIACT" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="VAMIEMI" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="ACINST" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="INTERESTONLYPERD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="INTERESTONLYUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PASSBLFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ATMFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="TRCKRECALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CHBOOKFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LIQBAKVLSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BCKVALDTFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SPLINTACCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLAGBILL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NTCDAYBAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PACKCRFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NOTCONFREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SCHBAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="HOLCHKMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BRNHOLMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="IGNHOLMATVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MMDAMMATVLDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MDMMATVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="HOLCCYMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MOVACMN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SCHMNMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CASSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ADHOCHOLTRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="HOLCHK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="HOLCCYSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="IGNHOL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="FACHOLCCYMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CONHOLCCYMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LOCHOLCCYMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LIQCOMFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="YACRFRQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PRPAYTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ACQTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RECMPBAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PRPAYEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MINEMICCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MINEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="CLASCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLASDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLASCDAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLASS_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="STATUSAPPFORAGUA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LEASE_PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LOAN_AGAINST_SAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="REVOLVING_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CREDITDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="OPEN_LINE_LOANS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AUTO_LIQD_PERCENT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="AUTO_LIQD_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PROJECT_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RETRIES_FOR_ADVICE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="RATE_CHANGE_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PARTIALRELEASEBLOCK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ADJUST_INTEREST_DISCOUNTED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="GRACE_PERIOD_COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="IGNORE_HOLIDAYS_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MOVE_ACROSS_MONTH_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CASCADE_SCEDULES_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="HOLIDAY_CCY_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SCHEDULE_MOVEMENT_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ADHOC_HOLIDAY_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYMENT_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="HOLIDAY_CHK_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="IOF_PAYMENT_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ROLL_CONS_LMT_GRACE_DYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PROVISIONING_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="REGENBILLNOTC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ADJUSTDUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="IBAN_ACC_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="FI_LOAN_PRODUCT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BRN_REST_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CATG_RES_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CCY_REST_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="INTCALCREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="STCH_CUSTOMER_RATING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MODNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Holperiod-Det" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="HOLPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Rollcomp-Det" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Status-Level" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="STATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADVERSTYLVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="STOPREV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="READINSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REV_INC_TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="REV_INC_UNITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LEAST_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPOUND_ON_STCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="Status-Det" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="TOSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRVRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MVMTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CMPACCRSTCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="Stch-Acct-Entry" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REVLLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
 *                             &lt;element name="Stch-Polcs" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
 *                             &lt;element name="Stch-Adv" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="GENTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="CHGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
 *                             &lt;element name="Stch-Chgs" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="Liq-Order" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LIQORDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
 *         &lt;element name="Component-Det" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAINCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTPOSTREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INCLUDEINEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DAYSYR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GRCDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VERFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DAYSFRMCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="IRRAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PENBASCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRIODICITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PM_FORMULA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RATEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BASELEM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BALTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCRFREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCRSTMTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ACCRSTDATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PRPMTTHCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRPMTTHAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="COMPOUNDINGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TRACK_RECEIVABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TRACK_PAYABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXP_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="WITHHOLD_TAX_PER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="DEF_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="NEGATIVEINTEREST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="Dflt-Schedules" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="STREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="FRQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="STARTMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CLSSN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CAPTLD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DUEON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="Comp-Frm-Intermediate" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="BKFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="INTERMED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="Intermediate-Expr" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="Comp-Frm-Moratorium" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="DFLTMORFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MORLIQFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="LIQMORTOEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="Moratorium-Expr" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="Comp-Frm-Book" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="AMORT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMORTBASELEM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="Book-Expr" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="Install-Status" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="STATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="STATRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CMPPENACCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="STATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="Stsh-Acct-Entry" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REVLLOSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
 *                             &lt;element name="Stsh-Chgs" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
 *                             &lt;element name="Stsh-Polcs" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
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
 *         &lt;element name="Rekey-Det" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Cvs-Liq" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Prod-Summary" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="MODULECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROLLALWD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Loan-Topup" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TOPUP_VALIDATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PERCENT1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PERCENT2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAX_ODUE_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="TENOR_FROM_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="TENOR_TO_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="MAXIMUM_TOPUP_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="MINBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Product-Event-Udf-C" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Product-Event-Udf-N" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Product-Event-Udf-D" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Product-Mis-Details" type="{http://fcubs.ofss.com/service/FCUBSCLService}ProdMisDetails-Full-Type" minOccurs="0"/&gt;
 *         &lt;element name="Prd-Dtls-Def" type="{http://fcubs.ofss.com/service/FCUBSCLService}UserDataElmnt-Full-Type" minOccurs="0"/&gt;
 *         &lt;element name="Prod-Det-Rth" type="{http://fcubs.ofss.com/service/FCUBSCLService}RoleHeadMap-Full-Type" minOccurs="0"/&gt;
 *         &lt;element name="Prd-Dtls-Notc" type="{http://fcubs.ofss.com/service/FCUBSCLService}NoticStmnt-Full-Type" minOccurs="0"/&gt;
 *         &lt;element name="Prd-Dtls" type="{http://fcubs.ofss.com/service/FCUBSCLService}ProdEvent-Full-Type" minOccurs="0"/&gt;
 *         &lt;element name="Prod-Credit" type="{http://fcubs.ofss.com/service/FCUBSCLService}CreditScore-Full-Type" minOccurs="0"/&gt;
 *         &lt;element name="Product-Party" type="{http://fcubs.ofss.com/service/FCUBSCLService}ProductPartyDtls-Full-Type" minOccurs="0"/&gt;
 *         &lt;element name="Product-Diary" type="{http://fcubs.ofss.com/service/FCUBSCLService}ProductDiaryEvtDtls-Full-Type" minOccurs="0"/&gt;
 *         &lt;element name="Product-Madc" type="{http://fcubs.ofss.com/service/FCUBSCLService}AmtCalMethd-Full-Type" minOccurs="0"/&gt;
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
@XmlType(name = "Product-Full-Type", propOrder = {
    "prdcd",
    "prddesc",
    "prdslg",
    "prdrmrks",
    "prdstrtdt",
    "enddt",
    "prdgrp",
    "nrmlrtvari",
    "maxrtvari",
    "rtcodeprferd",
    "rateindicator",
    "ratetype",
    "normvar",
    "maxvar",
    "liqmod",
    "parliq",
    "aliqrevpmt",
    "retautoliq",
    "tenor",
    "udeunit",
    "rpwndtnr",
    "rpwndunit",
    "dsbrmd",
    "drent",
    "crent",
    "minten",
    "stdten",
    "maxten",
    "tenunit",
    "rollby",
    "automroll",
    "uderollbas",
    "rollwint",
    "vamiact",
    "vamiemi",
    "acinst",
    "interestonlyperd",
    "interestonlyunit",
    "passblflg",
    "atmflg",
    "trckrecaliq",
    "chbookflg",
    "liqbakvlsch",
    "bckvaldtflg",
    "splintaccr",
    "clagbill",
    "ntcdaybas",
    "packcrflag",
    "notconfreqd",
    "schbas",
    "holchkmat",
    "brnholmat",
    "ignholmatval",
    "mmdammatvldt",
    "mdmmatval",
    "holccymat",
    "movacmn",
    "schmnmt",
    "cassch",
    "adhocholtrreq",
    "holchk",
    "holccysch",
    "ignhol",
    "facholccymat",
    "conholccymat",
    "locholccymat",
    "liqcomflg",
    "yacrfrq",
    "prpaytr",
    "acqtype",
    "recmpbas",
    "prpayemi",
    "minemiccy",
    "minemiamt",
    "clascd",
    "clasdesc",
    "clascdac",
    "classdesc",
    "statusappforagua",
    "leasepaymentmode",
    "loanagainstsal",
    "revolvingtype",
    "creditdays",
    "openlineloans",
    "autoliqdpercent",
    "autoliqdbasis",
    "projectaccount",
    "retriesforadvice",
    "ratechangeaction",
    "partialreleaseblock",
    "adjustinterestdiscounted",
    "graceperiodcomp",
    "ignoreholidaysrev",
    "moveacrossmonthrev",
    "cascadescedulesrev",
    "holidayccyrev",
    "schedulemovementrev",
    "adhocholidayrev",
    "paymentsch",
    "holidaychkrev",
    "iofpaymentmethod",
    "rollconslmtgracedys",
    "provisioningmode",
    "regenbillnotc",
    "adjustdue",
    "ibanacctype",
    "filoanproduct",
    "brnrestlist",
    "catgreslist",
    "ccyrestlist",
    "intcalcreq",
    "stchcustomerrating",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "modno",
    "txnstat",
    "authstat",
    "holperiodDet",
    "rollcompDet",
    "statusLevel",
    "componentDet",
    "rekeyDet",
    "cvsLiq",
    "prodSummary",
    "loanTopup",
    "productEventUdfC",
    "productEventUdfN",
    "productEventUdfD",
    "productMisDetails",
    "prdDtlsDef",
    "prodDetRth",
    "prdDtlsNotc",
    "prdDtls",
    "prodCredit",
    "productParty",
    "productDiary",
    "productMadc",
    "udfdetails"
})
public class ProductFullType {

    @XmlElement(name = "PRDCD", required = true)
    protected String prdcd;
    @XmlElement(name = "PRDDESC", required = true)
    protected String prddesc;
    @XmlElement(name = "PRDSLG")
    protected String prdslg;
    @XmlElement(name = "PRDRMRKS")
    protected String prdrmrks;
    @XmlElement(name = "PRDSTRTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar prdstrtdt;
    @XmlElement(name = "ENDDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar enddt;
    @XmlElement(name = "PRDGRP")
    protected String prdgrp;
    @XmlElement(name = "NRMLRTVARI")
    protected BigDecimal nrmlrtvari;
    @XmlElement(name = "MAXRTVARI")
    protected BigDecimal maxrtvari;
    @XmlElement(name = "RTCODEPRFERD")
    protected String rtcodeprferd;
    @XmlElement(name = "RATE_INDICATOR")
    protected String rateindicator;
    @XmlElement(name = "RATETYPE")
    protected String ratetype;
    @XmlElement(name = "NORMVAR")
    protected BigDecimal normvar;
    @XmlElement(name = "MAXVAR")
    protected BigDecimal maxvar;
    @XmlElement(name = "LIQMOD")
    protected String liqmod;
    @XmlElement(name = "PARLIQ")
    protected String parliq;
    @XmlElement(name = "ALIQ_REV_PMT")
    protected String aliqrevpmt;
    @XmlElement(name = "RETAUTO_LIQ")
    protected BigDecimal retautoliq;
    @XmlElement(name = "TENOR")
    protected BigDecimal tenor;
    @XmlElement(name = "UDEUNIT")
    protected String udeunit;
    @XmlElement(name = "RPWNDTNR")
    protected BigDecimal rpwndtnr;
    @XmlElement(name = "RPWNDUNIT")
    protected String rpwndunit;
    @XmlElement(name = "DSBRMD")
    protected String dsbrmd;
    @XmlElement(name = "DRENT")
    protected String drent;
    @XmlElement(name = "CRENT")
    protected String crent;
    @XmlElement(name = "MINTEN")
    protected BigDecimal minten;
    @XmlElement(name = "STDTEN")
    protected BigDecimal stdten;
    @XmlElement(name = "MAXTEN")
    protected BigDecimal maxten;
    @XmlElement(name = "TENUNIT")
    protected String tenunit;
    @XmlElement(name = "ROLLBY")
    protected String rollby;
    @XmlElement(name = "AUTOMROLL")
    protected String automroll;
    @XmlElement(name = "UDEROLLBAS")
    protected String uderollbas;
    @XmlElement(name = "ROLLWINT")
    protected String rollwint;
    @XmlElement(name = "VAMIACT", required = true)
    protected String vamiact;
    @XmlElement(name = "VAMIEMI", required = true)
    protected String vamiemi;
    @XmlElement(name = "ACINST", required = true)
    protected String acinst;
    @XmlElement(name = "INTERESTONLYPERD")
    protected BigDecimal interestonlyperd;
    @XmlElement(name = "INTERESTONLYUNIT")
    protected String interestonlyunit;
    @XmlElement(name = "PASSBLFLG")
    protected String passblflg;
    @XmlElement(name = "ATMFLG")
    protected String atmflg;
    @XmlElement(name = "TRCKRECALIQ")
    protected String trckrecaliq;
    @XmlElement(name = "CHBOOKFLG")
    protected String chbookflg;
    @XmlElement(name = "LIQBAKVLSCH")
    protected String liqbakvlsch;
    @XmlElement(name = "BCKVALDTFLG")
    protected String bckvaldtflg;
    @XmlElement(name = "SPLINTACCR")
    protected String splintaccr;
    @XmlElement(name = "CLAGBILL")
    protected String clagbill;
    @XmlElement(name = "NTCDAYBAS")
    protected String ntcdaybas;
    @XmlElement(name = "PACKCRFLAG")
    protected String packcrflag;
    @XmlElement(name = "NOTCONFREQD")
    protected String notconfreqd;
    @XmlElement(name = "SCHBAS")
    protected String schbas;
    @XmlElement(name = "HOLCHKMAT")
    protected String holchkmat;
    @XmlElement(name = "BRNHOLMAT")
    protected String brnholmat;
    @XmlElement(name = "IGNHOLMATVAL")
    protected String ignholmatval;
    @XmlElement(name = "MMDAMMATVLDT")
    protected String mmdammatvldt;
    @XmlElement(name = "MDMMATVAL")
    protected String mdmmatval;
    @XmlElement(name = "HOLCCYMAT")
    protected String holccymat;
    @XmlElement(name = "MOVACMN")
    protected String movacmn;
    @XmlElement(name = "SCHMNMT")
    protected String schmnmt;
    @XmlElement(name = "CASSCH")
    protected String cassch;
    @XmlElement(name = "ADHOCHOLTRREQ")
    protected String adhocholtrreq;
    @XmlElement(name = "HOLCHK")
    protected String holchk;
    @XmlElement(name = "HOLCCYSCH")
    protected String holccysch;
    @XmlElement(name = "IGNHOL")
    protected String ignhol;
    @XmlElement(name = "FACHOLCCYMAT")
    protected String facholccymat;
    @XmlElement(name = "CONHOLCCYMAT")
    protected String conholccymat;
    @XmlElement(name = "LOCHOLCCYMAT")
    protected String locholccymat;
    @XmlElement(name = "LIQCOMFLG")
    protected String liqcomflg;
    @XmlElement(name = "YACRFRQ")
    protected String yacrfrq;
    @XmlElement(name = "PRPAYTR")
    protected String prpaytr;
    @XmlElement(name = "ACQTYPE")
    protected String acqtype;
    @XmlElement(name = "RECMPBAS")
    protected String recmpbas;
    @XmlElement(name = "PRPAYEMI")
    protected String prpayemi;
    @XmlElement(name = "MINEMICCY")
    protected String minemiccy;
    @XmlElement(name = "MINEMIAMT")
    protected BigDecimal minemiamt;
    @XmlElement(name = "CLASCD")
    protected String clascd;
    @XmlElement(name = "CLASDESC")
    protected String clasdesc;
    @XmlElement(name = "CLASCDAC")
    protected String clascdac;
    @XmlElement(name = "CLASS_DESC")
    protected String classdesc;
    @XmlElement(name = "STATUSAPPFORAGUA")
    protected String statusappforagua;
    @XmlElement(name = "LEASE_PAYMENT_MODE")
    protected String leasepaymentmode;
    @XmlElement(name = "LOAN_AGAINST_SAL")
    protected String loanagainstsal;
    @XmlElement(name = "REVOLVING_TYPE")
    protected String revolvingtype;
    @XmlElement(name = "CREDITDAYS")
    protected BigDecimal creditdays;
    @XmlElement(name = "OPEN_LINE_LOANS")
    protected String openlineloans;
    @XmlElement(name = "AUTO_LIQD_PERCENT")
    protected BigDecimal autoliqdpercent;
    @XmlElement(name = "AUTO_LIQD_BASIS")
    protected String autoliqdbasis;
    @XmlElement(name = "PROJECT_ACCOUNT")
    protected String projectaccount;
    @XmlElement(name = "RETRIES_FOR_ADVICE")
    protected BigDecimal retriesforadvice;
    @XmlElement(name = "RATE_CHANGE_ACTION")
    protected String ratechangeaction;
    @XmlElement(name = "PARTIALRELEASEBLOCK")
    protected String partialreleaseblock;
    @XmlElement(name = "ADJUST_INTEREST_DISCOUNTED")
    protected String adjustinterestdiscounted;
    @XmlElement(name = "GRACE_PERIOD_COMP")
    protected String graceperiodcomp;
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
    @XmlElement(name = "ADHOC_HOLIDAY_REV")
    protected String adhocholidayrev;
    @XmlElement(name = "PAYMENT_SCH")
    protected String paymentsch;
    @XmlElement(name = "HOLIDAY_CHK_REV")
    protected String holidaychkrev;
    @XmlElement(name = "IOF_PAYMENT_METHOD")
    protected String iofpaymentmethod;
    @XmlElement(name = "ROLL_CONS_LMT_GRACE_DYS")
    protected String rollconslmtgracedys;
    @XmlElement(name = "PROVISIONING_MODE")
    protected String provisioningmode;
    @XmlElement(name = "REGENBILLNOTC")
    protected String regenbillnotc;
    @XmlElement(name = "ADJUSTDUE")
    protected String adjustdue;
    @XmlElement(name = "IBAN_ACC_TYPE")
    protected String ibanacctype;
    @XmlElement(name = "FI_LOAN_PRODUCT")
    protected String filoanproduct;
    @XmlElement(name = "BRN_REST_LIST")
    protected String brnrestlist;
    @XmlElement(name = "CATG_RES_LIST")
    protected String catgreslist;
    @XmlElement(name = "CCY_REST_LIST")
    protected String ccyrestlist;
    @XmlElement(name = "INTCALCREQ")
    protected String intcalcreq;
    @XmlElement(name = "STCH_CUSTOMER_RATING")
    protected String stchcustomerrating;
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
    @XmlElement(name = "Holperiod-Det")
    protected List<ProductFullType.HolperiodDet> holperiodDet;
    @XmlElement(name = "Rollcomp-Det")
    protected List<ProductFullType.RollcompDet> rollcompDet;
    @XmlElement(name = "Status-Level")
    protected List<ProductFullType.StatusLevel> statusLevel;
    @XmlElement(name = "Component-Det")
    protected List<ProductFullType.ComponentDet> componentDet;
    @XmlElement(name = "Rekey-Det")
    protected List<ProductFullType.RekeyDet> rekeyDet;
    @XmlElement(name = "Cvs-Liq")
    protected ProductFullType.CvsLiq cvsLiq;
    @XmlElement(name = "Prod-Summary")
    protected ProductFullType.ProdSummary prodSummary;
    @XmlElement(name = "Loan-Topup")
    protected ProductFullType.LoanTopup loanTopup;
    @XmlElement(name = "Product-Event-Udf-C")
    protected List<ProductFullType.ProductEventUdfC> productEventUdfC;
    @XmlElement(name = "Product-Event-Udf-N")
    protected List<ProductFullType.ProductEventUdfN> productEventUdfN;
    @XmlElement(name = "Product-Event-Udf-D")
    protected List<ProductFullType.ProductEventUdfD> productEventUdfD;
    @XmlElement(name = "Product-Mis-Details")
    protected ProdMisDetailsFullType productMisDetails;
    @XmlElement(name = "Prd-Dtls-Def")
    protected UserDataElmntFullType prdDtlsDef;
    @XmlElement(name = "Prod-Det-Rth")
    protected RoleHeadMapFullType prodDetRth;
    @XmlElement(name = "Prd-Dtls-Notc")
    protected NoticStmntFullType prdDtlsNotc;
    @XmlElement(name = "Prd-Dtls")
    protected ProdEventFullType prdDtls;
    @XmlElement(name = "Prod-Credit")
    protected CreditScoreFullType prodCredit;
    @XmlElement(name = "Product-Party")
    protected ProductPartyDtlsFullType productParty;
    @XmlElement(name = "Product-Diary")
    protected ProductDiaryEvtDtlsFullType productDiary;
    @XmlElement(name = "Product-Madc")
    protected AmtCalMethdFullType productMadc;
    @XmlElement(name = "UDFDETAILS")
    protected List<UDFDETAILSType2> udfdetails;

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
     * Gets the value of the prdslg property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDSLG() {
        return prdslg;
    }

    /**
     * Sets the value of the prdslg property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDSLG(String value) {
        this.prdslg = value;
    }

    /**
     * Gets the value of the prdrmrks property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDRMRKS() {
        return prdrmrks;
    }

    /**
     * Sets the value of the prdrmrks property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDRMRKS(String value) {
        this.prdrmrks = value;
    }

    /**
     * Gets the value of the prdstrtdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPRDSTRTDT() {
        return prdstrtdt;
    }

    /**
     * Sets the value of the prdstrtdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPRDSTRTDT(XMLGregorianCalendar value) {
        this.prdstrtdt = value;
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
     * Gets the value of the prdgrp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDGRP() {
        return prdgrp;
    }

    /**
     * Sets the value of the prdgrp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDGRP(String value) {
        this.prdgrp = value;
    }

    /**
     * Gets the value of the nrmlrtvari property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNRMLRTVARI() {
        return nrmlrtvari;
    }

    /**
     * Sets the value of the nrmlrtvari property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNRMLRTVARI(BigDecimal value) {
        this.nrmlrtvari = value;
    }

    /**
     * Gets the value of the maxrtvari property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXRTVARI() {
        return maxrtvari;
    }

    /**
     * Sets the value of the maxrtvari property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXRTVARI(BigDecimal value) {
        this.maxrtvari = value;
    }

    /**
     * Gets the value of the rtcodeprferd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRTCODEPRFERD() {
        return rtcodeprferd;
    }

    /**
     * Sets the value of the rtcodeprferd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRTCODEPRFERD(String value) {
        this.rtcodeprferd = value;
    }

    /**
     * Gets the value of the rateindicator property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATEINDICATOR() {
        return rateindicator;
    }

    /**
     * Sets the value of the rateindicator property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATEINDICATOR(String value) {
        this.rateindicator = value;
    }

    /**
     * Gets the value of the ratetype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATETYPE() {
        return ratetype;
    }

    /**
     * Sets the value of the ratetype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATETYPE(String value) {
        this.ratetype = value;
    }

    /**
     * Gets the value of the normvar property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNORMVAR() {
        return normvar;
    }

    /**
     * Sets the value of the normvar property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNORMVAR(BigDecimal value) {
        this.normvar = value;
    }

    /**
     * Gets the value of the maxvar property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXVAR() {
        return maxvar;
    }

    /**
     * Sets the value of the maxvar property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXVAR(BigDecimal value) {
        this.maxvar = value;
    }

    /**
     * Gets the value of the liqmod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQMOD() {
        return liqmod;
    }

    /**
     * Sets the value of the liqmod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQMOD(String value) {
        this.liqmod = value;
    }

    /**
     * Gets the value of the parliq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARLIQ() {
        return parliq;
    }

    /**
     * Sets the value of the parliq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARLIQ(String value) {
        this.parliq = value;
    }

    /**
     * Gets the value of the aliqrevpmt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALIQREVPMT() {
        return aliqrevpmt;
    }

    /**
     * Sets the value of the aliqrevpmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALIQREVPMT(String value) {
        this.aliqrevpmt = value;
    }

    /**
     * Gets the value of the retautoliq property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRETAUTOLIQ() {
        return retautoliq;
    }

    /**
     * Sets the value of the retautoliq property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRETAUTOLIQ(BigDecimal value) {
        this.retautoliq = value;
    }

    /**
     * Gets the value of the tenor property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTENOR() {
        return tenor;
    }

    /**
     * Sets the value of the tenor property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTENOR(BigDecimal value) {
        this.tenor = value;
    }

    /**
     * Gets the value of the udeunit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEUNIT() {
        return udeunit;
    }

    /**
     * Sets the value of the udeunit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEUNIT(String value) {
        this.udeunit = value;
    }

    /**
     * Gets the value of the rpwndtnr property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRPWNDTNR() {
        return rpwndtnr;
    }

    /**
     * Sets the value of the rpwndtnr property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRPWNDTNR(BigDecimal value) {
        this.rpwndtnr = value;
    }

    /**
     * Gets the value of the rpwndunit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRPWNDUNIT() {
        return rpwndunit;
    }

    /**
     * Sets the value of the rpwndunit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRPWNDUNIT(String value) {
        this.rpwndunit = value;
    }

    /**
     * Gets the value of the dsbrmd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDSBRMD() {
        return dsbrmd;
    }

    /**
     * Sets the value of the dsbrmd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDSBRMD(String value) {
        this.dsbrmd = value;
    }

    /**
     * Gets the value of the drent property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRENT() {
        return drent;
    }

    /**
     * Sets the value of the drent property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRENT(String value) {
        this.drent = value;
    }

    /**
     * Gets the value of the crent property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRENT() {
        return crent;
    }

    /**
     * Sets the value of the crent property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRENT(String value) {
        this.crent = value;
    }

    /**
     * Gets the value of the minten property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMINTEN() {
        return minten;
    }

    /**
     * Sets the value of the minten property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMINTEN(BigDecimal value) {
        this.minten = value;
    }

    /**
     * Gets the value of the stdten property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSTDTEN() {
        return stdten;
    }

    /**
     * Sets the value of the stdten property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSTDTEN(BigDecimal value) {
        this.stdten = value;
    }

    /**
     * Gets the value of the maxten property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXTEN() {
        return maxten;
    }

    /**
     * Sets the value of the maxten property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXTEN(BigDecimal value) {
        this.maxten = value;
    }

    /**
     * Gets the value of the tenunit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTENUNIT() {
        return tenunit;
    }

    /**
     * Sets the value of the tenunit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTENUNIT(String value) {
        this.tenunit = value;
    }

    /**
     * Gets the value of the rollby property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLBY() {
        return rollby;
    }

    /**
     * Sets the value of the rollby property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLBY(String value) {
        this.rollby = value;
    }

    /**
     * Gets the value of the automroll property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOMROLL() {
        return automroll;
    }

    /**
     * Sets the value of the automroll property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOMROLL(String value) {
        this.automroll = value;
    }

    /**
     * Gets the value of the uderollbas property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEROLLBAS() {
        return uderollbas;
    }

    /**
     * Sets the value of the uderollbas property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEROLLBAS(String value) {
        this.uderollbas = value;
    }

    /**
     * Gets the value of the rollwint property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLWINT() {
        return rollwint;
    }

    /**
     * Sets the value of the rollwint property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLWINT(String value) {
        this.rollwint = value;
    }

    /**
     * Gets the value of the vamiact property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVAMIACT() {
        return vamiact;
    }

    /**
     * Sets the value of the vamiact property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVAMIACT(String value) {
        this.vamiact = value;
    }

    /**
     * Gets the value of the vamiemi property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVAMIEMI() {
        return vamiemi;
    }

    /**
     * Sets the value of the vamiemi property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVAMIEMI(String value) {
        this.vamiemi = value;
    }

    /**
     * Gets the value of the acinst property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACINST() {
        return acinst;
    }

    /**
     * Sets the value of the acinst property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACINST(String value) {
        this.acinst = value;
    }

    /**
     * Gets the value of the interestonlyperd property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getINTERESTONLYPERD() {
        return interestonlyperd;
    }

    /**
     * Sets the value of the interestonlyperd property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setINTERESTONLYPERD(BigDecimal value) {
        this.interestonlyperd = value;
    }

    /**
     * Gets the value of the interestonlyunit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERESTONLYUNIT() {
        return interestonlyunit;
    }

    /**
     * Sets the value of the interestonlyunit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERESTONLYUNIT(String value) {
        this.interestonlyunit = value;
    }

    /**
     * Gets the value of the passblflg property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPASSBLFLG() {
        return passblflg;
    }

    /**
     * Sets the value of the passblflg property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPASSBLFLG(String value) {
        this.passblflg = value;
    }

    /**
     * Gets the value of the atmflg property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getATMFLG() {
        return atmflg;
    }

    /**
     * Sets the value of the atmflg property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setATMFLG(String value) {
        this.atmflg = value;
    }

    /**
     * Gets the value of the trckrecaliq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRCKRECALIQ() {
        return trckrecaliq;
    }

    /**
     * Sets the value of the trckrecaliq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRCKRECALIQ(String value) {
        this.trckrecaliq = value;
    }

    /**
     * Gets the value of the chbookflg property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHBOOKFLG() {
        return chbookflg;
    }

    /**
     * Sets the value of the chbookflg property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHBOOKFLG(String value) {
        this.chbookflg = value;
    }

    /**
     * Gets the value of the liqbakvlsch property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQBAKVLSCH() {
        return liqbakvlsch;
    }

    /**
     * Sets the value of the liqbakvlsch property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQBAKVLSCH(String value) {
        this.liqbakvlsch = value;
    }

    /**
     * Gets the value of the bckvaldtflg property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBCKVALDTFLG() {
        return bckvaldtflg;
    }

    /**
     * Sets the value of the bckvaldtflg property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBCKVALDTFLG(String value) {
        this.bckvaldtflg = value;
    }

    /**
     * Gets the value of the splintaccr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSPLINTACCR() {
        return splintaccr;
    }

    /**
     * Sets the value of the splintaccr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSPLINTACCR(String value) {
        this.splintaccr = value;
    }

    /**
     * Gets the value of the clagbill property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLAGBILL() {
        return clagbill;
    }

    /**
     * Sets the value of the clagbill property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLAGBILL(String value) {
        this.clagbill = value;
    }

    /**
     * Gets the value of the ntcdaybas property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNTCDAYBAS() {
        return ntcdaybas;
    }

    /**
     * Sets the value of the ntcdaybas property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNTCDAYBAS(String value) {
        this.ntcdaybas = value;
    }

    /**
     * Gets the value of the packcrflag property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPACKCRFLAG() {
        return packcrflag;
    }

    /**
     * Sets the value of the packcrflag property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPACKCRFLAG(String value) {
        this.packcrflag = value;
    }

    /**
     * Gets the value of the notconfreqd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNOTCONFREQD() {
        return notconfreqd;
    }

    /**
     * Sets the value of the notconfreqd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNOTCONFREQD(String value) {
        this.notconfreqd = value;
    }

    /**
     * Gets the value of the schbas property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCHBAS() {
        return schbas;
    }

    /**
     * Sets the value of the schbas property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCHBAS(String value) {
        this.schbas = value;
    }

    /**
     * Gets the value of the holchkmat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLCHKMAT() {
        return holchkmat;
    }

    /**
     * Sets the value of the holchkmat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLCHKMAT(String value) {
        this.holchkmat = value;
    }

    /**
     * Gets the value of the brnholmat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRNHOLMAT() {
        return brnholmat;
    }

    /**
     * Sets the value of the brnholmat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRNHOLMAT(String value) {
        this.brnholmat = value;
    }

    /**
     * Gets the value of the ignholmatval property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIGNHOLMATVAL() {
        return ignholmatval;
    }

    /**
     * Sets the value of the ignholmatval property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIGNHOLMATVAL(String value) {
        this.ignholmatval = value;
    }

    /**
     * Gets the value of the mmdammatvldt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMMDAMMATVLDT() {
        return mmdammatvldt;
    }

    /**
     * Sets the value of the mmdammatvldt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMMDAMMATVLDT(String value) {
        this.mmdammatvldt = value;
    }

    /**
     * Gets the value of the mdmmatval property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMDMMATVAL() {
        return mdmmatval;
    }

    /**
     * Sets the value of the mdmmatval property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMDMMATVAL(String value) {
        this.mdmmatval = value;
    }

    /**
     * Gets the value of the holccymat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLCCYMAT() {
        return holccymat;
    }

    /**
     * Sets the value of the holccymat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLCCYMAT(String value) {
        this.holccymat = value;
    }

    /**
     * Gets the value of the movacmn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMOVACMN() {
        return movacmn;
    }

    /**
     * Sets the value of the movacmn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMOVACMN(String value) {
        this.movacmn = value;
    }

    /**
     * Gets the value of the schmnmt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCHMNMT() {
        return schmnmt;
    }

    /**
     * Sets the value of the schmnmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCHMNMT(String value) {
        this.schmnmt = value;
    }

    /**
     * Gets the value of the cassch property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCASSCH() {
        return cassch;
    }

    /**
     * Sets the value of the cassch property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCASSCH(String value) {
        this.cassch = value;
    }

    /**
     * Gets the value of the adhocholtrreq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADHOCHOLTRREQ() {
        return adhocholtrreq;
    }

    /**
     * Sets the value of the adhocholtrreq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADHOCHOLTRREQ(String value) {
        this.adhocholtrreq = value;
    }

    /**
     * Gets the value of the holchk property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLCHK() {
        return holchk;
    }

    /**
     * Sets the value of the holchk property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLCHK(String value) {
        this.holchk = value;
    }

    /**
     * Gets the value of the holccysch property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLCCYSCH() {
        return holccysch;
    }

    /**
     * Sets the value of the holccysch property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLCCYSCH(String value) {
        this.holccysch = value;
    }

    /**
     * Gets the value of the ignhol property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIGNHOL() {
        return ignhol;
    }

    /**
     * Sets the value of the ignhol property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIGNHOL(String value) {
        this.ignhol = value;
    }

    /**
     * Gets the value of the facholccymat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFACHOLCCYMAT() {
        return facholccymat;
    }

    /**
     * Sets the value of the facholccymat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFACHOLCCYMAT(String value) {
        this.facholccymat = value;
    }

    /**
     * Gets the value of the conholccymat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONHOLCCYMAT() {
        return conholccymat;
    }

    /**
     * Sets the value of the conholccymat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONHOLCCYMAT(String value) {
        this.conholccymat = value;
    }

    /**
     * Gets the value of the locholccymat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCHOLCCYMAT() {
        return locholccymat;
    }

    /**
     * Sets the value of the locholccymat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCHOLCCYMAT(String value) {
        this.locholccymat = value;
    }

    /**
     * Gets the value of the liqcomflg property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQCOMFLG() {
        return liqcomflg;
    }

    /**
     * Sets the value of the liqcomflg property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQCOMFLG(String value) {
        this.liqcomflg = value;
    }

    /**
     * Gets the value of the yacrfrq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getYACRFRQ() {
        return yacrfrq;
    }

    /**
     * Sets the value of the yacrfrq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setYACRFRQ(String value) {
        this.yacrfrq = value;
    }

    /**
     * Gets the value of the prpaytr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRPAYTR() {
        return prpaytr;
    }

    /**
     * Sets the value of the prpaytr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRPAYTR(String value) {
        this.prpaytr = value;
    }

    /**
     * Gets the value of the acqtype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACQTYPE() {
        return acqtype;
    }

    /**
     * Sets the value of the acqtype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACQTYPE(String value) {
        this.acqtype = value;
    }

    /**
     * Gets the value of the recmpbas property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRECMPBAS() {
        return recmpbas;
    }

    /**
     * Sets the value of the recmpbas property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRECMPBAS(String value) {
        this.recmpbas = value;
    }

    /**
     * Gets the value of the prpayemi property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRPAYEMI() {
        return prpayemi;
    }

    /**
     * Sets the value of the prpayemi property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRPAYEMI(String value) {
        this.prpayemi = value;
    }

    /**
     * Gets the value of the minemiccy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMINEMICCY() {
        return minemiccy;
    }

    /**
     * Sets the value of the minemiccy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMINEMICCY(String value) {
        this.minemiccy = value;
    }

    /**
     * Gets the value of the minemiamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMINEMIAMT() {
        return minemiamt;
    }

    /**
     * Sets the value of the minemiamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMINEMIAMT(BigDecimal value) {
        this.minemiamt = value;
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
     * Gets the value of the clasdesc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASDESC() {
        return clasdesc;
    }

    /**
     * Sets the value of the clasdesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASDESC(String value) {
        this.clasdesc = value;
    }

    /**
     * Gets the value of the clascdac property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASCDAC() {
        return clascdac;
    }

    /**
     * Sets the value of the clascdac property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASCDAC(String value) {
        this.clascdac = value;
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
     * Gets the value of the statusappforagua property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTATUSAPPFORAGUA() {
        return statusappforagua;
    }

    /**
     * Sets the value of the statusappforagua property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTATUSAPPFORAGUA(String value) {
        this.statusappforagua = value;
    }

    /**
     * Gets the value of the leasepaymentmode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLEASEPAYMENTMODE() {
        return leasepaymentmode;
    }

    /**
     * Sets the value of the leasepaymentmode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLEASEPAYMENTMODE(String value) {
        this.leasepaymentmode = value;
    }

    /**
     * Gets the value of the loanagainstsal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANAGAINSTSAL() {
        return loanagainstsal;
    }

    /**
     * Sets the value of the loanagainstsal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANAGAINSTSAL(String value) {
        this.loanagainstsal = value;
    }

    /**
     * Gets the value of the revolvingtype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVOLVINGTYPE() {
        return revolvingtype;
    }

    /**
     * Sets the value of the revolvingtype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVOLVINGTYPE(String value) {
        this.revolvingtype = value;
    }

    /**
     * Gets the value of the creditdays property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCREDITDAYS() {
        return creditdays;
    }

    /**
     * Sets the value of the creditdays property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCREDITDAYS(BigDecimal value) {
        this.creditdays = value;
    }

    /**
     * Gets the value of the openlineloans property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOPENLINELOANS() {
        return openlineloans;
    }

    /**
     * Sets the value of the openlineloans property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOPENLINELOANS(String value) {
        this.openlineloans = value;
    }

    /**
     * Gets the value of the autoliqdpercent property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAUTOLIQDPERCENT() {
        return autoliqdpercent;
    }

    /**
     * Sets the value of the autoliqdpercent property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAUTOLIQDPERCENT(BigDecimal value) {
        this.autoliqdpercent = value;
    }

    /**
     * Gets the value of the autoliqdbasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOLIQDBASIS() {
        return autoliqdbasis;
    }

    /**
     * Sets the value of the autoliqdbasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOLIQDBASIS(String value) {
        this.autoliqdbasis = value;
    }

    /**
     * Gets the value of the projectaccount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROJECTACCOUNT() {
        return projectaccount;
    }

    /**
     * Sets the value of the projectaccount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROJECTACCOUNT(String value) {
        this.projectaccount = value;
    }

    /**
     * Gets the value of the retriesforadvice property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRETRIESFORADVICE() {
        return retriesforadvice;
    }

    /**
     * Sets the value of the retriesforadvice property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRETRIESFORADVICE(BigDecimal value) {
        this.retriesforadvice = value;
    }

    /**
     * Gets the value of the ratechangeaction property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATECHANGEACTION() {
        return ratechangeaction;
    }

    /**
     * Sets the value of the ratechangeaction property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATECHANGEACTION(String value) {
        this.ratechangeaction = value;
    }

    /**
     * Gets the value of the partialreleaseblock property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARTIALRELEASEBLOCK() {
        return partialreleaseblock;
    }

    /**
     * Sets the value of the partialreleaseblock property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARTIALRELEASEBLOCK(String value) {
        this.partialreleaseblock = value;
    }

    /**
     * Gets the value of the adjustinterestdiscounted property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADJUSTINTERESTDISCOUNTED() {
        return adjustinterestdiscounted;
    }

    /**
     * Sets the value of the adjustinterestdiscounted property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADJUSTINTERESTDISCOUNTED(String value) {
        this.adjustinterestdiscounted = value;
    }

    /**
     * Gets the value of the graceperiodcomp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGRACEPERIODCOMP() {
        return graceperiodcomp;
    }

    /**
     * Sets the value of the graceperiodcomp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGRACEPERIODCOMP(String value) {
        this.graceperiodcomp = value;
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

    /**
     * Gets the value of the adhocholidayrev property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADHOCHOLIDAYREV() {
        return adhocholidayrev;
    }

    /**
     * Sets the value of the adhocholidayrev property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADHOCHOLIDAYREV(String value) {
        this.adhocholidayrev = value;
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
     * Gets the value of the iofpaymentmethod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIOFPAYMENTMETHOD() {
        return iofpaymentmethod;
    }

    /**
     * Sets the value of the iofpaymentmethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIOFPAYMENTMETHOD(String value) {
        this.iofpaymentmethod = value;
    }

    /**
     * Gets the value of the rollconslmtgracedys property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLCONSLMTGRACEDYS() {
        return rollconslmtgracedys;
    }

    /**
     * Sets the value of the rollconslmtgracedys property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLCONSLMTGRACEDYS(String value) {
        this.rollconslmtgracedys = value;
    }

    /**
     * Gets the value of the provisioningmode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROVISIONINGMODE() {
        return provisioningmode;
    }

    /**
     * Sets the value of the provisioningmode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROVISIONINGMODE(String value) {
        this.provisioningmode = value;
    }

    /**
     * Gets the value of the regenbillnotc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREGENBILLNOTC() {
        return regenbillnotc;
    }

    /**
     * Sets the value of the regenbillnotc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREGENBILLNOTC(String value) {
        this.regenbillnotc = value;
    }

    /**
     * Gets the value of the adjustdue property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADJUSTDUE() {
        return adjustdue;
    }

    /**
     * Sets the value of the adjustdue property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADJUSTDUE(String value) {
        this.adjustdue = value;
    }

    /**
     * Gets the value of the ibanacctype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIBANACCTYPE() {
        return ibanacctype;
    }

    /**
     * Sets the value of the ibanacctype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIBANACCTYPE(String value) {
        this.ibanacctype = value;
    }

    /**
     * Gets the value of the filoanproduct property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFILOANPRODUCT() {
        return filoanproduct;
    }

    /**
     * Sets the value of the filoanproduct property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFILOANPRODUCT(String value) {
        this.filoanproduct = value;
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
     * Gets the value of the intcalcreq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTCALCREQ() {
        return intcalcreq;
    }

    /**
     * Sets the value of the intcalcreq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTCALCREQ(String value) {
        this.intcalcreq = value;
    }

    /**
     * Gets the value of the stchcustomerrating property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTCHCUSTOMERRATING() {
        return stchcustomerrating;
    }

    /**
     * Sets the value of the stchcustomerrating property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTCHCUSTOMERRATING(String value) {
        this.stchcustomerrating = value;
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
     * Gets the value of the holperiodDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the holperiodDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getHolperiodDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.HolperiodDet }
     * 
     * 
     */
    public List<ProductFullType.HolperiodDet> getHolperiodDet() {
        if (holperiodDet == null) {
            holperiodDet = new ArrayList<ProductFullType.HolperiodDet>();
        }
        return this.holperiodDet;
    }

    /**
     * Gets the value of the rollcompDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the rollcompDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRollcompDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.RollcompDet }
     * 
     * 
     */
    public List<ProductFullType.RollcompDet> getRollcompDet() {
        if (rollcompDet == null) {
            rollcompDet = new ArrayList<ProductFullType.RollcompDet>();
        }
        return this.rollcompDet;
    }

    /**
     * Gets the value of the statusLevel property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the statusLevel property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getStatusLevel().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.StatusLevel }
     * 
     * 
     */
    public List<ProductFullType.StatusLevel> getStatusLevel() {
        if (statusLevel == null) {
            statusLevel = new ArrayList<ProductFullType.StatusLevel>();
        }
        return this.statusLevel;
    }

    /**
     * Gets the value of the componentDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the componentDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComponentDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.ComponentDet }
     * 
     * 
     */
    public List<ProductFullType.ComponentDet> getComponentDet() {
        if (componentDet == null) {
            componentDet = new ArrayList<ProductFullType.ComponentDet>();
        }
        return this.componentDet;
    }

    /**
     * Gets the value of the rekeyDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the rekeyDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRekeyDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.RekeyDet }
     * 
     * 
     */
    public List<ProductFullType.RekeyDet> getRekeyDet() {
        if (rekeyDet == null) {
            rekeyDet = new ArrayList<ProductFullType.RekeyDet>();
        }
        return this.rekeyDet;
    }

    /**
     * Gets the value of the cvsLiq property.
     * 
     * @return
     *     possible object is
     *     {@link ProductFullType.CvsLiq }
     *     
     */
    public ProductFullType.CvsLiq getCvsLiq() {
        return cvsLiq;
    }

    /**
     * Sets the value of the cvsLiq property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductFullType.CvsLiq }
     *     
     */
    public void setCvsLiq(ProductFullType.CvsLiq value) {
        this.cvsLiq = value;
    }

    /**
     * Gets the value of the prodSummary property.
     * 
     * @return
     *     possible object is
     *     {@link ProductFullType.ProdSummary }
     *     
     */
    public ProductFullType.ProdSummary getProdSummary() {
        return prodSummary;
    }

    /**
     * Sets the value of the prodSummary property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductFullType.ProdSummary }
     *     
     */
    public void setProdSummary(ProductFullType.ProdSummary value) {
        this.prodSummary = value;
    }

    /**
     * Gets the value of the loanTopup property.
     * 
     * @return
     *     possible object is
     *     {@link ProductFullType.LoanTopup }
     *     
     */
    public ProductFullType.LoanTopup getLoanTopup() {
        return loanTopup;
    }

    /**
     * Sets the value of the loanTopup property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductFullType.LoanTopup }
     *     
     */
    public void setLoanTopup(ProductFullType.LoanTopup value) {
        this.loanTopup = value;
    }

    /**
     * Gets the value of the productEventUdfC property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the productEventUdfC property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductEventUdfC().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.ProductEventUdfC }
     * 
     * 
     */
    public List<ProductFullType.ProductEventUdfC> getProductEventUdfC() {
        if (productEventUdfC == null) {
            productEventUdfC = new ArrayList<ProductFullType.ProductEventUdfC>();
        }
        return this.productEventUdfC;
    }

    /**
     * Gets the value of the productEventUdfN property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the productEventUdfN property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductEventUdfN().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.ProductEventUdfN }
     * 
     * 
     */
    public List<ProductFullType.ProductEventUdfN> getProductEventUdfN() {
        if (productEventUdfN == null) {
            productEventUdfN = new ArrayList<ProductFullType.ProductEventUdfN>();
        }
        return this.productEventUdfN;
    }

    /**
     * Gets the value of the productEventUdfD property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the productEventUdfD property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductEventUdfD().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.ProductEventUdfD }
     * 
     * 
     */
    public List<ProductFullType.ProductEventUdfD> getProductEventUdfD() {
        if (productEventUdfD == null) {
            productEventUdfD = new ArrayList<ProductFullType.ProductEventUdfD>();
        }
        return this.productEventUdfD;
    }

    /**
     * Gets the value of the productMisDetails property.
     * 
     * @return
     *     possible object is
     *     {@link ProdMisDetailsFullType }
     *     
     */
    public ProdMisDetailsFullType getProductMisDetails() {
        return productMisDetails;
    }

    /**
     * Sets the value of the productMisDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProdMisDetailsFullType }
     *     
     */
    public void setProductMisDetails(ProdMisDetailsFullType value) {
        this.productMisDetails = value;
    }

    /**
     * Gets the value of the prdDtlsDef property.
     * 
     * @return
     *     possible object is
     *     {@link UserDataElmntFullType }
     *     
     */
    public UserDataElmntFullType getPrdDtlsDef() {
        return prdDtlsDef;
    }

    /**
     * Sets the value of the prdDtlsDef property.
     * 
     * @param value
     *     allowed object is
     *     {@link UserDataElmntFullType }
     *     
     */
    public void setPrdDtlsDef(UserDataElmntFullType value) {
        this.prdDtlsDef = value;
    }

    /**
     * Gets the value of the prodDetRth property.
     * 
     * @return
     *     possible object is
     *     {@link RoleHeadMapFullType }
     *     
     */
    public RoleHeadMapFullType getProdDetRth() {
        return prodDetRth;
    }

    /**
     * Sets the value of the prodDetRth property.
     * 
     * @param value
     *     allowed object is
     *     {@link RoleHeadMapFullType }
     *     
     */
    public void setProdDetRth(RoleHeadMapFullType value) {
        this.prodDetRth = value;
    }

    /**
     * Gets the value of the prdDtlsNotc property.
     * 
     * @return
     *     possible object is
     *     {@link NoticStmntFullType }
     *     
     */
    public NoticStmntFullType getPrdDtlsNotc() {
        return prdDtlsNotc;
    }

    /**
     * Sets the value of the prdDtlsNotc property.
     * 
     * @param value
     *     allowed object is
     *     {@link NoticStmntFullType }
     *     
     */
    public void setPrdDtlsNotc(NoticStmntFullType value) {
        this.prdDtlsNotc = value;
    }

    /**
     * Gets the value of the prdDtls property.
     * 
     * @return
     *     possible object is
     *     {@link ProdEventFullType }
     *     
     */
    public ProdEventFullType getPrdDtls() {
        return prdDtls;
    }

    /**
     * Sets the value of the prdDtls property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProdEventFullType }
     *     
     */
    public void setPrdDtls(ProdEventFullType value) {
        this.prdDtls = value;
    }

    /**
     * Gets the value of the prodCredit property.
     * 
     * @return
     *     possible object is
     *     {@link CreditScoreFullType }
     *     
     */
    public CreditScoreFullType getProdCredit() {
        return prodCredit;
    }

    /**
     * Sets the value of the prodCredit property.
     * 
     * @param value
     *     allowed object is
     *     {@link CreditScoreFullType }
     *     
     */
    public void setProdCredit(CreditScoreFullType value) {
        this.prodCredit = value;
    }

    /**
     * Gets the value of the productParty property.
     * 
     * @return
     *     possible object is
     *     {@link ProductPartyDtlsFullType }
     *     
     */
    public ProductPartyDtlsFullType getProductParty() {
        return productParty;
    }

    /**
     * Sets the value of the productParty property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductPartyDtlsFullType }
     *     
     */
    public void setProductParty(ProductPartyDtlsFullType value) {
        this.productParty = value;
    }

    /**
     * Gets the value of the productDiary property.
     * 
     * @return
     *     possible object is
     *     {@link ProductDiaryEvtDtlsFullType }
     *     
     */
    public ProductDiaryEvtDtlsFullType getProductDiary() {
        return productDiary;
    }

    /**
     * Sets the value of the productDiary property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductDiaryEvtDtlsFullType }
     *     
     */
    public void setProductDiary(ProductDiaryEvtDtlsFullType value) {
        this.productDiary = value;
    }

    /**
     * Gets the value of the productMadc property.
     * 
     * @return
     *     possible object is
     *     {@link AmtCalMethdFullType }
     *     
     */
    public AmtCalMethdFullType getProductMadc() {
        return productMadc;
    }

    /**
     * Sets the value of the productMadc property.
     * 
     * @param value
     *     allowed object is
     *     {@link AmtCalMethdFullType }
     *     
     */
    public void setProductMadc(AmtCalMethdFullType value) {
        this.productMadc = value;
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
     *         &lt;element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAINCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTPOSTREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INCLUDEINEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DAYSYR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GRCDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VERFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DAYSFRMCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="IRRAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PENBASCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRIODICITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PM_FORMULA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RATEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BASELEM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BALTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCRFREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCRSTMTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ACCRSTDATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PRPMTTHCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRPMTTHAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="COMPOUNDINGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TRACK_RECEIVABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TRACK_PAYABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXP_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="WITHHOLD_TAX_PER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="DEF_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="NEGATIVEINTEREST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="Dflt-Schedules" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="STREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="FRQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="STARTMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CLSSN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CAPTLD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DUEON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="Comp-Frm-Intermediate" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="BKFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="INTERMED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="Intermediate-Expr" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="Comp-Frm-Moratorium" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="DFLTMORFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="MORLIQFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="LIQMORTOEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="Moratorium-Expr" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="Comp-Frm-Book" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="AMORT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMORTBASELEM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="Book-Expr" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="Install-Status" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="STATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="STATRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CMPPENACCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="STATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="Stsh-Acct-Entry" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REVLLOSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                           &lt;/sequence&gt;
     *                         &lt;/restriction&gt;
     *                       &lt;/complexContent&gt;
     *                     &lt;/complexType&gt;
     *                   &lt;/element&gt;
     *                   &lt;element name="Stsh-Chgs" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                           &lt;/sequence&gt;
     *                         &lt;/restriction&gt;
     *                       &lt;/complexContent&gt;
     *                     &lt;/complexType&gt;
     *                   &lt;/element&gt;
     *                   &lt;element name="Stsh-Polcs" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "cmpname",
        "cmpdesc",
        "cmptype",
        "maincmp",
        "cmpccy",
        "intpostreq",
        "reptype",
        "propreq",
        "includeinemi",
        "daysmth",
        "daysyr",
        "grcdays",
        "verfunds",
        "daysfrmccy",
        "irrapp",
        "splint",
        "penbascmp",
        "priodicity",
        "pmformulatype",
        "rateuse",
        "baselem",
        "baltype",
        "accrreq",
        "accrfreq",
        "accrstmth",
        "accrstdate",
        "prpmtthccy",
        "prpmtthamt",
        "compoundingreq",
        "liquidationmode",
        "trackreceivable",
        "trackpayable",
        "expflag",
        "withholdtaxper",
        "defcharge",
        "negativeinterest",
        "dfltSchedules",
        "compFrmIntermediate",
        "compFrmMoratorium",
        "compFrmBook",
        "installStatus"
    })
    public static class ComponentDet {

        @XmlElement(name = "CMPNAME")
        protected String cmpname;
        @XmlElement(name = "CMPDESC")
        protected String cmpdesc;
        @XmlElement(name = "CMPTYPE")
        protected String cmptype;
        @XmlElement(name = "MAINCMP")
        protected String maincmp;
        @XmlElement(name = "CMPCCY")
        protected String cmpccy;
        @XmlElement(name = "INTPOSTREQ")
        protected String intpostreq;
        @XmlElement(name = "REPTYPE")
        protected String reptype;
        @XmlElement(name = "PROPREQ")
        protected String propreq;
        @XmlElement(name = "INCLUDEINEMI")
        protected String includeinemi;
        @XmlElement(name = "DAYSMTH")
        protected String daysmth;
        @XmlElement(name = "DAYSYR")
        protected String daysyr;
        @XmlElement(name = "GRCDAYS")
        protected BigDecimal grcdays;
        @XmlElement(name = "VERFUNDS")
        protected String verfunds;
        @XmlElement(name = "DAYSFRMCCY")
        protected String daysfrmccy;
        @XmlElement(name = "IRRAPP")
        protected String irrapp;
        @XmlElement(name = "SPLINT")
        protected String splint;
        @XmlElement(name = "PENBASCMP")
        protected String penbascmp;
        @XmlElement(name = "PRIODICITY")
        protected String priodicity;
        @XmlElement(name = "PM_FORMULA_TYPE")
        protected String pmformulatype;
        @XmlElement(name = "RATEUSE")
        protected String rateuse;
        @XmlElement(name = "BASELEM")
        protected String baselem;
        @XmlElement(name = "BALTYPE")
        protected String baltype;
        @XmlElement(name = "ACCRREQ")
        protected String accrreq;
        @XmlElement(name = "ACCRFREQ")
        protected String accrfreq;
        @XmlElement(name = "ACCRSTMTH")
        protected BigDecimal accrstmth;
        @XmlElement(name = "ACCRSTDATE")
        protected BigDecimal accrstdate;
        @XmlElement(name = "PRPMTTHCCY")
        protected String prpmtthccy;
        @XmlElement(name = "PRPMTTHAMT")
        protected BigDecimal prpmtthamt;
        @XmlElement(name = "COMPOUNDINGREQ")
        protected String compoundingreq;
        @XmlElement(name = "LIQUIDATION_MODE")
        protected String liquidationmode;
        @XmlElement(name = "TRACK_RECEIVABLE")
        protected String trackreceivable;
        @XmlElement(name = "TRACK_PAYABLE")
        protected String trackpayable;
        @XmlElement(name = "EXP_FLAG")
        protected String expflag;
        @XmlElement(name = "WITHHOLD_TAX_PER")
        protected BigDecimal withholdtaxper;
        @XmlElement(name = "DEF_CHARGE")
        protected String defcharge;
        @XmlElement(name = "NEGATIVEINTEREST")
        protected String negativeinterest;
        @XmlElement(name = "Dflt-Schedules")
        protected List<ProductFullType.ComponentDet.DfltSchedules> dfltSchedules;
        @XmlElement(name = "Comp-Frm-Intermediate")
        protected List<ProductFullType.ComponentDet.CompFrmIntermediate> compFrmIntermediate;
        @XmlElement(name = "Comp-Frm-Moratorium")
        protected List<ProductFullType.ComponentDet.CompFrmMoratorium> compFrmMoratorium;
        @XmlElement(name = "Comp-Frm-Book")
        protected List<ProductFullType.ComponentDet.CompFrmBook> compFrmBook;
        @XmlElement(name = "Install-Status")
        protected List<ProductFullType.ComponentDet.InstallStatus> installStatus;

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
         * Gets the value of the cmpdesc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPDESC() {
            return cmpdesc;
        }

        /**
         * Sets the value of the cmpdesc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPDESC(String value) {
            this.cmpdesc = value;
        }

        /**
         * Gets the value of the cmptype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPTYPE() {
            return cmptype;
        }

        /**
         * Sets the value of the cmptype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPTYPE(String value) {
            this.cmptype = value;
        }

        /**
         * Gets the value of the maincmp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCMP() {
            return maincmp;
        }

        /**
         * Sets the value of the maincmp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCMP(String value) {
            this.maincmp = value;
        }

        /**
         * Gets the value of the cmpccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPCCY() {
            return cmpccy;
        }

        /**
         * Sets the value of the cmpccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPCCY(String value) {
            this.cmpccy = value;
        }

        /**
         * Gets the value of the intpostreq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTPOSTREQ() {
            return intpostreq;
        }

        /**
         * Sets the value of the intpostreq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTPOSTREQ(String value) {
            this.intpostreq = value;
        }

        /**
         * Gets the value of the reptype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREPTYPE() {
            return reptype;
        }

        /**
         * Sets the value of the reptype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREPTYPE(String value) {
            this.reptype = value;
        }

        /**
         * Gets the value of the propreq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPREQ() {
            return propreq;
        }

        /**
         * Sets the value of the propreq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPREQ(String value) {
            this.propreq = value;
        }

        /**
         * Gets the value of the includeinemi property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINCLUDEINEMI() {
            return includeinemi;
        }

        /**
         * Sets the value of the includeinemi property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINCLUDEINEMI(String value) {
            this.includeinemi = value;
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
         * Gets the value of the daysyr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDAYSYR() {
            return daysyr;
        }

        /**
         * Sets the value of the daysyr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDAYSYR(String value) {
            this.daysyr = value;
        }

        /**
         * Gets the value of the grcdays property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getGRCDAYS() {
            return grcdays;
        }

        /**
         * Sets the value of the grcdays property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setGRCDAYS(BigDecimal value) {
            this.grcdays = value;
        }

        /**
         * Gets the value of the verfunds property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVERFUNDS() {
            return verfunds;
        }

        /**
         * Sets the value of the verfunds property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVERFUNDS(String value) {
            this.verfunds = value;
        }

        /**
         * Gets the value of the daysfrmccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDAYSFRMCCY() {
            return daysfrmccy;
        }

        /**
         * Sets the value of the daysfrmccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDAYSFRMCCY(String value) {
            this.daysfrmccy = value;
        }

        /**
         * Gets the value of the irrapp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIRRAPP() {
            return irrapp;
        }

        /**
         * Sets the value of the irrapp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIRRAPP(String value) {
            this.irrapp = value;
        }

        /**
         * Gets the value of the splint property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPLINT() {
            return splint;
        }

        /**
         * Sets the value of the splint property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPLINT(String value) {
            this.splint = value;
        }

        /**
         * Gets the value of the penbascmp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPENBASCMP() {
            return penbascmp;
        }

        /**
         * Sets the value of the penbascmp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPENBASCMP(String value) {
            this.penbascmp = value;
        }

        /**
         * Gets the value of the priodicity property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRIODICITY() {
            return priodicity;
        }

        /**
         * Sets the value of the priodicity property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRIODICITY(String value) {
            this.priodicity = value;
        }

        /**
         * Gets the value of the pmformulatype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPMFORMULATYPE() {
            return pmformulatype;
        }

        /**
         * Sets the value of the pmformulatype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPMFORMULATYPE(String value) {
            this.pmformulatype = value;
        }

        /**
         * Gets the value of the rateuse property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATEUSE() {
            return rateuse;
        }

        /**
         * Sets the value of the rateuse property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATEUSE(String value) {
            this.rateuse = value;
        }

        /**
         * Gets the value of the baselem property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASELEM() {
            return baselem;
        }

        /**
         * Sets the value of the baselem property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASELEM(String value) {
            this.baselem = value;
        }

        /**
         * Gets the value of the baltype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBALTYPE() {
            return baltype;
        }

        /**
         * Sets the value of the baltype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBALTYPE(String value) {
            this.baltype = value;
        }

        /**
         * Gets the value of the accrreq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRREQ() {
            return accrreq;
        }

        /**
         * Sets the value of the accrreq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRREQ(String value) {
            this.accrreq = value;
        }

        /**
         * Gets the value of the accrfreq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRFREQ() {
            return accrfreq;
        }

        /**
         * Sets the value of the accrfreq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRFREQ(String value) {
            this.accrfreq = value;
        }

        /**
         * Gets the value of the accrstmth property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getACCRSTMTH() {
            return accrstmth;
        }

        /**
         * Sets the value of the accrstmth property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setACCRSTMTH(BigDecimal value) {
            this.accrstmth = value;
        }

        /**
         * Gets the value of the accrstdate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getACCRSTDATE() {
            return accrstdate;
        }

        /**
         * Sets the value of the accrstdate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setACCRSTDATE(BigDecimal value) {
            this.accrstdate = value;
        }

        /**
         * Gets the value of the prpmtthccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRPMTTHCCY() {
            return prpmtthccy;
        }

        /**
         * Sets the value of the prpmtthccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRPMTTHCCY(String value) {
            this.prpmtthccy = value;
        }

        /**
         * Gets the value of the prpmtthamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPRPMTTHAMT() {
            return prpmtthamt;
        }

        /**
         * Sets the value of the prpmtthamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPRPMTTHAMT(BigDecimal value) {
            this.prpmtthamt = value;
        }

        /**
         * Gets the value of the compoundingreq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPOUNDINGREQ() {
            return compoundingreq;
        }

        /**
         * Sets the value of the compoundingreq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPOUNDINGREQ(String value) {
            this.compoundingreq = value;
        }

        /**
         * Gets the value of the liquidationmode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQUIDATIONMODE() {
            return liquidationmode;
        }

        /**
         * Sets the value of the liquidationmode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQUIDATIONMODE(String value) {
            this.liquidationmode = value;
        }

        /**
         * Gets the value of the trackreceivable property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACKRECEIVABLE() {
            return trackreceivable;
        }

        /**
         * Sets the value of the trackreceivable property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACKRECEIVABLE(String value) {
            this.trackreceivable = value;
        }

        /**
         * Gets the value of the trackpayable property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACKPAYABLE() {
            return trackpayable;
        }

        /**
         * Sets the value of the trackpayable property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACKPAYABLE(String value) {
            this.trackpayable = value;
        }

        /**
         * Gets the value of the expflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXPFLAG() {
            return expflag;
        }

        /**
         * Sets the value of the expflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXPFLAG(String value) {
            this.expflag = value;
        }

        /**
         * Gets the value of the withholdtaxper property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getWITHHOLDTAXPER() {
            return withholdtaxper;
        }

        /**
         * Sets the value of the withholdtaxper property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setWITHHOLDTAXPER(BigDecimal value) {
            this.withholdtaxper = value;
        }

        /**
         * Gets the value of the defcharge property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDEFCHARGE() {
            return defcharge;
        }

        /**
         * Sets the value of the defcharge property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDEFCHARGE(String value) {
            this.defcharge = value;
        }

        /**
         * Gets the value of the negativeinterest property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEGATIVEINTEREST() {
            return negativeinterest;
        }

        /**
         * Sets the value of the negativeinterest property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEGATIVEINTEREST(String value) {
            this.negativeinterest = value;
        }

        /**
         * Gets the value of the dfltSchedules property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the dfltSchedules property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDfltSchedules().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.ComponentDet.DfltSchedules }
         * 
         * 
         */
        public List<ProductFullType.ComponentDet.DfltSchedules> getDfltSchedules() {
            if (dfltSchedules == null) {
                dfltSchedules = new ArrayList<ProductFullType.ComponentDet.DfltSchedules>();
            }
            return this.dfltSchedules;
        }

        /**
         * Gets the value of the compFrmIntermediate property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the compFrmIntermediate property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCompFrmIntermediate().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.ComponentDet.CompFrmIntermediate }
         * 
         * 
         */
        public List<ProductFullType.ComponentDet.CompFrmIntermediate> getCompFrmIntermediate() {
            if (compFrmIntermediate == null) {
                compFrmIntermediate = new ArrayList<ProductFullType.ComponentDet.CompFrmIntermediate>();
            }
            return this.compFrmIntermediate;
        }

        /**
         * Gets the value of the compFrmMoratorium property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the compFrmMoratorium property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCompFrmMoratorium().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.ComponentDet.CompFrmMoratorium }
         * 
         * 
         */
        public List<ProductFullType.ComponentDet.CompFrmMoratorium> getCompFrmMoratorium() {
            if (compFrmMoratorium == null) {
                compFrmMoratorium = new ArrayList<ProductFullType.ComponentDet.CompFrmMoratorium>();
            }
            return this.compFrmMoratorium;
        }

        /**
         * Gets the value of the compFrmBook property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the compFrmBook property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCompFrmBook().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.ComponentDet.CompFrmBook }
         * 
         * 
         */
        public List<ProductFullType.ComponentDet.CompFrmBook> getCompFrmBook() {
            if (compFrmBook == null) {
                compFrmBook = new ArrayList<ProductFullType.ComponentDet.CompFrmBook>();
            }
            return this.compFrmBook;
        }

        /**
         * Gets the value of the installStatus property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the installStatus property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getInstallStatus().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.ComponentDet.InstallStatus }
         * 
         * 
         */
        public List<ProductFullType.ComponentDet.InstallStatus> getInstallStatus() {
            if (installStatus == null) {
                installStatus = new ArrayList<ProductFullType.ComponentDet.InstallStatus>();
            }
            return this.installStatus;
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
         *         &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="AMORT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMORTBASELEM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="Book-Expr" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "formula",
            "amort",
            "rndupto",
            "cmpddays",
            "cmpdmon",
            "cmpdyr",
            "amortbaselem",
            "rndupdwn",
            "duedateson",
            "startmonth",
            "bookExpr"
        })
        public static class CompFrmBook {

            @XmlElement(name = "FORMULA")
            protected String formula;
            @XmlElement(name = "AMORT")
            protected String amort;
            @XmlElement(name = "RNDUPTO")
            protected BigDecimal rndupto;
            @XmlElement(name = "CMPDDAYS")
            protected BigDecimal cmpddays;
            @XmlElement(name = "CMPDMON")
            protected BigDecimal cmpdmon;
            @XmlElement(name = "CMPDYR")
            protected BigDecimal cmpdyr;
            @XmlElement(name = "AMORTBASELEM")
            protected String amortbaselem;
            @XmlElement(name = "RNDUPDWN")
            protected String rndupdwn;
            @XmlElement(name = "DUE_DATES_ON")
            protected BigDecimal duedateson;
            @XmlElement(name = "START_MONTH")
            protected BigDecimal startmonth;
            @XmlElement(name = "Book-Expr")
            protected List<ProductFullType.ComponentDet.CompFrmBook.BookExpr> bookExpr;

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
             * Gets the value of the amort property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMORT() {
                return amort;
            }

            /**
             * Sets the value of the amort property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMORT(String value) {
                this.amort = value;
            }

            /**
             * Gets the value of the rndupto property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRNDUPTO() {
                return rndupto;
            }

            /**
             * Sets the value of the rndupto property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRNDUPTO(BigDecimal value) {
                this.rndupto = value;
            }

            /**
             * Gets the value of the cmpddays property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDDAYS() {
                return cmpddays;
            }

            /**
             * Sets the value of the cmpddays property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDDAYS(BigDecimal value) {
                this.cmpddays = value;
            }

            /**
             * Gets the value of the cmpdmon property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDMON() {
                return cmpdmon;
            }

            /**
             * Sets the value of the cmpdmon property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDMON(BigDecimal value) {
                this.cmpdmon = value;
            }

            /**
             * Gets the value of the cmpdyr property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDYR() {
                return cmpdyr;
            }

            /**
             * Sets the value of the cmpdyr property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDYR(BigDecimal value) {
                this.cmpdyr = value;
            }

            /**
             * Gets the value of the amortbaselem property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMORTBASELEM() {
                return amortbaselem;
            }

            /**
             * Sets the value of the amortbaselem property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMORTBASELEM(String value) {
                this.amortbaselem = value;
            }

            /**
             * Gets the value of the rndupdwn property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRNDUPDWN() {
                return rndupdwn;
            }

            /**
             * Sets the value of the rndupdwn property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRNDUPDWN(String value) {
                this.rndupdwn = value;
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
             * Gets the value of the bookExpr property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the bookExpr property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getBookExpr().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.CompFrmBook.BookExpr }
             * 
             * 
             */
            public List<ProductFullType.ComponentDet.CompFrmBook.BookExpr> getBookExpr() {
                if (bookExpr == null) {
                    bookExpr = new ArrayList<ProductFullType.ComponentDet.CompFrmBook.BookExpr>();
                }
                return this.bookExpr;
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
             *         &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
                "cond",
                "result",
                "frmtype"
            })
            public static class BookExpr {

                @XmlElement(name = "EXPRLINE")
                protected BigDecimal exprline;
                @XmlElement(name = "COND")
                protected String cond;
                @XmlElement(name = "RESULT")
                protected String result;
                @XmlElement(name = "FRMTYPE")
                protected String frmtype;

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
                 * Gets the value of the cond property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOND() {
                    return cond;
                }

                /**
                 * Sets the value of the cond property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOND(String value) {
                    this.cond = value;
                }

                /**
                 * Gets the value of the result property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getRESULT() {
                    return result;
                }

                /**
                 * Sets the value of the result property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setRESULT(String value) {
                    this.result = value;
                }

                /**
                 * Gets the value of the frmtype property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFRMTYPE() {
                    return frmtype;
                }

                /**
                 * Sets the value of the frmtype property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFRMTYPE(String value) {
                    this.frmtype = value;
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
         *         &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="BKFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="INTERMED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="Intermediate-Expr" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "formula",
            "rndupto",
            "bkflg",
            "cmpddays",
            "cmpdmon",
            "cmpdyr",
            "rndupdwn",
            "intermed",
            "intermediateExpr"
        })
        public static class CompFrmIntermediate {

            @XmlElement(name = "FORMULA")
            protected String formula;
            @XmlElement(name = "RNDUPTO")
            protected BigDecimal rndupto;
            @XmlElement(name = "BKFLG")
            protected String bkflg;
            @XmlElement(name = "CMPDDAYS")
            protected BigDecimal cmpddays;
            @XmlElement(name = "CMPDMON")
            protected BigDecimal cmpdmon;
            @XmlElement(name = "CMPDYR")
            protected BigDecimal cmpdyr;
            @XmlElement(name = "RNDUPDWN")
            protected String rndupdwn;
            @XmlElement(name = "INTERMED")
            protected String intermed;
            @XmlElement(name = "Intermediate-Expr")
            protected List<ProductFullType.ComponentDet.CompFrmIntermediate.IntermediateExpr> intermediateExpr;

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
             * Gets the value of the rndupto property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRNDUPTO() {
                return rndupto;
            }

            /**
             * Sets the value of the rndupto property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRNDUPTO(BigDecimal value) {
                this.rndupto = value;
            }

            /**
             * Gets the value of the bkflg property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBKFLG() {
                return bkflg;
            }

            /**
             * Sets the value of the bkflg property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBKFLG(String value) {
                this.bkflg = value;
            }

            /**
             * Gets the value of the cmpddays property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDDAYS() {
                return cmpddays;
            }

            /**
             * Sets the value of the cmpddays property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDDAYS(BigDecimal value) {
                this.cmpddays = value;
            }

            /**
             * Gets the value of the cmpdmon property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDMON() {
                return cmpdmon;
            }

            /**
             * Sets the value of the cmpdmon property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDMON(BigDecimal value) {
                this.cmpdmon = value;
            }

            /**
             * Gets the value of the cmpdyr property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDYR() {
                return cmpdyr;
            }

            /**
             * Sets the value of the cmpdyr property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDYR(BigDecimal value) {
                this.cmpdyr = value;
            }

            /**
             * Gets the value of the rndupdwn property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRNDUPDWN() {
                return rndupdwn;
            }

            /**
             * Sets the value of the rndupdwn property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRNDUPDWN(String value) {
                this.rndupdwn = value;
            }

            /**
             * Gets the value of the intermed property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTERMED() {
                return intermed;
            }

            /**
             * Sets the value of the intermed property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTERMED(String value) {
                this.intermed = value;
            }

            /**
             * Gets the value of the intermediateExpr property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the intermediateExpr property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getIntermediateExpr().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.CompFrmIntermediate.IntermediateExpr }
             * 
             * 
             */
            public List<ProductFullType.ComponentDet.CompFrmIntermediate.IntermediateExpr> getIntermediateExpr() {
                if (intermediateExpr == null) {
                    intermediateExpr = new ArrayList<ProductFullType.ComponentDet.CompFrmIntermediate.IntermediateExpr>();
                }
                return this.intermediateExpr;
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
             *         &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
                "cond",
                "result",
                "frmtype"
            })
            public static class IntermediateExpr {

                @XmlElement(name = "EXPRLINE")
                protected BigDecimal exprline;
                @XmlElement(name = "COND")
                protected String cond;
                @XmlElement(name = "RESULT")
                protected String result;
                @XmlElement(name = "FRMTYPE")
                protected String frmtype;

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
                 * Gets the value of the cond property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOND() {
                    return cond;
                }

                /**
                 * Sets the value of the cond property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOND(String value) {
                    this.cond = value;
                }

                /**
                 * Gets the value of the result property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getRESULT() {
                    return result;
                }

                /**
                 * Sets the value of the result property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setRESULT(String value) {
                    this.result = value;
                }

                /**
                 * Gets the value of the frmtype property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFRMTYPE() {
                    return frmtype;
                }

                /**
                 * Sets the value of the frmtype property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFRMTYPE(String value) {
                    this.frmtype = value;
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
         *         &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="DFLTMORFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="MORLIQFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="LIQMORTOEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="Moratorium-Expr" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "formula",
            "rndupto",
            "dfltmorfrm",
            "morliqfrm",
            "cmpddays",
            "cmpdmon",
            "cmpdyr",
            "liqmortoemi",
            "rndupdwn",
            "moratoriumExpr"
        })
        public static class CompFrmMoratorium {

            @XmlElement(name = "FORMULA")
            protected String formula;
            @XmlElement(name = "RNDUPTO")
            protected BigDecimal rndupto;
            @XmlElement(name = "DFLTMORFRM")
            protected String dfltmorfrm;
            @XmlElement(name = "MORLIQFRM")
            protected String morliqfrm;
            @XmlElement(name = "CMPDDAYS")
            protected BigDecimal cmpddays;
            @XmlElement(name = "CMPDMON")
            protected BigDecimal cmpdmon;
            @XmlElement(name = "CMPDYR")
            protected BigDecimal cmpdyr;
            @XmlElement(name = "LIQMORTOEMI")
            protected String liqmortoemi;
            @XmlElement(name = "RNDUPDWN")
            protected String rndupdwn;
            @XmlElement(name = "Moratorium-Expr")
            protected List<ProductFullType.ComponentDet.CompFrmMoratorium.MoratoriumExpr> moratoriumExpr;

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
             * Gets the value of the rndupto property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRNDUPTO() {
                return rndupto;
            }

            /**
             * Sets the value of the rndupto property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRNDUPTO(BigDecimal value) {
                this.rndupto = value;
            }

            /**
             * Gets the value of the dfltmorfrm property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDFLTMORFRM() {
                return dfltmorfrm;
            }

            /**
             * Sets the value of the dfltmorfrm property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDFLTMORFRM(String value) {
                this.dfltmorfrm = value;
            }

            /**
             * Gets the value of the morliqfrm property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMORLIQFRM() {
                return morliqfrm;
            }

            /**
             * Sets the value of the morliqfrm property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMORLIQFRM(String value) {
                this.morliqfrm = value;
            }

            /**
             * Gets the value of the cmpddays property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDDAYS() {
                return cmpddays;
            }

            /**
             * Sets the value of the cmpddays property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDDAYS(BigDecimal value) {
                this.cmpddays = value;
            }

            /**
             * Gets the value of the cmpdmon property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDMON() {
                return cmpdmon;
            }

            /**
             * Sets the value of the cmpdmon property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDMON(BigDecimal value) {
                this.cmpdmon = value;
            }

            /**
             * Gets the value of the cmpdyr property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDYR() {
                return cmpdyr;
            }

            /**
             * Sets the value of the cmpdyr property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDYR(BigDecimal value) {
                this.cmpdyr = value;
            }

            /**
             * Gets the value of the liqmortoemi property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLIQMORTOEMI() {
                return liqmortoemi;
            }

            /**
             * Sets the value of the liqmortoemi property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLIQMORTOEMI(String value) {
                this.liqmortoemi = value;
            }

            /**
             * Gets the value of the rndupdwn property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRNDUPDWN() {
                return rndupdwn;
            }

            /**
             * Sets the value of the rndupdwn property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRNDUPDWN(String value) {
                this.rndupdwn = value;
            }

            /**
             * Gets the value of the moratoriumExpr property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the moratoriumExpr property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getMoratoriumExpr().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.CompFrmMoratorium.MoratoriumExpr }
             * 
             * 
             */
            public List<ProductFullType.ComponentDet.CompFrmMoratorium.MoratoriumExpr> getMoratoriumExpr() {
                if (moratoriumExpr == null) {
                    moratoriumExpr = new ArrayList<ProductFullType.ComponentDet.CompFrmMoratorium.MoratoriumExpr>();
                }
                return this.moratoriumExpr;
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
             *         &lt;element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
                "cond",
                "result",
                "frmtype"
            })
            public static class MoratoriumExpr {

                @XmlElement(name = "EXPRLINE")
                protected BigDecimal exprline;
                @XmlElement(name = "COND")
                protected String cond;
                @XmlElement(name = "RESULT")
                protected String result;
                @XmlElement(name = "FRMTYPE")
                protected String frmtype;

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
                 * Gets the value of the cond property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOND() {
                    return cond;
                }

                /**
                 * Sets the value of the cond property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOND(String value) {
                    this.cond = value;
                }

                /**
                 * Gets the value of the result property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getRESULT() {
                    return result;
                }

                /**
                 * Sets the value of the result property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setRESULT(String value) {
                    this.result = value;
                }

                /**
                 * Gets the value of the frmtype property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFRMTYPE() {
                    return frmtype;
                }

                /**
                 * Sets the value of the frmtype property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFRMTYPE(String value) {
                    this.frmtype = value;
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
         *         &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="STREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="FRQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="STARTMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CLSSN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CAPTLD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="DUEON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "stref",
            "freq",
            "frqunit",
            "startday",
            "startdt",
            "startmon",
            "noofsch",
            "formula",
            "clssn",
            "schflag",
            "captld",
            "dueon"
        })
        public static class DfltSchedules {

            @XmlElement(name = "SCHTYPE")
            protected String schtype;
            @XmlElement(name = "STREF")
            protected String stref;
            @XmlElement(name = "FREQ")
            protected BigDecimal freq;
            @XmlElement(name = "FRQUNIT")
            protected String frqunit;
            @XmlElement(name = "STARTDAY")
            protected String startday;
            @XmlElement(name = "STARTDT")
            protected BigDecimal startdt;
            @XmlElement(name = "STARTMON")
            protected BigDecimal startmon;
            @XmlElement(name = "NOOFSCH")
            protected BigDecimal noofsch;
            @XmlElement(name = "FORMULA")
            protected String formula;
            @XmlElement(name = "CLSSN")
            protected BigDecimal clssn;
            @XmlElement(name = "SCHFLAG")
            protected String schflag;
            @XmlElement(name = "CAPTLD")
            protected String captld;
            @XmlElement(name = "DUEON")
            protected BigDecimal dueon;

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
             * Gets the value of the stref property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTREF() {
                return stref;
            }

            /**
             * Sets the value of the stref property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTREF(String value) {
                this.stref = value;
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
             * Gets the value of the startdt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSTARTDT() {
                return startdt;
            }

            /**
             * Sets the value of the startdt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSTARTDT(BigDecimal value) {
                this.startdt = value;
            }

            /**
             * Gets the value of the startmon property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSTARTMON() {
                return startmon;
            }

            /**
             * Sets the value of the startmon property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSTARTMON(BigDecimal value) {
                this.startmon = value;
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
             * Gets the value of the clssn property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCLSSN() {
                return clssn;
            }

            /**
             * Sets the value of the clssn property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCLSSN(BigDecimal value) {
                this.clssn = value;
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
             * Gets the value of the captld property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCAPTLD() {
                return captld;
            }

            /**
             * Sets the value of the captld property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCAPTLD(String value) {
                this.captld = value;
            }

            /**
             * Gets the value of the dueon property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getDUEON() {
                return dueon;
            }

            /**
             * Sets the value of the dueon property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setDUEON(BigDecimal value) {
                this.dueon = value;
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
         *         &lt;element name="STATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="STATRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CMPPENACCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="STATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="Stsh-Acct-Entry" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REVLLOSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                 &lt;/sequence&gt;
         *               &lt;/restriction&gt;
         *             &lt;/complexContent&gt;
         *           &lt;/complexType&gt;
         *         &lt;/element&gt;
         *         &lt;element name="Stsh-Chgs" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                 &lt;/sequence&gt;
         *               &lt;/restriction&gt;
         *             &lt;/complexContent&gt;
         *           &lt;/complexType&gt;
         *         &lt;/element&gt;
         *         &lt;element name="Stsh-Polcs" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "statcd",
            "statrule",
            "seqno",
            "cmppenaccr",
            "statdes",
            "stshAcctEntry",
            "stshChgs",
            "stshPolcs"
        })
        public static class InstallStatus {

            @XmlElement(name = "STATCD")
            protected String statcd;
            @XmlElement(name = "STATRULE")
            protected String statrule;
            @XmlElement(name = "SEQNO")
            protected BigDecimal seqno;
            @XmlElement(name = "CMPPENACCR")
            protected String cmppenaccr;
            @XmlElement(name = "STATDES")
            protected String statdes;
            @XmlElement(name = "Stsh-Acct-Entry")
            protected List<ProductFullType.ComponentDet.InstallStatus.StshAcctEntry> stshAcctEntry;
            @XmlElement(name = "Stsh-Chgs")
            protected List<ProductFullType.ComponentDet.InstallStatus.StshChgs> stshChgs;
            @XmlElement(name = "Stsh-Polcs")
            protected List<ProductFullType.ComponentDet.InstallStatus.StshPolcs> stshPolcs;

            /**
             * Gets the value of the statcd property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTATCD() {
                return statcd;
            }

            /**
             * Sets the value of the statcd property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTATCD(String value) {
                this.statcd = value;
            }

            /**
             * Gets the value of the statrule property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTATRULE() {
                return statrule;
            }

            /**
             * Sets the value of the statrule property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTATRULE(String value) {
                this.statrule = value;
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
             * Gets the value of the cmppenaccr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCMPPENACCR() {
                return cmppenaccr;
            }

            /**
             * Sets the value of the cmppenaccr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCMPPENACCR(String value) {
                this.cmppenaccr = value;
            }

            /**
             * Gets the value of the statdes property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTATDES() {
                return statdes;
            }

            /**
             * Sets the value of the statdes property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTATDES(String value) {
                this.statdes = value;
            }

            /**
             * Gets the value of the stshAcctEntry property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the stshAcctEntry property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStshAcctEntry().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.InstallStatus.StshAcctEntry }
             * 
             * 
             */
            public List<ProductFullType.ComponentDet.InstallStatus.StshAcctEntry> getStshAcctEntry() {
                if (stshAcctEntry == null) {
                    stshAcctEntry = new ArrayList<ProductFullType.ComponentDet.InstallStatus.StshAcctEntry>();
                }
                return this.stshAcctEntry;
            }

            /**
             * Gets the value of the stshChgs property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the stshChgs property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStshChgs().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.InstallStatus.StshChgs }
             * 
             * 
             */
            public List<ProductFullType.ComponentDet.InstallStatus.StshChgs> getStshChgs() {
                if (stshChgs == null) {
                    stshChgs = new ArrayList<ProductFullType.ComponentDet.InstallStatus.StshChgs>();
                }
                return this.stshChgs;
            }

            /**
             * Gets the value of the stshPolcs property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the stshPolcs property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStshPolcs().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.InstallStatus.StshPolcs }
             * 
             * 
             */
            public List<ProductFullType.ComponentDet.InstallStatus.StshPolcs> getStshPolcs() {
                if (stshPolcs == null) {
                    stshPolcs = new ArrayList<ProductFullType.ComponentDet.InstallStatus.StshPolcs>();
                }
                return this.stshPolcs;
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
             *         &lt;element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REVLLOSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
                "txncd",
                "drcrind",
                "netind",
                "accrolecd",
                "amttag",
                "roletype",
                "amttagtype",
                "mishead",
                "revlreq",
                "revlprftgl",
                "revllosgl",
                "revlratecd",
                "revltxncd",
                "holtr",
                "balchkbat",
                "dlnqprd",
                "entprno"
            })
            public static class StshAcctEntry {

                @XmlElement(name = "TXNCD")
                protected String txncd;
                @XmlElement(name = "DRCRIND")
                protected String drcrind;
                @XmlElement(name = "NETIND")
                protected String netind;
                @XmlElement(name = "ACCROLECD")
                protected String accrolecd;
                @XmlElement(name = "AMTTAG")
                protected String amttag;
                @XmlElement(name = "ROLETYPE")
                protected String roletype;
                @XmlElement(name = "AMTTAGTYPE")
                protected String amttagtype;
                @XmlElement(name = "MISHEAD")
                protected String mishead;
                @XmlElement(name = "REVLREQ")
                protected String revlreq;
                @XmlElement(name = "REVLPRFTGL")
                protected String revlprftgl;
                @XmlElement(name = "REVLLOSGL")
                protected String revllosgl;
                @XmlElement(name = "REVLRATECD")
                protected String revlratecd;
                @XmlElement(name = "REVLTXNCD")
                protected String revltxncd;
                @XmlElement(name = "HOLTR")
                protected String holtr;
                @XmlElement(name = "BALCHKBAT")
                protected String balchkbat;
                @XmlElement(name = "DLNQPRD")
                protected String dlnqprd;
                @XmlElement(name = "ENTPRNO")
                protected BigDecimal entprno;

                /**
                 * Gets the value of the txncd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNCD() {
                    return txncd;
                }

                /**
                 * Sets the value of the txncd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNCD(String value) {
                    this.txncd = value;
                }

                /**
                 * Gets the value of the drcrind property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDRCRIND() {
                    return drcrind;
                }

                /**
                 * Sets the value of the drcrind property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDRCRIND(String value) {
                    this.drcrind = value;
                }

                /**
                 * Gets the value of the netind property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getNETIND() {
                    return netind;
                }

                /**
                 * Sets the value of the netind property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setNETIND(String value) {
                    this.netind = value;
                }

                /**
                 * Gets the value of the accrolecd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getACCROLECD() {
                    return accrolecd;
                }

                /**
                 * Sets the value of the accrolecd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setACCROLECD(String value) {
                    this.accrolecd = value;
                }

                /**
                 * Gets the value of the amttag property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getAMTTAG() {
                    return amttag;
                }

                /**
                 * Sets the value of the amttag property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setAMTTAG(String value) {
                    this.amttag = value;
                }

                /**
                 * Gets the value of the roletype property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getROLETYPE() {
                    return roletype;
                }

                /**
                 * Sets the value of the roletype property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setROLETYPE(String value) {
                    this.roletype = value;
                }

                /**
                 * Gets the value of the amttagtype property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getAMTTAGTYPE() {
                    return amttagtype;
                }

                /**
                 * Sets the value of the amttagtype property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setAMTTAGTYPE(String value) {
                    this.amttagtype = value;
                }

                /**
                 * Gets the value of the mishead property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getMISHEAD() {
                    return mishead;
                }

                /**
                 * Sets the value of the mishead property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setMISHEAD(String value) {
                    this.mishead = value;
                }

                /**
                 * Gets the value of the revlreq property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLREQ() {
                    return revlreq;
                }

                /**
                 * Sets the value of the revlreq property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLREQ(String value) {
                    this.revlreq = value;
                }

                /**
                 * Gets the value of the revlprftgl property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLPRFTGL() {
                    return revlprftgl;
                }

                /**
                 * Sets the value of the revlprftgl property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLPRFTGL(String value) {
                    this.revlprftgl = value;
                }

                /**
                 * Gets the value of the revllosgl property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLLOSGL() {
                    return revllosgl;
                }

                /**
                 * Sets the value of the revllosgl property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLLOSGL(String value) {
                    this.revllosgl = value;
                }

                /**
                 * Gets the value of the revlratecd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLRATECD() {
                    return revlratecd;
                }

                /**
                 * Sets the value of the revlratecd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLRATECD(String value) {
                    this.revlratecd = value;
                }

                /**
                 * Gets the value of the revltxncd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLTXNCD() {
                    return revltxncd;
                }

                /**
                 * Sets the value of the revltxncd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLTXNCD(String value) {
                    this.revltxncd = value;
                }

                /**
                 * Gets the value of the holtr property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getHOLTR() {
                    return holtr;
                }

                /**
                 * Sets the value of the holtr property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setHOLTR(String value) {
                    this.holtr = value;
                }

                /**
                 * Gets the value of the balchkbat property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBALCHKBAT() {
                    return balchkbat;
                }

                /**
                 * Sets the value of the balchkbat property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBALCHKBAT(String value) {
                    this.balchkbat = value;
                }

                /**
                 * Gets the value of the dlnqprd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDLNQPRD() {
                    return dlnqprd;
                }

                /**
                 * Sets the value of the dlnqprd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDLNQPRD(String value) {
                    this.dlnqprd = value;
                }

                /**
                 * Gets the value of the entprno property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getENTPRNO() {
                    return entprno;
                }

                /**
                 * Sets the value of the entprno property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setENTPRNO(BigDecimal value) {
                    this.entprno = value;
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
             *         &lt;element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
                "chgcmp"
            })
            public static class StshChgs {

                @XmlElement(name = "CHGCMP")
                protected String chgcmp;

                /**
                 * Gets the value of the chgcmp property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCHGCMP() {
                    return chgcmp;
                }

                /**
                 * Sets the value of the chgcmp property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCHGCMP(String value) {
                    this.chgcmp = value;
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
             *         &lt;element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
                "polcd",
                "exectype"
            })
            public static class StshPolcs {

                @XmlElement(name = "POLCD")
                protected String polcd;
                @XmlElement(name = "EXECTYPE")
                protected String exectype;

                /**
                 * Gets the value of the polcd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getPOLCD() {
                    return polcd;
                }

                /**
                 * Sets the value of the polcd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setPOLCD(String value) {
                    this.polcd = value;
                }

                /**
                 * Gets the value of the exectype property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getEXECTYPE() {
                    return exectype;
                }

                /**
                 * Sets the value of the exectype property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setEXECTYPE(String value) {
                    this.exectype = value;
                }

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
     *     &lt;/restriction&gt;
     *   &lt;/complexContent&gt;
     * &lt;/complexType&gt;
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class CvsLiq {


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
     *         &lt;element name="HOLPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "holperd"
    })
    public static class HolperiodDet {

        @XmlElement(name = "HOLPERD")
        protected String holperd;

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
     *         &lt;element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TOPUP_VALIDATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PERCENT1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PERCENT2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAX_ODUE_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="TENOR_FROM_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="TENOR_TO_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="MAXIMUM_TOPUP_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="MINBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "productcode",
        "topupvalidation",
        "percent1",
        "percent2",
        "basis",
        "maxoduedays",
        "tenorfromdays",
        "tenortodays",
        "maximumtopupallowed",
        "minbasis"
    })
    public static class LoanTopup {

        @XmlElement(name = "PRODUCT_CODE")
        protected String productcode;
        @XmlElement(name = "TOPUP_VALIDATION")
        protected String topupvalidation;
        @XmlElement(name = "PERCENT1")
        protected BigDecimal percent1;
        @XmlElement(name = "PERCENT2")
        protected BigDecimal percent2;
        @XmlElement(name = "BASIS")
        protected String basis;
        @XmlElement(name = "MAX_ODUE_DAYS")
        protected BigDecimal maxoduedays;
        @XmlElement(name = "TENOR_FROM_DAYS")
        protected BigDecimal tenorfromdays;
        @XmlElement(name = "TENOR_TO_DAYS")
        protected BigDecimal tenortodays;
        @XmlElement(name = "MAXIMUM_TOPUP_ALLOWED")
        protected BigDecimal maximumtopupallowed;
        @XmlElement(name = "MINBASIS")
        protected String minbasis;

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
         * Gets the value of the topupvalidation property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTOPUPVALIDATION() {
            return topupvalidation;
        }

        /**
         * Sets the value of the topupvalidation property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTOPUPVALIDATION(String value) {
            this.topupvalidation = value;
        }

        /**
         * Gets the value of the percent1 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPERCENT1() {
            return percent1;
        }

        /**
         * Sets the value of the percent1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPERCENT1(BigDecimal value) {
            this.percent1 = value;
        }

        /**
         * Gets the value of the percent2 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPERCENT2() {
            return percent2;
        }

        /**
         * Sets the value of the percent2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPERCENT2(BigDecimal value) {
            this.percent2 = value;
        }

        /**
         * Gets the value of the basis property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASIS() {
            return basis;
        }

        /**
         * Sets the value of the basis property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASIS(String value) {
            this.basis = value;
        }

        /**
         * Gets the value of the maxoduedays property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXODUEDAYS() {
            return maxoduedays;
        }

        /**
         * Sets the value of the maxoduedays property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXODUEDAYS(BigDecimal value) {
            this.maxoduedays = value;
        }

        /**
         * Gets the value of the tenorfromdays property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTENORFROMDAYS() {
            return tenorfromdays;
        }

        /**
         * Sets the value of the tenorfromdays property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTENORFROMDAYS(BigDecimal value) {
            this.tenorfromdays = value;
        }

        /**
         * Gets the value of the tenortodays property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTENORTODAYS() {
            return tenortodays;
        }

        /**
         * Sets the value of the tenortodays property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTENORTODAYS(BigDecimal value) {
            this.tenortodays = value;
        }

        /**
         * Gets the value of the maximumtopupallowed property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXIMUMTOPUPALLOWED() {
            return maximumtopupallowed;
        }

        /**
         * Sets the value of the maximumtopupallowed property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXIMUMTOPUPALLOWED(BigDecimal value) {
            this.maximumtopupallowed = value;
        }

        /**
         * Gets the value of the minbasis property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMINBASIS() {
            return minbasis;
        }

        /**
         * Sets the value of the minbasis property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMINBASIS(String value) {
            this.minbasis = value;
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
     *         &lt;element name="MODULECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROLLALWD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "modulecd",
        "prdcd",
        "prddesc",
        "enddt",
        "prdcat",
        "prdtyp",
        "rollalwd"
    })
    public static class ProdSummary {

        @XmlElement(name = "MODULECD")
        protected String modulecd;
        @XmlElement(name = "PRDCD")
        protected String prdcd;
        @XmlElement(name = "PRDDESC")
        protected String prddesc;
        @XmlElement(name = "ENDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar enddt;
        @XmlElement(name = "PRDCAT")
        protected String prdcat;
        @XmlElement(name = "PRDTYP")
        protected String prdtyp;
        @XmlElement(name = "ROLLALWD")
        protected String rollalwd;

        /**
         * Gets the value of the modulecd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMODULECD() {
            return modulecd;
        }

        /**
         * Sets the value of the modulecd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMODULECD(String value) {
            this.modulecd = value;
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
         * Gets the value of the prdtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRDTYP() {
            return prdtyp;
        }

        /**
         * Sets the value of the prdtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRDTYP(String value) {
            this.prdtyp = value;
        }

        /**
         * Gets the value of the rollalwd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLALWD() {
            return rollalwd;
        }

        /**
         * Sets the value of the rollalwd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLALWD(String value) {
            this.rollalwd = value;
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
     *         &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "desc",
        "fieldname",
        "fldno"
    })
    public static class ProductEventUdfC {

        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "FIELDNAME")
        protected String fieldname;
        @XmlElement(name = "FLDNO")
        protected BigDecimal fldno;

        /**
         * Gets the value of the desc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESC() {
            return desc;
        }

        /**
         * Sets the value of the desc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESC(String value) {
            this.desc = value;
        }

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
     *         &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "desc",
        "fieldname",
        "fldno"
    })
    public static class ProductEventUdfD {

        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "FIELDNAME")
        protected String fieldname;
        @XmlElement(name = "FLDNO")
        protected BigDecimal fldno;

        /**
         * Gets the value of the desc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESC() {
            return desc;
        }

        /**
         * Sets the value of the desc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESC(String value) {
            this.desc = value;
        }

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
     *         &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "desc",
        "fieldname",
        "fldno"
    })
    public static class ProductEventUdfN {

        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "FIELDNAME")
        protected String fieldname;
        @XmlElement(name = "FLDNO")
        protected BigDecimal fldno;

        /**
         * Gets the value of the desc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESC() {
            return desc;
        }

        /**
         * Sets the value of the desc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESC(String value) {
            this.desc = value;
        }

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
        "fldname"
    })
    public static class RekeyDet {

        @XmlElement(name = "FLDNAME")
        protected String fldname;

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
     *         &lt;element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "cmpname"
    })
    public static class RollcompDet {

        @XmlElement(name = "CMPNAME")
        protected String cmpname;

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
     *         &lt;element name="STATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADVERSTYLVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="STOPREV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="READINSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REV_INC_TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="REV_INC_UNITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LEAST_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPOUND_ON_STCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="Status-Det" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="TOSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DRVRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="MVMTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CMPACCRSTCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="Stch-Acct-Entry" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REVLLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                           &lt;/sequence&gt;
     *                         &lt;/restriction&gt;
     *                       &lt;/complexContent&gt;
     *                     &lt;/complexType&gt;
     *                   &lt;/element&gt;
     *                   &lt;element name="Stch-Polcs" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                           &lt;/sequence&gt;
     *                         &lt;/restriction&gt;
     *                       &lt;/complexContent&gt;
     *                     &lt;/complexType&gt;
     *                   &lt;/element&gt;
     *                   &lt;element name="Stch-Adv" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="GENTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="CHGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                           &lt;/sequence&gt;
     *                         &lt;/restriction&gt;
     *                       &lt;/complexContent&gt;
     *                     &lt;/complexType&gt;
     *                   &lt;/element&gt;
     *                   &lt;element name="Stch-Chgs" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="Liq-Order" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LIQORDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "statcd",
        "statdes",
        "adverstylvl",
        "stoprev",
        "readinstat",
        "revinctenor",
        "revincunits",
        "leastint",
        "compoundonstch",
        "statusDet",
        "liqOrder"
    })
    public static class StatusLevel {

        @XmlElement(name = "STATCD")
        protected String statcd;
        @XmlElement(name = "STATDES")
        protected String statdes;
        @XmlElement(name = "ADVERSTYLVL")
        protected BigDecimal adverstylvl;
        @XmlElement(name = "STOPREV")
        protected String stoprev;
        @XmlElement(name = "READINSTAT")
        protected String readinstat;
        @XmlElement(name = "REV_INC_TENOR")
        protected BigDecimal revinctenor;
        @XmlElement(name = "REV_INC_UNITS")
        protected String revincunits;
        @XmlElement(name = "LEAST_INT")
        protected String leastint;
        @XmlElement(name = "COMPOUND_ON_STCH")
        protected String compoundonstch;
        @XmlElement(name = "Status-Det")
        protected List<ProductFullType.StatusLevel.StatusDet> statusDet;
        @XmlElement(name = "Liq-Order")
        protected List<ProductFullType.StatusLevel.LiqOrder> liqOrder;

        /**
         * Gets the value of the statcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATCD() {
            return statcd;
        }

        /**
         * Sets the value of the statcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATCD(String value) {
            this.statcd = value;
        }

        /**
         * Gets the value of the statdes property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATDES() {
            return statdes;
        }

        /**
         * Sets the value of the statdes property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATDES(String value) {
            this.statdes = value;
        }

        /**
         * Gets the value of the adverstylvl property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getADVERSTYLVL() {
            return adverstylvl;
        }

        /**
         * Sets the value of the adverstylvl property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setADVERSTYLVL(BigDecimal value) {
            this.adverstylvl = value;
        }

        /**
         * Gets the value of the stoprev property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTOPREV() {
            return stoprev;
        }

        /**
         * Sets the value of the stoprev property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTOPREV(String value) {
            this.stoprev = value;
        }

        /**
         * Gets the value of the readinstat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREADINSTAT() {
            return readinstat;
        }

        /**
         * Sets the value of the readinstat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREADINSTAT(String value) {
            this.readinstat = value;
        }

        /**
         * Gets the value of the revinctenor property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREVINCTENOR() {
            return revinctenor;
        }

        /**
         * Sets the value of the revinctenor property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREVINCTENOR(BigDecimal value) {
            this.revinctenor = value;
        }

        /**
         * Gets the value of the revincunits property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVINCUNITS() {
            return revincunits;
        }

        /**
         * Sets the value of the revincunits property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVINCUNITS(String value) {
            this.revincunits = value;
        }

        /**
         * Gets the value of the leastint property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLEASTINT() {
            return leastint;
        }

        /**
         * Sets the value of the leastint property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLEASTINT(String value) {
            this.leastint = value;
        }

        /**
         * Gets the value of the compoundonstch property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPOUNDONSTCH() {
            return compoundonstch;
        }

        /**
         * Sets the value of the compoundonstch property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPOUNDONSTCH(String value) {
            this.compoundonstch = value;
        }

        /**
         * Gets the value of the statusDet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the statusDet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getStatusDet().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.StatusLevel.StatusDet }
         * 
         * 
         */
        public List<ProductFullType.StatusLevel.StatusDet> getStatusDet() {
            if (statusDet == null) {
                statusDet = new ArrayList<ProductFullType.StatusLevel.StatusDet>();
            }
            return this.statusDet;
        }

        /**
         * Gets the value of the liqOrder property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the liqOrder property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getLiqOrder().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.StatusLevel.LiqOrder }
         * 
         * 
         */
        public List<ProductFullType.StatusLevel.LiqOrder> getLiqOrder() {
            if (liqOrder == null) {
                liqOrder = new ArrayList<ProductFullType.StatusLevel.LiqOrder>();
            }
            return this.liqOrder;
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
         *         &lt;element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="LIQORDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "cmpname",
            "liqordr"
        })
        public static class LiqOrder {

            @XmlElement(name = "CMPNAME")
            protected String cmpname;
            @XmlElement(name = "LIQORDR")
            protected BigDecimal liqordr;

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
             * Gets the value of the liqordr property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLIQORDR() {
                return liqordr;
            }

            /**
             * Sets the value of the liqordr property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLIQORDR(BigDecimal value) {
                this.liqordr = value;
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
         *         &lt;element name="TOSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="DRVRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="MVMTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CMPACCRSTCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="Stch-Acct-Entry" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REVLLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                 &lt;/sequence&gt;
         *               &lt;/restriction&gt;
         *             &lt;/complexContent&gt;
         *           &lt;/complexType&gt;
         *         &lt;/element&gt;
         *         &lt;element name="Stch-Polcs" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                 &lt;/sequence&gt;
         *               &lt;/restriction&gt;
         *             &lt;/complexContent&gt;
         *           &lt;/complexType&gt;
         *         &lt;/element&gt;
         *         &lt;element name="Stch-Adv" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="GENTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="CHGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                 &lt;/sequence&gt;
         *               &lt;/restriction&gt;
         *             &lt;/complexContent&gt;
         *           &lt;/complexType&gt;
         *         &lt;/element&gt;
         *         &lt;element name="Stch-Chgs" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "tostat",
            "drvrule",
            "mvmttype",
            "cmpaccrstch",
            "stchAcctEntry",
            "stchPolcs",
            "stchAdv",
            "stchChgs"
        })
        public static class StatusDet {

            @XmlElement(name = "TOSTAT")
            protected String tostat;
            @XmlElement(name = "DRVRULE")
            protected String drvrule;
            @XmlElement(name = "MVMTTYPE")
            protected String mvmttype;
            @XmlElement(name = "CMPACCRSTCH")
            protected String cmpaccrstch;
            @XmlElement(name = "Stch-Acct-Entry")
            protected List<ProductFullType.StatusLevel.StatusDet.StchAcctEntry> stchAcctEntry;
            @XmlElement(name = "Stch-Polcs")
            protected List<ProductFullType.StatusLevel.StatusDet.StchPolcs> stchPolcs;
            @XmlElement(name = "Stch-Adv")
            protected List<ProductFullType.StatusLevel.StatusDet.StchAdv> stchAdv;
            @XmlElement(name = "Stch-Chgs")
            protected List<ProductFullType.StatusLevel.StatusDet.StchChgs> stchChgs;

            /**
             * Gets the value of the tostat property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTOSTAT() {
                return tostat;
            }

            /**
             * Sets the value of the tostat property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTOSTAT(String value) {
                this.tostat = value;
            }

            /**
             * Gets the value of the drvrule property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDRVRULE() {
                return drvrule;
            }

            /**
             * Sets the value of the drvrule property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDRVRULE(String value) {
                this.drvrule = value;
            }

            /**
             * Gets the value of the mvmttype property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMVMTTYPE() {
                return mvmttype;
            }

            /**
             * Sets the value of the mvmttype property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMVMTTYPE(String value) {
                this.mvmttype = value;
            }

            /**
             * Gets the value of the cmpaccrstch property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCMPACCRSTCH() {
                return cmpaccrstch;
            }

            /**
             * Sets the value of the cmpaccrstch property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCMPACCRSTCH(String value) {
                this.cmpaccrstch = value;
            }

            /**
             * Gets the value of the stchAcctEntry property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the stchAcctEntry property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStchAcctEntry().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.StatusLevel.StatusDet.StchAcctEntry }
             * 
             * 
             */
            public List<ProductFullType.StatusLevel.StatusDet.StchAcctEntry> getStchAcctEntry() {
                if (stchAcctEntry == null) {
                    stchAcctEntry = new ArrayList<ProductFullType.StatusLevel.StatusDet.StchAcctEntry>();
                }
                return this.stchAcctEntry;
            }

            /**
             * Gets the value of the stchPolcs property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the stchPolcs property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStchPolcs().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.StatusLevel.StatusDet.StchPolcs }
             * 
             * 
             */
            public List<ProductFullType.StatusLevel.StatusDet.StchPolcs> getStchPolcs() {
                if (stchPolcs == null) {
                    stchPolcs = new ArrayList<ProductFullType.StatusLevel.StatusDet.StchPolcs>();
                }
                return this.stchPolcs;
            }

            /**
             * Gets the value of the stchAdv property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the stchAdv property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStchAdv().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.StatusLevel.StatusDet.StchAdv }
             * 
             * 
             */
            public List<ProductFullType.StatusLevel.StatusDet.StchAdv> getStchAdv() {
                if (stchAdv == null) {
                    stchAdv = new ArrayList<ProductFullType.StatusLevel.StatusDet.StchAdv>();
                }
                return this.stchAdv;
            }

            /**
             * Gets the value of the stchChgs property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the stchChgs property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStchChgs().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.StatusLevel.StatusDet.StchChgs }
             * 
             * 
             */
            public List<ProductFullType.StatusLevel.StatusDet.StchChgs> getStchChgs() {
                if (stchChgs == null) {
                    stchChgs = new ArrayList<ProductFullType.StatusLevel.StatusDet.StchChgs>();
                }
                return this.stchChgs;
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
             *         &lt;element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REVLLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
                "txncd",
                "drcrind",
                "netind",
                "accrolecd",
                "amttag",
                "roletype",
                "amttagtype",
                "mishead",
                "revlreq",
                "revlprftgl",
                "revllossgl",
                "revlratecd",
                "revltxncd",
                "holtr",
                "balchkbat",
                "dlnqprd",
                "entprno"
            })
            public static class StchAcctEntry {

                @XmlElement(name = "TXNCD")
                protected String txncd;
                @XmlElement(name = "DRCRIND")
                protected String drcrind;
                @XmlElement(name = "NETIND")
                protected String netind;
                @XmlElement(name = "ACCROLECD")
                protected String accrolecd;
                @XmlElement(name = "AMTTAG")
                protected String amttag;
                @XmlElement(name = "ROLETYPE")
                protected String roletype;
                @XmlElement(name = "AMTTAGTYPE")
                protected String amttagtype;
                @XmlElement(name = "MISHEAD")
                protected String mishead;
                @XmlElement(name = "REVLREQ")
                protected String revlreq;
                @XmlElement(name = "REVLPRFTGL")
                protected String revlprftgl;
                @XmlElement(name = "REVLLOSSGL")
                protected String revllossgl;
                @XmlElement(name = "REVLRATECD")
                protected String revlratecd;
                @XmlElement(name = "REVLTXNCD")
                protected String revltxncd;
                @XmlElement(name = "HOLTR")
                protected String holtr;
                @XmlElement(name = "BALCHKBAT")
                protected String balchkbat;
                @XmlElement(name = "DLNQPRD")
                protected String dlnqprd;
                @XmlElement(name = "ENTPRNO")
                protected BigDecimal entprno;

                /**
                 * Gets the value of the txncd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNCD() {
                    return txncd;
                }

                /**
                 * Sets the value of the txncd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNCD(String value) {
                    this.txncd = value;
                }

                /**
                 * Gets the value of the drcrind property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDRCRIND() {
                    return drcrind;
                }

                /**
                 * Sets the value of the drcrind property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDRCRIND(String value) {
                    this.drcrind = value;
                }

                /**
                 * Gets the value of the netind property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getNETIND() {
                    return netind;
                }

                /**
                 * Sets the value of the netind property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setNETIND(String value) {
                    this.netind = value;
                }

                /**
                 * Gets the value of the accrolecd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getACCROLECD() {
                    return accrolecd;
                }

                /**
                 * Sets the value of the accrolecd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setACCROLECD(String value) {
                    this.accrolecd = value;
                }

                /**
                 * Gets the value of the amttag property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getAMTTAG() {
                    return amttag;
                }

                /**
                 * Sets the value of the amttag property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setAMTTAG(String value) {
                    this.amttag = value;
                }

                /**
                 * Gets the value of the roletype property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getROLETYPE() {
                    return roletype;
                }

                /**
                 * Sets the value of the roletype property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setROLETYPE(String value) {
                    this.roletype = value;
                }

                /**
                 * Gets the value of the amttagtype property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getAMTTAGTYPE() {
                    return amttagtype;
                }

                /**
                 * Sets the value of the amttagtype property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setAMTTAGTYPE(String value) {
                    this.amttagtype = value;
                }

                /**
                 * Gets the value of the mishead property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getMISHEAD() {
                    return mishead;
                }

                /**
                 * Sets the value of the mishead property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setMISHEAD(String value) {
                    this.mishead = value;
                }

                /**
                 * Gets the value of the revlreq property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLREQ() {
                    return revlreq;
                }

                /**
                 * Sets the value of the revlreq property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLREQ(String value) {
                    this.revlreq = value;
                }

                /**
                 * Gets the value of the revlprftgl property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLPRFTGL() {
                    return revlprftgl;
                }

                /**
                 * Sets the value of the revlprftgl property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLPRFTGL(String value) {
                    this.revlprftgl = value;
                }

                /**
                 * Gets the value of the revllossgl property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLLOSSGL() {
                    return revllossgl;
                }

                /**
                 * Sets the value of the revllossgl property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLLOSSGL(String value) {
                    this.revllossgl = value;
                }

                /**
                 * Gets the value of the revlratecd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLRATECD() {
                    return revlratecd;
                }

                /**
                 * Sets the value of the revlratecd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLRATECD(String value) {
                    this.revlratecd = value;
                }

                /**
                 * Gets the value of the revltxncd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLTXNCD() {
                    return revltxncd;
                }

                /**
                 * Sets the value of the revltxncd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLTXNCD(String value) {
                    this.revltxncd = value;
                }

                /**
                 * Gets the value of the holtr property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getHOLTR() {
                    return holtr;
                }

                /**
                 * Sets the value of the holtr property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setHOLTR(String value) {
                    this.holtr = value;
                }

                /**
                 * Gets the value of the balchkbat property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBALCHKBAT() {
                    return balchkbat;
                }

                /**
                 * Sets the value of the balchkbat property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBALCHKBAT(String value) {
                    this.balchkbat = value;
                }

                /**
                 * Gets the value of the dlnqprd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDLNQPRD() {
                    return dlnqprd;
                }

                /**
                 * Sets the value of the dlnqprd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDLNQPRD(String value) {
                    this.dlnqprd = value;
                }

                /**
                 * Gets the value of the entprno property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getENTPRNO() {
                    return entprno;
                }

                /**
                 * Sets the value of the entprno property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setENTPRNO(BigDecimal value) {
                    this.entprno = value;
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
             *         &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="GENTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="CHGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
                "msgtype",
                "gentime",
                "supress",
                "priority",
                "chgreq",
                "frmt"
            })
            public static class StchAdv {

                @XmlElement(name = "MSGTYPE")
                protected String msgtype;
                @XmlElement(name = "GENTIME")
                protected String gentime;
                @XmlElement(name = "SUPRESS")
                protected String supress;
                @XmlElement(name = "PRIORITY")
                protected BigDecimal priority;
                @XmlElement(name = "CHGREQ")
                protected String chgreq;
                @XmlElement(name = "FRMT")
                protected String frmt;

                /**
                 * Gets the value of the msgtype property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getMSGTYPE() {
                    return msgtype;
                }

                /**
                 * Sets the value of the msgtype property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setMSGTYPE(String value) {
                    this.msgtype = value;
                }

                /**
                 * Gets the value of the gentime property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getGENTIME() {
                    return gentime;
                }

                /**
                 * Sets the value of the gentime property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setGENTIME(String value) {
                    this.gentime = value;
                }

                /**
                 * Gets the value of the supress property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSUPRESS() {
                    return supress;
                }

                /**
                 * Sets the value of the supress property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSUPRESS(String value) {
                    this.supress = value;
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

                /**
                 * Gets the value of the chgreq property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCHGREQ() {
                    return chgreq;
                }

                /**
                 * Sets the value of the chgreq property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCHGREQ(String value) {
                    this.chgreq = value;
                }

                /**
                 * Gets the value of the frmt property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFRMT() {
                    return frmt;
                }

                /**
                 * Sets the value of the frmt property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFRMT(String value) {
                    this.frmt = value;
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
             *         &lt;element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
                "chgcmp"
            })
            public static class StchChgs {

                @XmlElement(name = "CHGCMP")
                protected String chgcmp;

                /**
                 * Gets the value of the chgcmp property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCHGCMP() {
                    return chgcmp;
                }

                /**
                 * Sets the value of the chgcmp property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCHGCMP(String value) {
                    this.chgcmp = value;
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
             *         &lt;element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
                "exectype",
                "polcd"
            })
            public static class StchPolcs {

                @XmlElement(name = "EXECTYPE")
                protected String exectype;
                @XmlElement(name = "POLCD")
                protected String polcd;

                /**
                 * Gets the value of the exectype property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getEXECTYPE() {
                    return exectype;
                }

                /**
                 * Sets the value of the exectype property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setEXECTYPE(String value) {
                    this.exectype = value;
                }

                /**
                 * Gets the value of the polcd property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getPOLCD() {
                    return polcd;
                }

                /**
                 * Sets the value of the polcd property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setPOLCD(String value) {
                    this.polcd = value;
                }

            }

        }

    }

}
