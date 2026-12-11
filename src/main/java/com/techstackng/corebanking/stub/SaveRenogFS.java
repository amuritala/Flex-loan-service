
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
 * <p>Java class for SaveRenogFS complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SaveRenogFS"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="SCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EXECDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *         &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *         &lt;element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CALCGR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ROLLCOMPONENT" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LIQDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ROLLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="WAIVEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="LIQUIDATIONORDER" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LIQORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="DRROLLSETT" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="ROLLCOMPPMNTDET" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
 *         &lt;element name="CRROLLSETT" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                   &lt;element name="ROLLCOMPPMNTDET" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
 *         &lt;element name="LOANDET" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *                   &lt;element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *                   &lt;element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *                   &lt;element name="NO_OF_INST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FREQ_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIRST_INS_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="DOWNPAYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="CHEQBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMOUNT_BLOCK_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMENDPAST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ATMFACILITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="NOTARYAUTO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PASSBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LIQDBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ALLOW_BULK_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AUTOLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PARTLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RETRIES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="TRKRECIALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TRKRECIMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UDEROLLBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="SCHBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROLLOVRMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROLLOVRTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACNMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROUTINGCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CUTOFFTRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DELIQSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIRO_MODE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIRO_SERVICE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ACC_NO_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_BRANCH_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_BANK_CODE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIRO_NUMBER_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS1_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS2_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS3_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS4_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIRO_MODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIRO_SERVICE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIRO_NUMBER_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_BRANCH_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_BANK_CODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS1_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS2_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS3_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS4_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_CHAR_20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_DATE_2" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_DATE_3" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_DATE_4" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_DATE_5" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_DATE_6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_DATE_7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_DATE_8" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_DATE_9" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_DATE_10" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_3" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_4" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_5" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_6" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_7" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_8" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_10" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_11" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_12" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_13" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_14" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_15" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_16" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_17" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_18" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_19" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIELD_NUMBER_20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ALIQ_REVERSED_PMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ALLOW_BACK_PERIOD_ENTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMORTIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMOUNT_DISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="APPLICATION_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ARVN_APPLIED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AUTO_MAN_ROLLOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BACK_VAL_EFF_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="CALC_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CR_ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CR_PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CR_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DR_ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DR_PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DR_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXECUTION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="EXT_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXT_ACC_NO_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDED_STATUS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="HAS_PROBLEMS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INT_STMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LAST_INTRADAY_ACCR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LINKED_REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LIQ_COMP_DATES_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MATURITY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MIGRATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="NEXT_ACCR_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="PRIMARY_APPLICANT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRIMARY_APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="RATE_CODE_PREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RECALC_ACTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RESIDUAL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="STOP_ACCRUALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="USER_DEFINED_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DERIVED_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="USGT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CALCGP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMT_AVAILABLE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="COMMITMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROLLOVER_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LOAN_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LOANTOVALUE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                   &lt;element name="RECALCANNUITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MORTGAGEG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STOPDSBR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SUBCUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTERINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTERCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EMIFREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                   &lt;element name="MINEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="MAXEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EMIFREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="PROVISIONING_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RATE_CHG_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LEAD_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LC_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PURCHASE_ORD_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                   &lt;element name="SANCTION_CHECK_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LAST_SANCTION_CHECK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="HOLIDAYPRD" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="COMPDET" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SVCACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="EXTACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="EXTACNMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="EXTACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="EXTACNMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ROUTINGCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                             &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPSCH" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                                       &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                                       &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="DUEDTON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
 *                   &lt;element name="UDEDET" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="UDEVALS" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                                       &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *                   &lt;element name="OTHAPPLCNT" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="LINKAGES" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="UDERTPLAN" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="COMMPREF" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="LAST_DSBR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="MATURITY_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="DSBR_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="PROPERTY" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="PNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="POWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="PVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="OMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="LMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="VCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="PROMOTIONS" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="MISDETAILS" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="RATEFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="POOLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PRCFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REFRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="REFRTTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CALCMETHO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REFSPREAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SERIALNO" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                             &lt;element name="MISGROUP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MISGRTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MISGRCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="TXNMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="TXNMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="TXNMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="TXNMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="TXNMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="TXNMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="TXNMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="TXNMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="TXNMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="TXNMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="UNITTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COSTCODE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COSTCODE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COSTCODE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COSTCODE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COSTCODE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="ADVSUPPRESS" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="EVENTREMK" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="REMARK1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REMARK2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REMARK3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REMARK4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REMARK5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REMARK6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REMARK7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REMARK8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REMARK9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="REMARK10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="UDFDETAILS" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="CHARGEDET" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                             &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="ACCOUNT-HOLIDAY" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="IGNORE_HOLIDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MOVE_ACROSS_MONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHEDULE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CASCADE_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ADHOC_HOL_TREATMENT_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="HOLIDAY_CHECK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="HOLIDAY_CHECK_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="HOLIDAY_DEFAULT_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CONSIDER_BRANCH_HOLIDAY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="HOLIDAY_CCY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="IGNORE_HOLIDAYS_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MOVE_ACROSS_MONTH_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="APPLY_FACILITY_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="APPLY_CONTRACT_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="APPLY_LOCAL_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHEDULE_MOVEMENT_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="APPLY_FACILITY_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="APPLY_CONTRACT_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="APPLY_LOCAL_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="HOLIDAY_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYMENT_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="HOLIDAY_CHK_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="IGNORE_HOLIDAYS_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MOVE_ACROSS_MONTH_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CASCADE_SCEDULES_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="HOLIDAY_CCY_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHEDULE_MOVEMENT_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *         &lt;element name="ROLLPENALRATE" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="UDENM" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                   &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="UDERTPLAN" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *                   &lt;element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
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
@XmlType(name = "SaveRenogFS", propOrder = {
    "scode",
    "xref",
    "accno",
    "brn",
    "altaccno",
    "execdt",
    "valdt",
    "prd",
    "ccy",
    "esn",
    "custid",
    "isavail",
    "authstat",
    "calcgr",
    "rollcomponent",
    "liquidationorder",
    "drrollsett",
    "crrollsett",
    "loandet",
    "accountemichg",
    "rollpenalrate",
    "udertplan"
})
public class SaveRenogFS {

