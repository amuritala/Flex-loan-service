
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
 * <p>Java class for SaveRenogFSResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SaveRenogFSResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="EXECDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *         &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *         &lt;element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="RNOG_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="TOTAMTTOBEPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="TOTAMTTOBEPAID_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="ROLLCOMPDET" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMTOUT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="LIQDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ROLLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="WAIVEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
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
 *         &lt;element name="DRROLLSETT" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRCRSTTL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                   &lt;element name="ROLLCOMPPMNTDET" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                             &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                             &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *         &lt;element name="CRROLLSETT" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRCRSTTL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                   &lt;element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                   &lt;element name="ROLLCOMPPMNTDET" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                             &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *                             &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *         &lt;element name="ROLLLOANDET" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="SCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="NO_OF_INST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FREQ_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FIRST_INS_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CONTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *                   &lt;element name="PAYER_BANK_CODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_BRANCH_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS1_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS2_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS3_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYER_ADDRESS4_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *                   &lt;element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="L_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="L_NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="L_VALDAT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="L_MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="L_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="L_CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="L_CUSTNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AUTH_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
 *                   &lt;element name="PROVISIONING_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RATE_CHG_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LEAD_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LC_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PURCHASE_ORD_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                   &lt;element name="SANCTION_CHECK_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LAST_SANCTION_CHECK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="PROMOTIONS" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="OTHAPPLCNT" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
 *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="UDEVALS" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
 *                   &lt;element name="HOLIDAYPRD" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="ROLLCOMP" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="CHECKLIST" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CHECKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="REMARK" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
 *                   &lt;element name="COMPDET" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *                             &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                             &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPSCH" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="PMNT_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="PAYMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="BEN_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="BEN_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPOUND_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPOUND_MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPOUND_YEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="DAYS_MTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="DAYS_YEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
 *                                         &lt;complexType&gt;
 *                                           &lt;complexContent&gt;
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                               &lt;sequence&gt;
 *                                                 &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                                 &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                                 &lt;element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                                 &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                               &lt;/sequence&gt;
 *                                             &lt;/restriction&gt;
 *                                           &lt;/complexContent&gt;
 *                                         &lt;/complexType&gt;
 *                                       &lt;/element&gt;
 *                                       &lt;element name="REVNSCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
 *                                         &lt;complexType&gt;
 *                                           &lt;complexContent&gt;
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                               &lt;sequence&gt;
 *                                                 &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                                 &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                                 &lt;element name="APPLIED_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                                 &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                               &lt;/sequence&gt;
 *                                             &lt;/restriction&gt;
 *                                           &lt;/complexContent&gt;
 *                                         &lt;/complexType&gt;
 *                                       &lt;/element&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
 *                             &lt;element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                     &lt;/sequence&gt;
 *                                   &lt;/restriction&gt;
 *                                 &lt;/complexContent&gt;
 *                               &lt;/complexType&gt;
 *                             &lt;/element&gt;
 *                             &lt;element name="SCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
 *                   &lt;element name="CHARGEDET" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *                             &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *                             &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CHARGESCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                                       &lt;element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
 *                   &lt;element name="LINKAGES" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMT_BLOCK_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *                   &lt;element name="EVENTADVICES" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FORMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="GENERATION_TIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="ADVSUPPRESS" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="MIS-MASTER" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="MISDETAILS" maxOccurs="unbounded" minOccurs="0"&gt;
 *                               &lt;complexType&gt;
 *                                 &lt;complexContent&gt;
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                                     &lt;sequence&gt;
 *                                       &lt;element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REFXRT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COSTCOD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COSTCOD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COSTCOD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COSTCOD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COSTCOD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="LINKGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="FUNDMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="COMPMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                                       &lt;element name="TXNMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *         &lt;element name="ROLLPENALRATE" maxOccurs="unbounded" minOccurs="0"&gt;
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
 *         &lt;element name="UDERTPLAN" maxOccurs="unbounded" minOccurs="0"&gt;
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
@XmlType(name = "SaveRenogFSResponse", propOrder = {
    "xref",
    "accno",
    "brn",
    "execdt",
    "valdt",
    "prd",
    "ccy",
    "esn",
    "rnogno",
    "custid",
    "isavail",
    "totamttobepaid",
    "totamttobepaidlcy",
    "rollcompdet",
    "liquidationorder",
    "drrollsett",
    "crrollsett",
    "rollloandet",
    "accountemichg",
    "rollpenalrate",
    "udertplan"
})
public class SaveRenogFSResponse {

    @XmlElement(name = "XREF")
    protected String xref;
    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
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
    @XmlElement(name = "RNOG_NO")
    protected BigDecimal rnogno;
    @XmlElement(name = "CUSTID")
    protected String custid;
    @XmlElement(name = "ISAVAIL")
    protected String isavail;
    @XmlElement(name = "TOTAMTTOBEPAID")
    protected BigDecimal totamttobepaid;
    @XmlElement(name = "TOTAMTTOBEPAID_LCY")
    protected BigDecimal totamttobepaidlcy;
    @XmlElement(name = "ROLLCOMPDET")
    protected List<SaveRenogFSResponse.ROLLCOMPDET> rollcompdet;
    @XmlElement(name = "LIQUIDATIONORDER")
    protected List<SaveRenogFSResponse.LIQUIDATIONORDER> liquidationorder;
    @XmlElement(name = "DRROLLSETT")
    protected List<SaveRenogFSResponse.DRROLLSETT> drrollsett;
    @XmlElement(name = "CRROLLSETT")
    protected List<SaveRenogFSResponse.CRROLLSETT> crrollsett;
    @XmlElement(name = "ROLLLOANDET")
    protected List<SaveRenogFSResponse.ROLLLOANDET> rollloandet;
    @XmlElement(name = "ACCOUNT-EMI-CHG")
    protected SaveRenogFSResponse.ACCOUNTEMICHG accountemichg;
    @XmlElement(name = "ROLLPENALRATE")
    protected List<SaveRenogFSResponse.ROLLPENALRATE> rollpenalrate;
    @XmlElement(name = "UDERTPLAN")
    protected List<SaveRenogFSResponse.UDERTPLAN> udertplan;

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
     * Gets the value of the rnogno property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRNOGNO() {
        return rnogno;
    }