    @XmlElement(name = "SCODE")
    protected String scode;
    @XmlElement(name = "XREF")
    protected String xref;
    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "EXECDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar execdt;
    @XmlElement(name = "VALDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "PRD")
    protected String prd;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "ESN")
    protected BigInteger esn;
    @XmlElement(name = "CUSTID")
    protected String custid;
    @XmlElement(name = "ISAVAIL")
    protected String isavail;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "CALCGR")
    protected String calcgr;
    @XmlElement(name = "ROLLCOMPONENT")
    protected SaveRenogFS.ROLLCOMPONENT rollcomponent;
    @XmlElement(name = "LIQUIDATIONORDER")
    protected List<SaveRenogFS.LIQUIDATIONORDER> liquidationorder;
    @XmlElement(name = "DRROLLSETT")
    protected SaveRenogFS.DRROLLSETT drrollsett;
    @XmlElement(name = "CRROLLSETT")
    protected SaveRenogFS.CRROLLSETT crrollsett;
    @XmlElement(name = "LOANDET")
    protected SaveRenogFS.LOANDET loandet;
    @XmlElement(name = "ACCOUNT-EMI-CHG")
    protected SaveRenogFS.ACCOUNTEMICHG accountemichg;
    @XmlElement(name = "ROLLPENALRATE")
    protected SaveRenogFS.ROLLPENALRATE rollpenalrate;
    @XmlElement(name = "UDERTPLAN")
    protected SaveRenogFS.UDERTPLAN udertplan;

    /**
     * Gets the value of the scode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCODE() {
        return scode;
    }

    /**
     * Sets the value of the scode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCODE(String value) {
        this.scode = value;
    }

    /**
     * Gets the value of the xref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getXREF() {
        return xref;
    }

    /**
     * Sets the value of the xref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setXREF(String value) {
        this.xref = value;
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
     * Gets the value of the altaccno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTACCNO() {
        return altaccno;
    }

    /**
     * Sets the value of the altaccno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTACCNO(String value) {
        this.altaccno = value;
    }

    /**
     * Gets the value of the execdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXECDT() {
        return execdt;
    }

    /**
     * Sets the value of the execdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXECDT(XMLGregorianCalendar value) {
        this.execdt = value;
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
     * Gets the value of the esn property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getESN() {
        return esn;
    }

    /**
     * Sets the value of the esn property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setESN(BigInteger value) {
        this.esn = value;
    }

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
     * Gets the value of the calcgr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCALCGR() {
        return calcgr;
    }

    /**
     * Sets the value of the calcgr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCALCGR(String value) {
        this.calcgr = value;
    }

    /**
     * Gets the value of the rollcomponent property.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.ROLLCOMPONENT }
     *     
     */
    public SaveRenogFS.ROLLCOMPONENT getROLLCOMPONENT() {
        return rollcomponent;
    }

    /**
     * Sets the value of the rollcomponent property.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.ROLLCOMPONENT }
     *     
     */
    public void setROLLCOMPONENT(SaveRenogFS.ROLLCOMPONENT value) {
        this.rollcomponent = value;
    }

    /**
     * Gets the value of the liquidationorder property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the liquidationorder property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLIQUIDATIONORDER().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveRenogFS.LIQUIDATIONORDER }
     * 
     * 
     */
    public List<SaveRenogFS.LIQUIDATIONORDER> getLIQUIDATIONORDER() {
        if (liquidationorder == null) {
            liquidationorder = new ArrayList<SaveRenogFS.LIQUIDATIONORDER>();
        }
        return this.liquidationorder;
    }

    /**
     * Gets the value of the drrollsett property.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.DRROLLSETT }
     *     
     */
    public SaveRenogFS.DRROLLSETT getDRROLLSETT() {
        return drrollsett;
    }

    /**
     * Sets the value of the drrollsett property.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.DRROLLSETT }
     *     
     */
    public void setDRROLLSETT(SaveRenogFS.DRROLLSETT value) {
        this.drrollsett = value;
    }

    /**
     * Gets the value of the crrollsett property.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.CRROLLSETT }
     *     
     */
    public SaveRenogFS.CRROLLSETT getCRROLLSETT() {
        return crrollsett;
    }

    /**
     * Sets the value of the crrollsett property.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.CRROLLSETT }
     *     
     */
    public void setCRROLLSETT(SaveRenogFS.CRROLLSETT value) {
        this.crrollsett = value;
    }

    /**
     * Gets the value of the loandet property.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.LOANDET }
     *     
     */
    public SaveRenogFS.LOANDET getLOANDET() {
        return loandet;
    }

    /**
     * Sets the value of the loandet property.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.LOANDET }
     *     
     */
    public void setLOANDET(SaveRenogFS.LOANDET value) {
        this.loandet = value;
    }

    /**
     * Gets the value of the accountemichg property.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.ACCOUNTEMICHG }
     *     
     */
    public SaveRenogFS.ACCOUNTEMICHG getACCOUNTEMICHG() {
        return accountemichg;
    }

    /**
     * Sets the value of the accountemichg property.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.ACCOUNTEMICHG }
     *     
     */
    public void setACCOUNTEMICHG(SaveRenogFS.ACCOUNTEMICHG value) {
        this.accountemichg = value;
    }

    /**
     * Gets the value of the rollpenalrate property.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.ROLLPENALRATE }
     *     
     */
    public SaveRenogFS.ROLLPENALRATE getROLLPENALRATE() {
        return rollpenalrate;
    }

    /**
     * Sets the value of the rollpenalrate property.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.ROLLPENALRATE }
     *     
     */
    public void setROLLPENALRATE(SaveRenogFS.ROLLPENALRATE value) {
        this.rollpenalrate = value;
    }

    /**
     * Gets the value of the udertplan property.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.UDERTPLAN }
     *     
     */
    public SaveRenogFS.UDERTPLAN getUDERTPLAN() {
        return udertplan;
    }

    /**
     * Sets the value of the udertplan property.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.UDERTPLAN }
     *     
     */
    public void setUDERTPLAN(SaveRenogFS.UDERTPLAN value) {
        this.udertplan = value;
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
     *         &lt;element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *         &lt;element name="ROLLCOMPPMNTDET" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "pmntmode",
        "sttlccy",
        "amtsttl",
        "amtsttlacy",
        "exchrate",
        "sttlbrn",
        "sttlacc",
        "sttlprd",
        "rembank",
        "rembrn",
        "remacc",
        "instrno",
        "clrhouse",
        "routing",
        "endpt",
        "cardno",
        "extacno",
        "extacnm",
        "clgbk",
        "clgbrn",
        "sector",
        "upsource",
        "splitseqno",
        "settlementseqnum",
        "rollcomppmntdet"
    })
    public static class CRROLLSETT {

        @XmlElement(name = "PMNTMODE")
        protected String pmntmode;
        @XmlElement(name = "STTLCCY")
        protected String sttlccy;
        @XmlElement(name = "AMTSTTL")
        protected BigDecimal amtsttl;
        @XmlElement(name = "AMTSTTLACY")
        protected BigDecimal amtsttlacy;
        @XmlElement(name = "EXCHRATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "STTLBRN")
        protected String sttlbrn;
        @XmlElement(name = "STTLACC")
        protected String sttlacc;
        @XmlElement(name = "STTLPRD")
        protected String sttlprd;
        @XmlElement(name = "REMBANK")
        protected String rembank;
        @XmlElement(name = "REMBRN")
        protected String rembrn;
        @XmlElement(name = "REMACC")
        protected String remacc;
        @XmlElement(name = "INSTRNO")
        protected String instrno;
        @XmlElement(name = "CLRHOUSE")
        protected String clrhouse;
        @XmlElement(name = "ROUTING")
        protected String routing;
        @XmlElement(name = "ENDPT")
        protected String endpt;
        @XmlElement(name = "CARDNO")
        protected String cardno;
        @XmlElement(name = "EXTACNO")
        protected String extacno;
        @XmlElement(name = "EXTACNM")
        protected String extacnm;
        @XmlElement(name = "CLGBK")
        protected String clgbk;
        @XmlElement(name = "CLGBRN")
        protected String clgbrn;
        @XmlElement(name = "SECTOR")
        protected String sector;
        @XmlElement(name = "UPSOURCE")
        protected String upsource;
        @XmlElement(name = "SPLIT_SEQ_NO", required = true)
        protected BigInteger splitseqno;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
        protected BigInteger settlementseqnum;
        @XmlElement(name = "ROLLCOMPPMNTDET")
        protected SaveRenogFS.CRROLLSETT.ROLLCOMPPMNTDET rollcomppmntdet;

        /**
         * Gets the value of the pmntmode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPMNTMODE() {
            return pmntmode;
        }

        /**
         * Sets the value of the pmntmode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPMNTMODE(String value) {
            this.pmntmode = value;
        }

        /**
         * Gets the value of the sttlccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLCCY() {
            return sttlccy;
        }

        /**
         * Sets the value of the sttlccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLCCY(String value) {
            this.sttlccy = value;
        }

        /**
         * Gets the value of the amtsttl property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTSTTL() {
            return amtsttl;
        }

        /**
         * Sets the value of the amtsttl property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTSTTL(BigDecimal value) {
            this.amtsttl = value;
        }

        /**
         * Gets the value of the amtsttlacy property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTSTTLACY() {
            return amtsttlacy;
        }

        /**
         * Sets the value of the amtsttlacy property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTSTTLACY(BigDecimal value) {
            this.amtsttlacy = value;
        }

        /**
         * Gets the value of the exchrate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRATE() {
            return exchrate;
        }

        /**
         * Sets the value of the exchrate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRATE(BigDecimal value) {
            this.exchrate = value;
        }

        /**
         * Gets the value of the sttlbrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLBRN() {
            return sttlbrn;
        }

        /**
         * Sets the value of the sttlbrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLBRN(String value) {
            this.sttlbrn = value;
        }

        /**
         * Gets the value of the sttlacc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLACC() {
            return sttlacc;
        }

        /**
         * Sets the value of the sttlacc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLACC(String value) {
            this.sttlacc = value;
        }

        /**
         * Gets the value of the sttlprd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLPRD() {
            return sttlprd;
        }

        /**
         * Sets the value of the sttlprd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLPRD(String value) {
            this.sttlprd = value;
        }

        /**
         * Gets the value of the rembank property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMBANK() {
            return rembank;
        }

        /**
         * Sets the value of the rembank property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMBANK(String value) {
            this.rembank = value;
        }

        /**
         * Gets the value of the rembrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMBRN() {
            return rembrn;
        }

        /**
         * Sets the value of the rembrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMBRN(String value) {
            this.rembrn = value;
        }

        /**
         * Gets the value of the remacc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMACC() {
            return remacc;
        }

        /**
         * Sets the value of the remacc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMACC(String value) {
            this.remacc = value;
        }

        /**
         * Gets the value of the instrno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRNO() {
            return instrno;
        }

        /**
         * Sets the value of the instrno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRNO(String value) {
            this.instrno = value;
        }

        /**
         * Gets the value of the clrhouse property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLRHOUSE() {
            return clrhouse;
        }

        /**
         * Sets the value of the clrhouse property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLRHOUSE(String value) {
            this.clrhouse = value;
        }

        /**
         * Gets the value of the routing property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTING() {
            return routing;
        }

        /**
         * Sets the value of the routing property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTING(String value) {
            this.routing = value;
        }

        /**
         * Gets the value of the endpt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPT() {
            return endpt;
        }

        /**
         * Sets the value of the endpt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPT(String value) {
            this.endpt = value;
        }

        /**
         * Gets the value of the cardno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCARDNO() {
            return cardno;
        }

        /**
         * Sets the value of the cardno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCARDNO(String value) {
            this.cardno = value;
        }

        /**
         * Gets the value of the extacno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNO() {
            return extacno;
        }

        /**
         * Sets the value of the extacno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNO(String value) {
            this.extacno = value;
        }

        /**
         * Gets the value of the extacnm property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNM() {
            return extacnm;
        }

        /**
         * Sets the value of the extacnm property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNM(String value) {
            this.extacnm = value;
        }

        /**
         * Gets the value of the clgbk property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBK() {
            return clgbk;
        }

        /**
         * Sets the value of the clgbk property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBK(String value) {
            this.clgbk = value;
        }

        /**
         * Gets the value of the clgbrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRN() {
            return clgbrn;
        }

        /**
         * Sets the value of the clgbrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRN(String value) {
            this.clgbrn = value;
        }

        /**
         * Gets the value of the sector property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTOR() {
            return sector;
        }

        /**
         * Sets the value of the sector property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTOR(String value) {
            this.sector = value;
        }

        /**
         * Gets the value of the upsource property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPSOURCE() {
            return upsource;
        }

        /**
         * Sets the value of the upsource property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPSOURCE(String value) {
            this.upsource = value;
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
         * Gets the value of the rollcomppmntdet property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.CRROLLSETT.ROLLCOMPPMNTDET }
         *     
         */
        public SaveRenogFS.CRROLLSETT.ROLLCOMPPMNTDET getROLLCOMPPMNTDET() {
            return rollcomppmntdet;
        }

        /**
         * Sets the value of the rollcomppmntdet property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.CRROLLSETT.ROLLCOMPPMNTDET }
         *     
         */
        public void setROLLCOMPPMNTDET(SaveRenogFS.CRROLLSETT.ROLLCOMPPMNTDET value) {
            this.rollcomppmntdet = value;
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
         *         &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "amtsettl"
        })
        public static class ROLLCOMPPMNTDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;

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
             * Gets the value of the amtsettl property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTL() {
                return amtsettl;
            }

            /**
             * Sets the value of the amtsettl property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTL(BigDecimal value) {
                this.amtsettl = value;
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
     *         &lt;element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="ROLLCOMPPMNTDET" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "pmntmode",
        "sttlccy",
        "amtsttl",
        "amtsttlacy",
        "exchrate",
        "sttlbrn",
        "sttlacc",
        "sttlprd",
        "rembank",
        "rembrn",
        "remacc",
        "instrno",
        "clrhouse",
        "routing",
        "endpt",
        "cardno",
        "extacno",
        "extacnm",
        "clgbk",
        "clgbrn",
        "sector",
        "upsource",
        "sttlref",
        "rollcomppmntdet"
    })
    public static class DRROLLSETT {

        @XmlElement(name = "PMNTMODE")
        protected String pmntmode;
        @XmlElement(name = "STTLCCY")
        protected String sttlccy;
        @XmlElement(name = "AMTSTTL")
        protected BigDecimal amtsttl;
        @XmlElement(name = "AMTSTTLACY")
        protected BigDecimal amtsttlacy;
        @XmlElement(name = "EXCHRATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "STTLBRN")
        protected String sttlbrn;
        @XmlElement(name = "STTLACC")
        protected String sttlacc;
        @XmlElement(name = "STTLPRD")
        protected String sttlprd;
        @XmlElement(name = "REMBANK")
        protected String rembank;
        @XmlElement(name = "REMBRN")
        protected String rembrn;
        @XmlElement(name = "REMACC")
        protected String remacc;
        @XmlElement(name = "INSTRNO")
        protected String instrno;
        @XmlElement(name = "CLRHOUSE")
        protected String clrhouse;
        @XmlElement(name = "ROUTING")
        protected String routing;
        @XmlElement(name = "ENDPT")
        protected String endpt;
        @XmlElement(name = "CARDNO")
        protected String cardno;
        @XmlElement(name = "EXTACNO")
        protected String extacno;
        @XmlElement(name = "EXTACNM")
        protected String extacnm;
        @XmlElement(name = "CLGBK")
        protected String clgbk;
        @XmlElement(name = "CLGBRN")
        protected String clgbrn;
        @XmlElement(name = "SECTOR")
        protected String sector;
        @XmlElement(name = "UPSOURCE")
        protected String upsource;
        @XmlElement(name = "STTLREF", required = true)
        protected String sttlref;
        @XmlElement(name = "ROLLCOMPPMNTDET")
        protected SaveRenogFS.DRROLLSETT.ROLLCOMPPMNTDET rollcomppmntdet;

        /**
         * Gets the value of the pmntmode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPMNTMODE() {
            return pmntmode;
        }

        /**
         * Sets the value of the pmntmode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPMNTMODE(String value) {
            this.pmntmode = value;
        }

        /**
         * Gets the value of the sttlccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLCCY() {
            return sttlccy;
        }

        /**
         * Sets the value of the sttlccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLCCY(String value) {
            this.sttlccy = value;
        }

        /**
         * Gets the value of the amtsttl property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTSTTL() {
            return amtsttl;
        }

        /**
         * Sets the value of the amtsttl property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTSTTL(BigDecimal value) {
            this.amtsttl = value;
        }

        /**
         * Gets the value of the amtsttlacy property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTSTTLACY() {
            return amtsttlacy;
        }

        /**
         * Sets the value of the amtsttlacy property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTSTTLACY(BigDecimal value) {
            this.amtsttlacy = value;
        }

        /**
         * Gets the value of the exchrate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRATE() {
            return exchrate;
        }

        /**
         * Sets the value of the exchrate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRATE(BigDecimal value) {
            this.exchrate = value;
        }

        /**
         * Gets the value of the sttlbrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLBRN() {
            return sttlbrn;
        }

        /**
         * Sets the value of the sttlbrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLBRN(String value) {
            this.sttlbrn = value;
        }

        /**
         * Gets the value of the sttlacc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLACC() {
            return sttlacc;
        }

        /**
         * Sets the value of the sttlacc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLACC(String value) {
            this.sttlacc = value;
        }

        /**
         * Gets the value of the sttlprd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLPRD() {
            return sttlprd;
        }

        /**
         * Sets the value of the sttlprd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLPRD(String value) {
            this.sttlprd = value;
        }

        /**
         * Gets the value of the rembank property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMBANK() {
            return rembank;
        }

        /**
         * Sets the value of the rembank property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMBANK(String value) {
            this.rembank = value;
        }

        /**
         * Gets the value of the rembrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMBRN() {
            return rembrn;
        }

        /**
         * Sets the value of the rembrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMBRN(String value) {
            this.rembrn = value;
        }

        /**
         * Gets the value of the remacc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMACC() {
            return remacc;
        }

        /**
         * Sets the value of the remacc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMACC(String value) {
            this.remacc = value;
        }

        /**
         * Gets the value of the instrno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRNO() {
            return instrno;
        }

        /**
         * Sets the value of the instrno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRNO(String value) {
            this.instrno = value;
        }

        /**
         * Gets the value of the clrhouse property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLRHOUSE() {
            return clrhouse;
        }

        /**
         * Sets the value of the clrhouse property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLRHOUSE(String value) {
            this.clrhouse = value;
        }

        /**
         * Gets the value of the routing property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTING() {
            return routing;
        }

        /**
         * Sets the value of the routing property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTING(String value) {
            this.routing = value;
        }

        /**
         * Gets the value of the endpt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPT() {
            return endpt;
        }

        /**
         * Sets the value of the endpt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPT(String value) {
            this.endpt = value;
        }

        /**
         * Gets the value of the cardno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCARDNO() {
            return cardno;
        }

        /**
         * Sets the value of the cardno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCARDNO(String value) {
            this.cardno = value;
        }

        /**
         * Gets the value of the extacno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNO() {
            return extacno;
        }

        /**
         * Sets the value of the extacno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNO(String value) {
            this.extacno = value;
        }

        /**
         * Gets the value of the extacnm property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNM() {
            return extacnm;
        }

        /**
         * Sets the value of the extacnm property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNM(String value) {
            this.extacnm = value;
        }

        /**
         * Gets the value of the clgbk property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBK() {
            return clgbk;
        }

        /**
         * Sets the value of the clgbk property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBK(String value) {
            this.clgbk = value;
        }

        /**
         * Gets the value of the clgbrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRN() {
            return clgbrn;
        }

        /**
         * Sets the value of the clgbrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRN(String value) {
            this.clgbrn = value;
        }

        /**
         * Gets the value of the sector property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTOR() {
            return sector;
        }

        /**
         * Sets the value of the sector property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTOR(String value) {
            this.sector = value;
        }

        /**
         * Gets the value of the upsource property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPSOURCE() {
            return upsource;
        }

        /**
         * Sets the value of the upsource property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPSOURCE(String value) {
            this.upsource = value;
        }

        /**
         * Gets the value of the sttlref property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLREF() {
            return sttlref;
        }

        /**
         * Sets the value of the sttlref property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLREF(String value) {
            this.sttlref = value;
        }

        /**
         * Gets the value of the rollcomppmntdet property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.DRROLLSETT.ROLLCOMPPMNTDET }
         *     
         */
        public SaveRenogFS.DRROLLSETT.ROLLCOMPPMNTDET getROLLCOMPPMNTDET() {
            return rollcomppmntdet;
        }

        /**
         * Sets the value of the rollcomppmntdet property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.DRROLLSETT.ROLLCOMPPMNTDET }
         *     
         */
        public void setROLLCOMPPMNTDET(SaveRenogFS.DRROLLSETT.ROLLCOMPPMNTDET value) {
            this.rollcomppmntdet = value;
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
         *         &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "amtsettl"
        })
        public static class ROLLCOMPPMNTDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;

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
             * Gets the value of the amtsettl property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTL() {
                return amtsettl;
            }

            /**
             * Sets the value of the amtsettl property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTL(BigDecimal value) {
                this.amtsettl = value;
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
     *         &lt;element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LIQORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "stat",
        "comp",
        "liqorder"
    })
    public static class LIQUIDATIONORDER {

        @XmlElement(name = "STAT")
        protected String stat;
        @XmlElement(name = "COMP")
        protected String comp;
        @XmlElement(name = "LIQORDER")
        protected BigDecimal liqorder;

        /**
         * Gets the value of the stat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTAT() {
            return stat;
        }

        /**
         * Sets the value of the stat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTAT(String value) {
            this.stat = value;
        }

        /**
         * Gets the value of the comp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMP() {
            return comp;
        }

        /**
         * Sets the value of the comp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMP(String value) {
            this.comp = value;
        }

        /**
         * Gets the value of the liqorder property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIQORDER() {
            return liqorder;
        }

        /**
         * Sets the value of the liqorder property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIQORDER(BigDecimal value) {
            this.liqorder = value;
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
     *         &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
     *         &lt;element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
     *         &lt;element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
     *         &lt;element name="NO_OF_INST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FREQ_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIRST_INS_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="DOWNPAYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="CHEQBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMOUNT_BLOCK_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMENDPAST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ATMFACILITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="NOTARYAUTO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PASSBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LIQDBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ALLOW_BULK_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AUTOLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PARTLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RETRIES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="TRKRECIALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TRKRECIMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UDEROLLBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="SCHBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROLLOVRMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROLLOVRTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACNMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROUTINGCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CUTOFFTRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DELIQSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIRO_MODE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIRO_SERVICE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ACC_NO_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_BRANCH_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_BANK_CODE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIRO_NUMBER_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS1_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS2_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS3_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS4_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIRO_MODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIRO_SERVICE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIRO_NUMBER_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_BRANCH_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_BANK_CODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS1_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS2_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS3_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS4_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_CHAR_20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_DATE_2" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_DATE_3" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_DATE_4" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_DATE_5" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_DATE_6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_DATE_7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_DATE_8" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_DATE_9" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_DATE_10" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_3" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_4" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_5" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_6" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_7" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_8" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_10" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_11" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_12" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_13" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_14" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_15" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_16" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_17" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_18" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_19" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIELD_NUMBER_20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ALIQ_REVERSED_PMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ALLOW_BACK_PERIOD_ENTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMORTIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMOUNT_DISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="APPLICATION_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ARVN_APPLIED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AUTO_MAN_ROLLOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BACK_VAL_EFF_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="CALC_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CR_ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CR_PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CR_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DR_ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DR_PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DR_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXECUTION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="EXT_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXT_ACC_NO_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDED_STATUS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="HAS_PROBLEMS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INT_STMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LAST_INTRADAY_ACCR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LINKED_REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LIQ_COMP_DATES_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MATURITY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MIGRATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="NEXT_ACCR_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="PRIMARY_APPLICANT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRIMARY_APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="RATE_CODE_PREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RECALC_ACTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RESIDUAL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="STOP_ACCRUALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="USER_DEFINED_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DERIVED_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="USGT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CALCGP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMT_AVAILABLE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="COMMITMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROLLOVER_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LOAN_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LOANTOVALUE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *         &lt;element name="RECALCANNUITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MORTGAGEG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STOPDSBR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SUBCUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTERINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTERCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EMIFREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *         &lt;element name="MINEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="MAXEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EMIFREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="PROVISIONING_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RATE_CHG_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LEAD_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LC_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PURCHASE_ORD_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *         &lt;element name="SANCTION_CHECK_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LAST_SANCTION_CHECK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="HOLIDAYPRD" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="COMPDET" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *                   &lt;element name="SVCACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="EXTACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="EXTACNMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="EXTACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="EXTACNMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ROUTINGCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *                   &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPSCH" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *                             &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *                             &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="DUEDTON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
     *                             &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *                             &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="OTHAPPLCNT" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="LINKAGES" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
     *         &lt;element name="PROMOTIONS" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="MISDETAILS" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="RATEFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="POOLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PRCFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="REFRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="REFRTTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CALCMETHO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="REFSPREAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SERIALNO" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *                   &lt;element name="MISGROUP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="MISGRTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="MISGRCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *                   &lt;element name="UNITTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *                   &lt;element name="COSTCODE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COSTCODE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COSTCODE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COSTCODE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COSTCODE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="ADVSUPPRESS" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="EVENTREMK" minOccurs="0"&gt;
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
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="UDFDETAILS" minOccurs="0"&gt;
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
     *         &lt;element name="CHARGEDET" minOccurs="0"&gt;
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
     *                   &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *                   &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
    @XmlType(name = "", propOrder = {
        "amount",
        "valdt",
        "matdt",
        "bookdt",
        "noofinst",
        "frequnit",
        "freq",
        "firstinsdate",
        "duedateson",
        "emiamt",
        "altaccno",
        "netamt",
        "exchrt",
        "downpayamt",
        "origstdt",
        "cheqbook",
        "amountblockflag",
        "amendpast",
        "atmfacility",
        "notaryauto",
        "passbook",
        "liqdback",
        "allowbulkpayment",
        "autoliq",
        "partliq",
        "retries",
        "trkrecialiq",
        "trkrecimliq",
        "uderollbasis",
        "splamt",
        "schbasis",
        "rollovrmode",
        "rollovrtype",
        "clgbrncr",
        "pccatcr",
        "extacnodr",
        "extacnmdr",
        "clgbkdr",
        "clgbrndr",
        "pccatdr",
        "cardno",
        "instnocr",
        "routingcr",
        "endptcr",
        "clgprodcr",
        "sectorcr",
        "upsourcercr",
        "instnodr",
        "routingdr",
        "endptdr",
        "clgproddr",
        "sectordr",
        "upsourcedr",
        "cutofftrn",
        "deliqstat",
        "giromodedr",
        "giroservicedr",
        "payeraccnodr",
        "payerbranchdr",
        "payerbankcodedr",
        "gironumberdr",
        "payeraddress1DR",
        "payeraddress2DR",
        "payeraddress3DR",
        "payeraddress4DR",
        "giromodecr",
        "giroservicecr",
        "gironumbercr",
        "payeraccnocr",
        "payerbranchcr",
        "payerbankcodecr",
        "payeraddress1CR",
        "payeraddress2CR",
        "payeraddress3CR",
        "payeraddress4CR",
        "fieldchar1",
        "fieldchar2",
        "fieldchar3",
        "fieldchar4",
        "fieldchar5",
        "fieldchar6",
        "fieldchar7",
        "fieldchar8",
        "fieldchar9",
        "fieldchar10",
        "fieldchar11",
        "fieldchar12",
        "fieldchar13",
        "fieldchar14",
        "fieldchar15",
        "fieldchar16",
        "fieldchar17",
        "fieldchar18",
        "fieldchar19",
        "fieldchar20",
        "fielddate1",
        "fielddate2",
        "fielddate3",
        "fielddate4",
        "fielddate5",
        "fielddate6",
        "fielddate7",
        "fielddate8",
        "fielddate9",
        "fielddate10",
        "fieldnumber1",
        "fieldnumber2",
        "fieldnumber3",
        "fieldnumber4",
        "fieldnumber5",
        "fieldnumber6",
        "fieldnumber7",
        "fieldnumber8",
        "fieldnumber9",
        "fieldnumber10",
        "fieldnumber11",
        "fieldnumber12",
        "fieldnumber13",
        "fieldnumber14",
        "fieldnumber15",
        "fieldnumber16",
        "fieldnumber17",
        "fieldnumber18",
        "fieldnumber19",
        "fieldnumber20",
        "aliqreversedpmt",
        "allowbackperiodentry",
        "amortized",
        "amountdisbursed",
        "applicationnum",
        "arvnapplied",
        "automanrollover",
        "backvaleffdt",
        "calcreqd",
        "craccbrn",
        "crpaymentmode",
        "crprodac",
        "draccbrn",
        "drpaymentmode",
        "drprodac",
        "executiondate",
        "extaccnocr",
        "extaccnodr",
        "fundedstatus",
        "hasproblems",
        "intstmt",
        "lastintradayaccrdt",
        "linkagetype",
        "linkedreference",
        "liqcompdatesflag",
        "maturitytype",
        "migrationdate",
        "nextaccrdate",
        "primaryapplicantid",
        "primaryapplicantname",
        "processno",
        "ratecodepref",
        "recalcactioncode",
        "residualamount",
        "stopaccruals",
        "userdefinedstatus",
        "derivedstatus",
        "usgtstatus",
        "calcgp",
        "amtavailable",
        "commitmenttype",
        "rolloverallowed",
        "loantype",
        "loantovalue",
        "recalcannuity",
        "mortgageg",
        "stopdsbr",
        "subcustid",
        "interinit",
        "intercode",
        "emifreq",
        "minemi",
        "maxemi",
        "emifrequnit",
        "enddate",
        "provisioningmode",
        "ratechgaction",
        "leadid",
        "lcrefno",
        "purchaseordrefno",
        "settlementseqnum",
        "sanctioncheckstatus",
        "lastsanctioncheckdate",
        "holidayprd",
        "compdet",
        "udedet",
        "othapplcnt",
        "linkages",
        "udertplan",
        "commpref",
        "property",
        "promotions",
        "misdetails",
        "advsuppress",
        "eventremk",
        "udfdetails",
        "chargedet",
        "accountholiday"
    })
    public static class LOANDET {

        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "VALDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "MATDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar matdt;
        @XmlElement(name = "BOOKDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar bookdt;
        @XmlElement(name = "NO_OF_INST")
        protected BigDecimal noofinst;
        @XmlElement(name = "FREQ_UNIT")
        protected String frequnit;
        @XmlElement(name = "FREQ")
        protected BigDecimal freq;
        @XmlElement(name = "FIRST_INS_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar firstinsdate;
        @XmlElement(name = "DUE_DATES_ON")
        protected BigDecimal duedateson;
        @XmlElement(name = "EMIAMT")
        protected BigDecimal emiamt;
        @XmlElement(name = "ALTACCNO")
        protected String altaccno;
        @XmlElement(name = "NETAMT")
        protected BigDecimal netamt;
        @XmlElement(name = "EXCHRT")
        protected BigDecimal exchrt;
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
        @XmlElement(name = "ALLOW_BULK_PAYMENT")
        protected String allowbulkpayment;
        @XmlElement(name = "AUTOLIQ")
        protected String autoliq;
        @XmlElement(name = "PARTLIQ")
        protected String partliq;
        @XmlElement(name = "RETRIES")
        protected BigDecimal retries;
        @XmlElement(name = "TRKRECIALIQ")
        protected String trkrecialiq;
        @XmlElement(name = "TRKRECIMLIQ")
        protected String trkrecimliq;
        @XmlElement(name = "UDEROLLBASIS")
        protected String uderollbasis;
        @XmlElement(name = "SPLAMT")
        protected BigDecimal splamt;
        @XmlElement(name = "SCHBASIS")
        protected String schbasis;
        @XmlElement(name = "ROLLOVRMODE")
        protected String rollovrmode;
        @XmlElement(name = "ROLLOVRTYPE")
        protected String rollovrtype;
        @XmlElement(name = "CLGBRNCR")
        protected String clgbrncr;
        @XmlElement(name = "PCCATCR")
        protected String pccatcr;
        @XmlElement(name = "EXTACNODR")
        protected String extacnodr;
        @XmlElement(name = "EXTACNMDR")
        protected String extacnmdr;
        @XmlElement(name = "CLGBKDR")
        protected String clgbkdr;
        @XmlElement(name = "CLGBRNDR")
        protected String clgbrndr;
        @XmlElement(name = "PCCATDR")
        protected String pccatdr;
        @XmlElement(name = "CARDNO")
        protected String cardno;
        @XmlElement(name = "INSTNOCR")
        protected String instnocr;
        @XmlElement(name = "ROUTINGCR")
        protected String routingcr;
        @XmlElement(name = "ENDPTCR")
        protected String endptcr;
        @XmlElement(name = "CLGPRODCR")
        protected String clgprodcr;
        @XmlElement(name = "SECTORCR")
        protected String sectorcr;
        @XmlElement(name = "UPSOURCERCR")
        protected String upsourcercr;
        @XmlElement(name = "INSTNODR")
        protected String instnodr;
        @XmlElement(name = "ROUTINGDR")
        protected String routingdr;
        @XmlElement(name = "ENDPTDR")
        protected String endptdr;
        @XmlElement(name = "CLGPRODDR")
        protected String clgproddr;
        @XmlElement(name = "SECTORDR")
        protected String sectordr;
        @XmlElement(name = "UPSOURCEDR")
        protected String upsourcedr;
        @XmlElement(name = "CUTOFFTRN")
        protected String cutofftrn;
        @XmlElement(name = "DELIQSTAT")
        protected String deliqstat;
        @XmlElement(name = "GIRO_MODE_DR")
        protected String giromodedr;
        @XmlElement(name = "GIRO_SERVICE_DR")
        protected String giroservicedr;
        @XmlElement(name = "PAYER_ACC_NO_DR")
        protected String payeraccnodr;
        @XmlElement(name = "PAYER_BRANCH_DR")
        protected String payerbranchdr;
        @XmlElement(name = "PAYER_BANK_CODE_DR")
        protected String payerbankcodedr;
        @XmlElement(name = "GIRO_NUMBER_DR")
        protected String gironumberdr;
        @XmlElement(name = "PAYER_ADDRESS1_DR")
        protected String payeraddress1DR;
        @XmlElement(name = "PAYER_ADDRESS2_DR")
        protected String payeraddress2DR;
        @XmlElement(name = "PAYER_ADDRESS3_DR")
        protected String payeraddress3DR;
        @XmlElement(name = "PAYER_ADDRESS4_DR")
        protected String payeraddress4DR;
        @XmlElement(name = "GIRO_MODE_CR")
        protected String giromodecr;
        @XmlElement(name = "GIRO_SERVICE_CR")
        protected String giroservicecr;
        @XmlElement(name = "GIRO_NUMBER_CR")
        protected String gironumbercr;
        @XmlElement(name = "PAYER_ACC_NO_CR")
        protected String payeraccnocr;
        @XmlElement(name = "PAYER_BRANCH_CR")
        protected String payerbranchcr;
        @XmlElement(name = "PAYER_BANK_CODE_CR")
        protected String payerbankcodecr;
        @XmlElement(name = "PAYER_ADDRESS1_CR")
        protected String payeraddress1CR;
        @XmlElement(name = "PAYER_ADDRESS2_CR")
        protected String payeraddress2CR;
        @XmlElement(name = "PAYER_ADDRESS3_CR")
        protected String payeraddress3CR;
        @XmlElement(name = "PAYER_ADDRESS4_CR")
        protected String payeraddress4CR;
        @XmlElement(name = "FIELD_CHAR_1")
        protected String fieldchar1;
        @XmlElement(name = "FIELD_CHAR_2")
        protected String fieldchar2;
        @XmlElement(name = "FIELD_CHAR_3")
        protected String fieldchar3;
        @XmlElement(name = "FIELD_CHAR_4")
        protected String fieldchar4;
        @XmlElement(name = "FIELD_CHAR_5")
        protected String fieldchar5;
        @XmlElement(name = "FIELD_CHAR_6")
        protected String fieldchar6;
        @XmlElement(name = "FIELD_CHAR_7")
        protected String fieldchar7;
        @XmlElement(name = "FIELD_CHAR_8")
        protected String fieldchar8;
        @XmlElement(name = "FIELD_CHAR_9")
        protected String fieldchar9;
        @XmlElement(name = "FIELD_CHAR_10")
        protected String fieldchar10;
        @XmlElement(name = "FIELD_CHAR_11")
        protected String fieldchar11;
        @XmlElement(name = "FIELD_CHAR_12")
        protected String fieldchar12;
        @XmlElement(name = "FIELD_CHAR_13")
        protected String fieldchar13;
        @XmlElement(name = "FIELD_CHAR_14")
        protected String fieldchar14;
        @XmlElement(name = "FIELD_CHAR_15")
        protected String fieldchar15;
        @XmlElement(name = "FIELD_CHAR_16")
        protected String fieldchar16;
        @XmlElement(name = "FIELD_CHAR_17")
        protected String fieldchar17;
        @XmlElement(name = "FIELD_CHAR_18")
        protected String fieldchar18;
        @XmlElement(name = "FIELD_CHAR_19")
        protected String fieldchar19;
        @XmlElement(name = "FIELD_CHAR_20")
        protected String fieldchar20;
        @XmlElement(name = "FIELD_DATE_1")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate1;
        @XmlElement(name = "FIELD_DATE_2")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate2;
        @XmlElement(name = "FIELD_DATE_3")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate3;
        @XmlElement(name = "FIELD_DATE_4")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate4;
        @XmlElement(name = "FIELD_DATE_5")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate5;
        @XmlElement(name = "FIELD_DATE_6")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate6;
        @XmlElement(name = "FIELD_DATE_7")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate7;
        @XmlElement(name = "FIELD_DATE_8")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate8;
        @XmlElement(name = "FIELD_DATE_9")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate9;
        @XmlElement(name = "FIELD_DATE_10")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate10;
        @XmlElement(name = "FIELD_NUMBER_1")
        protected BigDecimal fieldnumber1;
        @XmlElement(name = "FIELD_NUMBER_2")
        protected BigDecimal fieldnumber2;
        @XmlElement(name = "FIELD_NUMBER_3")
        protected BigDecimal fieldnumber3;
        @XmlElement(name = "FIELD_NUMBER_4")
        protected BigDecimal fieldnumber4;
        @XmlElement(name = "FIELD_NUMBER_5")
        protected BigDecimal fieldnumber5;
        @XmlElement(name = "FIELD_NUMBER_6")
        protected BigDecimal fieldnumber6;
        @XmlElement(name = "FIELD_NUMBER_7")
        protected BigDecimal fieldnumber7;
        @XmlElement(name = "FIELD_NUMBER_8")
        protected BigDecimal fieldnumber8;
        @XmlElement(name = "FIELD_NUMBER_9")
        protected BigDecimal fieldnumber9;
        @XmlElement(name = "FIELD_NUMBER_10")
        protected BigDecimal fieldnumber10;
        @XmlElement(name = "FIELD_NUMBER_11")
        protected BigDecimal fieldnumber11;
        @XmlElement(name = "FIELD_NUMBER_12")
        protected BigDecimal fieldnumber12;
        @XmlElement(name = "FIELD_NUMBER_13")
        protected BigDecimal fieldnumber13;
        @XmlElement(name = "FIELD_NUMBER_14")
        protected BigDecimal fieldnumber14;
        @XmlElement(name = "FIELD_NUMBER_15")
        protected BigDecimal fieldnumber15;
        @XmlElement(name = "FIELD_NUMBER_16")
        protected BigDecimal fieldnumber16;
        @XmlElement(name = "FIELD_NUMBER_17")
        protected BigDecimal fieldnumber17;
        @XmlElement(name = "FIELD_NUMBER_18")
        protected BigDecimal fieldnumber18;
        @XmlElement(name = "FIELD_NUMBER_19")
        protected BigDecimal fieldnumber19;
        @XmlElement(name = "FIELD_NUMBER_20")
        protected BigDecimal fieldnumber20;
        @XmlElement(name = "ALIQ_REVERSED_PMT")
        protected String aliqreversedpmt;
        @XmlElement(name = "ALLOW_BACK_PERIOD_ENTRY")
        protected String allowbackperiodentry;
        @XmlElement(name = "AMORTIZED")
        protected String amortized;
        @XmlElement(name = "AMOUNT_DISBURSED")
        protected BigDecimal amountdisbursed;
        @XmlElement(name = "APPLICATION_NUM")
        protected String applicationnum;
        @XmlElement(name = "ARVN_APPLIED")
        protected String arvnapplied;
        @XmlElement(name = "AUTO_MAN_ROLLOVER")
        protected String automanrollover;
        @XmlElement(name = "BACK_VAL_EFF_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar backvaleffdt;
        @XmlElement(name = "CALC_REQD")
        protected String calcreqd;
        @XmlElement(name = "CR_ACC_BRN")
        protected String craccbrn;
        @XmlElement(name = "CR_PAYMENT_MODE")
        protected String crpaymentmode;
        @XmlElement(name = "CR_PROD_AC")
        protected String crprodac;
        @XmlElement(name = "DR_ACC_BRN")
        protected String draccbrn;
        @XmlElement(name = "DR_PAYMENT_MODE")
        protected String drpaymentmode;
        @XmlElement(name = "DR_PROD_AC")
        protected String drprodac;
        @XmlElement(name = "EXECUTION_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar executiondate;
        @XmlElement(name = "EXT_ACC_NO_CR")
        protected String extaccnocr;
        @XmlElement(name = "EXT_ACC_NO_DR")
        protected String extaccnodr;
        @XmlElement(name = "FUNDED_STATUS")
        protected BigDecimal fundedstatus;
        @XmlElement(name = "HAS_PROBLEMS")
        protected String hasproblems;
        @XmlElement(name = "INT_STMT")
        protected String intstmt;
        @XmlElement(name = "LAST_INTRADAY_ACCR_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lastintradayaccrdt;
        @XmlElement(name = "LINKAGE_TYPE")
        protected String linkagetype;
        @XmlElement(name = "LINKED_REFERENCE")
        protected String linkedreference;
        @XmlElement(name = "LIQ_COMP_DATES_FLAG")
        protected String liqcompdatesflag;
        @XmlElement(name = "MATURITY_TYPE")
        protected String maturitytype;
        @XmlElement(name = "MIGRATION_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar migrationdate;
        @XmlElement(name = "NEXT_ACCR_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar nextaccrdate;
        @XmlElement(name = "PRIMARY_APPLICANT_ID")
        protected String primaryapplicantid;
        @XmlElement(name = "PRIMARY_APPLICANT_NAME")
        protected String primaryapplicantname;
        @XmlElement(name = "PROCESS_NO")
        protected BigDecimal processno;
        @XmlElement(name = "RATE_CODE_PREF")
        protected String ratecodepref;
        @XmlElement(name = "RECALC_ACTION_CODE")
        protected String recalcactioncode;
        @XmlElement(name = "RESIDUAL_AMOUNT")
        protected BigDecimal residualamount;
        @XmlElement(name = "STOP_ACCRUALS")
        protected String stopaccruals;
        @XmlElement(name = "USER_DEFINED_STATUS")
        protected String userdefinedstatus;
        @XmlElement(name = "DERIVED_STATUS")
        protected String derivedstatus;
        @XmlElement(name = "USGT_STATUS")
        protected String usgtstatus;
        @XmlElement(name = "CALCGP")
        protected String calcgp;
        @XmlElement(name = "AMT_AVAILABLE")
        protected BigDecimal amtavailable;
        @XmlElement(name = "COMMITMENT_TYPE")
        protected String commitmenttype;
        @XmlElement(name = "ROLLOVER_ALLOWED")
        protected String rolloverallowed;
        @XmlElement(name = "LOAN_TYPE")
        protected String loantype;
        @XmlElement(name = "LOANTOVALUE")
        protected BigInteger loantovalue;
        @XmlElement(name = "RECALCANNUITY")
        protected String recalcannuity;
        @XmlElement(name = "MORTGAGEG")
        protected String mortgageg;
        @XmlElement(name = "STOPDSBR")
        protected String stopdsbr;
        @XmlElement(name = "SUBCUSTID")
        protected String subcustid;
        @XmlElement(name = "INTERINIT")
        protected String interinit;
        @XmlElement(name = "INTERCODE")
        protected String intercode;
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
        @XmlElement(name = "PROVISIONING_MODE")
        protected String provisioningmode;
        @XmlElement(name = "RATE_CHG_ACTION")
        protected String ratechgaction;
        @XmlElement(name = "LEAD_ID")
        protected String leadid;
        @XmlElement(name = "LC_REF_NO")
        protected String lcrefno;
        @XmlElement(name = "PURCHASE_ORD_REF_NO")
        protected String purchaseordrefno;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
        protected BigInteger settlementseqnum;
        @XmlElement(name = "SANCTION_CHECK_STATUS")
        protected String sanctioncheckstatus;
        @XmlElement(name = "LAST_SANCTION_CHECK_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lastsanctioncheckdate;
        @XmlElement(name = "HOLIDAYPRD")
        protected SaveRenogFS.LOANDET.HOLIDAYPRD holidayprd;
        @XmlElement(name = "COMPDET")
        protected SaveRenogFS.LOANDET.COMPDET compdet;
        @XmlElement(name = "UDEDET")
        protected List<SaveRenogFS.LOANDET.UDEDET> udedet;
        @XmlElement(name = "OTHAPPLCNT")
        protected SaveRenogFS.LOANDET.OTHAPPLCNT othapplcnt;
        @XmlElement(name = "LINKAGES")
        protected SaveRenogFS.LOANDET.LINKAGES linkages;
        @XmlElement(name = "UDERTPLAN")
        protected List<SaveRenogFS.LOANDET.UDERTPLAN> udertplan;
        @XmlElement(name = "COMMPREF")
        protected List<SaveRenogFS.LOANDET.COMMPREF> commpref;
        @XmlElement(name = "PROPERTY")
        protected List<SaveRenogFS.LOANDET.PROPERTY> property;
        @XmlElement(name = "PROMOTIONS")
        protected SaveRenogFS.LOANDET.PROMOTIONS promotions;
        @XmlElement(name = "MISDETAILS")
        protected SaveRenogFS.LOANDET.MISDETAILS misdetails;
        @XmlElement(name = "ADVSUPPRESS")
        protected SaveRenogFS.LOANDET.ADVSUPPRESS advsuppress;
        @XmlElement(name = "EVENTREMK")
        protected SaveRenogFS.LOANDET.EVENTREMK eventremk;
        @XmlElement(name = "UDFDETAILS")
        protected SaveRenogFS.LOANDET.UDFDETAILS udfdetails;
        @XmlElement(name = "CHARGEDET")
        protected SaveRenogFS.LOANDET.CHARGEDET chargedet;
        @XmlElement(name = "ACCOUNT-HOLIDAY")
        protected SaveRenogFS.LOANDET.ACCOUNTHOLIDAY accountholiday;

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
         * Gets the value of the noofinst property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOOFINST() {
            return noofinst;
        }

        /**
         * Sets the value of the noofinst property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOOFINST(BigDecimal value) {
            this.noofinst = value;
        }

        /**
         * Gets the value of the frequnit property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFREQUNIT() {
            return frequnit;
        }

        /**
         * Sets the value of the frequnit property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFREQUNIT(String value) {
            this.frequnit = value;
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
         * Gets the value of the firstinsdate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIRSTINSDATE() {
            return firstinsdate;
        }

        /**
         * Sets the value of the firstinsdate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIRSTINSDATE(XMLGregorianCalendar value) {
            this.firstinsdate = value;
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
         * Gets the value of the altaccno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALTACCNO() {
            return altaccno;
        }

        /**
         * Sets the value of the altaccno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALTACCNO(String value) {
            this.altaccno = value;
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
         * Gets the value of the allowbulkpayment property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALLOWBULKPAYMENT() {
            return allowbulkpayment;
        }

        /**
         * Sets the value of the allowbulkpayment property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALLOWBULKPAYMENT(String value) {
            this.allowbulkpayment = value;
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
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRETRIES() {
            return retries;
        }

        /**
         * Sets the value of the retries property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRETRIES(BigDecimal value) {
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
         * Gets the value of the clgbrncr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNCR() {
            return clgbrncr;
        }

        /**
         * Sets the value of the clgbrncr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNCR(String value) {
            this.clgbrncr = value;
        }

        /**
         * Gets the value of the pccatcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCCATCR() {
            return pccatcr;
        }

        /**
         * Sets the value of the pccatcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCCATCR(String value) {
            this.pccatcr = value;
        }

        /**
         * Gets the value of the extacnodr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNODR() {
            return extacnodr;
        }

        /**
         * Sets the value of the extacnodr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNODR(String value) {
            this.extacnodr = value;
        }

        /**
         * Gets the value of the extacnmdr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNMDR() {
            return extacnmdr;
        }

        /**
         * Sets the value of the extacnmdr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNMDR(String value) {
            this.extacnmdr = value;
        }

        /**
         * Gets the value of the clgbkdr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBKDR() {
            return clgbkdr;
        }

        /**
         * Sets the value of the clgbkdr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBKDR(String value) {
            this.clgbkdr = value;
        }

        /**
         * Gets the value of the clgbrndr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNDR() {
            return clgbrndr;
        }

        /**
         * Sets the value of the clgbrndr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNDR(String value) {
            this.clgbrndr = value;
        }

        /**
         * Gets the value of the pccatdr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCCATDR() {
            return pccatdr;
        }

        /**
         * Sets the value of the pccatdr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCCATDR(String value) {
            this.pccatdr = value;
        }

        /**
         * Gets the value of the cardno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCARDNO() {
            return cardno;
        }

        /**
         * Sets the value of the cardno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCARDNO(String value) {
            this.cardno = value;
        }

        /**
         * Gets the value of the instnocr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTNOCR() {
            return instnocr;
        }

        /**
         * Sets the value of the instnocr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTNOCR(String value) {
            this.instnocr = value;
        }

        /**
         * Gets the value of the routingcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGCR() {
            return routingcr;
        }

        /**
         * Sets the value of the routingcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGCR(String value) {
            this.routingcr = value;
        }

        /**
         * Gets the value of the endptcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPTCR() {
            return endptcr;
        }

        /**
         * Sets the value of the endptcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPTCR(String value) {
            this.endptcr = value;
        }

        /**
         * Gets the value of the clgprodcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODCR() {
            return clgprodcr;
        }

        /**
         * Sets the value of the clgprodcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODCR(String value) {
            this.clgprodcr = value;
        }

        /**
         * Gets the value of the sectorcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCR() {
            return sectorcr;
        }

        /**
         * Sets the value of the sectorcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCR(String value) {
            this.sectorcr = value;
        }

        /**
         * Gets the value of the upsourcercr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPSOURCERCR() {
            return upsourcercr;
        }

        /**
         * Sets the value of the upsourcercr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPSOURCERCR(String value) {
            this.upsourcercr = value;
        }

        /**
         * Gets the value of the instnodr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTNODR() {
            return instnodr;
        }

        /**
         * Sets the value of the instnodr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTNODR(String value) {
            this.instnodr = value;
        }

        /**
         * Gets the value of the routingdr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGDR() {
            return routingdr;
        }

        /**
         * Sets the value of the routingdr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGDR(String value) {
            this.routingdr = value;
        }

        /**
         * Gets the value of the endptdr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPTDR() {
            return endptdr;
        }

        /**
         * Sets the value of the endptdr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPTDR(String value) {
            this.endptdr = value;
        }

        /**
         * Gets the value of the clgproddr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODDR() {
            return clgproddr;
        }

        /**
         * Sets the value of the clgproddr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODDR(String value) {
            this.clgproddr = value;
        }

        /**
         * Gets the value of the sectordr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORDR() {
            return sectordr;
        }

        /**
         * Sets the value of the sectordr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORDR(String value) {
            this.sectordr = value;
        }

        /**
         * Gets the value of the upsourcedr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPSOURCEDR() {
            return upsourcedr;
        }

        /**
         * Sets the value of the upsourcedr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPSOURCEDR(String value) {
            this.upsourcedr = value;
        }

        /**
         * Gets the value of the cutofftrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUTOFFTRN() {
            return cutofftrn;
        }

        /**
         * Sets the value of the cutofftrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUTOFFTRN(String value) {
            this.cutofftrn = value;
        }

        /**
         * Gets the value of the deliqstat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDELIQSTAT() {
            return deliqstat;
        }

        /**
         * Sets the value of the deliqstat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDELIQSTAT(String value) {
            this.deliqstat = value;
        }

        /**
         * Gets the value of the giromodedr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROMODEDR() {
            return giromodedr;
        }

        /**
         * Sets the value of the giromodedr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROMODEDR(String value) {
            this.giromodedr = value;
        }

        /**
         * Gets the value of the giroservicedr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROSERVICEDR() {
            return giroservicedr;
        }

        /**
         * Sets the value of the giroservicedr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROSERVICEDR(String value) {
            this.giroservicedr = value;
        }

        /**
         * Gets the value of the payeraccnodr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERACCNODR() {
            return payeraccnodr;
        }

        /**
         * Sets the value of the payeraccnodr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERACCNODR(String value) {
            this.payeraccnodr = value;
        }

        /**
         * Gets the value of the payerbranchdr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBRANCHDR() {
            return payerbranchdr;
        }

        /**
         * Sets the value of the payerbranchdr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBRANCHDR(String value) {
            this.payerbranchdr = value;
        }

        /**
         * Gets the value of the payerbankcodedr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCODEDR() {
            return payerbankcodedr;
        }

        /**
         * Sets the value of the payerbankcodedr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCODEDR(String value) {
            this.payerbankcodedr = value;
        }

        /**
         * Gets the value of the gironumberdr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIRONUMBERDR() {
            return gironumberdr;
        }

        /**
         * Sets the value of the gironumberdr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIRONUMBERDR(String value) {
            this.gironumberdr = value;
        }

        /**
         * Gets the value of the payeraddress1DR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS1DR() {
            return payeraddress1DR;
        }

        /**
         * Sets the value of the payeraddress1DR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS1DR(String value) {
            this.payeraddress1DR = value;
        }

        /**
         * Gets the value of the payeraddress2DR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS2DR() {
            return payeraddress2DR;
        }

        /**
         * Sets the value of the payeraddress2DR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS2DR(String value) {
            this.payeraddress2DR = value;
        }

        /**
         * Gets the value of the payeraddress3DR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS3DR() {
            return payeraddress3DR;
        }

        /**
         * Sets the value of the payeraddress3DR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS3DR(String value) {
            this.payeraddress3DR = value;
        }

        /**
         * Gets the value of the payeraddress4DR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS4DR() {
            return payeraddress4DR;
        }

        /**
         * Sets the value of the payeraddress4DR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS4DR(String value) {
            this.payeraddress4DR = value;
        }

        /**
         * Gets the value of the giromodecr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROMODECR() {
            return giromodecr;
        }

        /**
         * Sets the value of the giromodecr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROMODECR(String value) {
            this.giromodecr = value;
        }

        /**
         * Gets the value of the giroservicecr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROSERVICECR() {
            return giroservicecr;
        }

        /**
         * Sets the value of the giroservicecr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROSERVICECR(String value) {
            this.giroservicecr = value;
        }

        /**
         * Gets the value of the gironumbercr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIRONUMBERCR() {
            return gironumbercr;
        }

        /**
         * Sets the value of the gironumbercr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIRONUMBERCR(String value) {
            this.gironumbercr = value;
        }

        /**
         * Gets the value of the payeraccnocr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERACCNOCR() {
            return payeraccnocr;
        }

        /**
         * Sets the value of the payeraccnocr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERACCNOCR(String value) {
            this.payeraccnocr = value;
        }

        /**
         * Gets the value of the payerbranchcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBRANCHCR() {
            return payerbranchcr;
        }

        /**
         * Sets the value of the payerbranchcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBRANCHCR(String value) {
            this.payerbranchcr = value;
        }

        /**
         * Gets the value of the payerbankcodecr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCODECR() {
            return payerbankcodecr;
        }

        /**
         * Sets the value of the payerbankcodecr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCODECR(String value) {
            this.payerbankcodecr = value;
        }

        /**
         * Gets the value of the payeraddress1CR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS1CR() {
            return payeraddress1CR;
        }

        /**
         * Sets the value of the payeraddress1CR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS1CR(String value) {
            this.payeraddress1CR = value;
        }

        /**
         * Gets the value of the payeraddress2CR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS2CR() {
            return payeraddress2CR;
        }

        /**
         * Sets the value of the payeraddress2CR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS2CR(String value) {
            this.payeraddress2CR = value;
        }

        /**
         * Gets the value of the payeraddress3CR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS3CR() {
            return payeraddress3CR;
        }

        /**
         * Sets the value of the payeraddress3CR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS3CR(String value) {
            this.payeraddress3CR = value;
        }

        /**
         * Gets the value of the payeraddress4CR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS4CR() {
            return payeraddress4CR;
        }

        /**
         * Sets the value of the payeraddress4CR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS4CR(String value) {
            this.payeraddress4CR = value;
        }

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
         * Gets the value of the fieldchar2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR2() {
            return fieldchar2;
        }

        /**
         * Sets the value of the fieldchar2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR2(String value) {
            this.fieldchar2 = value;
        }

        /**
         * Gets the value of the fieldchar3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR3() {
            return fieldchar3;
        }

        /**
         * Sets the value of the fieldchar3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR3(String value) {
            this.fieldchar3 = value;
        }

        /**
         * Gets the value of the fieldchar4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR4() {
            return fieldchar4;
        }

        /**
         * Sets the value of the fieldchar4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR4(String value) {
            this.fieldchar4 = value;
        }

        /**
         * Gets the value of the fieldchar5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR5() {
            return fieldchar5;
        }

        /**
         * Sets the value of the fieldchar5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR5(String value) {
            this.fieldchar5 = value;
        }

        /**
         * Gets the value of the fieldchar6 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR6() {
            return fieldchar6;
        }

        /**
         * Sets the value of the fieldchar6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR6(String value) {
            this.fieldchar6 = value;
        }

        /**
         * Gets the value of the fieldchar7 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR7() {
            return fieldchar7;
        }

        /**
         * Sets the value of the fieldchar7 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR7(String value) {
            this.fieldchar7 = value;
        }

        /**
         * Gets the value of the fieldchar8 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR8() {
            return fieldchar8;
        }

        /**
         * Sets the value of the fieldchar8 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR8(String value) {
            this.fieldchar8 = value;
        }

        /**
         * Gets the value of the fieldchar9 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR9() {
            return fieldchar9;
        }

        /**
         * Sets the value of the fieldchar9 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR9(String value) {
            this.fieldchar9 = value;
        }

        /**
         * Gets the value of the fieldchar10 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR10() {
            return fieldchar10;
        }

        /**
         * Sets the value of the fieldchar10 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR10(String value) {
            this.fieldchar10 = value;
        }

        /**
         * Gets the value of the fieldchar11 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR11() {
            return fieldchar11;
        }

        /**
         * Sets the value of the fieldchar11 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR11(String value) {
            this.fieldchar11 = value;
        }

        /**
         * Gets the value of the fieldchar12 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR12() {
            return fieldchar12;
        }

        /**
         * Sets the value of the fieldchar12 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR12(String value) {
            this.fieldchar12 = value;
        }

        /**
         * Gets the value of the fieldchar13 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR13() {
            return fieldchar13;
        }

        /**
         * Sets the value of the fieldchar13 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR13(String value) {
            this.fieldchar13 = value;
        }

        /**
         * Gets the value of the fieldchar14 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR14() {
            return fieldchar14;
        }

        /**
         * Sets the value of the fieldchar14 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR14(String value) {
            this.fieldchar14 = value;
        }

        /**
         * Gets the value of the fieldchar15 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR15() {
            return fieldchar15;
        }

        /**
         * Sets the value of the fieldchar15 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR15(String value) {
            this.fieldchar15 = value;
        }

        /**
         * Gets the value of the fieldchar16 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR16() {
            return fieldchar16;
        }

        /**
         * Sets the value of the fieldchar16 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR16(String value) {
            this.fieldchar16 = value;
        }

        /**
         * Gets the value of the fieldchar17 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR17() {
            return fieldchar17;
        }

        /**
         * Sets the value of the fieldchar17 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR17(String value) {
            this.fieldchar17 = value;
        }

        /**
         * Gets the value of the fieldchar18 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR18() {
            return fieldchar18;
        }

        /**
         * Sets the value of the fieldchar18 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR18(String value) {
            this.fieldchar18 = value;
        }

        /**
         * Gets the value of the fieldchar19 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR19() {
            return fieldchar19;
        }

        /**
         * Sets the value of the fieldchar19 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR19(String value) {
            this.fieldchar19 = value;
        }

        /**
         * Gets the value of the fieldchar20 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR20() {
            return fieldchar20;
        }

        /**
         * Sets the value of the fieldchar20 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR20(String value) {
            this.fieldchar20 = value;
        }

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
         * Gets the value of the fielddate2 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE2() {
            return fielddate2;
        }

        /**
         * Sets the value of the fielddate2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE2(XMLGregorianCalendar value) {
            this.fielddate2 = value;
        }

        /**
         * Gets the value of the fielddate3 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE3() {
            return fielddate3;
        }

        /**
         * Sets the value of the fielddate3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE3(XMLGregorianCalendar value) {
            this.fielddate3 = value;
        }

        /**
         * Gets the value of the fielddate4 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE4() {
            return fielddate4;
        }

        /**
         * Sets the value of the fielddate4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE4(XMLGregorianCalendar value) {
            this.fielddate4 = value;
        }

        /**
         * Gets the value of the fielddate5 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE5() {
            return fielddate5;
        }

        /**
         * Sets the value of the fielddate5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE5(XMLGregorianCalendar value) {
            this.fielddate5 = value;
        }

        /**
         * Gets the value of the fielddate6 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE6() {
            return fielddate6;
        }

        /**
         * Sets the value of the fielddate6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE6(XMLGregorianCalendar value) {
            this.fielddate6 = value;
        }

        /**
         * Gets the value of the fielddate7 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE7() {
            return fielddate7;
        }

        /**
         * Sets the value of the fielddate7 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE7(XMLGregorianCalendar value) {
            this.fielddate7 = value;
        }

        /**
         * Gets the value of the fielddate8 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE8() {
            return fielddate8;
        }

        /**
         * Sets the value of the fielddate8 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE8(XMLGregorianCalendar value) {
            this.fielddate8 = value;
        }

        /**
         * Gets the value of the fielddate9 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE9() {
            return fielddate9;
        }

        /**
         * Sets the value of the fielddate9 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE9(XMLGregorianCalendar value) {
            this.fielddate9 = value;
        }

        /**
         * Gets the value of the fielddate10 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE10() {
            return fielddate10;
        }

        /**
         * Sets the value of the fielddate10 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE10(XMLGregorianCalendar value) {
            this.fielddate10 = value;
        }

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
         * Gets the value of the fieldnumber2 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER2() {
            return fieldnumber2;
        }

        /**
         * Sets the value of the fieldnumber2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER2(BigDecimal value) {
            this.fieldnumber2 = value;
        }

        /**
         * Gets the value of the fieldnumber3 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER3() {
            return fieldnumber3;
        }

        /**
         * Sets the value of the fieldnumber3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER3(BigDecimal value) {
            this.fieldnumber3 = value;
        }

        /**
         * Gets the value of the fieldnumber4 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER4() {
            return fieldnumber4;
        }

        /**
         * Sets the value of the fieldnumber4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER4(BigDecimal value) {
            this.fieldnumber4 = value;
        }

        /**
         * Gets the value of the fieldnumber5 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER5() {
            return fieldnumber5;
        }

        /**
         * Sets the value of the fieldnumber5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER5(BigDecimal value) {
            this.fieldnumber5 = value;
        }

        /**
         * Gets the value of the fieldnumber6 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER6() {
            return fieldnumber6;
        }

        /**
         * Sets the value of the fieldnumber6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER6(BigDecimal value) {
            this.fieldnumber6 = value;
        }

        /**
         * Gets the value of the fieldnumber7 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER7() {
            return fieldnumber7;
        }

        /**
         * Sets the value of the fieldnumber7 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER7(BigDecimal value) {
            this.fieldnumber7 = value;
        }

        /**
         * Gets the value of the fieldnumber8 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER8() {
            return fieldnumber8;
        }

        /**
         * Sets the value of the fieldnumber8 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER8(BigDecimal value) {
            this.fieldnumber8 = value;
        }

        /**
         * Gets the value of the fieldnumber9 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER9() {
            return fieldnumber9;
        }

        /**
         * Sets the value of the fieldnumber9 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER9(BigDecimal value) {
            this.fieldnumber9 = value;
        }

        /**
         * Gets the value of the fieldnumber10 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER10() {
            return fieldnumber10;
        }

        /**
         * Sets the value of the fieldnumber10 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER10(BigDecimal value) {
            this.fieldnumber10 = value;
        }

        /**
         * Gets the value of the fieldnumber11 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER11() {
            return fieldnumber11;
        }

        /**
         * Sets the value of the fieldnumber11 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER11(BigDecimal value) {
            this.fieldnumber11 = value;
        }

        /**
         * Gets the value of the fieldnumber12 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER12() {
            return fieldnumber12;
        }

        /**
         * Sets the value of the fieldnumber12 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER12(BigDecimal value) {
            this.fieldnumber12 = value;
        }

        /**
         * Gets the value of the fieldnumber13 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER13() {
            return fieldnumber13;
        }

        /**
         * Sets the value of the fieldnumber13 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER13(BigDecimal value) {
            this.fieldnumber13 = value;
        }

        /**
         * Gets the value of the fieldnumber14 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER14() {
            return fieldnumber14;
        }

        /**
         * Sets the value of the fieldnumber14 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER14(BigDecimal value) {
            this.fieldnumber14 = value;
        }

        /**
         * Gets the value of the fieldnumber15 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER15() {
            return fieldnumber15;
        }

        /**
         * Sets the value of the fieldnumber15 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER15(BigDecimal value) {
            this.fieldnumber15 = value;
        }

        /**
         * Gets the value of the fieldnumber16 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER16() {
            return fieldnumber16;
        }

        /**
         * Sets the value of the fieldnumber16 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER16(BigDecimal value) {
            this.fieldnumber16 = value;
        }

        /**
         * Gets the value of the fieldnumber17 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER17() {
            return fieldnumber17;
        }

        /**
         * Sets the value of the fieldnumber17 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER17(BigDecimal value) {
            this.fieldnumber17 = value;
        }

        /**
         * Gets the value of the fieldnumber18 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER18() {
            return fieldnumber18;
        }

        /**
         * Sets the value of the fieldnumber18 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER18(BigDecimal value) {
            this.fieldnumber18 = value;
        }

        /**
         * Gets the value of the fieldnumber19 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER19() {
            return fieldnumber19;
        }

        /**
         * Sets the value of the fieldnumber19 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER19(BigDecimal value) {
            this.fieldnumber19 = value;
        }

        /**
         * Gets the value of the fieldnumber20 property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER20() {
            return fieldnumber20;
        }

        /**
         * Sets the value of the fieldnumber20 property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER20(BigDecimal value) {
            this.fieldnumber20 = value;
        }

        /**
         * Gets the value of the aliqreversedpmt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALIQREVERSEDPMT() {
            return aliqreversedpmt;
        }

        /**
         * Sets the value of the aliqreversedpmt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALIQREVERSEDPMT(String value) {
            this.aliqreversedpmt = value;
        }

        /**
         * Gets the value of the allowbackperiodentry property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALLOWBACKPERIODENTRY() {
            return allowbackperiodentry;
        }

        /**
         * Sets the value of the allowbackperiodentry property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALLOWBACKPERIODENTRY(String value) {
            this.allowbackperiodentry = value;
        }

        /**
         * Gets the value of the amortized property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMORTIZED() {
            return amortized;
        }

        /**
         * Sets the value of the amortized property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMORTIZED(String value) {
            this.amortized = value;
        }

        /**
         * Gets the value of the amountdisbursed property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMOUNTDISBURSED() {
            return amountdisbursed;
        }

        /**
         * Sets the value of the amountdisbursed property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMOUNTDISBURSED(BigDecimal value) {
            this.amountdisbursed = value;
        }

        /**
         * Gets the value of the applicationnum property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLICATIONNUM() {
            return applicationnum;
        }

        /**
         * Sets the value of the applicationnum property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLICATIONNUM(String value) {
            this.applicationnum = value;
        }

        /**
         * Gets the value of the arvnapplied property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getARVNAPPLIED() {
            return arvnapplied;
        }

        /**
         * Sets the value of the arvnapplied property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setARVNAPPLIED(String value) {
            this.arvnapplied = value;
        }

        /**
         * Gets the value of the automanrollover property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTOMANROLLOVER() {
            return automanrollover;
        }

        /**
         * Sets the value of the automanrollover property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTOMANROLLOVER(String value) {
            this.automanrollover = value;
        }

        /**
         * Gets the value of the backvaleffdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getBACKVALEFFDT() {
            return backvaleffdt;
        }

        /**
         * Sets the value of the backvaleffdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setBACKVALEFFDT(XMLGregorianCalendar value) {
            this.backvaleffdt = value;
        }

        /**
         * Gets the value of the calcreqd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCALCREQD() {
            return calcreqd;
        }

        /**
         * Sets the value of the calcreqd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCALCREQD(String value) {
            this.calcreqd = value;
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
         * Gets the value of the crpaymentmode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMENTMODE() {
            return crpaymentmode;
        }

        /**
         * Sets the value of the crpaymentmode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMENTMODE(String value) {
            this.crpaymentmode = value;
        }

        /**
         * Gets the value of the crprodac property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPRODAC() {
            return crprodac;
        }

        /**
         * Sets the value of the crprodac property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPRODAC(String value) {
            this.crprodac = value;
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
         * Gets the value of the drpaymentmode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMENTMODE() {
            return drpaymentmode;
        }

        /**
         * Sets the value of the drpaymentmode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMENTMODE(String value) {
            this.drpaymentmode = value;
        }

        /**
         * Gets the value of the drprodac property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPRODAC() {
            return drprodac;
        }

        /**
         * Sets the value of the drprodac property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPRODAC(String value) {
            this.drprodac = value;
        }

        /**
         * Gets the value of the executiondate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEXECUTIONDATE() {
            return executiondate;
        }

        /**
         * Sets the value of the executiondate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEXECUTIONDATE(XMLGregorianCalendar value) {
            this.executiondate = value;
        }

        /**
         * Gets the value of the extaccnocr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNOCR() {
            return extaccnocr;
        }

        /**
         * Sets the value of the extaccnocr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNOCR(String value) {
            this.extaccnocr = value;
        }

        /**
         * Gets the value of the extaccnodr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNODR() {
            return extaccnodr;
        }

        /**
         * Sets the value of the extaccnodr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNODR(String value) {
            this.extaccnodr = value;
        }

        /**
         * Gets the value of the fundedstatus property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFUNDEDSTATUS() {
            return fundedstatus;
        }

        /**
         * Sets the value of the fundedstatus property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFUNDEDSTATUS(BigDecimal value) {
            this.fundedstatus = value;
        }

        /**
         * Gets the value of the hasproblems property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHASPROBLEMS() {
            return hasproblems;
        }

        /**
         * Sets the value of the hasproblems property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHASPROBLEMS(String value) {
            this.hasproblems = value;
        }

        /**
         * Gets the value of the intstmt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTSTMT() {
            return intstmt;
        }

        /**
         * Sets the value of the intstmt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTSTMT(String value) {
            this.intstmt = value;
        }

        /**
         * Gets the value of the lastintradayaccrdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLASTINTRADAYACCRDT() {
            return lastintradayaccrdt;
        }

        /**
         * Sets the value of the lastintradayaccrdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLASTINTRADAYACCRDT(XMLGregorianCalendar value) {
            this.lastintradayaccrdt = value;
        }

        /**
         * Gets the value of the linkagetype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKAGETYPE() {
            return linkagetype;
        }

        /**
         * Sets the value of the linkagetype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKAGETYPE(String value) {
            this.linkagetype = value;
        }

        /**
         * Gets the value of the linkedreference property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDREFERENCE() {
            return linkedreference;
        }

        /**
         * Sets the value of the linkedreference property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDREFERENCE(String value) {
            this.linkedreference = value;
        }

        /**
         * Gets the value of the liqcompdatesflag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQCOMPDATESFLAG() {
            return liqcompdatesflag;
        }

        /**
         * Sets the value of the liqcompdatesflag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQCOMPDATESFLAG(String value) {
            this.liqcompdatesflag = value;
        }

        /**
         * Gets the value of the maturitytype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMATURITYTYPE() {
            return maturitytype;
        }

        /**
         * Sets the value of the maturitytype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMATURITYTYPE(String value) {
            this.maturitytype = value;
        }

        /**
         * Gets the value of the migrationdate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMIGRATIONDATE() {
            return migrationdate;
        }

        /**
         * Sets the value of the migrationdate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMIGRATIONDATE(XMLGregorianCalendar value) {
            this.migrationdate = value;
        }

        /**
         * Gets the value of the nextaccrdate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getNEXTACCRDATE() {
            return nextaccrdate;
        }

        /**
         * Sets the value of the nextaccrdate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setNEXTACCRDATE(XMLGregorianCalendar value) {
            this.nextaccrdate = value;
        }

        /**
         * Gets the value of the primaryapplicantid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRIMARYAPPLICANTID() {
            return primaryapplicantid;
        }

        /**
         * Sets the value of the primaryapplicantid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRIMARYAPPLICANTID(String value) {
            this.primaryapplicantid = value;
        }

        /**
         * Gets the value of the primaryapplicantname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRIMARYAPPLICANTNAME() {
            return primaryapplicantname;
        }

        /**
         * Sets the value of the primaryapplicantname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRIMARYAPPLICANTNAME(String value) {
            this.primaryapplicantname = value;
        }

        /**
         * Gets the value of the processno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPROCESSNO() {
            return processno;
        }

        /**
         * Sets the value of the processno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPROCESSNO(BigDecimal value) {
            this.processno = value;
        }

        /**
         * Gets the value of the ratecodepref property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATECODEPREF() {
            return ratecodepref;
        }

        /**
         * Sets the value of the ratecodepref property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATECODEPREF(String value) {
            this.ratecodepref = value;
        }

        /**
         * Gets the value of the recalcactioncode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRECALCACTIONCODE() {
            return recalcactioncode;
        }

        /**
         * Sets the value of the recalcactioncode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRECALCACTIONCODE(String value) {
            this.recalcactioncode = value;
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

        /**
         * Gets the value of the stopaccruals property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTOPACCRUALS() {
            return stopaccruals;
        }

        /**
         * Sets the value of the stopaccruals property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTOPACCRUALS(String value) {
            this.stopaccruals = value;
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
         * Gets the value of the derivedstatus property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDERIVEDSTATUS() {
            return derivedstatus;
        }

        /**
         * Sets the value of the derivedstatus property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDERIVEDSTATUS(String value) {
            this.derivedstatus = value;
        }

        /**
         * Gets the value of the usgtstatus property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUSGTSTATUS() {
            return usgtstatus;
        }

        /**
         * Sets the value of the usgtstatus property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUSGTSTATUS(String value) {
            this.usgtstatus = value;
        }

        /**
         * Gets the value of the calcgp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCALCGP() {
            return calcgp;
        }

        /**
         * Sets the value of the calcgp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCALCGP(String value) {
            this.calcgp = value;
        }

        /**
         * Gets the value of the amtavailable property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTAVAILABLE() {
            return amtavailable;
        }

        /**
         * Sets the value of the amtavailable property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTAVAILABLE(BigDecimal value) {
            this.amtavailable = value;
        }

        /**
         * Gets the value of the commitmenttype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMMITMENTTYPE() {
            return commitmenttype;
        }

        /**
         * Sets the value of the commitmenttype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMMITMENTTYPE(String value) {
            this.commitmenttype = value;
        }

        /**
         * Gets the value of the rolloverallowed property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLOVERALLOWED() {
            return rolloverallowed;
        }

        /**
         * Sets the value of the rolloverallowed property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLOVERALLOWED(String value) {
            this.rolloverallowed = value;
        }

        /**
         * Gets the value of the loantype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOANTYPE() {
            return loantype;
        }

        /**
         * Sets the value of the loantype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOANTYPE(String value) {
            this.loantype = value;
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
         * Gets the value of the subcustid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSUBCUSTID() {
            return subcustid;
        }

        /**
         * Sets the value of the subcustid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSUBCUSTID(String value) {
            this.subcustid = value;
        }

        /**
         * Gets the value of the interinit property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERINIT() {
            return interinit;
        }

        /**
         * Sets the value of the interinit property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERINIT(String value) {
            this.interinit = value;
        }

        /**
         * Gets the value of the intercode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERCODE() {
            return intercode;
        }

        /**
         * Sets the value of the intercode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERCODE(String value) {
            this.intercode = value;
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
         * Gets the value of the ratechgaction property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATECHGACTION() {
            return ratechgaction;
        }

        /**
         * Sets the value of the ratechgaction property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATECHGACTION(String value) {
            this.ratechgaction = value;
        }

        /**
         * Gets the value of the leadid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLEADID() {
            return leadid;
        }

        /**
         * Sets the value of the leadid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLEADID(String value) {
            this.leadid = value;
        }

        /**
         * Gets the value of the lcrefno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLCREFNO() {
            return lcrefno;
        }

        /**
         * Sets the value of the lcrefno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLCREFNO(String value) {
            this.lcrefno = value;
        }

        /**
         * Gets the value of the purchaseordrefno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPURCHASEORDREFNO() {
            return purchaseordrefno;
        }

        /**
         * Sets the value of the purchaseordrefno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPURCHASEORDREFNO(String value) {
            this.purchaseordrefno = value;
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
         * Gets the value of the holidayprd property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.HOLIDAYPRD }
         *     
         */
        public SaveRenogFS.LOANDET.HOLIDAYPRD getHOLIDAYPRD() {
            return holidayprd;
        }

        /**
         * Sets the value of the holidayprd property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.HOLIDAYPRD }
         *     
         */
        public void setHOLIDAYPRD(SaveRenogFS.LOANDET.HOLIDAYPRD value) {
            this.holidayprd = value;
        }

        /**
         * Gets the value of the compdet property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.COMPDET }
         *     
         */
        public SaveRenogFS.LOANDET.COMPDET getCOMPDET() {
            return compdet;
        }

        /**
         * Sets the value of the compdet property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.COMPDET }
         *     
         */
        public void setCOMPDET(SaveRenogFS.LOANDET.COMPDET value) {
            this.compdet = value;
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
         * {@link SaveRenogFS.LOANDET.UDEDET }
         * 
         * 
         */
        public List<SaveRenogFS.LOANDET.UDEDET> getUDEDET() {
            if (udedet == null) {
                udedet = new ArrayList<SaveRenogFS.LOANDET.UDEDET>();
            }
            return this.udedet;
        }

        /**
         * Gets the value of the othapplcnt property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.OTHAPPLCNT }
         *     
         */
        public SaveRenogFS.LOANDET.OTHAPPLCNT getOTHAPPLCNT() {
            return othapplcnt;
        }

        /**
         * Sets the value of the othapplcnt property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.OTHAPPLCNT }
         *     
         */
        public void setOTHAPPLCNT(SaveRenogFS.LOANDET.OTHAPPLCNT value) {
            this.othapplcnt = value;
        }

        /**
         * Gets the value of the linkages property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.LINKAGES }
         *     
         */
        public SaveRenogFS.LOANDET.LINKAGES getLINKAGES() {
            return linkages;
        }

        /**
         * Sets the value of the linkages property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.LINKAGES }
         *     
         */
        public void setLINKAGES(SaveRenogFS.LOANDET.LINKAGES value) {
            this.linkages = value;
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
         * {@link SaveRenogFS.LOANDET.UDERTPLAN }
         * 
         * 
         */
        public List<SaveRenogFS.LOANDET.UDERTPLAN> getUDERTPLAN() {
            if (udertplan == null) {
                udertplan = new ArrayList<SaveRenogFS.LOANDET.UDERTPLAN>();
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
         * {@link SaveRenogFS.LOANDET.COMMPREF }
         * 
         * 
         */
        public List<SaveRenogFS.LOANDET.COMMPREF> getCOMMPREF() {
            if (commpref == null) {
                commpref = new ArrayList<SaveRenogFS.LOANDET.COMMPREF>();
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
         * {@link SaveRenogFS.LOANDET.PROPERTY }
         * 
         * 
         */
        public List<SaveRenogFS.LOANDET.PROPERTY> getPROPERTY() {
            if (property == null) {
                property = new ArrayList<SaveRenogFS.LOANDET.PROPERTY>();
            }
            return this.property;
        }

        /**
         * Gets the value of the promotions property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.PROMOTIONS }
         *     
         */
        public SaveRenogFS.LOANDET.PROMOTIONS getPROMOTIONS() {
            return promotions;
        }

        /**
         * Sets the value of the promotions property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.PROMOTIONS }
         *     
         */
        public void setPROMOTIONS(SaveRenogFS.LOANDET.PROMOTIONS value) {
            this.promotions = value;
        }

        /**
         * Gets the value of the misdetails property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.MISDETAILS }
         *     
         */
        public SaveRenogFS.LOANDET.MISDETAILS getMISDETAILS() {
            return misdetails;
        }

        /**
         * Sets the value of the misdetails property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.MISDETAILS }
         *     
         */
        public void setMISDETAILS(SaveRenogFS.LOANDET.MISDETAILS value) {
            this.misdetails = value;
        }

        /**
         * Gets the value of the advsuppress property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.ADVSUPPRESS }
         *     
         */
        public SaveRenogFS.LOANDET.ADVSUPPRESS getADVSUPPRESS() {
            return advsuppress;
        }

        /**
         * Sets the value of the advsuppress property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.ADVSUPPRESS }
         *     
         */
        public void setADVSUPPRESS(SaveRenogFS.LOANDET.ADVSUPPRESS value) {
            this.advsuppress = value;
        }

        /**
         * Gets the value of the eventremk property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.EVENTREMK }
         *     
         */
        public SaveRenogFS.LOANDET.EVENTREMK getEVENTREMK() {
            return eventremk;
        }

        /**
         * Sets the value of the eventremk property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.EVENTREMK }
         *     
         */
        public void setEVENTREMK(SaveRenogFS.LOANDET.EVENTREMK value) {
            this.eventremk = value;
        }

        /**
         * Gets the value of the udfdetails property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.UDFDETAILS }
         *     
         */
        public SaveRenogFS.LOANDET.UDFDETAILS getUDFDETAILS() {
            return udfdetails;
        }

        /**
         * Sets the value of the udfdetails property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.UDFDETAILS }
         *     
         */
        public void setUDFDETAILS(SaveRenogFS.LOANDET.UDFDETAILS value) {
            this.udfdetails = value;
        }

        /**
         * Gets the value of the chargedet property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.CHARGEDET }
         *     
         */
        public SaveRenogFS.LOANDET.CHARGEDET getCHARGEDET() {
            return chargedet;
        }

        /**
         * Sets the value of the chargedet property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.CHARGEDET }
         *     
         */
        public void setCHARGEDET(SaveRenogFS.LOANDET.CHARGEDET value) {
            this.chargedet = value;
        }

        /**
         * Gets the value of the accountholiday property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.ACCOUNTHOLIDAY }
         *     
         */
        public SaveRenogFS.LOANDET.ACCOUNTHOLIDAY getACCOUNTHOLIDAY() {
            return accountholiday;
        }

        /**
         * Sets the value of the accountholiday property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.ACCOUNTHOLIDAY }
         *     
         */
        public void setACCOUNTHOLIDAY(SaveRenogFS.LOANDET.ACCOUNTHOLIDAY value) {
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
         *         &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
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
            "msgtype"
        })
        public static class ADVSUPPRESS {

            @XmlElement(name = "MSGTYPE")
            protected BigInteger msgtype;

            /**
             * Gets the value of the msgtype property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getMSGTYPE() {
                return msgtype;
            }

            /**
             * Sets the value of the msgtype property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setMSGTYPE(BigInteger value) {
                this.msgtype = value;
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
         *         &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
         *         &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "waiverflag",
            "sttlmtccy",
            "amtdue",
            "settlementseqnum",
            "exponentialflag"
        })
        public static class CHARGEDET {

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
            @XmlElement(name = "WAIVERFLAG")
            protected String waiverflag;
            @XmlElement(name = "STTLMTCCY")
            protected String sttlmtccy;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
            protected BigInteger settlementseqnum;
            @XmlElement(name = "EXPONENTIAL_FLAG")
            protected String exponentialflag;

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
         *         &lt;element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
         *         &lt;element name="SVCACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="EXTACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="EXTACNMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="EXTACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="EXTACNMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ROUTINGCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
         *         &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPSCH" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
         *                   &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
         *                   &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="DUEDTON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
            "comptype",
            "compccy",
            "capitalized",
            "maincompflag",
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
            "svcacc",
            "svcaccbrn",
            "extacnocr",
            "extacnmcr",
            "clgbkcr",
            "clgbrncr",
            "pccatcr",
            "extacnodr",
            "extacnmdr",
            "clgbkdr",
            "clgbrndr",
            "pccatdr",
            "cardno",
            "instnocr",
            "routingcr",
            "endptcr",
            "clgprodcr",
            "sectorcr",
            "upsourcercr",
            "instnodr",
            "routingdr",
            "endptdr",
            "clgproddr",
            "sectordr",
            "upsourcedr",
            "giroserdr",
            "giromddr",
            "gironumdr",
            "payerbkdr",
            "payerbrndr",
            "payeracnodr",
            "payeradd1DR",
            "payeradd2DR",
            "payeradd3DR",
            "payeradd4DR",
            "girosercr",
            "giromdcr",
            "gironumcr",
            "payerbkcr",
            "payerbrncr",
            "payeracnocr",
            "payeradd1CR",
            "payeradd2CR",
            "payeradd3CR",
            "payeradd4CR",
            "fundint",
            "fundroll",
            "verifyfunds",
            "irrappl",
            "settlementseqnum",
            "exponentialflag",
            "compsch"
        })
        public static class COMPDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "COMPTYPE")
            protected String comptype;
            @XmlElement(name = "COMPCCY")
            protected String compccy;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "MAINCOMPFLAG")
            protected String maincompflag;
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
            @XmlElement(name = "SVCACC")
            protected String svcacc;
            @XmlElement(name = "SVCACCBRN")
            protected String svcaccbrn;
            @XmlElement(name = "EXTACNOCR")
            protected String extacnocr;
            @XmlElement(name = "EXTACNMCR")
            protected String extacnmcr;
            @XmlElement(name = "CLGBKCR")
            protected String clgbkcr;
            @XmlElement(name = "CLGBRNCR")
            protected String clgbrncr;
            @XmlElement(name = "PCCATCR")
            protected String pccatcr;
            @XmlElement(name = "EXTACNODR")
            protected String extacnodr;
            @XmlElement(name = "EXTACNMDR")
            protected String extacnmdr;
            @XmlElement(name = "CLGBKDR")
            protected String clgbkdr;
            @XmlElement(name = "CLGBRNDR")
            protected String clgbrndr;
            @XmlElement(name = "PCCATDR")
            protected String pccatdr;
            @XmlElement(name = "CARDNO")
            protected String cardno;
            @XmlElement(name = "INSTNOCR")
            protected String instnocr;
            @XmlElement(name = "ROUTINGCR")
            protected String routingcr;
            @XmlElement(name = "ENDPTCR")
            protected String endptcr;
            @XmlElement(name = "CLGPRODCR")
            protected String clgprodcr;
            @XmlElement(name = "SECTORCR")
            protected String sectorcr;
            @XmlElement(name = "UPSOURCERCR")
            protected String upsourcercr;
            @XmlElement(name = "INSTNODR")
            protected String instnodr;
            @XmlElement(name = "ROUTINGDR")
            protected String routingdr;
            @XmlElement(name = "ENDPTDR")
            protected String endptdr;
            @XmlElement(name = "CLGPRODDR")
            protected String clgproddr;
            @XmlElement(name = "SECTORDR")
            protected String sectordr;
            @XmlElement(name = "UPSOURCEDR")
            protected String upsourcedr;
            @XmlElement(name = "GIROSERDR")
            protected String giroserdr;
            @XmlElement(name = "GIROMDDR")
            protected String giromddr;
            @XmlElement(name = "GIRONUMDR")
            protected String gironumdr;
            @XmlElement(name = "PAYERBKDR")
            protected String payerbkdr;
            @XmlElement(name = "PAYERBRNDR")
            protected String payerbrndr;
            @XmlElement(name = "PAYERACNODR")
            protected String payeracnodr;
            @XmlElement(name = "PAYERADD1DR")
            protected String payeradd1DR;
            @XmlElement(name = "PAYERADD2DR")
            protected String payeradd2DR;
            @XmlElement(name = "PAYERADD3DR")
            protected String payeradd3DR;
            @XmlElement(name = "PAYERADD4DR")
            protected String payeradd4DR;
            @XmlElement(name = "GIROSERCR")
            protected String girosercr;
            @XmlElement(name = "GIROMDCR")
            protected String giromdcr;
            @XmlElement(name = "GIRONUMCR")
            protected String gironumcr;
            @XmlElement(name = "PAYERBKCR")
            protected String payerbkcr;
            @XmlElement(name = "PAYERBRNCR")
            protected String payerbrncr;
            @XmlElement(name = "PAYERACNOCR")
            protected String payeracnocr;
            @XmlElement(name = "PAYERADD1CR")
            protected String payeradd1CR;
            @XmlElement(name = "PAYERADD2CR")
            protected String payeradd2CR;
            @XmlElement(name = "PAYERADD3CR")
            protected String payeradd3CR;
            @XmlElement(name = "PAYERADD4CR")
            protected String payeradd4CR;
            @XmlElement(name = "FUNDINT")
            protected String fundint;
            @XmlElement(name = "FUNDROLL")
            protected String fundroll;
            @XmlElement(name = "VERIFYFUNDS")
            protected String verifyfunds;
            @XmlElement(name = "IRRAPPL")
            protected String irrappl;
            @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
            protected BigInteger settlementseqnum;
            @XmlElement(name = "EXPONENTIAL_FLAG")
            protected String exponentialflag;
            @XmlElement(name = "COMPSCH")
            protected SaveRenogFS.LOANDET.COMPDET.COMPSCH compsch;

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
             * Gets the value of the svcacc property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSVCACC() {
                return svcacc;
            }

            /**
             * Sets the value of the svcacc property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSVCACC(String value) {
                this.svcacc = value;
            }

            /**
             * Gets the value of the svcaccbrn property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSVCACCBRN() {
                return svcaccbrn;
            }

            /**
             * Sets the value of the svcaccbrn property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSVCACCBRN(String value) {
                this.svcaccbrn = value;
            }

            /**
             * Gets the value of the extacnocr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTACNOCR() {
                return extacnocr;
            }

            /**
             * Sets the value of the extacnocr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTACNOCR(String value) {
                this.extacnocr = value;
            }

            /**
             * Gets the value of the extacnmcr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTACNMCR() {
                return extacnmcr;
            }

            /**
             * Sets the value of the extacnmcr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTACNMCR(String value) {
                this.extacnmcr = value;
            }

            /**
             * Gets the value of the clgbkcr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLGBKCR() {
                return clgbkcr;
            }

            /**
             * Sets the value of the clgbkcr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLGBKCR(String value) {
                this.clgbkcr = value;
            }

            /**
             * Gets the value of the clgbrncr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLGBRNCR() {
                return clgbrncr;
            }

            /**
             * Sets the value of the clgbrncr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLGBRNCR(String value) {
                this.clgbrncr = value;
            }

            /**
             * Gets the value of the pccatcr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPCCATCR() {
                return pccatcr;
            }

            /**
             * Sets the value of the pccatcr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPCCATCR(String value) {
                this.pccatcr = value;
            }

            /**
             * Gets the value of the extacnodr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTACNODR() {
                return extacnodr;
            }

            /**
             * Sets the value of the extacnodr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTACNODR(String value) {
                this.extacnodr = value;
            }

            /**
             * Gets the value of the extacnmdr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTACNMDR() {
                return extacnmdr;
            }

            /**
             * Sets the value of the extacnmdr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTACNMDR(String value) {
                this.extacnmdr = value;
            }

            /**
             * Gets the value of the clgbkdr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLGBKDR() {
                return clgbkdr;
            }

            /**
             * Sets the value of the clgbkdr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLGBKDR(String value) {
                this.clgbkdr = value;
            }

            /**
             * Gets the value of the clgbrndr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLGBRNDR() {
                return clgbrndr;
            }

            /**
             * Sets the value of the clgbrndr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLGBRNDR(String value) {
                this.clgbrndr = value;
            }

            /**
             * Gets the value of the pccatdr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPCCATDR() {
                return pccatdr;
            }

            /**
             * Sets the value of the pccatdr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPCCATDR(String value) {
                this.pccatdr = value;
            }

            /**
             * Gets the value of the cardno property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCARDNO() {
                return cardno;
            }

            /**
             * Sets the value of the cardno property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCARDNO(String value) {
                this.cardno = value;
            }

            /**
             * Gets the value of the instnocr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTNOCR() {
                return instnocr;
            }

            /**
             * Sets the value of the instnocr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTNOCR(String value) {
                this.instnocr = value;
            }

            /**
             * Gets the value of the routingcr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getROUTINGCR() {
                return routingcr;
            }

            /**
             * Sets the value of the routingcr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setROUTINGCR(String value) {
                this.routingcr = value;
            }

            /**
             * Gets the value of the endptcr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getENDPTCR() {
                return endptcr;
            }

            /**
             * Sets the value of the endptcr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setENDPTCR(String value) {
                this.endptcr = value;
            }

            /**
             * Gets the value of the clgprodcr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLGPRODCR() {
                return clgprodcr;
            }

            /**
             * Sets the value of the clgprodcr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLGPRODCR(String value) {
                this.clgprodcr = value;
            }

            /**
             * Gets the value of the sectorcr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSECTORCR() {
                return sectorcr;
            }

            /**
             * Sets the value of the sectorcr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSECTORCR(String value) {
                this.sectorcr = value;
            }

            /**
             * Gets the value of the upsourcercr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUPSOURCERCR() {
                return upsourcercr;
            }

            /**
             * Sets the value of the upsourcercr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUPSOURCERCR(String value) {
                this.upsourcercr = value;
            }

            /**
             * Gets the value of the instnodr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTNODR() {
                return instnodr;
            }

            /**
             * Sets the value of the instnodr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTNODR(String value) {
                this.instnodr = value;
            }

            /**
             * Gets the value of the routingdr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getROUTINGDR() {
                return routingdr;
            }

            /**
             * Sets the value of the routingdr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setROUTINGDR(String value) {
                this.routingdr = value;
            }

            /**
             * Gets the value of the endptdr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getENDPTDR() {
                return endptdr;
            }

            /**
             * Sets the value of the endptdr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setENDPTDR(String value) {
                this.endptdr = value;
            }

            /**
             * Gets the value of the clgproddr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLGPRODDR() {
                return clgproddr;
            }

            /**
             * Sets the value of the clgproddr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLGPRODDR(String value) {
                this.clgproddr = value;
            }

            /**
             * Gets the value of the sectordr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSECTORDR() {
                return sectordr;
            }

            /**
             * Sets the value of the sectordr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSECTORDR(String value) {
                this.sectordr = value;
            }

            /**
             * Gets the value of the upsourcedr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUPSOURCEDR() {
                return upsourcedr;
            }

            /**
             * Sets the value of the upsourcedr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUPSOURCEDR(String value) {
                this.upsourcedr = value;
            }

            /**
             * Gets the value of the giroserdr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIROSERDR() {
                return giroserdr;
            }

            /**
             * Sets the value of the giroserdr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIROSERDR(String value) {
                this.giroserdr = value;
            }

            /**
             * Gets the value of the giromddr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIROMDDR() {
                return giromddr;
            }

            /**
             * Sets the value of the giromddr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIROMDDR(String value) {
                this.giromddr = value;
            }

            /**
             * Gets the value of the gironumdr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIRONUMDR() {
                return gironumdr;
            }

            /**
             * Sets the value of the gironumdr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIRONUMDR(String value) {
                this.gironumdr = value;
            }

            /**
             * Gets the value of the payerbkdr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERBKDR() {
                return payerbkdr;
            }

            /**
             * Sets the value of the payerbkdr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERBKDR(String value) {
                this.payerbkdr = value;
            }

            /**
             * Gets the value of the payerbrndr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERBRNDR() {
                return payerbrndr;
            }

            /**
             * Sets the value of the payerbrndr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERBRNDR(String value) {
                this.payerbrndr = value;
            }

            /**
             * Gets the value of the payeracnodr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERACNODR() {
                return payeracnodr;
            }

            /**
             * Sets the value of the payeracnodr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERACNODR(String value) {
                this.payeracnodr = value;
            }

            /**
             * Gets the value of the payeradd1DR property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD1DR() {
                return payeradd1DR;
            }

            /**
             * Sets the value of the payeradd1DR property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD1DR(String value) {
                this.payeradd1DR = value;
            }

            /**
             * Gets the value of the payeradd2DR property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD2DR() {
                return payeradd2DR;
            }

            /**
             * Sets the value of the payeradd2DR property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD2DR(String value) {
                this.payeradd2DR = value;
            }

            /**
             * Gets the value of the payeradd3DR property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD3DR() {
                return payeradd3DR;
            }

            /**
             * Sets the value of the payeradd3DR property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD3DR(String value) {
                this.payeradd3DR = value;
            }

            /**
             * Gets the value of the payeradd4DR property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD4DR() {
                return payeradd4DR;
            }

            /**
             * Sets the value of the payeradd4DR property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD4DR(String value) {
                this.payeradd4DR = value;
            }

            /**
             * Gets the value of the girosercr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIROSERCR() {
                return girosercr;
            }

            /**
             * Sets the value of the girosercr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIROSERCR(String value) {
                this.girosercr = value;
            }

            /**
             * Gets the value of the giromdcr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIROMDCR() {
                return giromdcr;
            }

            /**
             * Sets the value of the giromdcr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIROMDCR(String value) {
                this.giromdcr = value;
            }

            /**
             * Gets the value of the gironumcr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIRONUMCR() {
                return gironumcr;
            }

            /**
             * Sets the value of the gironumcr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIRONUMCR(String value) {
                this.gironumcr = value;
            }

            /**
             * Gets the value of the payerbkcr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERBKCR() {
                return payerbkcr;
            }

            /**
             * Sets the value of the payerbkcr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERBKCR(String value) {
                this.payerbkcr = value;
            }

            /**
             * Gets the value of the payerbrncr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERBRNCR() {
                return payerbrncr;
            }

            /**
             * Sets the value of the payerbrncr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERBRNCR(String value) {
                this.payerbrncr = value;
            }

            /**
             * Gets the value of the payeracnocr property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERACNOCR() {
                return payeracnocr;
            }

            /**
             * Sets the value of the payeracnocr property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERACNOCR(String value) {
                this.payeracnocr = value;
            }

            /**
             * Gets the value of the payeradd1CR property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD1CR() {
                return payeradd1CR;
            }

            /**
             * Sets the value of the payeradd1CR property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD1CR(String value) {
                this.payeradd1CR = value;
            }

            /**
             * Gets the value of the payeradd2CR property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD2CR() {
                return payeradd2CR;
            }

            /**
             * Sets the value of the payeradd2CR property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD2CR(String value) {
                this.payeradd2CR = value;
            }

            /**
             * Gets the value of the payeradd3CR property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD3CR() {
                return payeradd3CR;
            }

            /**
             * Sets the value of the payeradd3CR property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD3CR(String value) {
                this.payeradd3CR = value;
            }

            /**
             * Gets the value of the payeradd4CR property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD4CR() {
                return payeradd4CR;
            }

            /**
             * Sets the value of the payeradd4CR property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD4CR(String value) {
                this.payeradd4CR = value;
            }

            /**
             * Gets the value of the fundint property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFUNDINT() {
                return fundint;
            }

            /**
             * Sets the value of the fundint property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFUNDINT(String value) {
                this.fundint = value;
            }

            /**
             * Gets the value of the fundroll property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFUNDROLL() {
                return fundroll;
            }

            /**
             * Sets the value of the fundroll property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFUNDROLL(String value) {
                this.fundroll = value;
            }

            /**
             * Gets the value of the verifyfunds property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVERIFYFUNDS() {
                return verifyfunds;
            }

            /**
             * Sets the value of the verifyfunds property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVERIFYFUNDS(String value) {
                this.verifyfunds = value;
            }

            /**
             * Gets the value of the irrappl property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getIRRAPPL() {
                return irrappl;
            }

            /**
             * Sets the value of the irrappl property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setIRRAPPL(String value) {
                this.irrappl = value;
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
             * Gets the value of the compsch property.
             * 
             * @return
             *     possible object is
             *     {@link SaveRenogFS.LOANDET.COMPDET.COMPSCH }
             *     
             */
            public SaveRenogFS.LOANDET.COMPDET.COMPSCH getCOMPSCH() {
                return compsch;
            }

            /**
             * Sets the value of the compsch property.
             * 
             * @param value
             *     allowed object is
             *     {@link SaveRenogFS.LOANDET.COMPDET.COMPSCH }
             *     
             */
            public void setCOMPSCH(SaveRenogFS.LOANDET.COMPDET.COMPSCH value) {
                this.compsch = value;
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
             *         &lt;element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
             *         &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
             *         &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="DUEDTON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
                "firstdue",
                "noofsch",
                "freq",
                "unit",
                "enddt",
                "amount",
                "capitalized",
                "waiverflag",
                "schstdt",
                "duedton"
            })
            public static class COMPSCH {

                @XmlElement(name = "SCHTYPE")
                protected String schtype;
                @XmlElement(name = "SCHFLAG")
                protected String schflag;
                @XmlElement(name = "FORMULA")
                protected String formula;
                @XmlElement(name = "FIRSTDUE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar firstdue;
                @XmlElement(name = "NOOFSCH")
                protected BigInteger noofsch;
                @XmlElement(name = "FREQ")
                protected BigInteger freq;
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
                @XmlElement(name = "DUEDTON")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar duedton;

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
                 * Gets the value of the firstdue property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getFIRSTDUE() {
                    return firstdue;
                }

                /**
                 * Sets the value of the firstdue property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setFIRSTDUE(XMLGregorianCalendar value) {
                    this.firstdue = value;
                }

                /**
                 * Gets the value of the noofsch property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigInteger }
                 *     
                 */
                public BigInteger getNOOFSCH() {
                    return noofsch;
                }

                /**
                 * Sets the value of the noofsch property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigInteger }
                 *     
                 */
                public void setNOOFSCH(BigInteger value) {
                    this.noofsch = value;
                }

                /**
                 * Gets the value of the freq property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigInteger }
                 *     
                 */
                public BigInteger getFREQ() {
                    return freq;
                }

                /**
                 * Sets the value of the freq property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigInteger }
                 *     
                 */
                public void setFREQ(BigInteger value) {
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

                /**
                 * Gets the value of the duedton property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getDUEDTON() {
                    return duedton;
                }

                /**
                 * Sets the value of the duedton property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setDUEDTON(XMLGregorianCalendar value) {
                    this.duedton = value;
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
            "remark10"
        })
        public static class EVENTREMK {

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
            "period"
        })
        public static class HOLIDAYPRD {

            @XmlElement(name = "PERIOD")
            protected String period;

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
         *         &lt;element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "linkageseqno",
            "linktype",
            "linkagebranch",
            "linkrefno",
            "linkamt",
            "custid",
            "secportion"
        })
        public static class LINKAGES {

            @XmlElement(name = "LINKAGE_SEQ_NO")
            protected String linkageseqno;
            @XmlElement(name = "LINKTYPE")
            protected String linktype;
            @XmlElement(name = "LINKAGE_BRANCH")
            protected String linkagebranch;
            @XmlElement(name = "LINKREFNO")
            protected String linkrefno;
            @XmlElement(name = "LINKAMT")
            protected BigDecimal linkamt;
            @XmlElement(name = "CUSTID")
            protected String custid;
            @XmlElement(name = "SECPORTION")
            protected BigDecimal secportion;

            /**
             * Gets the value of the linkageseqno property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLINKAGESEQNO() {
                return linkageseqno;
            }

            /**
             * Sets the value of the linkageseqno property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLINKAGESEQNO(String value) {
                this.linkageseqno = value;
            }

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
             * Gets the value of the linkagebranch property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLINKAGEBRANCH() {
                return linkagebranch;
            }

            /**
             * Sets the value of the linkagebranch property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLINKAGEBRANCH(String value) {
                this.linkagebranch = value;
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
             * Gets the value of the secportion property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSECPORTION() {
                return secportion;
            }

            /**
             * Sets the value of the secportion property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSECPORTION(BigDecimal value) {
                this.secportion = value;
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
         *         &lt;element name="RATEFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="POOLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PRCFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="REFRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="REFRTTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CALCMETHO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="REFSPREAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SERIALNO" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
         *         &lt;element name="MISGROUP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="MISGRTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="MISGRCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
         *         &lt;element name="UNITTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
         *         &lt;element name="COSTCODE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COSTCODE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COSTCODE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COSTCODE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COSTCODE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "rateflag",
            "poolcode",
            "prcflag",
            "refrate",
            "refrtty",
            "calcmetho",
            "ccy",
            "refrtcd",
            "refspread",
            "relacc",
            "relref",
            "serialno",
            "misgroup",
            "misgrtxn",
            "mishead",
            "misgrcomp",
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
            "unittype",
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
            "costcode1",
            "costcode2",
            "costcode3",
            "costcode4",
            "costcode5",
            "customer",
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

            @XmlElement(name = "RATEFLAG")
            protected String rateflag;
            @XmlElement(name = "POOLCODE")
            protected String poolcode;
            @XmlElement(name = "PRCFLAG")
            protected String prcflag;
            @XmlElement(name = "REFRATE")
            protected BigDecimal refrate;
            @XmlElement(name = "REFRTTY")
            protected String refrtty;
            @XmlElement(name = "CALCMETHO")
            protected String calcmetho;
            @XmlElement(name = "CCY")
            protected String ccy;
            @XmlElement(name = "REFRTCD")
            protected String refrtcd;
            @XmlElement(name = "REFSPREAD")
            protected String refspread;
            @XmlElement(name = "RELACC")
            protected String relacc;
            @XmlElement(name = "RELREF")
            protected String relref;
            @XmlElement(name = "SERIALNO")
            protected BigInteger serialno;
            @XmlElement(name = "MISGROUP")
            protected String misgroup;
            @XmlElement(name = "MISGRTXN")
            protected String misgrtxn;
            @XmlElement(name = "MISHEAD")
            protected String mishead;
            @XmlElement(name = "MISGRCOMP")
            protected String misgrcomp;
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
            @XmlElement(name = "UNITTYPE")
            protected String unittype;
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
            @XmlElement(name = "COSTCODE1")
            protected String costcode1;
            @XmlElement(name = "COSTCODE2")
            protected String costcode2;
            @XmlElement(name = "COSTCODE3")
            protected String costcode3;
            @XmlElement(name = "COSTCODE4")
            protected String costcode4;
            @XmlElement(name = "COSTCODE5")
            protected String costcode5;
            @XmlElement(name = "CUSTOMER")
            protected String customer;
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
             * Gets the value of the rateflag property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATEFLAG() {
                return rateflag;
            }

            /**
             * Sets the value of the rateflag property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATEFLAG(String value) {
                this.rateflag = value;
            }

            /**
             * Gets the value of the poolcode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPOOLCODE() {
                return poolcode;
            }

            /**
             * Sets the value of the poolcode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPOOLCODE(String value) {
                this.poolcode = value;
            }

            /**
             * Gets the value of the prcflag property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRCFLAG() {
                return prcflag;
            }

            /**
             * Sets the value of the prcflag property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRCFLAG(String value) {
                this.prcflag = value;
            }

            /**
             * Gets the value of the refrate property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getREFRATE() {
                return refrate;
            }

            /**
             * Sets the value of the refrate property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setREFRATE(BigDecimal value) {
                this.refrate = value;
            }

            /**
             * Gets the value of the refrtty property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREFRTTY() {
                return refrtty;
            }

            /**
             * Sets the value of the refrtty property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREFRTTY(String value) {
                this.refrtty = value;
            }

            /**
             * Gets the value of the calcmetho property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCALCMETHO() {
                return calcmetho;
            }

            /**
             * Sets the value of the calcmetho property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCALCMETHO(String value) {
                this.calcmetho = value;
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
             * Gets the value of the refspread property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREFSPREAD() {
                return refspread;
            }

            /**
             * Sets the value of the refspread property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREFSPREAD(String value) {
                this.refspread = value;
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
             * Gets the value of the serialno property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getSERIALNO() {
                return serialno;
            }

            /**
             * Sets the value of the serialno property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setSERIALNO(BigInteger value) {
                this.serialno = value;
            }

            /**
             * Gets the value of the misgroup property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMISGROUP() {
                return misgroup;
            }

            /**
             * Sets the value of the misgroup property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMISGROUP(String value) {
                this.misgroup = value;
            }

            /**
             * Gets the value of the misgrtxn property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMISGRTXN() {
                return misgrtxn;
            }

            /**
             * Sets the value of the misgrtxn property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMISGRTXN(String value) {
                this.misgrtxn = value;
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
             * Gets the value of the misgrcomp property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMISGRCOMP() {
                return misgrcomp;
            }

            /**
             * Sets the value of the misgrcomp property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMISGRCOMP(String value) {
                this.misgrcomp = value;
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
             * Gets the value of the unittype property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUNITTYPE() {
                return unittype;
            }

            /**
             * Sets the value of the unittype property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUNITTYPE(String value) {
                this.unittype = value;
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
             * Gets the value of the costcode1 property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOSTCODE1() {
                return costcode1;
            }

            /**
             * Sets the value of the costcode1 property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOSTCODE1(String value) {
                this.costcode1 = value;
            }

            /**
             * Gets the value of the costcode2 property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOSTCODE2() {
                return costcode2;
            }

            /**
             * Sets the value of the costcode2 property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOSTCODE2(String value) {
                this.costcode2 = value;
            }

            /**
             * Gets the value of the costcode3 property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOSTCODE3() {
                return costcode3;
            }

            /**
             * Sets the value of the costcode3 property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOSTCODE3(String value) {
                this.costcode3 = value;
            }

            /**
             * Gets the value of the costcode4 property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOSTCODE4() {
                return costcode4;
            }

            /**
             * Sets the value of the costcode4 property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOSTCODE4(String value) {
                this.costcode4 = value;
            }

            /**
             * Gets the value of the costcode5 property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOSTCODE5() {
                return costcode5;
            }

            /**
             * Sets the value of the costcode5 property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOSTCODE5(String value) {
                this.costcode5 = value;
            }

            /**
             * Gets the value of the customer property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCUSTOMER() {
                return customer;
            }

            /**
             * Sets the value of the customer property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCUSTOMER(String value) {
                this.customer = value;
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
         *         &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
            "effdate"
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
            @XmlElement(name = "EFFDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar effdate;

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
             * Gets the value of the effdate property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getEFFDATE() {
                return effdate;
            }

            /**
             * Sets the value of the effdate property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setEFFDATE(XMLGregorianCalendar value) {
                this.effdate = value;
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
         *         &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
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
            protected BigInteger priority;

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
             *     {@link BigInteger }
             *     
             */
            public BigInteger getPRIORITY() {
                return priority;
            }

            /**
             * Sets the value of the priority property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setPRIORITY(BigInteger value) {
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
         *         &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="UDEVALS" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
         *                   &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            protected List<SaveRenogFS.LOANDET.UDEDET.UDEVALS> udevals;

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
             * {@link SaveRenogFS.LOANDET.UDEDET.UDEVALS }
             * 
             * 
             */
            public List<SaveRenogFS.LOANDET.UDEDET.UDEVALS> getUDEVALS() {
                if (udevals == null) {
                    udevals = new ArrayList<SaveRenogFS.LOANDET.UDEDET.UDEVALS>();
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
             *         &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
             *         &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
                "udeval",
                "udeid",
                "resolval",
                "ratecd",
                "tdbranch",
                "codeuse",
                "ratetyp",
                "ratebasis"
            })
            public static class UDEVALS {

                @XmlElement(name = "UDEVAL")
                protected BigInteger udeval;
                @XmlElement(name = "UDEID")
                protected String udeid;
                @XmlElement(name = "RESOLVAL")
                protected BigDecimal resolval;
                @XmlElement(name = "RATECD")
                protected String ratecd;
                @XmlElement(name = "TD_BRANCH")
                protected String tdbranch;
                @XmlElement(name = "CODEUSE")
                protected String codeuse;
                @XmlElement(name = "RATETYP")
                protected String ratetyp;
                @XmlElement(name = "RATE_BASIS")
                protected String ratebasis;

                /**
                 * Gets the value of the udeval property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigInteger }
                 *     
                 */
                public BigInteger getUDEVAL() {
                    return udeval;
                }

                /**
                 * Sets the value of the udeval property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigInteger }
                 *     
                 */
                public void setUDEVAL(BigInteger value) {
                    this.udeval = value;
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
     *         &lt;element name="LIQDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ROLLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="WAIVEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "liqdamt",
        "rollamt",
        "waiveamt"
    })
    public static class ROLLCOMPONENT {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "LIQDAMT")
        protected BigDecimal liqdamt;
        @XmlElement(name = "ROLLAMT")
        protected BigDecimal rollamt;
        @XmlElement(name = "WAIVEAMT")
        protected BigDecimal waiveamt;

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
         * Gets the value of the liqdamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIQDAMT() {
            return liqdamt;
        }

        /**
         * Sets the value of the liqdamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIQDAMT(BigDecimal value) {
            this.liqdamt = value;
        }

        /**
         * Gets the value of the rollamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getROLLAMT() {
            return rollamt;
        }

        /**
         * Sets the value of the rollamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setROLLAMT(BigDecimal value) {
            this.rollamt = value;
        }

        /**
         * Gets the value of the waiveamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getWAIVEAMT() {
            return waiveamt;
        }

        /**
         * Sets the value of the waiveamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setWAIVEAMT(BigDecimal value) {
            this.waiveamt = value;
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
     *         &lt;element name="UDENM" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *         &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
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
        "udenm",
        "udeval",
        "effdt"
    })
    public static class ROLLPENALRATE {

        @XmlElement(name = "UDENM", required = true)
        protected String udenm;
        @XmlElement(name = "UDEVAL")
        protected BigInteger udeval;
        @XmlElement(name = "EFFDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;

        /**
         * Gets the value of the udenm property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDENM() {
            return udenm;
        }

        /**
         * Sets the value of the udenm property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDENM(String value) {
            this.udenm = value;
        }

        /**
         * Gets the value of the udeval property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getUDEVAL() {
            return udeval;
        }

        /**
         * Sets the value of the udeval property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setUDEVAL(BigInteger value) {
            this.udeval = value;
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
     *         &lt;element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
     *         &lt;element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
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

        @XmlElement(name = "PERIOD_ST_DT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar periodstdt;
        @XmlElement(name = "PERIOD_END_DT", required = true)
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

}