    /**
     * Sets the value of the rnogno property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRNOGNO(BigDecimal value) {
        this.rnogno = value;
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
     * Gets the value of the totamttobepaid property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTAMTTOBEPAID() {
        return totamttobepaid;
    }

    /**
     * Sets the value of the totamttobepaid property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTAMTTOBEPAID(BigDecimal value) {
        this.totamttobepaid = value;
    }

    /**
     * Gets the value of the totamttobepaidlcy property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTAMTTOBEPAIDLCY() {
        return totamttobepaidlcy;
    }

    /**
     * Sets the value of the totamttobepaidlcy property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTAMTTOBEPAIDLCY(BigDecimal value) {
        this.totamttobepaidlcy = value;
    }

    /**
     * Gets the value of the rollcompdet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the rollcompdet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getROLLCOMPDET().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveRenogFSResponse.ROLLCOMPDET }
     * 
     * 
     */
    public List<SaveRenogFSResponse.ROLLCOMPDET> getROLLCOMPDET() {
        if (rollcompdet == null) {
            rollcompdet = new ArrayList<SaveRenogFSResponse.ROLLCOMPDET>();
        }
        return this.rollcompdet;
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
     * {@link SaveRenogFSResponse.LIQUIDATIONORDER }
     * 
     * 
     */
    public List<SaveRenogFSResponse.LIQUIDATIONORDER> getLIQUIDATIONORDER() {
        if (liquidationorder == null) {
            liquidationorder = new ArrayList<SaveRenogFSResponse.LIQUIDATIONORDER>();
        }
        return this.liquidationorder;
    }

    /**
     * Gets the value of the drrollsett property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the drrollsett property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDRROLLSETT().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveRenogFSResponse.DRROLLSETT }
     * 
     * 
     */
    public List<SaveRenogFSResponse.DRROLLSETT> getDRROLLSETT() {
        if (drrollsett == null) {
            drrollsett = new ArrayList<SaveRenogFSResponse.DRROLLSETT>();
        }
        return this.drrollsett;
    }

    /**
     * Gets the value of the crrollsett property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the crrollsett property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCRROLLSETT().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveRenogFSResponse.CRROLLSETT }
     * 
     * 
     */
    public List<SaveRenogFSResponse.CRROLLSETT> getCRROLLSETT() {
        if (crrollsett == null) {
            crrollsett = new ArrayList<SaveRenogFSResponse.CRROLLSETT>();
        }
        return this.crrollsett;
    }

    /**
     * Gets the value of the rollloandet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the rollloandet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getROLLLOANDET().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveRenogFSResponse.ROLLLOANDET }
     * 
     * 
     */
    public List<SaveRenogFSResponse.ROLLLOANDET> getROLLLOANDET() {
        if (rollloandet == null) {
            rollloandet = new ArrayList<SaveRenogFSResponse.ROLLLOANDET>();
        }
        return this.rollloandet;
    }

    /**
     * Gets the value of the accountemichg property.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFSResponse.ACCOUNTEMICHG }
     *     
     */
    public SaveRenogFSResponse.ACCOUNTEMICHG getACCOUNTEMICHG() {
        return accountemichg;
    }

    /**
     * Sets the value of the accountemichg property.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFSResponse.ACCOUNTEMICHG }
     *     
     */
    public void setACCOUNTEMICHG(SaveRenogFSResponse.ACCOUNTEMICHG value) {
        this.accountemichg = value;
    }

    /**
     * Gets the value of the rollpenalrate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the rollpenalrate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getROLLPENALRATE().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveRenogFSResponse.ROLLPENALRATE }
     * 
     * 
     */
    public List<SaveRenogFSResponse.ROLLPENALRATE> getROLLPENALRATE() {
        if (rollpenalrate == null) {
            rollpenalrate = new ArrayList<SaveRenogFSResponse.ROLLPENALRATE>();
        }
        return this.rollpenalrate;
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
     * {@link SaveRenogFSResponse.UDERTPLAN }
     * 
     * 
     */
    public List<SaveRenogFSResponse.UDERTPLAN> getUDERTPLAN() {
        if (udertplan == null) {
            udertplan = new ArrayList<SaveRenogFSResponse.UDERTPLAN>();
        }
        return this.udertplan;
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
     *         &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRCRSTTL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *         &lt;element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *         &lt;element name="ROLLCOMPPMNTDET" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *                   &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *                   &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "sttlref",
        "drcrsttl",
        "pmntmode",
        "amtsttl",
        "exchrate",
        "amtsttlacy",
        "sttlccy",
        "sttlbrn",
        "sttlacc",
        "sttlprd",
        "instrno",
        "clrhouse",
        "rembank",
        "rembrn",
        "remacc",
        "routing",
        "endpt",
        "cardno",
        "extacno",
        "extacnm",
        "clgbk",
        "clgbrn",
        "sector",
        "upsource",
        "accno",
        "brn",
        "esn",
        "splitseqno",
        "settlementseqnum",
        "rollcomppmntdet"
    })
    public static class CRROLLSETT {

        @XmlElement(name = "STTLREF")
        protected String sttlref;
        @XmlElement(name = "DRCRSTTL")
        protected String drcrsttl;
        @XmlElement(name = "PMNTMODE")
        protected String pmntmode;
        @XmlElement(name = "AMTSTTL")
        protected BigDecimal amtsttl;
        @XmlElement(name = "EXCHRATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "AMTSTTLACY")
        protected BigDecimal amtsttlacy;
        @XmlElement(name = "STTLCCY")
        protected String sttlccy;
        @XmlElement(name = "STTLBRN")
        protected String sttlbrn;
        @XmlElement(name = "STTLACC")
        protected String sttlacc;
        @XmlElement(name = "STTLPRD")
        protected String sttlprd;
        @XmlElement(name = "INSTRNO")
        protected String instrno;
        @XmlElement(name = "CLRHOUSE")
        protected String clrhouse;
        @XmlElement(name = "REMBANK")
        protected String rembank;
        @XmlElement(name = "REMBRN")
        protected String rembrn;
        @XmlElement(name = "REMACC")
        protected String remacc;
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
        @XmlElement(name = "ACCNO", required = true)
        protected String accno;
        @XmlElement(name = "BRN", required = true)
        protected String brn;
        @XmlElement(name = "ESN")
        protected BigInteger esn;
        @XmlElement(name = "SPLIT_SEQ_NO", required = true)
        protected BigInteger splitseqno;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
        protected BigInteger settlementseqnum;
        @XmlElement(name = "ROLLCOMPPMNTDET")
        protected List<SaveRenogFSResponse.CRROLLSETT.ROLLCOMPPMNTDET> rollcomppmntdet;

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
         * Gets the value of the drcrsttl property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRCRSTTL() {
            return drcrsttl;
        }

        /**
         * Sets the value of the drcrsttl property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRCRSTTL(String value) {
            this.drcrsttl = value;
        }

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
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the rollcomppmntdet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getROLLCOMPPMNTDET().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFSResponse.CRROLLSETT.ROLLCOMPPMNTDET }
         * 
         * 
         */
        public List<SaveRenogFSResponse.CRROLLSETT.ROLLCOMPPMNTDET> getROLLCOMPPMNTDET() {
            if (rollcomppmntdet == null) {
                rollcomppmntdet = new ArrayList<SaveRenogFSResponse.CRROLLSETT.ROLLCOMPPMNTDET>();
            }
            return this.rollcomppmntdet;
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
         *         &lt;element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
         *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
         *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
         *         &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "amtsettl",
            "cmpsttlccy",
            "accno",
            "brn",
            "esn",
            "sttlref"
        })
        public static class ROLLCOMPPMNTDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "CMPSTTLCCY")
            protected BigDecimal cmpsttlccy;
            @XmlElement(name = "ACCNO", required = true)
            protected String accno;
            @XmlElement(name = "BRN", required = true)
            protected String brn;
            @XmlElement(name = "ESN")
            protected BigInteger esn;
            @XmlElement(name = "STTLREF")
            protected String sttlref;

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

            /**
             * Gets the value of the cmpsttlccy property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPSTTLCCY() {
                return cmpsttlccy;
            }

            /**
             * Sets the value of the cmpsttlccy property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPSTTLCCY(BigDecimal value) {
                this.cmpsttlccy = value;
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
     *         &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRCRSTTL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *         &lt;element name="ROLLCOMPPMNTDET" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *                   &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
     *                   &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "sttlref",
        "drcrsttl",
        "pmntmode",
        "amtsttl",
        "exchrate",
        "amtsttlacy",
        "sttlccy",
        "sttlbrn",
        "sttlacc",
        "sttlprd",
        "instrno",
        "clrhouse",
        "rembank",
        "rembrn",
        "remacc",
        "routing",
        "endpt",
        "cardno",
        "extacno",
        "extacnm",
        "clgbk",
        "clgbrn",
        "sector",
        "upsource",
        "accno",
        "brn",
        "esn",
        "rollcomppmntdet"
    })
    public static class DRROLLSETT {

        @XmlElement(name = "STTLREF")
        protected String sttlref;
        @XmlElement(name = "DRCRSTTL")
        protected String drcrsttl;
        @XmlElement(name = "PMNTMODE")
        protected String pmntmode;
        @XmlElement(name = "AMTSTTL")
        protected BigDecimal amtsttl;
        @XmlElement(name = "EXCHRATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "AMTSTTLACY")
        protected BigDecimal amtsttlacy;
        @XmlElement(name = "STTLCCY")
        protected String sttlccy;
        @XmlElement(name = "STTLBRN")
        protected String sttlbrn;
        @XmlElement(name = "STTLACC")
        protected String sttlacc;
        @XmlElement(name = "STTLPRD")
        protected String sttlprd;
        @XmlElement(name = "INSTRNO")
        protected String instrno;
        @XmlElement(name = "CLRHOUSE")
        protected String clrhouse;
        @XmlElement(name = "REMBANK")
        protected String rembank;
        @XmlElement(name = "REMBRN")
        protected String rembrn;
        @XmlElement(name = "REMACC")
        protected String remacc;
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
        @XmlElement(name = "ACCNO", required = true)
        protected String accno;
        @XmlElement(name = "BRN", required = true)
        protected String brn;
        @XmlElement(name = "ESN")
        protected BigInteger esn;
        @XmlElement(name = "ROLLCOMPPMNTDET")
        protected List<SaveRenogFSResponse.DRROLLSETT.ROLLCOMPPMNTDET> rollcomppmntdet;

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
         * Gets the value of the drcrsttl property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRCRSTTL() {
            return drcrsttl;
        }

        /**
         * Sets the value of the drcrsttl property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRCRSTTL(String value) {
            this.drcrsttl = value;
        }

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
         * Gets the value of the rollcomppmntdet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the rollcomppmntdet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getROLLCOMPPMNTDET().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFSResponse.DRROLLSETT.ROLLCOMPPMNTDET }
         * 
         * 
         */
        public List<SaveRenogFSResponse.DRROLLSETT.ROLLCOMPPMNTDET> getROLLCOMPPMNTDET() {
            if (rollcomppmntdet == null) {
                rollcomppmntdet = new ArrayList<SaveRenogFSResponse.DRROLLSETT.ROLLCOMPPMNTDET>();
            }
            return this.rollcomppmntdet;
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
         *         &lt;element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
         *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
         *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
         *         &lt;element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "amtsettl",
            "cmpsttlccy",
            "accno",
            "brn",
            "esn",
            "sttlref"
        })
        public static class ROLLCOMPPMNTDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "CMPSTTLCCY")
            protected BigDecimal cmpsttlccy;
            @XmlElement(name = "ACCNO", required = true)
            protected String accno;
            @XmlElement(name = "BRN", required = true)
            protected String brn;
            @XmlElement(name = "ESN")
            protected BigInteger esn;
            @XmlElement(name = "STTLREF")
            protected String sttlref;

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

            /**
             * Gets the value of the cmpsttlccy property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPSTTLCCY() {
                return cmpsttlccy;
            }

            /**
             * Sets the value of the cmpsttlccy property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPSTTLCCY(BigDecimal value) {
                this.cmpsttlccy = value;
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
     *         &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMTOUT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="LIQDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ROLLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="WAIVEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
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
        "amtout",
        "liqdamt",
        "rollamt",
        "waiveamt",
        "accno",
        "brn",
        "esn"
    })
    public static class ROLLCOMPDET {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "AMTOUT")
        protected BigDecimal amtout;
        @XmlElement(name = "LIQDAMT")
        protected BigDecimal liqdamt;
        @XmlElement(name = "ROLLAMT")
        protected BigDecimal rollamt;
        @XmlElement(name = "WAIVEAMT")
        protected BigDecimal waiveamt;
        @XmlElement(name = "ACCNO", required = true)
        protected String accno;
        @XmlElement(name = "BRN", required = true)
        protected String brn;
        @XmlElement(name = "ESN")
        protected BigInteger esn;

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
         * Gets the value of the amtout property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTOUT() {
            return amtout;
        }

        /**
         * Sets the value of the amtout property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTOUT(BigDecimal value) {
            this.amtout = value;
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
     *         &lt;element name="SCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="NO_OF_INST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FREQ_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FIRST_INS_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CONTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="PAYER_BANK_CODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_BRANCH_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS1_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS2_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS3_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYER_ADDRESS4_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="L_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="L_NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="L_VALDAT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="L_MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="L_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="L_CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="L_CUSTNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AUTH_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
     *         &lt;element name="PROVISIONING_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RATE_CHG_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LEAD_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LC_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PURCHASE_ORD_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *         &lt;element name="SANCTION_CHECK_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LAST_SANCTION_CHECK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="PROMOTIONS" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="UDEDET" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="UDEVALS" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
     *         &lt;element name="HOLIDAYPRD" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="ROLLCOMP" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="CHECKLIST" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CHECKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
     *         &lt;element name="COMPDET" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *                   &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *                   &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPSCH" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="PMNT_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="PAYMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="BEN_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="BEN_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COMPOUND_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="COMPOUND_MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="COMPOUND_YEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="DAYS_MTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="DAYS_YEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
     *                               &lt;complexType&gt;
     *                                 &lt;complexContent&gt;
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                                     &lt;sequence&gt;
     *                                       &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                                       &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                                       &lt;element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                                       &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                                     &lt;/sequence&gt;
     *                                   &lt;/restriction&gt;
     *                                 &lt;/complexContent&gt;
     *                               &lt;/complexType&gt;
     *                             &lt;/element&gt;
     *                             &lt;element name="REVNSCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
     *                               &lt;complexType&gt;
     *                                 &lt;complexContent&gt;
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                                     &lt;sequence&gt;
     *                                       &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                                       &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                                       &lt;element name="APPLIED_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                                       &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
     *                   &lt;element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
     *                             &lt;element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
     *         &lt;element name="CHARGEDET" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *                   &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
     *                   &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CHARGESCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                             &lt;element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
     *         &lt;element name="LINKAGES" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMT_BLOCK_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *         &lt;element name="EVENTADVICES" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FORMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="GENERATION_TIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="ADVSUPPRESS" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="MIS-MASTER" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="MISDETAILS" maxOccurs="unbounded" minOccurs="0"&gt;
     *                     &lt;complexType&gt;
     *                       &lt;complexContent&gt;
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                           &lt;sequence&gt;
     *                             &lt;element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                             &lt;element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REFXRT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
     *                             &lt;element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *                             &lt;element name="COSTCOD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COSTCOD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COSTCOD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COSTCOD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COSTCOD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="LINKGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
     *                             &lt;element name="FUNDMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FUNDMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FUNDMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FUNDMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FUNDMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FUNDMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FUNDMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FUNDMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FUNDMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="FUNDMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COMPMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COMPMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COMPMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COMPMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COMPMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COMPMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COMPMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COMPMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COMPMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="COMPMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TXNMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TXNMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TXNMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TXNMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TXNMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TXNMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TXNMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TXNMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TXNMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                             &lt;element name="TXNMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "scode",
        "xref",
        "accno",
        "brn",
        "prd",
        "prdcat",
        "custid",
        "ccy",
        "amount",
        "valdt",
        "bookdt",
        "matdt",
        "noofinst",
        "frequnit",
        "freq",
        "firstinsdate",
        "duedateson",
        "emiamt",
        "altaccno",
        "contstat",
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
        "payerbankcodecr",
        "payerbranchcr",
        "payeraccnocr",
        "payeraddress1CR",
        "payeraddress2CR",
        "payeraddress3CR",
        "payeraddress4CR",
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
        "verno",
        "lamount",
        "lnetamt",
        "lvaldat",
        "lmatdt",
        "lccy",
        "lcustid",
        "lcustnm",
        "makerid",
        "makerstamp",
        "checkerid",
        "checkerstamp",
        "clgbkcr",
        "authstat",
        "esn",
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
        "provisioningmode",
        "ratechgaction",
        "leadid",
        "lcrefno",
        "purchaseordrefno",
        "enddate",
        "settlementseqnum",
        "sanctioncheckstatus",
        "lastsanctioncheckdate",
        "promotions",
        "othapplcnt",
        "udedet",
        "holidayprd",
        "rollcomp",
        "checklist",
        "remark",
        "compdet",
        "chargedet",
        "linkages",
        "udertplan",
        "commpref",
        "property",
        "eventadvices",
        "advsuppress",
        "mismaster",
        "accountholiday"
    })
    public static class ROLLLOANDET {

        @XmlElement(name = "SCODE")
        protected String scode;
        @XmlElement(name = "XREF")
        protected String xref;
        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "PRD")
        protected String prd;
        @XmlElement(name = "PRDCAT")
        protected String prdcat;
        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "VALDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "BOOKDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar bookdt;
        @XmlElement(name = "MATDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar matdt;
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
        @XmlElement(name = "CONTSTAT")
        protected String contstat;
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
        @XmlElement(name = "PAYER_BANK_CODE_CR")
        protected String payerbankcodecr;
        @XmlElement(name = "PAYER_BRANCH_CR")
        protected String payerbranchcr;
        @XmlElement(name = "PAYER_ACC_NO_CR")
        protected String payeraccnocr;
        @XmlElement(name = "PAYER_ADDRESS1_CR")
        protected String payeraddress1CR;
        @XmlElement(name = "PAYER_ADDRESS2_CR")
        protected String payeraddress2CR;
        @XmlElement(name = "PAYER_ADDRESS3_CR")
        protected String payeraddress3CR;
        @XmlElement(name = "PAYER_ADDRESS4_CR")
        protected String payeraddress4CR;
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
        @XmlElement(name = "VERNO")
        protected BigDecimal verno;
        @XmlElement(name = "L_AMOUNT")
        protected BigDecimal lamount;
        @XmlElement(name = "L_NETAMT")
        protected BigDecimal lnetamt;
        @XmlElement(name = "L_VALDAT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lvaldat;
        @XmlElement(name = "L_MATDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lmatdt;
        @XmlElement(name = "L_CCY")
        protected String lccy;
        @XmlElement(name = "L_CUSTID")
        protected String lcustid;
        @XmlElement(name = "L_CUSTNM")
        protected String lcustnm;
        @XmlElement(name = "MAKERID")
        protected String makerid;
        @XmlElement(name = "MAKERSTAMP")
        protected String makerstamp;
        @XmlElement(name = "CHECKERID")
        protected String checkerid;
        @XmlElement(name = "CHECKERSTAMP")
        protected String checkerstamp;
        @XmlElement(name = "CLGBKCR")
        protected String clgbkcr;
        @XmlElement(name = "AUTH_STAT")
        protected String authstat;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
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
        @XmlElement(name = "PROMOTIONS")
        protected List<SaveRenogFSResponse.ROLLLOANDET.PROMOTIONS> promotions;
        @XmlElement(name = "OTHAPPLCNT")
        protected List<SaveRenogFSResponse.ROLLLOANDET.OTHAPPLCNT> othapplcnt;
        @XmlElement(name = "UDEDET")
        protected List<SaveRenogFSResponse.ROLLLOANDET.UDEDET> udedet;
        @XmlElement(name = "HOLIDAYPRD")
        protected List<SaveRenogFSResponse.ROLLLOANDET.HOLIDAYPRD> holidayprd;
        @XmlElement(name = "ROLLCOMP")
        protected List<SaveRenogFSResponse.ROLLLOANDET.ROLLCOMP> rollcomp;
        @XmlElement(name = "CHECKLIST")
        protected List<SaveRenogFSResponse.ROLLLOANDET.CHECKLIST> checklist;
        @XmlElement(name = "REMARK")
        protected List<SaveRenogFSResponse.ROLLLOANDET.REMARK> remark;
        @XmlElement(name = "COMPDET")
        protected List<SaveRenogFSResponse.ROLLLOANDET.COMPDET> compdet;
        @XmlElement(name = "CHARGEDET")
        protected List<SaveRenogFSResponse.ROLLLOANDET.CHARGEDET> chargedet;
        @XmlElement(name = "LINKAGES")
        protected List<SaveRenogFSResponse.ROLLLOANDET.LINKAGES> linkages;
        @XmlElement(name = "UDERTPLAN")
        protected List<SaveRenogFSResponse.ROLLLOANDET.UDERTPLAN> udertplan;
        @XmlElement(name = "COMMPREF")
        protected List<SaveRenogFSResponse.ROLLLOANDET.COMMPREF> commpref;
        @XmlElement(name = "PROPERTY")
        protected List<SaveRenogFSResponse.ROLLLOANDET.PROPERTY> property;
        @XmlElement(name = "EVENTADVICES")
        protected List<SaveRenogFSResponse.ROLLLOANDET.EVENTADVICES> eventadvices;
        @XmlElement(name = "ADVSUPPRESS")
        protected List<SaveRenogFSResponse.ROLLLOANDET.ADVSUPPRESS> advsuppress;
        @XmlElement(name = "MIS-MASTER")
        protected List<SaveRenogFSResponse.ROLLLOANDET.MISMASTER> mismaster;
        @XmlElement(name = "ACCOUNT-HOLIDAY")
        protected SaveRenogFSResponse.ROLLLOANDET.ACCOUNTHOLIDAY accountholiday;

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
         * Gets the value of the contstat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTSTAT() {
            return contstat;
        }

        /**
         * Sets the value of the contstat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTSTAT(String value) {
            this.contstat = value;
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
         * Gets the value of the verno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getVERNO() {
            return verno;
        }

        /**
         * Sets the value of the verno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setVERNO(BigDecimal value) {
            this.verno = value;
        }

        /**
         * Gets the value of the lamount property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLAMOUNT() {
            return lamount;
        }

        /**
         * Sets the value of the lamount property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLAMOUNT(BigDecimal value) {
            this.lamount = value;
        }

        /**
         * Gets the value of the lnetamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLNETAMT() {
            return lnetamt;
        }

        /**
         * Sets the value of the lnetamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLNETAMT(BigDecimal value) {
            this.lnetamt = value;
        }

        /**
         * Gets the value of the lvaldat property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLVALDAT() {
            return lvaldat;
        }

        /**
         * Sets the value of the lvaldat property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLVALDAT(XMLGregorianCalendar value) {
            this.lvaldat = value;
        }

        /**
         * Gets the value of the lmatdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLMATDT() {
            return lmatdt;
        }

        /**
         * Sets the value of the lmatdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLMATDT(XMLGregorianCalendar value) {
            this.lmatdt = value;
        }

        /**
         * Gets the value of the lccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLCCY() {
            return lccy;
        }

        /**
         * Sets the value of the lccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLCCY(String value) {
            this.lccy = value;
        }

        /**
         * Gets the value of the lcustid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLCUSTID() {
            return lcustid;
        }

        /**
         * Sets the value of the lcustid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLCUSTID(String value) {
            this.lcustid = value;
        }

        /**
         * Gets the value of the lcustnm property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLCUSTNM() {
            return lcustnm;
        }

        /**
         * Sets the value of the lcustnm property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLCUSTNM(String value) {
            this.lcustnm = value;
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
         * {@link SaveRenogFSResponse.ROLLLOANDET.PROMOTIONS }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.PROMOTIONS> getPROMOTIONS() {
            if (promotions == null) {
                promotions = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.PROMOTIONS>();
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
         * {@link SaveRenogFSResponse.ROLLLOANDET.OTHAPPLCNT }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.OTHAPPLCNT> getOTHAPPLCNT() {
            if (othapplcnt == null) {
                othapplcnt = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.OTHAPPLCNT>();
            }
            return this.othapplcnt;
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
         * {@link SaveRenogFSResponse.ROLLLOANDET.UDEDET }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.UDEDET> getUDEDET() {
            if (udedet == null) {
                udedet = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.UDEDET>();
            }
            return this.udedet;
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
         * {@link SaveRenogFSResponse.ROLLLOANDET.HOLIDAYPRD }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.HOLIDAYPRD> getHOLIDAYPRD() {
            if (holidayprd == null) {
                holidayprd = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.HOLIDAYPRD>();
            }
            return this.holidayprd;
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
         * {@link SaveRenogFSResponse.ROLLLOANDET.ROLLCOMP }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.ROLLCOMP> getROLLCOMP() {
            if (rollcomp == null) {
                rollcomp = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.ROLLCOMP>();
            }
            return this.rollcomp;
        }

        /**
         * Gets the value of the checklist property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the checklist property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCHECKLIST().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFSResponse.ROLLLOANDET.CHECKLIST }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.CHECKLIST> getCHECKLIST() {
            if (checklist == null) {
                checklist = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.CHECKLIST>();
            }
            return this.checklist;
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
         * {@link SaveRenogFSResponse.ROLLLOANDET.REMARK }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.REMARK> getREMARK() {
            if (remark == null) {
                remark = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.REMARK>();
            }
            return this.remark;
        }

        /**
         * Gets the value of the compdet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the compdet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMPDET().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFSResponse.ROLLLOANDET.COMPDET }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.COMPDET> getCOMPDET() {
            if (compdet == null) {
                compdet = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.COMPDET>();
            }
            return this.compdet;
        }

        /**
         * Gets the value of the chargedet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the chargedet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCHARGEDET().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFSResponse.ROLLLOANDET.CHARGEDET }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.CHARGEDET> getCHARGEDET() {
            if (chargedet == null) {
                chargedet = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.CHARGEDET>();
            }
            return this.chargedet;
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
         * {@link SaveRenogFSResponse.ROLLLOANDET.LINKAGES }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.LINKAGES> getLINKAGES() {
            if (linkages == null) {
                linkages = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.LINKAGES>();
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
         * {@link SaveRenogFSResponse.ROLLLOANDET.UDERTPLAN }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.UDERTPLAN> getUDERTPLAN() {
            if (udertplan == null) {
                udertplan = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.UDERTPLAN>();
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
         * {@link SaveRenogFSResponse.ROLLLOANDET.COMMPREF }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.COMMPREF> getCOMMPREF() {
            if (commpref == null) {
                commpref = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.COMMPREF>();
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
         * {@link SaveRenogFSResponse.ROLLLOANDET.PROPERTY }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.PROPERTY> getPROPERTY() {
            if (property == null) {
                property = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.PROPERTY>();
            }
            return this.property;
        }

        /**
         * Gets the value of the eventadvices property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the eventadvices property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getEVENTADVICES().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFSResponse.ROLLLOANDET.EVENTADVICES }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.EVENTADVICES> getEVENTADVICES() {
            if (eventadvices == null) {
                eventadvices = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.EVENTADVICES>();
            }
            return this.eventadvices;
        }

        /**
         * Gets the value of the advsuppress property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the advsuppress property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getADVSUPPRESS().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFSResponse.ROLLLOANDET.ADVSUPPRESS }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.ADVSUPPRESS> getADVSUPPRESS() {
            if (advsuppress == null) {
                advsuppress = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.ADVSUPPRESS>();
            }
            return this.advsuppress;
        }

        /**
         * Gets the value of the mismaster property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the mismaster property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getMISMASTER().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFSResponse.ROLLLOANDET.MISMASTER }
         * 
         * 
         */
        public List<SaveRenogFSResponse.ROLLLOANDET.MISMASTER> getMISMASTER() {
            if (mismaster == null) {
                mismaster = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.MISMASTER>();
            }
            return this.mismaster;
        }

        /**
         * Gets the value of the accountholiday property.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFSResponse.ROLLLOANDET.ACCOUNTHOLIDAY }
         *     
         */
        public SaveRenogFSResponse.ROLLLOANDET.ACCOUNTHOLIDAY getACCOUNTHOLIDAY() {
            return accountholiday;
        }

        /**
         * Sets the value of the accountholiday property.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFSResponse.ROLLLOANDET.ACCOUNTHOLIDAY }
         *     
         */
        public void setACCOUNTHOLIDAY(SaveRenogFSResponse.ROLLLOANDET.ACCOUNTHOLIDAY value) {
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
         *         &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            protected String msgtype;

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
         *         &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
         *         &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
         *         &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CHARGESCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
            "sttlmtccy",
            "comptype",
            "maincompflag",
            "splintflag",
            "splintamt",
            "penalbasiscomp",
            "capitalized",
            "drpaymtmode",
            "crpaymtmode",
            "drprdacc",
            "crprdacc",
            "draccbrn",
            "craccbrn",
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
            "instnodr",
            "routingdr",
            "endptdr",
            "clgproddr",
            "sectordr",
            "verifyfunds",
            "fundint",
            "fundroll",
            "compccy",
            "upsourcedr",
            "upsourcercr",
            "giromddr",
            "giroserdr",
            "gironumdr",
            "payeracnodr",
            "payerbkdr",
            "payerbrndr",
            "payeradd1DR",
            "payeradd2DR",
            "payeradd3DR",
            "payeradd4DR",
            "giromdcr",
            "girosercr",
            "gironumcr",
            "payeracnocr",
            "payerbkcr",
            "payerbrncr",
            "payeradd1CR",
            "payeradd2CR",
            "payeradd3CR",
            "payeradd4CR",
            "irrappl",
            "compdesc",
            "effdate",
            "settlementseqnum",
            "exponentialflag",
            "chargeschedule"
        })
        public static class CHARGEDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "STTLMTCCY")
            protected String sttlmtccy;
            @XmlElement(name = "COMPTYPE")
            protected String comptype;
            @XmlElement(name = "MAINCOMPFLAG")
            protected String maincompflag;
            @XmlElement(name = "SPLINTFLAG")
            protected String splintflag;
            @XmlElement(name = "SPLINTAMT")
            protected BigDecimal splintamt;
            @XmlElement(name = "PENALBASISCOMP")
            protected String penalbasiscomp;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "DRPAYMTMODE")
            protected String drpaymtmode;
            @XmlElement(name = "CRPAYMTMODE")
            protected String crpaymtmode;
            @XmlElement(name = "DRPRDACC")
            protected String drprdacc;
            @XmlElement(name = "CRPRDACC")
            protected String crprdacc;
            @XmlElement(name = "DRACCBRN")
            protected String draccbrn;
            @XmlElement(name = "CRACCBRN")
            protected String craccbrn;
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
            @XmlElement(name = "VERIFYFUNDS")
            protected String verifyfunds;
            @XmlElement(name = "FUNDINT")
            protected String fundint;
            @XmlElement(name = "FUNDROLL")
            protected String fundroll;
            @XmlElement(name = "COMPCCY")
            protected String compccy;
            @XmlElement(name = "UPSOURCEDR")
            protected String upsourcedr;
            @XmlElement(name = "UPSOURCERCR")
            protected String upsourcercr;
            @XmlElement(name = "GIROMDDR")
            protected String giromddr;
            @XmlElement(name = "GIROSERDR")
            protected String giroserdr;
            @XmlElement(name = "GIRONUMDR")
            protected String gironumdr;
            @XmlElement(name = "PAYERACNODR")
            protected String payeracnodr;
            @XmlElement(name = "PAYERBKDR")
            protected String payerbkdr;
            @XmlElement(name = "PAYERBRNDR")
            protected String payerbrndr;
            @XmlElement(name = "PAYERADD1DR")
            protected String payeradd1DR;
            @XmlElement(name = "PAYERADD2DR")
            protected String payeradd2DR;
            @XmlElement(name = "PAYERADD3DR")
            protected String payeradd3DR;
            @XmlElement(name = "PAYERADD4DR")
            protected String payeradd4DR;
            @XmlElement(name = "GIROMDCR")
            protected String giromdcr;
            @XmlElement(name = "GIROSERCR")
            protected String girosercr;
            @XmlElement(name = "GIRONUMCR")
            protected String gironumcr;
            @XmlElement(name = "PAYERACNOCR")
            protected String payeracnocr;
            @XmlElement(name = "PAYERBKCR")
            protected String payerbkcr;
            @XmlElement(name = "PAYERBRNCR")
            protected String payerbrncr;
            @XmlElement(name = "PAYERADD1CR")
            protected String payeradd1CR;
            @XmlElement(name = "PAYERADD2CR")
            protected String payeradd2CR;
            @XmlElement(name = "PAYERADD3CR")
            protected String payeradd3CR;
            @XmlElement(name = "PAYERADD4CR")
            protected String payeradd4CR;
            @XmlElement(name = "IRRAPPL")
            protected String irrappl;
            @XmlElement(name = "COMPDESC")
            protected String compdesc;
            @XmlElement(name = "EFFDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar effdate;
            @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
            protected BigInteger settlementseqnum;
            @XmlElement(name = "EXPONENTIAL_FLAG")
            protected String exponentialflag;
            @XmlElement(name = "CHARGESCHEDULE")
            protected List<SaveRenogFSResponse.ROLLLOANDET.CHARGEDET.CHARGESCHEDULE> chargeschedule;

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
             * Gets the value of the chargeschedule property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the chargeschedule property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getCHARGESCHEDULE().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link SaveRenogFSResponse.ROLLLOANDET.CHARGEDET.CHARGESCHEDULE }
             * 
             * 
             */
            public List<SaveRenogFSResponse.ROLLLOANDET.CHARGEDET.CHARGESCHEDULE> getCHARGESCHEDULE() {
                if (chargeschedule == null) {
                    chargeschedule = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.CHARGEDET.CHARGESCHEDULE>();
                }
                return this.chargeschedule;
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
             *         &lt;element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
                "formulaname",
                "scheduletype",
                "schedulestdate",
                "duedate",
                "gracedays",
                "origamountdue",
                "amtdue",
                "adjamount",
                "amtsett",
                "amountoverdue",
                "accramt",
                "settlementccy",
                "amtlcy",
                "dlyavgamt",
                "emiamt",
                "scheduleflag",
                "iswaive",
                "eventseqno",
                "schedulelinkage",
                "iscap",
                "processno",
                "amtreadjusted",
                "suspamtdue",
                "suspamtsettled",
                "suspamtlcy",
                "suspreadamt",
                "suspreadsettled",
                "lastsuspxrate",
                "readjsettled",
                "lastreadjxrate",
                "adjsettled",
                "schstatus",
                "accountgl",
                "lastpmntvaluedate",
                "retrystartdate",
                "moraint",
                "scheduleno",
                "writeoffamt",
                "amountwaived",
                "irrapplicable",
                "listdays",
                "listavgamt",
                "amortprinc",
                "effdate"
            })
            public static class CHARGESCHEDULE {

                @XmlElement(name = "FORMULA_NAME")
                protected String formulaname;
                @XmlElement(name = "SCHEDULE_TYPE")
                protected String scheduletype;
                @XmlElement(name = "SCHEDULE_ST_DATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulestdate;
                @XmlElement(name = "DUEDATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar duedate;
                @XmlElement(name = "GRACEDAYS")
                protected BigDecimal gracedays;
                @XmlElement(name = "ORIG_AMOUNT_DUE")
                protected BigDecimal origamountdue;
                @XmlElement(name = "AMTDUE")
                protected BigDecimal amtdue;
                @XmlElement(name = "ADJ_AMOUNT")
                protected BigDecimal adjamount;
                @XmlElement(name = "AMTSETT")
                protected BigDecimal amtsett;
                @XmlElement(name = "AMOUNT_OVERDUE")
                protected BigDecimal amountoverdue;
                @XmlElement(name = "ACCRAMT")
                protected BigDecimal accramt;
                @XmlElement(name = "SETTLEMENT_CCY")
                protected String settlementccy;
                @XmlElement(name = "AMTLCY")
                protected BigDecimal amtlcy;
                @XmlElement(name = "DLY_AVG_AMT")
                protected BigDecimal dlyavgamt;
                @XmlElement(name = "EMIAMT")
                protected BigDecimal emiamt;
                @XmlElement(name = "SCHEDULE_FLAG")
                protected String scheduleflag;
                @XmlElement(name = "ISWAIVE")
                protected String iswaive;
                @XmlElement(name = "EVENT_SEQ_NO")
                protected BigDecimal eventseqno;
                @XmlElement(name = "SCHEDULE_LINKAGE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulelinkage;
                @XmlElement(name = "ISCAP")
                protected String iscap;
                @XmlElement(name = "PROCESS_NO")
                protected BigDecimal processno;
                @XmlElement(name = "AMTREADJUSTED")
                protected BigDecimal amtreadjusted;
                @XmlElement(name = "SUSP_AMT_DUE")
                protected BigDecimal suspamtdue;
                @XmlElement(name = "SUSP_AMT_SETTLED")
                protected BigDecimal suspamtsettled;
                @XmlElement(name = "SUSP_AMT_LCY")
                protected BigDecimal suspamtlcy;
                @XmlElement(name = "SUSP_READ_AMT")
                protected BigDecimal suspreadamt;
                @XmlElement(name = "SUSP_READ_SETTLED")
                protected BigDecimal suspreadsettled;
                @XmlElement(name = "LAST_SUSP_XRATE")
                protected BigDecimal lastsuspxrate;
                @XmlElement(name = "READJ_SETTLED")
                protected BigDecimal readjsettled;
                @XmlElement(name = "LAST_READJ_XRATE")
                protected BigDecimal lastreadjxrate;
                @XmlElement(name = "ADJ_SETTLED")
                protected BigDecimal adjsettled;
                @XmlElement(name = "SCHSTATUS")
                protected String schstatus;
                @XmlElement(name = "ACCOUNT_GL")
                protected String accountgl;
                @XmlElement(name = "LAST_PMNT_VALUE_DATE")
                protected String lastpmntvaluedate;
                @XmlElement(name = "RETRY_START_DATE")
                protected String retrystartdate;
                @XmlElement(name = "MORA_INT")
                protected String moraint;
                @XmlElement(name = "SCHEDULE_NO")
                protected BigDecimal scheduleno;
                @XmlElement(name = "WRITEOFF_AMT")
                protected BigDecimal writeoffamt;
                @XmlElement(name = "AMOUNT_WAIVED")
                protected BigDecimal amountwaived;
                @XmlElement(name = "IRR_APPLICABLE")
                protected String irrapplicable;
                @XmlElement(name = "LIST_DAYS")
                protected String listdays;
                @XmlElement(name = "LIST_AVG_AMT")
                protected String listavgamt;
                @XmlElement(name = "AMORT_PRINC")
                protected BigDecimal amortprinc;
                @XmlElement(name = "EFFDATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar effdate;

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
                 * Gets the value of the schedulestdate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULESTDATE() {
                    return schedulestdate;
                }

                /**
                 * Sets the value of the schedulestdate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULESTDATE(XMLGregorianCalendar value) {
                    this.schedulestdate = value;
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
                 * Gets the value of the origamountdue property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getORIGAMOUNTDUE() {
                    return origamountdue;
                }

                /**
                 * Sets the value of the origamountdue property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setORIGAMOUNTDUE(BigDecimal value) {
                    this.origamountdue = value;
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
                 * Gets the value of the adjamount property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getADJAMOUNT() {
                    return adjamount;
                }

                /**
                 * Sets the value of the adjamount property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setADJAMOUNT(BigDecimal value) {
                    this.adjamount = value;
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
                 * Gets the value of the amountoverdue property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMOUNTOVERDUE() {
                    return amountoverdue;
                }

                /**
                 * Sets the value of the amountoverdue property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMOUNTOVERDUE(BigDecimal value) {
                    this.amountoverdue = value;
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
                 * Gets the value of the settlementccy property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSETTLEMENTCCY() {
                    return settlementccy;
                }

                /**
                 * Sets the value of the settlementccy property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSETTLEMENTCCY(String value) {
                    this.settlementccy = value;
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
                 * Gets the value of the dlyavgamt property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getDLYAVGAMT() {
                    return dlyavgamt;
                }

                /**
                 * Sets the value of the dlyavgamt property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setDLYAVGAMT(BigDecimal value) {
                    this.dlyavgamt = value;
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
                 * Gets the value of the schedulelinkage property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULELINKAGE() {
                    return schedulelinkage;
                }

                /**
                 * Sets the value of the schedulelinkage property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULELINKAGE(XMLGregorianCalendar value) {
                    this.schedulelinkage = value;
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
                 * Gets the value of the suspamtdue property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSUSPAMTDUE() {
                    return suspamtdue;
                }

                /**
                 * Sets the value of the suspamtdue property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSUSPAMTDUE(BigDecimal value) {
                    this.suspamtdue = value;
                }

                /**
                 * Gets the value of the suspamtsettled property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSUSPAMTSETTLED() {
                    return suspamtsettled;
                }

                /**
                 * Sets the value of the suspamtsettled property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSUSPAMTSETTLED(BigDecimal value) {
                    this.suspamtsettled = value;
                }

                /**
                 * Gets the value of the suspamtlcy property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSUSPAMTLCY() {
                    return suspamtlcy;
                }

                /**
                 * Sets the value of the suspamtlcy property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSUSPAMTLCY(BigDecimal value) {
                    this.suspamtlcy = value;
                }

                /**
                 * Gets the value of the suspreadamt property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSUSPREADAMT() {
                    return suspreadamt;
                }

                /**
                 * Sets the value of the suspreadamt property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSUSPREADAMT(BigDecimal value) {
                    this.suspreadamt = value;
                }

                /**
                 * Gets the value of the suspreadsettled property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSUSPREADSETTLED() {
                    return suspreadsettled;
                }

                /**
                 * Sets the value of the suspreadsettled property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSUSPREADSETTLED(BigDecimal value) {
                    this.suspreadsettled = value;
                }

                /**
                 * Gets the value of the lastsuspxrate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getLASTSUSPXRATE() {
                    return lastsuspxrate;
                }

                /**
                 * Sets the value of the lastsuspxrate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setLASTSUSPXRATE(BigDecimal value) {
                    this.lastsuspxrate = value;
                }

                /**
                 * Gets the value of the readjsettled property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getREADJSETTLED() {
                    return readjsettled;
                }

                /**
                 * Sets the value of the readjsettled property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setREADJSETTLED(BigDecimal value) {
                    this.readjsettled = value;
                }

                /**
                 * Gets the value of the lastreadjxrate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getLASTREADJXRATE() {
                    return lastreadjxrate;
                }

                /**
                 * Sets the value of the lastreadjxrate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setLASTREADJXRATE(BigDecimal value) {
                    this.lastreadjxrate = value;
                }

                /**
                 * Gets the value of the adjsettled property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getADJSETTLED() {
                    return adjsettled;
                }

                /**
                 * Sets the value of the adjsettled property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setADJSETTLED(BigDecimal value) {
                    this.adjsettled = value;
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
                 * Gets the value of the accountgl property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getACCOUNTGL() {
                    return accountgl;
                }

                /**
                 * Sets the value of the accountgl property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setACCOUNTGL(String value) {
                    this.accountgl = value;
                }

                /**
                 * Gets the value of the lastpmntvaluedate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getLASTPMNTVALUEDATE() {
                    return lastpmntvaluedate;
                }

                /**
                 * Sets the value of the lastpmntvaluedate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setLASTPMNTVALUEDATE(String value) {
                    this.lastpmntvaluedate = value;
                }

                /**
                 * Gets the value of the retrystartdate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getRETRYSTARTDATE() {
                    return retrystartdate;
                }

                /**
                 * Sets the value of the retrystartdate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setRETRYSTARTDATE(String value) {
                    this.retrystartdate = value;
                }

                /**
                 * Gets the value of the moraint property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getMORAINT() {
                    return moraint;
                }

                /**
                 * Sets the value of the moraint property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setMORAINT(String value) {
                    this.moraint = value;
                }

                /**
                 * Gets the value of the scheduleno property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSCHEDULENO() {
                    return scheduleno;
                }

                /**
                 * Sets the value of the scheduleno property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSCHEDULENO(BigDecimal value) {
                    this.scheduleno = value;
                }

                /**
                 * Gets the value of the writeoffamt property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getWRITEOFFAMT() {
                    return writeoffamt;
                }

                /**
                 * Sets the value of the writeoffamt property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setWRITEOFFAMT(BigDecimal value) {
                    this.writeoffamt = value;
                }

                /**
                 * Gets the value of the amountwaived property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMOUNTWAIVED() {
                    return amountwaived;
                }

                /**
                 * Sets the value of the amountwaived property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMOUNTWAIVED(BigDecimal value) {
                    this.amountwaived = value;
                }

                /**
                 * Gets the value of the irrapplicable property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getIRRAPPLICABLE() {
                    return irrapplicable;
                }

                /**
                 * Sets the value of the irrapplicable property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setIRRAPPLICABLE(String value) {
                    this.irrapplicable = value;
                }

                /**
                 * Gets the value of the listdays property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getLISTDAYS() {
                    return listdays;
                }

                /**
                 * Sets the value of the listdays property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setLISTDAYS(String value) {
                    this.listdays = value;
                }

                /**
                 * Gets the value of the listavgamt property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getLISTAVGAMT() {
                    return listavgamt;
                }

                /**
                 * Sets the value of the listavgamt property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setLISTAVGAMT(String value) {
                    this.listavgamt = value;
                }

                /**
                 * Gets the value of the amortprinc property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMORTPRINC() {
                    return amortprinc;
                }

                /**
                 * Sets the value of the amortprinc property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMORTPRINC(BigDecimal value) {
                    this.amortprinc = value;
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
         *         &lt;element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CHECKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "description",
            "esn",
            "checked"
        })
        public static class CHECKLIST {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "DESCRIPTION")
            protected String description;
            @XmlElement(name = "ESN")
            protected BigDecimal esn;
            @XmlElement(name = "CHECKED")
            protected String checked;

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
             * Gets the value of the description property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDESCRIPTION() {
                return description;
            }

            /**
             * Sets the value of the description property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDESCRIPTION(String value) {
                this.description = value;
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
             * Gets the value of the checked property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHECKED() {
                return checked;
            }

            /**
             * Sets the value of the checked property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHECKED(String value) {
                this.checked = value;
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
         *         &lt;element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
         *         &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
         *         &lt;element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPSCH" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="PMNT_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="PAYMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="BEN_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="BEN_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="COMPOUND_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="COMPOUND_MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="COMPOUND_YEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="DAYS_MTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="DAYS_YEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
         *                     &lt;complexType&gt;
         *                       &lt;complexContent&gt;
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                           &lt;sequence&gt;
         *                             &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                             &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                             &lt;element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                             &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                           &lt;/sequence&gt;
         *                         &lt;/restriction&gt;
         *                       &lt;/complexContent&gt;
         *                     &lt;/complexType&gt;
         *                   &lt;/element&gt;
         *                   &lt;element name="REVNSCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
         *                     &lt;complexType&gt;
         *                       &lt;complexContent&gt;
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                           &lt;sequence&gt;
         *                             &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                             &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                             &lt;element name="APPLIED_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                             &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
         *         &lt;element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
         *                   &lt;element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "sttlmtccy",
            "comptype",
            "maincompflag",
            "splintflag",
            "splintamt",
            "penalbasiscomp",
            "capitalized",
            "drpaymtmode",
            "crpaymtmode",
            "drprdacc",
            "crprdacc",
            "waiverflag",
            "draccbrn",
            "craccbrn",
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
            "instnodr",
            "routingdr",
            "endptdr",
            "clgproddr",
            "sectordr",
            "verifyfunds",
            "fundint",
            "fundroll",
            "compccy",
            "upsourcedr",
            "upsourcercr",
            "giromddr",
            "giroserdr",
            "gironumdr",
            "payeracnodr",
            "payerbkdr",
            "payerbrndr",
            "payeradd1DR",
            "payeradd2DR",
            "payeradd3DR",
            "payeradd4DR",
            "giromdcr",
            "girosercr",
            "gironumcr",
            "payeracnocr",
            "payerbkcr",
            "payerbrncr",
            "payeradd1CR",
            "payeradd2CR",
            "payeradd3CR",
            "payeradd4CR",
            "irrappl",
            "compdesc",
            "effdate",
            "settlementseqnum",
            "exponentialflag",
            "compsch",
            "dsbrschedule",
            "schedule"
        })
        public static class COMPDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "STTLMTCCY")
            protected String sttlmtccy;
            @XmlElement(name = "COMPTYPE")
            protected String comptype;
            @XmlElement(name = "MAINCOMPFLAG")
            protected String maincompflag;
            @XmlElement(name = "SPLINTFLAG")
            protected String splintflag;
            @XmlElement(name = "SPLINTAMT")
            protected BigDecimal splintamt;
            @XmlElement(name = "PENALBASISCOMP")
            protected String penalbasiscomp;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "DRPAYMTMODE")
            protected String drpaymtmode;
            @XmlElement(name = "CRPAYMTMODE")
            protected String crpaymtmode;
            @XmlElement(name = "DRPRDACC")
            protected String drprdacc;
            @XmlElement(name = "CRPRDACC")
            protected String crprdacc;
            @XmlElement(name = "WAIVERFLAG")
            protected String waiverflag;
            @XmlElement(name = "DRACCBRN")
            protected String draccbrn;
            @XmlElement(name = "CRACCBRN")
            protected String craccbrn;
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
            @XmlElement(name = "VERIFYFUNDS")
            protected String verifyfunds;
            @XmlElement(name = "FUNDINT")
            protected String fundint;
            @XmlElement(name = "FUNDROLL")
            protected String fundroll;
            @XmlElement(name = "COMPCCY")
            protected String compccy;
            @XmlElement(name = "UPSOURCEDR")
            protected String upsourcedr;
            @XmlElement(name = "UPSOURCERCR")
            protected String upsourcercr;
            @XmlElement(name = "GIROMDDR")
            protected String giromddr;
            @XmlElement(name = "GIROSERDR")
            protected String giroserdr;
            @XmlElement(name = "GIRONUMDR")
            protected String gironumdr;
            @XmlElement(name = "PAYERACNODR")
            protected String payeracnodr;
            @XmlElement(name = "PAYERBKDR")
            protected String payerbkdr;
            @XmlElement(name = "PAYERBRNDR")
            protected String payerbrndr;
            @XmlElement(name = "PAYERADD1DR")
            protected String payeradd1DR;
            @XmlElement(name = "PAYERADD2DR")
            protected String payeradd2DR;
            @XmlElement(name = "PAYERADD3DR")
            protected String payeradd3DR;
            @XmlElement(name = "PAYERADD4DR")
            protected String payeradd4DR;
            @XmlElement(name = "GIROMDCR")
            protected String giromdcr;
            @XmlElement(name = "GIROSERCR")
            protected String girosercr;
            @XmlElement(name = "GIRONUMCR")
            protected String gironumcr;
            @XmlElement(name = "PAYERACNOCR")
            protected String payeracnocr;
            @XmlElement(name = "PAYERBKCR")
            protected String payerbkcr;
            @XmlElement(name = "PAYERBRNCR")
            protected String payerbrncr;
            @XmlElement(name = "PAYERADD1CR")
            protected String payeradd1CR;
            @XmlElement(name = "PAYERADD2CR")
            protected String payeradd2CR;
            @XmlElement(name = "PAYERADD3CR")
            protected String payeradd3CR;
            @XmlElement(name = "PAYERADD4CR")
            protected String payeradd4CR;
            @XmlElement(name = "IRRAPPL")
            protected String irrappl;
            @XmlElement(name = "COMPDESC")
            protected String compdesc;
            @XmlElement(name = "EFFDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar effdate;
            @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
            protected BigInteger settlementseqnum;
            @XmlElement(name = "EXPONENTIAL_FLAG")
            protected String exponentialflag;
            @XmlElement(name = "COMPSCH")
            protected List<SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH> compsch;
            @XmlElement(name = "DSBRSCHEDULE")
            protected List<SaveRenogFSResponse.ROLLLOANDET.COMPDET.DSBRSCHEDULE> dsbrschedule;
            @XmlElement(name = "SCHEDULE")
            protected List<SaveRenogFSResponse.ROLLLOANDET.COMPDET.SCHEDULE> schedule;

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
             * {@link SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH }
             * 
             * 
             */
            public List<SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH> getCOMPSCH() {
                if (compsch == null) {
                    compsch = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH>();
                }
                return this.compsch;
            }

            /**
             * Gets the value of the dsbrschedule property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a <CODE>set</CODE> method for the dsbrschedule property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getDSBRSCHEDULE().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link SaveRenogFSResponse.ROLLLOANDET.COMPDET.DSBRSCHEDULE }
             * 
             * 
             */
            public List<SaveRenogFSResponse.ROLLLOANDET.COMPDET.DSBRSCHEDULE> getDSBRSCHEDULE() {
                if (dsbrschedule == null) {
                    dsbrschedule = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.COMPDET.DSBRSCHEDULE>();
                }
                return this.dsbrschedule;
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
             * {@link SaveRenogFSResponse.ROLLLOANDET.COMPDET.SCHEDULE }
             * 
             * 
             */
            public List<SaveRenogFSResponse.ROLLLOANDET.COMPDET.SCHEDULE> getSCHEDULE() {
                if (schedule == null) {
                    schedule = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.COMPDET.SCHEDULE>();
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
             *         &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="PMNT_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="PAYMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="BEN_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="BEN_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="COMPOUND_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="COMPOUND_MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="COMPOUND_YEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="DAYS_MTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="DAYS_YEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
             *           &lt;complexType&gt;
             *             &lt;complexContent&gt;
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
             *                 &lt;sequence&gt;
             *                   &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *                   &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *                   &lt;element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *                   &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *                 &lt;/sequence&gt;
             *               &lt;/restriction&gt;
             *             &lt;/complexContent&gt;
             *           &lt;/complexType&gt;
             *         &lt;/element&gt;
             *         &lt;element name="REVNSCHEDULE" maxOccurs="unbounded" minOccurs="0"&gt;
             *           &lt;complexType&gt;
             *             &lt;complexContent&gt;
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
             *                 &lt;sequence&gt;
             *                   &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *                   &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *                   &lt;element name="APPLIED_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *                   &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
                "schtype",
                "schflag",
                "formula",
                "schstdt",
                "noofsch",
                "freq",
                "unit",
                "enddt",
                "amount",
                "paymentmode",
                "pmntprodac",
                "paymentdetails",
                "benaccount",
                "benbank",
                "benname",
                "capitalized",
                "firstdue",
                "waiverflag",
                "compounddays",
                "compoundmonths",
                "compoundyears",
                "emiamt",
                "duedateson",
                "daysmth",
                "daysyear",
                "dsbrschedule",
                "revnschedule"
            })
            public static class COMPSCH {

                @XmlElement(name = "SCHTYPE")
                protected String schtype;
                @XmlElement(name = "SCHFLAG")
                protected String schflag;
                @XmlElement(name = "FORMULA")
                protected String formula;
                @XmlElement(name = "SCHSTDT")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schstdt;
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
                @XmlElement(name = "PAYMENT_MODE")
                protected String paymentmode;
                @XmlElement(name = "PMNT_PROD_AC")
                protected String pmntprodac;
                @XmlElement(name = "PAYMENT_DETAILS")
                protected String paymentdetails;
                @XmlElement(name = "BEN_ACCOUNT")
                protected String benaccount;
                @XmlElement(name = "BEN_BANK")
                protected String benbank;
                @XmlElement(name = "BEN_NAME")
                protected String benname;
                @XmlElement(name = "CAPITALIZED")
                protected String capitalized;
                @XmlElement(name = "FIRSTDUE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar firstdue;
                @XmlElement(name = "WAIVERFLAG")
                protected String waiverflag;
                @XmlElement(name = "COMPOUND_DAYS")
                protected BigDecimal compounddays;
                @XmlElement(name = "COMPOUND_MONTHS")
                protected BigDecimal compoundmonths;
                @XmlElement(name = "COMPOUND_YEARS")
                protected BigDecimal compoundyears;
                @XmlElement(name = "EMIAMT")
                protected BigDecimal emiamt;
                @XmlElement(name = "DUE_DATES_ON")
                protected BigDecimal duedateson;
                @XmlElement(name = "DAYS_MTH")
                protected BigDecimal daysmth;
                @XmlElement(name = "DAYS_YEAR")
                protected BigDecimal daysyear;
                @XmlElement(name = "DSBRSCHEDULE")
                protected List<SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH.DSBRSCHEDULE> dsbrschedule;
                @XmlElement(name = "REVNSCHEDULE")
                protected List<SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH.REVNSCHEDULE> revnschedule;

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
                 * Gets the value of the paymentmode property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getPAYMENTMODE() {
                    return paymentmode;
                }

                /**
                 * Sets the value of the paymentmode property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setPAYMENTMODE(String value) {
                    this.paymentmode = value;
                }

                /**
                 * Gets the value of the pmntprodac property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getPMNTPRODAC() {
                    return pmntprodac;
                }

                /**
                 * Sets the value of the pmntprodac property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setPMNTPRODAC(String value) {
                    this.pmntprodac = value;
                }

                /**
                 * Gets the value of the paymentdetails property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getPAYMENTDETAILS() {
                    return paymentdetails;
                }

                /**
                 * Sets the value of the paymentdetails property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setPAYMENTDETAILS(String value) {
                    this.paymentdetails = value;
                }

                /**
                 * Gets the value of the benaccount property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBENACCOUNT() {
                    return benaccount;
                }

                /**
                 * Sets the value of the benaccount property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBENACCOUNT(String value) {
                    this.benaccount = value;
                }

                /**
                 * Gets the value of the benbank property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBENBANK() {
                    return benbank;
                }

                /**
                 * Sets the value of the benbank property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBENBANK(String value) {
                    this.benbank = value;
                }

                /**
                 * Gets the value of the benname property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBENNAME() {
                    return benname;
                }

                /**
                 * Sets the value of the benname property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBENNAME(String value) {
                    this.benname = value;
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
                 * Gets the value of the compounddays property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getCOMPOUNDDAYS() {
                    return compounddays;
                }

                /**
                 * Sets the value of the compounddays property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setCOMPOUNDDAYS(BigDecimal value) {
                    this.compounddays = value;
                }

                /**
                 * Gets the value of the compoundmonths property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getCOMPOUNDMONTHS() {
                    return compoundmonths;
                }

                /**
                 * Sets the value of the compoundmonths property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setCOMPOUNDMONTHS(BigDecimal value) {
                    this.compoundmonths = value;
                }

                /**
                 * Gets the value of the compoundyears property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getCOMPOUNDYEARS() {
                    return compoundyears;
                }

                /**
                 * Sets the value of the compoundyears property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setCOMPOUNDYEARS(BigDecimal value) {
                    this.compoundyears = value;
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
                 * Gets the value of the daysmth property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getDAYSMTH() {
                    return daysmth;
                }

                /**
                 * Sets the value of the daysmth property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setDAYSMTH(BigDecimal value) {
                    this.daysmth = value;
                }

                /**
                 * Gets the value of the daysyear property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getDAYSYEAR() {
                    return daysyear;
                }

                /**
                 * Sets the value of the daysyear property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setDAYSYEAR(BigDecimal value) {
                    this.daysyear = value;
                }

                /**
                 * Gets the value of the dsbrschedule property.
                 * 
                 * <p>
                 * This accessor method returns a reference to the live list,
                 * not a snapshot. Therefore any modification you make to the
                 * returned list will be present inside the Jakarta XML Binding object.
                 * This is why there is not a <CODE>set</CODE> method for the dsbrschedule property.
                 * 
                 * <p>
                 * For example, to add a new item, do as follows:
                 * <pre>
                 *    getDSBRSCHEDULE().add(newItem);
                 * </pre>
                 * 
                 * 
                 * <p>
                 * Objects of the following type(s) are allowed in the list
                 * {@link SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH.DSBRSCHEDULE }
                 * 
                 * 
                 */
                public List<SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH.DSBRSCHEDULE> getDSBRSCHEDULE() {
                    if (dsbrschedule == null) {
                        dsbrschedule = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH.DSBRSCHEDULE>();
                    }
                    return this.dsbrschedule;
                }

                /**
                 * Gets the value of the revnschedule property.
                 * 
                 * <p>
                 * This accessor method returns a reference to the live list,
                 * not a snapshot. Therefore any modification you make to the
                 * returned list will be present inside the Jakarta XML Binding object.
                 * This is why there is not a <CODE>set</CODE> method for the revnschedule property.
                 * 
                 * <p>
                 * For example, to add a new item, do as follows:
                 * <pre>
                 *    getREVNSCHEDULE().add(newItem);
                 * </pre>
                 * 
                 * 
                 * <p>
                 * Objects of the following type(s) are allowed in the list
                 * {@link SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH.REVNSCHEDULE }
                 * 
                 * 
                 */
                public List<SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH.REVNSCHEDULE> getREVNSCHEDULE() {
                    if (revnschedule == null) {
                        revnschedule = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.COMPDET.COMPSCH.REVNSCHEDULE>();
                    }
                    return this.revnschedule;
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
                 *         &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
                 *         &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
                 *         &lt;element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
                 *         &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
                    "schedulestdate",
                    "scheduleduedate",
                    "amounttodisbr",
                    "schedulelinkage"
                })
                public static class DSBRSCHEDULE {

                    @XmlElement(name = "SCHEDULE_ST_DATE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar schedulestdate;
                    @XmlElement(name = "SCHEDULE_DUE_DATE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar scheduleduedate;
                    @XmlElement(name = "AMOUNT_TO_DISBR")
                    protected BigDecimal amounttodisbr;
                    @XmlElement(name = "SCHEDULE_LINKAGE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar schedulelinkage;

                    /**
                     * Gets the value of the schedulestdate property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULESTDATE() {
                        return schedulestdate;
                    }

                    /**
                     * Sets the value of the schedulestdate property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULESTDATE(XMLGregorianCalendar value) {
                        this.schedulestdate = value;
                    }

                    /**
                     * Gets the value of the scheduleduedate property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULEDUEDATE() {
                        return scheduleduedate;
                    }

                    /**
                     * Sets the value of the scheduleduedate property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULEDUEDATE(XMLGregorianCalendar value) {
                        this.scheduleduedate = value;
                    }

                    /**
                     * Gets the value of the amounttodisbr property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link BigDecimal }
                     *     
                     */
                    public BigDecimal getAMOUNTTODISBR() {
                        return amounttodisbr;
                    }

                    /**
                     * Sets the value of the amounttodisbr property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link BigDecimal }
                     *     
                     */
                    public void setAMOUNTTODISBR(BigDecimal value) {
                        this.amounttodisbr = value;
                    }

                    /**
                     * Gets the value of the schedulelinkage property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULELINKAGE() {
                        return schedulelinkage;
                    }

                    /**
                     * Sets the value of the schedulelinkage property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULELINKAGE(XMLGregorianCalendar value) {
                        this.schedulelinkage = value;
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
                 *         &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
                 *         &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
                 *         &lt;element name="APPLIED_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
                 *         &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
                    "schedulestdate",
                    "scheduleduedate",
                    "appliedflag",
                    "schedulelinkage"
                })
                public static class REVNSCHEDULE {

                    @XmlElement(name = "SCHEDULE_ST_DATE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar schedulestdate;
                    @XmlElement(name = "SCHEDULE_DUE_DATE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar scheduleduedate;
                    @XmlElement(name = "APPLIED_FLAG")
                    protected String appliedflag;
                    @XmlElement(name = "SCHEDULE_LINKAGE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar schedulelinkage;

                    /**
                     * Gets the value of the schedulestdate property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULESTDATE() {
                        return schedulestdate;
                    }

                    /**
                     * Sets the value of the schedulestdate property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULESTDATE(XMLGregorianCalendar value) {
                        this.schedulestdate = value;
                    }

                    /**
                     * Gets the value of the scheduleduedate property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULEDUEDATE() {
                        return scheduleduedate;
                    }

                    /**
                     * Sets the value of the scheduleduedate property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULEDUEDATE(XMLGregorianCalendar value) {
                        this.scheduleduedate = value;
                    }

                    /**
                     * Gets the value of the appliedflag property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getAPPLIEDFLAG() {
                        return appliedflag;
                    }

                    /**
                     * Sets the value of the appliedflag property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setAPPLIEDFLAG(String value) {
                        this.appliedflag = value;
                    }

                    /**
                     * Gets the value of the schedulelinkage property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULELINKAGE() {
                        return schedulelinkage;
                    }

                    /**
                     * Sets the value of the schedulelinkage property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULELINKAGE(XMLGregorianCalendar value) {
                        this.schedulelinkage = value;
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
             *         &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
                "schedulestdate",
                "scheduleduedate",
                "amounttodisbr",
                "schedulelinkage"
            })
            public static class DSBRSCHEDULE {

                @XmlElement(name = "SCHEDULE_ST_DATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulestdate;
                @XmlElement(name = "SCHEDULE_DUE_DATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar scheduleduedate;
                @XmlElement(name = "AMOUNT_TO_DISBR")
                protected BigDecimal amounttodisbr;
                @XmlElement(name = "SCHEDULE_LINKAGE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulelinkage;

                /**
                 * Gets the value of the schedulestdate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULESTDATE() {
                    return schedulestdate;
                }

                /**
                 * Sets the value of the schedulestdate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULESTDATE(XMLGregorianCalendar value) {
                    this.schedulestdate = value;
                }

                /**
                 * Gets the value of the scheduleduedate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULEDUEDATE() {
                    return scheduleduedate;
                }

                /**
                 * Sets the value of the scheduleduedate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULEDUEDATE(XMLGregorianCalendar value) {
                    this.scheduleduedate = value;
                }

                /**
                 * Gets the value of the amounttodisbr property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMOUNTTODISBR() {
                    return amounttodisbr;
                }

                /**
                 * Sets the value of the amounttodisbr property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMOUNTTODISBR(BigDecimal value) {
                    this.amounttodisbr = value;
                }

                /**
                 * Gets the value of the schedulelinkage property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULELINKAGE() {
                    return schedulelinkage;
                }

                /**
                 * Sets the value of the schedulelinkage property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULELINKAGE(XMLGregorianCalendar value) {
                    this.schedulelinkage = value;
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
             *         &lt;element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
                "formulaname",
                "scheduletype",
                "schedulestdate",
                "duedate",
                "gracedays",
                "origamountdue",
                "amtdue",
                "adjamount",
                "amtsett",
                "amountoverdue",
                "accramt",
                "settlementccy",
                "amtlcy",
                "dlyavgamt",
                "emiamt",
                "scheduleflag",
                "iswaive",
                "eventseqno",
                "schedulelinkage",
                "iscap",
                "processno",
                "amtreadjusted",
                "suspamtdue",
                "suspamtsettled",
                "suspamtlcy",
                "suspreadamt",
                "suspreadsettled",
                "lastsuspxrate",
                "readjsettled",
                "lastreadjxrate",
                "adjsettled",
                "schstatus",
                "accountgl",
                "lastpmntvaluedate",
                "retrystartdate",
                "moraint",
                "scheduleno",
                "writeoffamt",
                "amountwaived",
                "irrapplicable",
                "listdays",
                "listavgamt",
                "amortprinc"
            })
            public static class SCHEDULE {

                @XmlElement(name = "FORMULA_NAME")
                protected String formulaname;
                @XmlElement(name = "SCHEDULE_TYPE")
                protected String scheduletype;
                @XmlElement(name = "SCHEDULE_ST_DATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulestdate;
                @XmlElement(name = "DUEDATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar duedate;
                @XmlElement(name = "GRACEDAYS")
                protected BigDecimal gracedays;
                @XmlElement(name = "ORIG_AMOUNT_DUE")
                protected BigDecimal origamountdue;
                @XmlElement(name = "AMTDUE")
                protected BigDecimal amtdue;
                @XmlElement(name = "ADJ_AMOUNT")
                protected BigDecimal adjamount;
                @XmlElement(name = "AMTSETT")
                protected BigDecimal amtsett;
                @XmlElement(name = "AMOUNT_OVERDUE")
                protected BigDecimal amountoverdue;
                @XmlElement(name = "ACCRAMT")
                protected BigDecimal accramt;
                @XmlElement(name = "SETTLEMENT_CCY")
                protected String settlementccy;
                @XmlElement(name = "AMTLCY")
                protected BigDecimal amtlcy;
                @XmlElement(name = "DLY_AVG_AMT")
                protected BigDecimal dlyavgamt;
                @XmlElement(name = "EMIAMT")
                protected BigDecimal emiamt;
                @XmlElement(name = "SCHEDULE_FLAG")
                protected String scheduleflag;
                @XmlElement(name = "ISWAIVE")
                protected String iswaive;
                @XmlElement(name = "EVENT_SEQ_NO")
                protected BigDecimal eventseqno;
                @XmlElement(name = "SCHEDULE_LINKAGE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulelinkage;
                @XmlElement(name = "ISCAP")
                protected String iscap;
                @XmlElement(name = "PROCESS_NO")
                protected BigDecimal processno;
                @XmlElement(name = "AMTREADJUSTED")
                protected BigDecimal amtreadjusted;
                @XmlElement(name = "SUSP_AMT_DUE")
                protected BigDecimal suspamtdue;
                @XmlElement(name = "SUSP_AMT_SETTLED")
                protected BigDecimal suspamtsettled;
                @XmlElement(name = "SUSP_AMT_LCY")
                protected BigDecimal suspamtlcy;
                @XmlElement(name = "SUSP_READ_AMT")
                protected BigDecimal suspreadamt;
                @XmlElement(name = "SUSP_READ_SETTLED")
                protected BigDecimal suspreadsettled;
                @XmlElement(name = "LAST_SUSP_XRATE")
                protected BigDecimal lastsuspxrate;
                @XmlElement(name = "READJ_SETTLED")
                protected BigDecimal readjsettled;
                @XmlElement(name = "LAST_READJ_XRATE")
                protected BigDecimal lastreadjxrate;
                @XmlElement(name = "ADJ_SETTLED")
                protected BigDecimal adjsettled;
                @XmlElement(name = "SCHSTATUS")
                protected String schstatus;
                @XmlElement(name = "ACCOUNT_GL")
                protected String accountgl;
                @XmlElement(name = "LAST_PMNT_VALUE_DATE")
                protected String lastpmntvaluedate;
                @XmlElement(name = "RETRY_START_DATE")
                protected String retrystartdate;
                @XmlElement(name = "MORA_INT")
                protected String moraint;
                @XmlElement(name = "SCHEDULE_NO")
                protected BigDecimal scheduleno;
                @XmlElement(name = "WRITEOFF_AMT")
                protected BigDecimal writeoffamt;
                @XmlElement(name = "AMOUNT_WAIVED")
                protected BigDecimal amountwaived;
                @XmlElement(name = "IRR_APPLICABLE")
                protected String irrapplicable;
                @XmlElement(name = "LIST_DAYS")
                protected String listdays;
                @XmlElement(name = "LIST_AVG_AMT")
                protected String listavgamt;
                @XmlElement(name = "AMORT_PRINC")
                protected BigDecimal amortprinc;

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
                 * Gets the value of the schedulestdate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULESTDATE() {
                    return schedulestdate;
                }

                /**
                 * Sets the value of the schedulestdate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULESTDATE(XMLGregorianCalendar value) {
                    this.schedulestdate = value;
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
                 * Gets the value of the origamountdue property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getORIGAMOUNTDUE() {
                    return origamountdue;
                }

                /**
                 * Sets the value of the origamountdue property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setORIGAMOUNTDUE(BigDecimal value) {
                    this.origamountdue = value;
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
                 * Gets the value of the adjamount property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getADJAMOUNT() {
                    return adjamount;
                }

                /**
                 * Sets the value of the adjamount property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setADJAMOUNT(BigDecimal value) {
                    this.adjamount = value;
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
                 * Gets the value of the amountoverdue property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMOUNTOVERDUE() {
                    return amountoverdue;
                }

                /**
                 * Sets the value of the amountoverdue property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMOUNTOVERDUE(BigDecimal value) {
                    this.amountoverdue = value;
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
                 * Gets the value of the settlementccy property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSETTLEMENTCCY() {
                    return settlementccy;
                }

                /**
                 * Sets the value of the settlementccy property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSETTLEMENTCCY(String value) {
                    this.settlementccy = value;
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
                 * Gets the value of the dlyavgamt property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getDLYAVGAMT() {
                    return dlyavgamt;
                }

                /**
                 * Sets the value of the dlyavgamt property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setDLYAVGAMT(BigDecimal value) {
                    this.dlyavgamt = value;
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
                 * Gets the value of the schedulelinkage property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULELINKAGE() {
                    return schedulelinkage;
                }

                /**
                 * Sets the value of the schedulelinkage property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULELINKAGE(XMLGregorianCalendar value) {
                    this.schedulelinkage = value;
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
                 * Gets the value of the suspamtdue property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSUSPAMTDUE() {
                    return suspamtdue;
                }

                /**
                 * Sets the value of the suspamtdue property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSUSPAMTDUE(BigDecimal value) {
                    this.suspamtdue = value;
                }

                /**
                 * Gets the value of the suspamtsettled property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSUSPAMTSETTLED() {
                    return suspamtsettled;
                }

                /**
                 * Sets the value of the suspamtsettled property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSUSPAMTSETTLED(BigDecimal value) {
                    this.suspamtsettled = value;
                }

                /**
                 * Gets the value of the suspamtlcy property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSUSPAMTLCY() {
                    return suspamtlcy;
                }

                /**
                 * Sets the value of the suspamtlcy property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSUSPAMTLCY(BigDecimal value) {
                    this.suspamtlcy = value;
                }

                /**
                 * Gets the value of the suspreadamt property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSUSPREADAMT() {
                    return suspreadamt;
                }

                /**
                 * Sets the value of the suspreadamt property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSUSPREADAMT(BigDecimal value) {
                    this.suspreadamt = value;
                }

                /**
                 * Gets the value of the suspreadsettled property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSUSPREADSETTLED() {
                    return suspreadsettled;
                }

                /**
                 * Sets the value of the suspreadsettled property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSUSPREADSETTLED(BigDecimal value) {
                    this.suspreadsettled = value;
                }

                /**
                 * Gets the value of the lastsuspxrate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getLASTSUSPXRATE() {
                    return lastsuspxrate;
                }

                /**
                 * Sets the value of the lastsuspxrate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setLASTSUSPXRATE(BigDecimal value) {
                    this.lastsuspxrate = value;
                }

                /**
                 * Gets the value of the readjsettled property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getREADJSETTLED() {
                    return readjsettled;
                }

                /**
                 * Sets the value of the readjsettled property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setREADJSETTLED(BigDecimal value) {
                    this.readjsettled = value;
                }

                /**
                 * Gets the value of the lastreadjxrate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getLASTREADJXRATE() {
                    return lastreadjxrate;
                }

                /**
                 * Sets the value of the lastreadjxrate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setLASTREADJXRATE(BigDecimal value) {
                    this.lastreadjxrate = value;
                }

                /**
                 * Gets the value of the adjsettled property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getADJSETTLED() {
                    return adjsettled;
                }

                /**
                 * Sets the value of the adjsettled property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setADJSETTLED(BigDecimal value) {
                    this.adjsettled = value;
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
                 * Gets the value of the accountgl property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getACCOUNTGL() {
                    return accountgl;
                }

                /**
                 * Sets the value of the accountgl property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setACCOUNTGL(String value) {
                    this.accountgl = value;
                }

                /**
                 * Gets the value of the lastpmntvaluedate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getLASTPMNTVALUEDATE() {
                    return lastpmntvaluedate;
                }

                /**
                 * Sets the value of the lastpmntvaluedate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setLASTPMNTVALUEDATE(String value) {
                    this.lastpmntvaluedate = value;
                }

                /**
                 * Gets the value of the retrystartdate property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getRETRYSTARTDATE() {
                    return retrystartdate;
                }

                /**
                 * Sets the value of the retrystartdate property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setRETRYSTARTDATE(String value) {
                    this.retrystartdate = value;
                }

                /**
                 * Gets the value of the moraint property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getMORAINT() {
                    return moraint;
                }

                /**
                 * Sets the value of the moraint property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setMORAINT(String value) {
                    this.moraint = value;
                }

                /**
                 * Gets the value of the scheduleno property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSCHEDULENO() {
                    return scheduleno;
                }

                /**
                 * Sets the value of the scheduleno property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSCHEDULENO(BigDecimal value) {
                    this.scheduleno = value;
                }

                /**
                 * Gets the value of the writeoffamt property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getWRITEOFFAMT() {
                    return writeoffamt;
                }

                /**
                 * Sets the value of the writeoffamt property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setWRITEOFFAMT(BigDecimal value) {
                    this.writeoffamt = value;
                }

                /**
                 * Gets the value of the amountwaived property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMOUNTWAIVED() {
                    return amountwaived;
                }

                /**
                 * Sets the value of the amountwaived property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMOUNTWAIVED(BigDecimal value) {
                    this.amountwaived = value;
                }

                /**
                 * Gets the value of the irrapplicable property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getIRRAPPLICABLE() {
                    return irrapplicable;
                }

                /**
                 * Sets the value of the irrapplicable property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setIRRAPPLICABLE(String value) {
                    this.irrapplicable = value;
                }

                /**
                 * Gets the value of the listdays property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getLISTDAYS() {
                    return listdays;
                }

                /**
                 * Sets the value of the listdays property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setLISTDAYS(String value) {
                    this.listdays = value;
                }

                /**
                 * Gets the value of the listavgamt property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getLISTAVGAMT() {
                    return listavgamt;
                }

                /**
                 * Sets the value of the listavgamt property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setLISTAVGAMT(String value) {
                    this.listavgamt = value;
                }

                /**
                 * Gets the value of the amortprinc property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMORTPRINC() {
                    return amortprinc;
                }

                /**
                 * Sets the value of the amortprinc property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMORTPRINC(BigDecimal value) {
                    this.amortprinc = value;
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
         *         &lt;element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FORMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="GENERATION_TIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "eventcode",
            "eventseqno",
            "msgtype",
            "dcn",
            "suppress",
            "priority",
            "format",
            "generationtime"
        })
        public static class EVENTADVICES {

            @XmlElement(name = "EVENT_CODE")
            protected String eventcode;
            @XmlElement(name = "EVENT_SEQ_NO")
            protected BigDecimal eventseqno;
            @XmlElement(name = "MSG_TYPE")
            protected String msgtype;
            @XmlElement(name = "DCN")
            protected String dcn;
            @XmlElement(name = "SUPPRESS")
            protected String suppress;
            @XmlElement(name = "PRIORITY")
            protected String priority;
            @XmlElement(name = "FORMAT")
            protected String format;
            @XmlElement(name = "GENERATION_TIME")
            protected String generationtime;

            /**
             * Gets the value of the eventcode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEVENTCODE() {
                return eventcode;
            }

            /**
             * Sets the value of the eventcode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEVENTCODE(String value) {
                this.eventcode = value;
            }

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
             * Gets the value of the dcn property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDCN() {
                return dcn;
            }

            /**
             * Sets the value of the dcn property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDCN(String value) {
                this.dcn = value;
            }

            /**
             * Gets the value of the suppress property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSUPPRESS() {
                return suppress;
            }

            /**
             * Sets the value of the suppress property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSUPPRESS(String value) {
                this.suppress = value;
            }

            /**
             * Gets the value of the priority property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRIORITY() {
                return priority;
            }

            /**
             * Sets the value of the priority property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRIORITY(String value) {
                this.priority = value;
            }

            /**
             * Gets the value of the format property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFORMAT() {
                return format;
            }

            /**
             * Sets the value of the format property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFORMAT(String value) {
                this.format = value;
            }

            /**
             * Gets the value of the generationtime property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGENERATIONTIME() {
                return generationtime;
            }

            /**
             * Sets the value of the generationtime property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGENERATIONTIME(String value) {
                this.generationtime = value;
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
         *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "accno",
            "brn",
            "period"
        })
        public static class HOLIDAYPRD {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "PERIOD")
            protected String period;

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
         *         &lt;element name="AMT_BLOCK_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "amtblockno",
            "secportion",
            "custid"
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
            @XmlElement(name = "AMT_BLOCK_NO")
            protected BigDecimal amtblockno;
            @XmlElement(name = "SECPORTION")
            protected BigDecimal secportion;
            @XmlElement(name = "CUSTID")
            protected String custid;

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
             * Gets the value of the amtblockno property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTBLOCKNO() {
                return amtblockno;
            }

            /**
             * Sets the value of the amtblockno property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTBLOCKNO(BigDecimal value) {
                this.amtblockno = value;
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
         *         &lt;element name="MISDETAILS" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REFXRT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
         *                   &lt;element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
         *                   &lt;element name="LINKGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
         *                   &lt;element name="FUNDMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FUNDMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FUNDMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FUNDMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FUNDMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FUNDMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FUNDMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FUNDMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FUNDMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="FUNDMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="COMPMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="COMPMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="COMPMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="COMPMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="COMPMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="COMPMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="COMPMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="COMPMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="COMPMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="COMPMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TXNMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TXNMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TXNMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TXNMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TXNMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TXNMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TXNMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TXNMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TXNMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TXNMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "misdetails"
        })
        public static class MISMASTER {

            @XmlElement(name = "MISDETAILS")
            protected List<SaveRenogFSResponse.ROLLLOANDET.MISMASTER.MISDETAILS> misdetails;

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
             * {@link SaveRenogFSResponse.ROLLLOANDET.MISMASTER.MISDETAILS }
             * 
             * 
             */
            public List<SaveRenogFSResponse.ROLLLOANDET.MISMASTER.MISDETAILS> getMISDETAILS() {
                if (misdetails == null) {
                    misdetails = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.MISMASTER.MISDETAILS>();
                }
                return this.misdetails;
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
             *         &lt;element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REFXRT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
             *         &lt;element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
             *         &lt;element name="LINKGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
             *         &lt;element name="FUNDMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FUNDMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FUNDMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FUNDMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FUNDMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FUNDMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FUNDMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FUNDMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FUNDMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="FUNDMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="COMPMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="COMPMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="COMPMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="COMPMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="COMPMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="COMPMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="COMPMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="COMPMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="COMPMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="COMPMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TXNMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TXNMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TXNMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TXNMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TXNMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TXNMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TXNMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TXNMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TXNMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TXNMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
                "branch",
                "custno",
                "misgrp",
                "relref",
                "relacc",
                "mishd",
                "poolcd",
                "refrt",
                "refrttype",
                "refxrt",
                "calcmeth",
                "misgrptxn",
                "refrtcd",
                "refrtsprd",
                "fundmis1",
                "fundmis2",
                "fundmis3",
                "fundmis4",
                "fundmis5",
                "fundmis6",
                "fundmis7",
                "fundmis8",
                "fundmis9",
                "fundmis10",
                "misgrpcomp",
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
                "linkgrp",
                "ccy",
                "rtflag",
                "procflg",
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
                "fundmis1LBL1",
                "fundmis2LBL2",
                "fundmis3LBL3",
                "fundmis4LBL4",
                "fundmis5LBL5",
                "fundmis6LBL6",
                "fundmis7LBL7",
                "fundmis8LBL8",
                "fundmis9LBL9",
                "fundmis10LBL10",
                "compmis1LBL1",
                "compmis2LBL2",
                "compmis3LBL3",
                "compmis4LBL4",
                "compmis5LBL5",
                "compmis6LBL6",
                "compmis7LBL7",
                "compmis8LBL8",
                "compmis9LBL9",
                "compmis10LBL10",
                "txnmis1LBL1",
                "txnmis2LBL2",
                "txnmis3LBL3",
                "txnmis4LBL4",
                "txnmis5LBL5",
                "txnmis6LBL6",
                "txnmis7LBL7",
                "txnmis8LBL8",
                "txnmis9LBL9",
                "txnmis10LBL10"
            })
            public static class MISDETAILS {

                @XmlElement(name = "BRANCH")
                protected String branch;
                @XmlElement(name = "CUSTNO")
                protected String custno;
                @XmlElement(name = "MISGRP")
                protected String misgrp;
                @XmlElement(name = "RELREF")
                protected String relref;
                @XmlElement(name = "RELACC")
                protected String relacc;
                @XmlElement(name = "MISHD")
                protected String mishd;
                @XmlElement(name = "POOLCD")
                protected String poolcd;
                @XmlElement(name = "REFRT")
                protected BigDecimal refrt;
                @XmlElement(name = "REFRTTYPE")
                protected String refrttype;
                @XmlElement(name = "REFXRT")
                protected String refxrt;
                @XmlElement(name = "CALCMETH")
                protected String calcmeth;
                @XmlElement(name = "MISGRPTXN")
                protected String misgrptxn;
                @XmlElement(name = "REFRTCD")
                protected String refrtcd;
                @XmlElement(name = "REFRTSPRD")
                protected BigDecimal refrtsprd;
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
                @XmlElement(name = "MISGRPCOMP")
                protected String misgrpcomp;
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
                @XmlElement(name = "LINKGRP")
                protected String linkgrp;
                @XmlElement(name = "CCY")
                protected String ccy;
                @XmlElement(name = "RTFLAG")
                protected String rtflag;
                @XmlElement(name = "PROCFLG")
                protected String procflg;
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
                @XmlElement(name = "FUNDMIS1LBL1")
                protected String fundmis1LBL1;
                @XmlElement(name = "FUNDMIS2LBL2")
                protected String fundmis2LBL2;
                @XmlElement(name = "FUNDMIS3LBL3")
                protected String fundmis3LBL3;
                @XmlElement(name = "FUNDMIS4LBL4")
                protected String fundmis4LBL4;
                @XmlElement(name = "FUNDMIS5LBL5")
                protected String fundmis5LBL5;
                @XmlElement(name = "FUNDMIS6LBL6")
                protected String fundmis6LBL6;
                @XmlElement(name = "FUNDMIS7LBL7")
                protected String fundmis7LBL7;
                @XmlElement(name = "FUNDMIS8LBL8")
                protected String fundmis8LBL8;
                @XmlElement(name = "FUNDMIS9LBL9")
                protected String fundmis9LBL9;
                @XmlElement(name = "FUNDMIS10LBL10")
                protected String fundmis10LBL10;
                @XmlElement(name = "COMPMIS1LBL1")
                protected String compmis1LBL1;
                @XmlElement(name = "COMPMIS2LBL2")
                protected String compmis2LBL2;
                @XmlElement(name = "COMPMIS3LBL3")
                protected String compmis3LBL3;
                @XmlElement(name = "COMPMIS4LBL4")
                protected String compmis4LBL4;
                @XmlElement(name = "COMPMIS5LBL5")
                protected String compmis5LBL5;
                @XmlElement(name = "COMPMIS6LBL6")
                protected String compmis6LBL6;
                @XmlElement(name = "COMPMIS7LBL7")
                protected String compmis7LBL7;
                @XmlElement(name = "COMPMIS8LBL8")
                protected String compmis8LBL8;
                @XmlElement(name = "COMPMIS9LBL9")
                protected String compmis9LBL9;
                @XmlElement(name = "COMPMIS10LBL10")
                protected String compmis10LBL10;
                @XmlElement(name = "TXNMIS1LBL1")
                protected String txnmis1LBL1;
                @XmlElement(name = "TXNMIS2LBL2")
                protected String txnmis2LBL2;
                @XmlElement(name = "TXNMIS3LBL3")
                protected String txnmis3LBL3;
                @XmlElement(name = "TXNMIS4LBL4")
                protected String txnmis4LBL4;
                @XmlElement(name = "TXNMIS5LBL5")
                protected String txnmis5LBL5;
                @XmlElement(name = "TXNMIS6LBL6")
                protected String txnmis6LBL6;
                @XmlElement(name = "TXNMIS7LBL7")
                protected String txnmis7LBL7;
                @XmlElement(name = "TXNMIS8LBL8")
                protected String txnmis8LBL8;
                @XmlElement(name = "TXNMIS9LBL9")
                protected String txnmis9LBL9;
                @XmlElement(name = "TXNMIS10LBL10")
                protected String txnmis10LBL10;

                /**
                 * Gets the value of the branch property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBRANCH() {
                    return branch;
                }

                /**
                 * Sets the value of the branch property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBRANCH(String value) {
                    this.branch = value;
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
                 * Gets the value of the refxrt property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREFXRT() {
                    return refxrt;
                }

                /**
                 * Sets the value of the refxrt property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREFXRT(String value) {
                    this.refxrt = value;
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
                 * Gets the value of the linkgrp property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getLINKGRP() {
                    return linkgrp;
                }

                /**
                 * Sets the value of the linkgrp property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setLINKGRP(String value) {
                    this.linkgrp = value;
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
                 * Gets the value of the fundmis1LBL1 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS1LBL1() {
                    return fundmis1LBL1;
                }

                /**
                 * Sets the value of the fundmis1LBL1 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS1LBL1(String value) {
                    this.fundmis1LBL1 = value;
                }

                /**
                 * Gets the value of the fundmis2LBL2 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS2LBL2() {
                    return fundmis2LBL2;
                }

                /**
                 * Sets the value of the fundmis2LBL2 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS2LBL2(String value) {
                    this.fundmis2LBL2 = value;
                }

                /**
                 * Gets the value of the fundmis3LBL3 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS3LBL3() {
                    return fundmis3LBL3;
                }

                /**
                 * Sets the value of the fundmis3LBL3 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS3LBL3(String value) {
                    this.fundmis3LBL3 = value;
                }

                /**
                 * Gets the value of the fundmis4LBL4 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS4LBL4() {
                    return fundmis4LBL4;
                }

                /**
                 * Sets the value of the fundmis4LBL4 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS4LBL4(String value) {
                    this.fundmis4LBL4 = value;
                }

                /**
                 * Gets the value of the fundmis5LBL5 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS5LBL5() {
                    return fundmis5LBL5;
                }

                /**
                 * Sets the value of the fundmis5LBL5 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS5LBL5(String value) {
                    this.fundmis5LBL5 = value;
                }

                /**
                 * Gets the value of the fundmis6LBL6 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS6LBL6() {
                    return fundmis6LBL6;
                }

                /**
                 * Sets the value of the fundmis6LBL6 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS6LBL6(String value) {
                    this.fundmis6LBL6 = value;
                }

                /**
                 * Gets the value of the fundmis7LBL7 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS7LBL7() {
                    return fundmis7LBL7;
                }

                /**
                 * Sets the value of the fundmis7LBL7 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS7LBL7(String value) {
                    this.fundmis7LBL7 = value;
                }

                /**
                 * Gets the value of the fundmis8LBL8 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS8LBL8() {
                    return fundmis8LBL8;
                }

                /**
                 * Sets the value of the fundmis8LBL8 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS8LBL8(String value) {
                    this.fundmis8LBL8 = value;
                }

                /**
                 * Gets the value of the fundmis9LBL9 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS9LBL9() {
                    return fundmis9LBL9;
                }

                /**
                 * Sets the value of the fundmis9LBL9 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS9LBL9(String value) {
                    this.fundmis9LBL9 = value;
                }

                /**
                 * Gets the value of the fundmis10LBL10 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS10LBL10() {
                    return fundmis10LBL10;
                }

                /**
                 * Sets the value of the fundmis10LBL10 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS10LBL10(String value) {
                    this.fundmis10LBL10 = value;
                }

                /**
                 * Gets the value of the compmis1LBL1 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS1LBL1() {
                    return compmis1LBL1;
                }

                /**
                 * Sets the value of the compmis1LBL1 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS1LBL1(String value) {
                    this.compmis1LBL1 = value;
                }

                /**
                 * Gets the value of the compmis2LBL2 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS2LBL2() {
                    return compmis2LBL2;
                }

                /**
                 * Sets the value of the compmis2LBL2 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS2LBL2(String value) {
                    this.compmis2LBL2 = value;
                }

                /**
                 * Gets the value of the compmis3LBL3 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS3LBL3() {
                    return compmis3LBL3;
                }

                /**
                 * Sets the value of the compmis3LBL3 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS3LBL3(String value) {
                    this.compmis3LBL3 = value;
                }

                /**
                 * Gets the value of the compmis4LBL4 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS4LBL4() {
                    return compmis4LBL4;
                }

                /**
                 * Sets the value of the compmis4LBL4 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS4LBL4(String value) {
                    this.compmis4LBL4 = value;
                }

                /**
                 * Gets the value of the compmis5LBL5 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS5LBL5() {
                    return compmis5LBL5;
                }

                /**
                 * Sets the value of the compmis5LBL5 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS5LBL5(String value) {
                    this.compmis5LBL5 = value;
                }

                /**
                 * Gets the value of the compmis6LBL6 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS6LBL6() {
                    return compmis6LBL6;
                }

                /**
                 * Sets the value of the compmis6LBL6 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS6LBL6(String value) {
                    this.compmis6LBL6 = value;
                }

                /**
                 * Gets the value of the compmis7LBL7 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS7LBL7() {
                    return compmis7LBL7;
                }

                /**
                 * Sets the value of the compmis7LBL7 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS7LBL7(String value) {
                    this.compmis7LBL7 = value;
                }

                /**
                 * Gets the value of the compmis8LBL8 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS8LBL8() {
                    return compmis8LBL8;
                }

                /**
                 * Sets the value of the compmis8LBL8 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS8LBL8(String value) {
                    this.compmis8LBL8 = value;
                }

                /**
                 * Gets the value of the compmis9LBL9 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS9LBL9() {
                    return compmis9LBL9;
                }

                /**
                 * Sets the value of the compmis9LBL9 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS9LBL9(String value) {
                    this.compmis9LBL9 = value;
                }

                /**
                 * Gets the value of the compmis10LBL10 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS10LBL10() {
                    return compmis10LBL10;
                }

                /**
                 * Sets the value of the compmis10LBL10 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS10LBL10(String value) {
                    this.compmis10LBL10 = value;
                }

                /**
                 * Gets the value of the txnmis1LBL1 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS1LBL1() {
                    return txnmis1LBL1;
                }

                /**
                 * Sets the value of the txnmis1LBL1 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS1LBL1(String value) {
                    this.txnmis1LBL1 = value;
                }

                /**
                 * Gets the value of the txnmis2LBL2 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS2LBL2() {
                    return txnmis2LBL2;
                }

                /**
                 * Sets the value of the txnmis2LBL2 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS2LBL2(String value) {
                    this.txnmis2LBL2 = value;
                }

                /**
                 * Gets the value of the txnmis3LBL3 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS3LBL3() {
                    return txnmis3LBL3;
                }

                /**
                 * Sets the value of the txnmis3LBL3 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS3LBL3(String value) {
                    this.txnmis3LBL3 = value;
                }

                /**
                 * Gets the value of the txnmis4LBL4 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS4LBL4() {
                    return txnmis4LBL4;
                }

                /**
                 * Sets the value of the txnmis4LBL4 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS4LBL4(String value) {
                    this.txnmis4LBL4 = value;
                }

                /**
                 * Gets the value of the txnmis5LBL5 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS5LBL5() {
                    return txnmis5LBL5;
                }

                /**
                 * Sets the value of the txnmis5LBL5 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS5LBL5(String value) {
                    this.txnmis5LBL5 = value;
                }

                /**
                 * Gets the value of the txnmis6LBL6 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS6LBL6() {
                    return txnmis6LBL6;
                }

                /**
                 * Sets the value of the txnmis6LBL6 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS6LBL6(String value) {
                    this.txnmis6LBL6 = value;
                }

                /**
                 * Gets the value of the txnmis7LBL7 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS7LBL7() {
                    return txnmis7LBL7;
                }

                /**
                 * Sets the value of the txnmis7LBL7 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS7LBL7(String value) {
                    this.txnmis7LBL7 = value;
                }

                /**
                 * Gets the value of the txnmis8LBL8 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS8LBL8() {
                    return txnmis8LBL8;
                }

                /**
                 * Sets the value of the txnmis8LBL8 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS8LBL8(String value) {
                    this.txnmis8LBL8 = value;
                }

                /**
                 * Gets the value of the txnmis9LBL9 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS9LBL9() {
                    return txnmis9LBL9;
                }

                /**
                 * Sets the value of the txnmis9LBL9 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS9LBL9(String value) {
                    this.txnmis9LBL9 = value;
                }

                /**
                 * Gets the value of the txnmis10LBL10 property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS10LBL10() {
                    return txnmis10LBL10;
                }

                /**
                 * Sets the value of the txnmis10LBL10 property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS10LBL10(String value) {
                    this.txnmis10LBL10 = value;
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
         *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "accno",
            "brn",
            "custid",
            "custname",
            "resp",
            "liabpercnt",
            "liabamt",
            "effdt"
        })
        public static class OTHAPPLCNT {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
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
         *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "accno",
            "brn",
            "prtyp",
            "prid",
            "benefcif",
            "priority"
        })
        public static class PROMOTIONS {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "PRTYP")
            protected String prtyp;
            @XmlElement(name = "PRID")
            protected String prid;
            @XmlElement(name = "BENEFCIF")
            protected String benefcif;
            @XmlElement(name = "PRIORITY")
            protected BigDecimal priority;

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
         *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "accno",
            "brn",
            "esn",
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
        public static class REMARK {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "ESN")
            protected BigDecimal esn;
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
         *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "accno",
            "brn",
            "compname"
        })
        public static class ROLLCOMP {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "COMPNAME")
            protected String compname;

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
         *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="UDEVALS" maxOccurs="unbounded" minOccurs="0"&gt;
         *           &lt;complexType&gt;
         *             &lt;complexContent&gt;
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
         *                 &lt;sequence&gt;
         *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *                   &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *                   &lt;element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *                   &lt;element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "accno",
            "brn",
            "effdt",
            "udevals"
        })
        public static class UDEDET {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "EFFDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar effdt;
            @XmlElement(name = "UDEVALS")
            protected List<SaveRenogFSResponse.ROLLLOANDET.UDEDET.UDEVALS> udevals;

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
             * {@link SaveRenogFSResponse.ROLLLOANDET.UDEDET.UDEVALS }
             * 
             * 
             */
            public List<SaveRenogFSResponse.ROLLLOANDET.UDEDET.UDEVALS> getUDEVALS() {
                if (udevals == null) {
                    udevals = new ArrayList<SaveRenogFSResponse.ROLLLOANDET.UDEDET.UDEVALS>();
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
             *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
             *         &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
             *         &lt;element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
             *         &lt;element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
                "accno",
                "brn",
                "effdt",
                "udeid",
                "udeval",
                "ratecd",
                "tdbranch",
                "codeuse",
                "ratetyp",
                "resolval",
                "ratebasis"
            })
            public static class UDEVALS {

                @XmlElement(name = "ACCNO")
                protected String accno;
                @XmlElement(name = "BRN")
                protected String brn;
                @XmlElement(name = "EFFDT")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar effdt;
                @XmlElement(name = "UDEID")
                protected String udeid;
                @XmlElement(name = "UDEVAL")
                protected BigDecimal udeval;
                @XmlElement(name = "RATECD")
                protected String ratecd;
                @XmlElement(name = "TD_BRANCH")
                protected String tdbranch;
                @XmlElement(name = "CODEUSE")
                protected String codeuse;
                @XmlElement(name = "RATETYP")
                protected String ratetyp;
                @XmlElement(name = "RESOLVAL")
                protected BigDecimal resolval;
                @XmlElement(name = "RATE_BASIS")
                protected String ratebasis;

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
