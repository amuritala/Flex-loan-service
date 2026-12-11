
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
 * <p>Java class for CommitVami-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CommitVami-Full-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="APPLNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PROD" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="PRODCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="USERDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SUBSIDYCUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="AMTFINANCED" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="MATTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NETPRIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="INDEXXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="BILLREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="COMMITTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LOANTOVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="AMTAVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="BILL_DUE_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="AUTOMANROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SCHBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="UDEROLLOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ROLLOVERTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="PASSBOOKFAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ATMFAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="TRACKRECEVALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="TRACKRECEVMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AMENDPASTPAIDSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CHEQUEBOOKFAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LIQDBACKVALUESCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LIQCOMPDATESFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RETRIESALIQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="PARTIALLIQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ALIQREVPMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ROLLBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ROLLALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NOTARYAUTOCONF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="DOWNPAYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="PRIMAPPLID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="INTERINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="INTERCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PACKCREDIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="STOPDSBR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RECALCANNUITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ALLOWBLKPMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NOOFINS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="FREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="INSSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="DRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ROUTINGNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="UPSOURCECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="GIROMODECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="GIROSVCCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERACCCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EXTACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EXTACCNAMECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EXTACCDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EXTACCNAMEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="GIROMODEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="GIROSVCDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERACCDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CALCGP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MAKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CHECHKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="VERSION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="DERIVED_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="RESIDUALVALBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RESIDUALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="RESIDUALAUTOLIQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LEASETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LEASEPAYMENTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="INTERESTSUBSIDYLOAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RESIDUALSUBSIDYALLOW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RESIDUALSUBSIDYVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="SUPPLIERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="FAASSETREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="INSURANCECOMPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LEASEEXTEND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="CALCREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BACKVALEFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="RATECODEPREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ALLOWBACKPERIODENTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="INTSTMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RESIDUALAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="NEXTACCRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="HASPROB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AMTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="STOPACCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="FUNDEDSTAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="AMORTIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RECALCACCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ARVNAPPLIED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LINKEDREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LINKAGETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CUTOFFTRANS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="DELINQUENCYST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EXECUTIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="MIGRATIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="USGTST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LASTINTRAACCRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="LOANTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LINEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PRIMAPPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ACCNOVAMD" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="BRNVAMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EFFDTVAMD" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *         &lt;element name="STATUS_CHANGE_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Promotions" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="BENCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PROMOTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROMOID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Account-Stats" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXPECTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="OUTSTANDING" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ADVANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Othr-Applicants" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RESPONSIBILITY" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="LIABILITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="LIABILITYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EFFECDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Hol-Periods" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="HOLPERDS" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Effec-Date" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *                   &lt;element name="Ude-Vals" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                             &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CODEUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="RESOLVEDVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
 *         &lt;element name="Roll-Comp" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Ude-Rate-Date" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="PERIODSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="PERIODENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Checklist" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="CHECKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Remarks" minOccurs="0"&gt;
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
 *         &lt;element name="Components" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIROMODECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIROSERVICECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIRONUMBERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACCNAMECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBRNCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACCNAMEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBRNCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGPRDCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SECTORCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDDURINGINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDDURINGROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UPLDSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UPLDSOURCECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SVCACCAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="WAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIROMODEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIROSERVICEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIRONUMBERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTRUNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROUTINGNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDPOINTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGPRODCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SECTORCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTRUNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROUTINGNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDPOINTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SETTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRPAYMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CRPAYMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="Comp-Sch" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="PAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PMNTPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PAYDTLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BENBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BENNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPOUNDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="COMPOUNDMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="COMPOUNDYEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SCHTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="Acc-Sch-Cmp" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SETTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ORIGAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="LCYEQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="EMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ADJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LASTPMNTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="READJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="LASTREADJXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SUSPAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SUSPAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SUSPREADSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="AMORTPRINC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="Disbursals" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="DTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="MANUALAMTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *                             &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="AMTTODSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="AMTTODSBR_CUR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="Revisions" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *                             &lt;element name="APPLIEDFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
 *         &lt;element name="Chg-Comp" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIROMODECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIROSERVICECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIRONUMBERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACCNAMECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBRNCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTACCNAMEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGBRNCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGPRODCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SECTORCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDDURINGINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FUNDDURINGROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UPLDSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UPLDSOURCECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SVCACCAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="WAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIROMODEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIROSERVICEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GIRONUMBERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTRUNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROUTINGNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDPOINTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLGPRODCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SECTORCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSTRUNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ROUTINGNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENDPOINTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SETTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="Chg-Sch" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="SETTLEMENTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ORGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="LCYEQUI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHLINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTREADJUST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ADJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LASTPMTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="READJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="LASTREADJRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SUSPAMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SUSPAMTCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="SUSPREADSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="IRRAPPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="Chg-Dtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *                             &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                             &lt;element name="RECORDROWID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *         &lt;element name="Linkages" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LINKTYP" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMTBLKNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SECUREDPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LINKBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LINKSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="LINKCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CONVERTLINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CONVERTPAIDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Advices" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="EVNT" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Adv-Suppress" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Credit-Score" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="CREDIRSCORE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AUTOCRSCORE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AGENCYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXTCRSCORE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RULENAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Asset-Vehicle" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETBODY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="IDENTITYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Asset-Home" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OCCUPANCYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETWIDTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETLENGTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PURCHASEORDERNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GEOCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BNACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MSACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Asset-Valuations" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ASSET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="VALSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VALSUPPLEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VALEDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="WHOLESALEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="RETAILVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="USGLVL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="IMPACTUSGLVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="TOTVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Asset-Others" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETBODY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="IDENTITYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Asset-Prop" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="OFFSETMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="LENDMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VALCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPOWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PROPVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Financials" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FINANCETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FINSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="COMMENTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Liabilities" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="COMMENTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Other-Income" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="INCOMETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Udf" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="FLDCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDDATE6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FLDDATE7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Irr" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="IRR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="NPV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ACQTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CURNPVACCR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CALCNPV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="NPVCALCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Swift" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TRNSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COVRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHRGDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OURCORRESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RECVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTRIMINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTRIMINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTRIMINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTRIMINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTRIMINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RCVRCORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RCVRCORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RCVRCORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RCVRCORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RCVRCORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTRMDRY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTRMDRY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTRMDRY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTRMDRY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INTRMDRY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACCINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PYMTDTLS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PYMTDTLS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PYMTDTLS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PYMTDTLS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDRRCVRINFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDRRCVRINFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDRRCVRINFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDRRCVRINFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDRRCVRINFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SNDRRCVRINFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDRINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDRINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDRINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDRINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDRINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDRCUST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDRCUST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDRCUST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDRCUST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ORDRCUST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BNFINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BNFINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BNFINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BNFINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BNFINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ULTBENF1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ULTBENF2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ULTBENF3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ULTBENF4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ULTBENF5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BNFINST1CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BNFINST2CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BNFINST3CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BNFINST4CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BNFINST5CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGREP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGREP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Udf-Others" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="DESCCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR22" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR23" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR24" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR25" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR26" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR27" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR28" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR29" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR30" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR31" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR32" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR33" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR34" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR36" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR37" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR38" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR39" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR40" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR41" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR42" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR43" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR45" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR46" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR47" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR48" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESCCHAR49" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Unapplied-Amend" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="EFFDTUNAPP" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="VAMBESNUNAPP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="AMNDAPPUNAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AUTHSTATUNAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ACTSTATUSUNAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Summary" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ACCNOVAMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRNVAMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="APPLNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="UDFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CONTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Comit" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="DSBRFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MORTGAGEGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LSTDSBRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="LONMATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Comitdtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="COMSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="COMITEVNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LNKBRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LINKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="LINKEVNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LINKESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="LINKCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LINKCCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="COMTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="INCRFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMITBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Clvws-Account-Udf-Char" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="FLDNAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *                   &lt;element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="FLDNAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
 *                   &lt;element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FLDNAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Acc-Liq-Order" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="Liq-Order1" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="LIQ_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
 *         &lt;element name="Misdetails" type="{http://fcubs.ofss.com/service/FCUBSCLService}TxnMIS-Full-Type" minOccurs="0"/&gt;
 *         &lt;element name="TXNUDFDETAILS" type="{http://fcubs.ofss.com/service/FCUBSCLService}TXNUDFDETAILSType" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CommitVami-Full-Type", propOrder = {
    "accno",
    "brn",
    "applno",
    "prod",
    "prodcat",
    "userdefstat",
    "altaccno",
    "userrefno",
    "subsidycustid",
    "custid",
    "bookdt",
    "valdt",
    "matdt",
    "ccy",
    "amtfinanced",
    "mattyp",
    "netprin",
    "indexxrate",
    "billrefno",
    "committyp",
    "loantovalue",
    "amtavl",
    "billdueamt",
    "automanroll",
    "schbasis",
    "uderollover",
    "rollovertyp",
    "splamt",
    "passbookfac",
    "atmfac",
    "trackrecevaliq",
    "trackrecevmliq",
    "liquidationmode",
    "amendpastpaidsch",
    "chequebookfac",
    "liqdbackvaluesch",
    "liqcompdatesflg",
    "retriesaliq",
    "partialliqd",
    "aliqrevpmt",
    "rollby",
    "rollallowed",
    "notaryautoconf",
    "custname",
    "downpayamt",
    "origstdt",
    "primapplid",
    "interinit",
    "intercode",
    "packcredit",
    "stopdsbr",
    "recalcannuity",
    "allowblkpmt",
    "noofins",
    "emiamt",
    "duedateson",
    "freq",
    "frequnit",
    "insstdt",
    "drpaymode",
    "crpaymode",
    "crprodac",
    "craccbrn",
    "clgbkcr",
    "clgbrncr",
    "instnocr",
    "routingnocr",
    "endptcr",
    "clgprodcr",
    "sectorcr",
    "upsourcecr",
    "giromodecr",
    "girosvccr",
    "gironumcr",
    "payeracccr",
    "payerbkcr",
    "payerbrncr",
    "payeradd1CR",
    "payeradd2CR",
    "payeradd3CR",
    "payeradd4CR",
    "extaccnocr",
    "extaccnamecr",
    "pccatcr",
    "drprodac",
    "draccbrn",
    "extaccdr",
    "extaccnamedr",
    "clgbkdr",
    "clgbrndr",
    "pccatdr",
    "instnodr",
    "routingdr",
    "endptdr",
    "clgproddr",
    "sectordr",
    "upsourcedr",
    "giromodedr",
    "girosvcdr",
    "gironumdr",
    "payeraccdr",
    "payerbkdr",
    "payerbrndr",
    "payeradd1DR",
    "payeradd2DR",
    "payeradd3DR",
    "payeradd4DR",
    "cardno",
    "calcgp",
    "txnstat",
    "authstats",
    "makerid",
    "makerdt",
    "chechkerid",
    "checkerstamp",
    "version",
    "derivedstat",
    "processno",
    "residualvalbasis",
    "residualval",
    "residualautoliqd",
    "leasetype",
    "leasepaymenttype",
    "interestsubsidyloan",
    "residualsubsidyallow",
    "residualsubsidyvalue",
    "supplierid",
    "faassetref",
    "insurancecompcd",
    "leaseextend",
    "calcreqd",
    "backvaleffdt",
    "ratecodepref",
    "allowbackperiodentry",
    "intstmt",
    "residualamt",
    "nextaccrdt",
    "hasprob",
    "amtdsbr",
    "stopaccr",
    "fundedstat",
    "amortized",
    "recalcaccd",
    "arvnapplied",
    "linkedref",
    "linkagetype",
    "cutofftrans",
    "delinquencyst",
    "executiondt",
    "migrationdt",
    "usgtst",
    "lastintraaccrdt",
    "loantype",
    "lineid",
    "primappname",
    "accnovamd",
    "brnvamd",
    "effdtvamd",
    "statuschangemode",
    "promotions",
    "accountStats",
    "othrApplicants",
    "holPeriods",
    "effecDate",
    "rollComp",
    "udeRateDate",
    "checklist",
    "remarks",
    "components",
    "chgComp",
    "linkages",
    "advices",
    "advSuppress",
    "creditScore",
    "assetVehicle",
    "assetHome",
    "assetValuations",
    "assetOthers",
    "assetProp",
    "financials",
    "liabilities",
    "otherIncome",
    "udf",
    "irr",
    "swift",
    "udfOthers",
    "unappliedAmend",
    "summary",
    "comit",
    "comitdtls",
    "clvwsAccountUdfChar",
    "clvwsAccountUdfNum",
    "clvwsAccountUdfDat",
    "accLiqOrder",
    "misdetails",
    "txnudfdetails"
})
public class CommitVamiFullType {

    @XmlElement(name = "ACCNO")
    protected String accno;
    @XmlElement(name = "BRN")
    protected String brn;
    @XmlElement(name = "APPLNO")
    protected String applno;
    @XmlElement(name = "PROD", required = true)
    protected String prod;
    @XmlElement(name = "PRODCAT")
    protected String prodcat;
    @XmlElement(name = "USERDEFSTAT")
    protected String userdefstat;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "USERREFNO")
    protected String userrefno;
    @XmlElement(name = "SUBSIDYCUSTID")
    protected String subsidycustid;
    @XmlElement(name = "CUSTID", required = true)
    protected String custid;
    @XmlElement(name = "BOOKDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar bookdt;
    @XmlElement(name = "VALDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "MATDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar matdt;
    @XmlElement(name = "CCY", required = true)
    protected String ccy;
    @XmlElement(name = "AMTFINANCED", required = true)
    protected BigDecimal amtfinanced;
    @XmlElement(name = "MATTYP")
    protected String mattyp;
    @XmlElement(name = "NETPRIN")
    protected BigDecimal netprin;
    @XmlElement(name = "INDEXXRATE")
    protected BigDecimal indexxrate;
    @XmlElement(name = "BILLREFNO")
    protected String billrefno;
    @XmlElement(name = "COMMITTYP")
    protected String committyp;
    @XmlElement(name = "LOANTOVALUE")
    protected BigDecimal loantovalue;
    @XmlElement(name = "AMTAVL")
    protected BigDecimal amtavl;
    @XmlElement(name = "BILL_DUE_AMT")
    protected BigDecimal billdueamt;
    @XmlElement(name = "AUTOMANROLL")
    protected String automanroll;
    @XmlElement(name = "SCHBASIS")
    protected String schbasis;
    @XmlElement(name = "UDEROLLOVER")
    protected String uderollover;
    @XmlElement(name = "ROLLOVERTYP")
    protected String rollovertyp;
    @XmlElement(name = "SPLAMT")
    protected BigDecimal splamt;
    @XmlElement(name = "PASSBOOKFAC")
    protected String passbookfac;
    @XmlElement(name = "ATMFAC")
    protected String atmfac;
    @XmlElement(name = "TRACKRECEVALIQ")
    protected String trackrecevaliq;
    @XmlElement(name = "TRACKRECEVMLIQ")
    protected String trackrecevmliq;
    @XmlElement(name = "LIQUIDATION_MODE")
    protected String liquidationmode;
    @XmlElement(name = "AMENDPASTPAIDSCH")
    protected String amendpastpaidsch;
    @XmlElement(name = "CHEQUEBOOKFAC")
    protected String chequebookfac;
    @XmlElement(name = "LIQDBACKVALUESCH")
    protected String liqdbackvaluesch;
    @XmlElement(name = "LIQCOMPDATESFLG")
    protected String liqcompdatesflg;
    @XmlElement(name = "RETRIESALIQ")
    protected BigDecimal retriesaliq;
    @XmlElement(name = "PARTIALLIQD")
    protected String partialliqd;
    @XmlElement(name = "ALIQREVPMT")
    protected String aliqrevpmt;
    @XmlElement(name = "ROLLBY")
    protected String rollby;
    @XmlElement(name = "ROLLALLOWED")
    protected String rollallowed;
    @XmlElement(name = "NOTARYAUTOCONF")
    protected String notaryautoconf;
    @XmlElement(name = "CUSTNAME")
    protected String custname;
    @XmlElement(name = "DOWNPAYAMT")
    protected BigDecimal downpayamt;
    @XmlElement(name = "ORIGSTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar origstdt;
    @XmlElement(name = "PRIMAPPLID")
    protected String primapplid;
    @XmlElement(name = "INTERINIT")
    protected String interinit;
    @XmlElement(name = "INTERCODE")
    protected String intercode;
    @XmlElement(name = "PACKCREDIT")
    protected String packcredit;
    @XmlElement(name = "STOPDSBR")
    protected String stopdsbr;
    @XmlElement(name = "RECALCANNUITY")
    protected String recalcannuity;
    @XmlElement(name = "ALLOWBLKPMT")
    protected String allowblkpmt;
    @XmlElement(name = "NOOFINS")
    protected BigDecimal noofins;
    @XmlElement(name = "EMIAMT")
    protected BigDecimal emiamt;
    @XmlElement(name = "DUEDATESON")
    protected BigDecimal duedateson;
    @XmlElement(name = "FREQ")
    protected BigDecimal freq;
    @XmlElement(name = "FREQUNIT")
    protected String frequnit;
    @XmlElement(name = "INSSTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar insstdt;
    @XmlElement(name = "DRPAYMODE")
    protected String drpaymode;
    @XmlElement(name = "CRPAYMODE")
    protected String crpaymode;
    @XmlElement(name = "CRPRODAC")
    protected String crprodac;
    @XmlElement(name = "CRACCBRN")
    protected String craccbrn;
    @XmlElement(name = "CLGBKCR")
    protected String clgbkcr;
    @XmlElement(name = "CLGBRNCR")
    protected String clgbrncr;
    @XmlElement(name = "INSTNOCR")
    protected String instnocr;
    @XmlElement(name = "ROUTINGNOCR")
    protected String routingnocr;
    @XmlElement(name = "ENDPTCR")
    protected String endptcr;
    @XmlElement(name = "CLGPRODCR")
    protected String clgprodcr;
    @XmlElement(name = "SECTORCR")
    protected String sectorcr;
    @XmlElement(name = "UPSOURCECR")
    protected String upsourcecr;
    @XmlElement(name = "GIROMODECR")
    protected String giromodecr;
    @XmlElement(name = "GIROSVCCR")
    protected String girosvccr;
    @XmlElement(name = "GIRONUMCR")
    protected String gironumcr;
    @XmlElement(name = "PAYERACCCR")
    protected String payeracccr;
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
    @XmlElement(name = "EXTACCNOCR")
    protected String extaccnocr;
    @XmlElement(name = "EXTACCNAMECR")
    protected String extaccnamecr;
    @XmlElement(name = "PCCATCR")
    protected String pccatcr;
    @XmlElement(name = "DRPRODAC")
    protected String drprodac;
    @XmlElement(name = "DRACCBRN")
    protected String draccbrn;
    @XmlElement(name = "EXTACCDR")
    protected String extaccdr;
    @XmlElement(name = "EXTACCNAMEDR")
    protected String extaccnamedr;
    @XmlElement(name = "CLGBKDR")
    protected String clgbkdr;
    @XmlElement(name = "CLGBRNDR")
    protected String clgbrndr;
    @XmlElement(name = "PCCATDR")
    protected String pccatdr;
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
    @XmlElement(name = "GIROMODEDR")
    protected String giromodedr;
    @XmlElement(name = "GIROSVCDR")
    protected String girosvcdr;
    @XmlElement(name = "GIRONUMDR")
    protected String gironumdr;
    @XmlElement(name = "PAYERACCDR")
    protected String payeraccdr;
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
    @XmlElement(name = "CARDNO")
    protected String cardno;
    @XmlElement(name = "CALCGP")
    protected String calcgp;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTATS")
    protected String authstats;
    @XmlElement(name = "MAKERID")
    protected String makerid;
    @XmlElement(name = "MAKERDT")
    protected String makerdt;
    @XmlElement(name = "CHECHKERID")
    protected String chechkerid;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "VERSION")
    protected BigDecimal version;
    @XmlElement(name = "DERIVED_STAT")
    protected String derivedstat;
    @XmlElement(name = "PROCESSNO")
    protected BigDecimal processno;
    @XmlElement(name = "RESIDUALVALBASIS")
    protected String residualvalbasis;
    @XmlElement(name = "RESIDUALVAL")
    protected BigDecimal residualval;
    @XmlElement(name = "RESIDUALAUTOLIQD")
    protected String residualautoliqd;
    @XmlElement(name = "LEASETYPE")
    protected String leasetype;
    @XmlElement(name = "LEASEPAYMENTTYPE")
    protected String leasepaymenttype;
    @XmlElement(name = "INTERESTSUBSIDYLOAN")
    protected String interestsubsidyloan;
    @XmlElement(name = "RESIDUALSUBSIDYALLOW")
    protected String residualsubsidyallow;
    @XmlElement(name = "RESIDUALSUBSIDYVALUE")
    protected BigDecimal residualsubsidyvalue;
    @XmlElement(name = "SUPPLIERID")
    protected String supplierid;
    @XmlElement(name = "FAASSETREF")
    protected String faassetref;
    @XmlElement(name = "INSURANCECOMPCD")
    protected String insurancecompcd;
    @XmlElement(name = "LEASEEXTEND")
    protected BigDecimal leaseextend;
    @XmlElement(name = "CALCREQD")
    protected String calcreqd;
    @XmlElement(name = "BACKVALEFFDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar backvaleffdt;
    @XmlElement(name = "RATECODEPREF")
    protected String ratecodepref;
    @XmlElement(name = "ALLOWBACKPERIODENTRY")
    protected String allowbackperiodentry;
    @XmlElement(name = "INTSTMT")
    protected String intstmt;
    @XmlElement(name = "RESIDUALAMT")
    protected BigDecimal residualamt;
    @XmlElement(name = "NEXTACCRDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar nextaccrdt;
    @XmlElement(name = "HASPROB")
    protected String hasprob;
    @XmlElement(name = "AMTDSBR")
    protected BigDecimal amtdsbr;
    @XmlElement(name = "STOPACCR")
    protected String stopaccr;
    @XmlElement(name = "FUNDEDSTAT")
    protected BigDecimal fundedstat;
    @XmlElement(name = "AMORTIZED")
    protected String amortized;
    @XmlElement(name = "RECALCACCD")
    protected String recalcaccd;
    @XmlElement(name = "ARVNAPPLIED")
    protected String arvnapplied;
    @XmlElement(name = "LINKEDREF")
    protected String linkedref;
    @XmlElement(name = "LINKAGETYPE")
    protected String linkagetype;
    @XmlElement(name = "CUTOFFTRANS")
    protected String cutofftrans;
    @XmlElement(name = "DELINQUENCYST")
    protected String delinquencyst;
    @XmlElement(name = "EXECUTIONDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar executiondt;
    @XmlElement(name = "MIGRATIONDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar migrationdt;
    @XmlElement(name = "USGTST")
    protected String usgtst;
    @XmlElement(name = "LASTINTRAACCRDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lastintraaccrdt;
    @XmlElement(name = "LOANTYPE")
    protected String loantype;
    @XmlElement(name = "LINEID")
    protected String lineid;
    @XmlElement(name = "PRIMAPPNAME")
    protected String primappname;
    @XmlElement(name = "ACCNOVAMD", required = true)
    protected String accnovamd;
    @XmlElement(name = "BRNVAMD")
    protected String brnvamd;
    @XmlElement(name = "EFFDTVAMD", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar effdtvamd;
    @XmlElement(name = "STATUS_CHANGE_MODE")
    protected String statuschangemode;
    @XmlElement(name = "Promotions")
    protected List<CommitVamiFullType.Promotions> promotions;
    @XmlElement(name = "Account-Stats")
    protected List<CommitVamiFullType.AccountStats> accountStats;
    @XmlElement(name = "Othr-Applicants")
    protected List<CommitVamiFullType.OthrApplicants> othrApplicants;
    @XmlElement(name = "Hol-Periods")
    protected List<CommitVamiFullType.HolPeriods> holPeriods;
    @XmlElement(name = "Effec-Date")
    protected List<CommitVamiFullType.EffecDate> effecDate;
    @XmlElement(name = "Roll-Comp")
    protected List<CommitVamiFullType.RollComp> rollComp;
    @XmlElement(name = "Ude-Rate-Date")
    protected List<CommitVamiFullType.UdeRateDate> udeRateDate;
    @XmlElement(name = "Checklist")
    protected List<CommitVamiFullType.Checklist> checklist;
    @XmlElement(name = "Remarks")
    protected CommitVamiFullType.Remarks remarks;
    @XmlElement(name = "Components")
    protected List<CommitVamiFullType.Components> components;
    @XmlElement(name = "Chg-Comp")
    protected List<CommitVamiFullType.ChgComp> chgComp;
    @XmlElement(name = "Linkages")
    protected List<CommitVamiFullType.Linkages> linkages;
    @XmlElement(name = "Advices")
    protected List<CommitVamiFullType.Advices> advices;
    @XmlElement(name = "Adv-Suppress")
    protected List<CommitVamiFullType.AdvSuppress> advSuppress;
    @XmlElement(name = "Credit-Score")
    protected CommitVamiFullType.CreditScore creditScore;
    @XmlElement(name = "Asset-Vehicle")
    protected CommitVamiFullType.AssetVehicle assetVehicle;
    @XmlElement(name = "Asset-Home")
    protected CommitVamiFullType.AssetHome assetHome;
    @XmlElement(name = "Asset-Valuations")
    protected List<CommitVamiFullType.AssetValuations> assetValuations;
    @XmlElement(name = "Asset-Others")
    protected CommitVamiFullType.AssetOthers assetOthers;
    @XmlElement(name = "Asset-Prop")
    protected CommitVamiFullType.AssetProp assetProp;
    @XmlElement(name = "Financials")
    protected List<CommitVamiFullType.Financials> financials;
    @XmlElement(name = "Liabilities")
    protected List<CommitVamiFullType.Liabilities> liabilities;
    @XmlElement(name = "Other-Income")
    protected List<CommitVamiFullType.OtherIncome> otherIncome;
    @XmlElement(name = "Udf")
    protected CommitVamiFullType.Udf udf;
    @XmlElement(name = "Irr")
    protected List<CommitVamiFullType.Irr> irr;
    @XmlElement(name = "Swift")
    protected CommitVamiFullType.Swift swift;
    @XmlElement(name = "Udf-Others")
    protected CommitVamiFullType.UdfOthers udfOthers;
    @XmlElement(name = "Unapplied-Amend")
    protected List<CommitVamiFullType.UnappliedAmend> unappliedAmend;
    @XmlElement(name = "Summary")
    protected CommitVamiFullType.Summary summary;
    @XmlElement(name = "Comit")
    protected CommitVamiFullType.Comit comit;
    @XmlElement(name = "Comitdtls")
    protected List<CommitVamiFullType.Comitdtls> comitdtls;
    @XmlElement(name = "Clvws-Account-Udf-Char")
    protected List<CommitVamiFullType.ClvwsAccountUdfChar> clvwsAccountUdfChar;
    @XmlElement(name = "Clvws-Account-Udf-Num")
    protected List<CommitVamiFullType.ClvwsAccountUdfNum> clvwsAccountUdfNum;
    @XmlElement(name = "Clvws-Account-Udf-Dat")
    protected List<CommitVamiFullType.ClvwsAccountUdfDat> clvwsAccountUdfDat;
    @XmlElement(name = "Acc-Liq-Order")
    protected List<CommitVamiFullType.AccLiqOrder> accLiqOrder;
    @XmlElement(name = "Misdetails")
    protected TxnMISFullType misdetails;
    @XmlElement(name = "TXNUDFDETAILS")
    protected List<TXNUDFDETAILSType> txnudfdetails;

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
     * Gets the value of the applno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPLNO() {
        return applno;
    }

    /**
     * Sets the value of the applno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPLNO(String value) {
        this.applno = value;
    }

    /**
     * Gets the value of the prod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROD() {
        return prod;
    }

    /**
     * Sets the value of the prod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROD(String value) {
        this.prod = value;
    }

    /**
     * Gets the value of the prodcat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODCAT() {
        return prodcat;
    }

    /**
     * Sets the value of the prodcat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODCAT(String value) {
        this.prodcat = value;
    }

    /**
     * Gets the value of the userdefstat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERDEFSTAT() {
        return userdefstat;
    }

    /**
     * Sets the value of the userdefstat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERDEFSTAT(String value) {
        this.userdefstat = value;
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
     * Gets the value of the userrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERREFNO() {
        return userrefno;
    }

    /**
     * Sets the value of the userrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERREFNO(String value) {
        this.userrefno = value;
    }

    /**
     * Gets the value of the subsidycustid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSUBSIDYCUSTID() {
        return subsidycustid;
    }

    /**
     * Sets the value of the subsidycustid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSUBSIDYCUSTID(String value) {
        this.subsidycustid = value;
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
     * Gets the value of the amtfinanced property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTFINANCED() {
        return amtfinanced;
    }

    /**
     * Sets the value of the amtfinanced property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTFINANCED(BigDecimal value) {
        this.amtfinanced = value;
    }

    /**
     * Gets the value of the mattyp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMATTYP() {
        return mattyp;
    }

    /**
     * Sets the value of the mattyp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMATTYP(String value) {
        this.mattyp = value;
    }

    /**
     * Gets the value of the netprin property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNETPRIN() {
        return netprin;
    }

    /**
     * Sets the value of the netprin property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNETPRIN(BigDecimal value) {
        this.netprin = value;
    }

    /**
     * Gets the value of the indexxrate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getINDEXXRATE() {
        return indexxrate;
    }

    /**
     * Sets the value of the indexxrate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setINDEXXRATE(BigDecimal value) {
        this.indexxrate = value;
    }

    /**
     * Gets the value of the billrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBILLREFNO() {
        return billrefno;
    }

    /**
     * Sets the value of the billrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBILLREFNO(String value) {
        this.billrefno = value;
    }

    /**
     * Gets the value of the committyp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMITTYP() {
        return committyp;
    }

    /**
     * Sets the value of the committyp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMITTYP(String value) {
        this.committyp = value;
    }

    /**
     * Gets the value of the loantovalue property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLOANTOVALUE() {
        return loantovalue;
    }

    /**
     * Sets the value of the loantovalue property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLOANTOVALUE(BigDecimal value) {
        this.loantovalue = value;
    }

    /**
     * Gets the value of the amtavl property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTAVL() {
        return amtavl;
    }

    /**
     * Sets the value of the amtavl property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTAVL(BigDecimal value) {
        this.amtavl = value;
    }

    /**
     * Gets the value of the billdueamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBILLDUEAMT() {
        return billdueamt;
    }

    /**
     * Sets the value of the billdueamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBILLDUEAMT(BigDecimal value) {
        this.billdueamt = value;
    }

    /**
     * Gets the value of the automanroll property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOMANROLL() {
        return automanroll;
    }

    /**
     * Sets the value of the automanroll property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOMANROLL(String value) {
        this.automanroll = value;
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
     * Gets the value of the uderollover property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEROLLOVER() {
        return uderollover;
    }

    /**
     * Sets the value of the uderollover property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEROLLOVER(String value) {
        this.uderollover = value;
    }

    /**
     * Gets the value of the rollovertyp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLOVERTYP() {
        return rollovertyp;
    }

    /**
     * Sets the value of the rollovertyp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLOVERTYP(String value) {
        this.rollovertyp = value;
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
     * Gets the value of the passbookfac property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPASSBOOKFAC() {
        return passbookfac;
    }

    /**
     * Sets the value of the passbookfac property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPASSBOOKFAC(String value) {
        this.passbookfac = value;
    }

    /**
     * Gets the value of the atmfac property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getATMFAC() {
        return atmfac;
    }

    /**
     * Sets the value of the atmfac property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setATMFAC(String value) {
        this.atmfac = value;
    }

    /**
     * Gets the value of the trackrecevaliq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRACKRECEVALIQ() {
        return trackrecevaliq;
    }

    /**
     * Sets the value of the trackrecevaliq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRACKRECEVALIQ(String value) {
        this.trackrecevaliq = value;
    }

    /**
     * Gets the value of the trackrecevmliq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRACKRECEVMLIQ() {
        return trackrecevmliq;
    }

    /**
     * Sets the value of the trackrecevmliq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRACKRECEVMLIQ(String value) {
        this.trackrecevmliq = value;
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
     * Gets the value of the amendpastpaidsch property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMENDPASTPAIDSCH() {
        return amendpastpaidsch;
    }

    /**
     * Sets the value of the amendpastpaidsch property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMENDPASTPAIDSCH(String value) {
        this.amendpastpaidsch = value;
    }

    /**
     * Gets the value of the chequebookfac property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHEQUEBOOKFAC() {
        return chequebookfac;
    }

    /**
     * Sets the value of the chequebookfac property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHEQUEBOOKFAC(String value) {
        this.chequebookfac = value;
    }

    /**
     * Gets the value of the liqdbackvaluesch property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQDBACKVALUESCH() {
        return liqdbackvaluesch;
    }

    /**
     * Sets the value of the liqdbackvaluesch property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQDBACKVALUESCH(String value) {
        this.liqdbackvaluesch = value;
    }

    /**
     * Gets the value of the liqcompdatesflg property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQCOMPDATESFLG() {
        return liqcompdatesflg;
    }

    /**
     * Sets the value of the liqcompdatesflg property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQCOMPDATESFLG(String value) {
        this.liqcompdatesflg = value;
    }

    /**
     * Gets the value of the retriesaliq property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRETRIESALIQ() {
        return retriesaliq;
    }

    /**
     * Sets the value of the retriesaliq property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRETRIESALIQ(BigDecimal value) {
        this.retriesaliq = value;
    }

    /**
     * Gets the value of the partialliqd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARTIALLIQD() {
        return partialliqd;
    }

    /**
     * Sets the value of the partialliqd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARTIALLIQD(String value) {
        this.partialliqd = value;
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
     * Gets the value of the rollallowed property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLALLOWED() {
        return rollallowed;
    }

    /**
     * Sets the value of the rollallowed property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLALLOWED(String value) {
        this.rollallowed = value;
    }

    /**
     * Gets the value of the notaryautoconf property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNOTARYAUTOCONF() {
        return notaryautoconf;
    }

    /**
     * Sets the value of the notaryautoconf property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNOTARYAUTOCONF(String value) {
        this.notaryautoconf = value;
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
     * Gets the value of the primapplid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRIMAPPLID() {
        return primapplid;
    }

    /**
     * Sets the value of the primapplid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRIMAPPLID(String value) {
        this.primapplid = value;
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
     * Gets the value of the packcredit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPACKCREDIT() {
        return packcredit;
    }

    /**
     * Sets the value of the packcredit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPACKCREDIT(String value) {
        this.packcredit = value;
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
     * Gets the value of the allowblkpmt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALLOWBLKPMT() {
        return allowblkpmt;
    }

    /**
     * Sets the value of the allowblkpmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALLOWBLKPMT(String value) {
        this.allowblkpmt = value;
    }

    /**
     * Gets the value of the noofins property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNOOFINS() {
        return noofins;
    }

    /**
     * Sets the value of the noofins property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNOOFINS(BigDecimal value) {
        this.noofins = value;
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
     * Gets the value of the insstdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getINSSTDT() {
        return insstdt;
    }

    /**
     * Sets the value of the insstdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setINSSTDT(XMLGregorianCalendar value) {
        this.insstdt = value;
    }

    /**
     * Gets the value of the drpaymode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRPAYMODE() {
        return drpaymode;
    }

    /**
     * Sets the value of the drpaymode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRPAYMODE(String value) {
        this.drpaymode = value;
    }

    /**
     * Gets the value of the crpaymode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRPAYMODE() {
        return crpaymode;
    }

    /**
     * Sets the value of the crpaymode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRPAYMODE(String value) {
        this.crpaymode = value;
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
     * Gets the value of the routingnocr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROUTINGNOCR() {
        return routingnocr;
    }

    /**
     * Sets the value of the routingnocr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROUTINGNOCR(String value) {
        this.routingnocr = value;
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
     * Gets the value of the upsourcecr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUPSOURCECR() {
        return upsourcecr;
    }

    /**
     * Sets the value of the upsourcecr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUPSOURCECR(String value) {
        this.upsourcecr = value;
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
     * Gets the value of the girosvccr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGIROSVCCR() {
        return girosvccr;
    }

    /**
     * Sets the value of the girosvccr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGIROSVCCR(String value) {
        this.girosvccr = value;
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
     * Gets the value of the payeracccr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERACCCR() {
        return payeracccr;
    }

    /**
     * Sets the value of the payeracccr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERACCCR(String value) {
        this.payeracccr = value;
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
     * Gets the value of the extaccnamecr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTACCNAMECR() {
        return extaccnamecr;
    }

    /**
     * Sets the value of the extaccnamecr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTACCNAMECR(String value) {
        this.extaccnamecr = value;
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
     * Gets the value of the extaccdr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTACCDR() {
        return extaccdr;
    }

    /**
     * Sets the value of the extaccdr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTACCDR(String value) {
        this.extaccdr = value;
    }

    /**
     * Gets the value of the extaccnamedr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTACCNAMEDR() {
        return extaccnamedr;
    }

    /**
     * Sets the value of the extaccnamedr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTACCNAMEDR(String value) {
        this.extaccnamedr = value;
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
     * Gets the value of the girosvcdr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGIROSVCDR() {
        return girosvcdr;
    }

    /**
     * Sets the value of the girosvcdr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGIROSVCDR(String value) {
        this.girosvcdr = value;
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
     * Gets the value of the payeraccdr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERACCDR() {
        return payeraccdr;
    }

    /**
     * Sets the value of the payeraccdr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERACCDR(String value) {
        this.payeraccdr = value;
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
     * Gets the value of the authstats property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTATS() {
        return authstats;
    }

    /**
     * Sets the value of the authstats property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTATS(String value) {
        this.authstats = value;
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
     * Gets the value of the chechkerid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECHKERID() {
        return chechkerid;
    }

    /**
     * Sets the value of the chechkerid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECHKERID(String value) {
        this.chechkerid = value;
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
     * Gets the value of the version property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getVERSION() {
        return version;
    }

    /**
     * Sets the value of the version property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setVERSION(BigDecimal value) {
        this.version = value;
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
     * Gets the value of the residualvalbasis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRESIDUALVALBASIS() {
        return residualvalbasis;
    }

    /**
     * Sets the value of the residualvalbasis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRESIDUALVALBASIS(String value) {
        this.residualvalbasis = value;
    }

    /**
     * Gets the value of the residualval property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRESIDUALVAL() {
        return residualval;
    }

    /**
     * Sets the value of the residualval property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRESIDUALVAL(BigDecimal value) {
        this.residualval = value;
    }

    /**
     * Gets the value of the residualautoliqd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRESIDUALAUTOLIQD() {
        return residualautoliqd;
    }

    /**
     * Sets the value of the residualautoliqd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRESIDUALAUTOLIQD(String value) {
        this.residualautoliqd = value;
    }

    /**
     * Gets the value of the leasetype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLEASETYPE() {
        return leasetype;
    }

    /**
     * Sets the value of the leasetype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLEASETYPE(String value) {
        this.leasetype = value;
    }

    /**
     * Gets the value of the leasepaymenttype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLEASEPAYMENTTYPE() {
        return leasepaymenttype;
    }

    /**
     * Sets the value of the leasepaymenttype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLEASEPAYMENTTYPE(String value) {
        this.leasepaymenttype = value;
    }

    /**
     * Gets the value of the interestsubsidyloan property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERESTSUBSIDYLOAN() {
        return interestsubsidyloan;
    }

    /**
     * Sets the value of the interestsubsidyloan property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERESTSUBSIDYLOAN(String value) {
        this.interestsubsidyloan = value;
    }

    /**
     * Gets the value of the residualsubsidyallow property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRESIDUALSUBSIDYALLOW() {
        return residualsubsidyallow;
    }

    /**
     * Sets the value of the residualsubsidyallow property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRESIDUALSUBSIDYALLOW(String value) {
        this.residualsubsidyallow = value;
    }

    /**
     * Gets the value of the residualsubsidyvalue property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRESIDUALSUBSIDYVALUE() {
        return residualsubsidyvalue;
    }

    /**
     * Sets the value of the residualsubsidyvalue property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRESIDUALSUBSIDYVALUE(BigDecimal value) {
        this.residualsubsidyvalue = value;
    }

    /**
     * Gets the value of the supplierid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSUPPLIERID() {
        return supplierid;
    }

    /**
     * Sets the value of the supplierid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSUPPLIERID(String value) {
        this.supplierid = value;
    }

    /**
     * Gets the value of the faassetref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFAASSETREF() {
        return faassetref;
    }

    /**
     * Sets the value of the faassetref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFAASSETREF(String value) {
        this.faassetref = value;
    }

    /**
     * Gets the value of the insurancecompcd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINSURANCECOMPCD() {
        return insurancecompcd;
    }

    /**
     * Sets the value of the insurancecompcd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINSURANCECOMPCD(String value) {
        this.insurancecompcd = value;
    }

    /**
     * Gets the value of the leaseextend property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLEASEEXTEND() {
        return leaseextend;
    }

    /**
     * Sets the value of the leaseextend property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLEASEEXTEND(BigDecimal value) {
        this.leaseextend = value;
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
     * Gets the value of the residualamt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRESIDUALAMT() {
        return residualamt;
    }

    /**
     * Sets the value of the residualamt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRESIDUALAMT(BigDecimal value) {
        this.residualamt = value;
    }

    /**
     * Gets the value of the nextaccrdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNEXTACCRDT() {
        return nextaccrdt;
    }

    /**
     * Sets the value of the nextaccrdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNEXTACCRDT(XMLGregorianCalendar value) {
        this.nextaccrdt = value;
    }

    /**
     * Gets the value of the hasprob property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHASPROB() {
        return hasprob;
    }

    /**
     * Sets the value of the hasprob property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHASPROB(String value) {
        this.hasprob = value;
    }

    /**
     * Gets the value of the amtdsbr property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTDSBR() {
        return amtdsbr;
    }

    /**
     * Sets the value of the amtdsbr property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTDSBR(BigDecimal value) {
        this.amtdsbr = value;
    }

    /**
     * Gets the value of the stopaccr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTOPACCR() {
        return stopaccr;
    }

    /**
     * Sets the value of the stopaccr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTOPACCR(String value) {
        this.stopaccr = value;
    }

    /**
     * Gets the value of the fundedstat property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFUNDEDSTAT() {
        return fundedstat;
    }

    /**
     * Sets the value of the fundedstat property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFUNDEDSTAT(BigDecimal value) {
        this.fundedstat = value;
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
     * Gets the value of the recalcaccd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRECALCACCD() {
        return recalcaccd;
    }

    /**
     * Sets the value of the recalcaccd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRECALCACCD(String value) {
        this.recalcaccd = value;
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
     * Gets the value of the linkedref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLINKEDREF() {
        return linkedref;
    }

    /**
     * Sets the value of the linkedref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLINKEDREF(String value) {
        this.linkedref = value;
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
     * Gets the value of the cutofftrans property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUTOFFTRANS() {
        return cutofftrans;
    }

    /**
     * Sets the value of the cutofftrans property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUTOFFTRANS(String value) {
        this.cutofftrans = value;
    }

    /**
     * Gets the value of the delinquencyst property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDELINQUENCYST() {
        return delinquencyst;
    }

    /**
     * Sets the value of the delinquencyst property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDELINQUENCYST(String value) {
        this.delinquencyst = value;
    }

    /**
     * Gets the value of the executiondt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXECUTIONDT() {
        return executiondt;
    }

    /**
     * Sets the value of the executiondt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXECUTIONDT(XMLGregorianCalendar value) {
        this.executiondt = value;
    }

    /**
     * Gets the value of the migrationdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMIGRATIONDT() {
        return migrationdt;
    }

    /**
     * Sets the value of the migrationdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMIGRATIONDT(XMLGregorianCalendar value) {
        this.migrationdt = value;
    }

    /**
     * Gets the value of the usgtst property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSGTST() {
        return usgtst;
    }

    /**
     * Sets the value of the usgtst property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSGTST(String value) {
        this.usgtst = value;
    }

    /**
     * Gets the value of the lastintraaccrdt property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLASTINTRAACCRDT() {
        return lastintraaccrdt;
    }

    /**
     * Sets the value of the lastintraaccrdt property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLASTINTRAACCRDT(XMLGregorianCalendar value) {
        this.lastintraaccrdt = value;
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
     * Gets the value of the lineid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLINEID() {
        return lineid;
    }

    /**
     * Sets the value of the lineid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLINEID(String value) {
        this.lineid = value;
    }

    /**
     * Gets the value of the primappname property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRIMAPPNAME() {
        return primappname;
    }

    /**
     * Sets the value of the primappname property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRIMAPPNAME(String value) {
        this.primappname = value;
    }

    /**
     * Gets the value of the accnovamd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCNOVAMD() {
        return accnovamd;
    }

    /**
     * Sets the value of the accnovamd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCNOVAMD(String value) {
        this.accnovamd = value;
    }

    /**
     * Gets the value of the brnvamd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRNVAMD() {
        return brnvamd;
    }

    /**
     * Sets the value of the brnvamd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRNVAMD(String value) {
        this.brnvamd = value;
    }

    /**
     * Gets the value of the effdtvamd property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEFFDTVAMD() {
        return effdtvamd;
    }

    /**
     * Sets the value of the effdtvamd property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEFFDTVAMD(XMLGregorianCalendar value) {
        this.effdtvamd = value;
    }

    /**
     * Gets the value of the statuschangemode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTATUSCHANGEMODE() {
        return statuschangemode;
    }

    /**
     * Sets the value of the statuschangemode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTATUSCHANGEMODE(String value) {
        this.statuschangemode = value;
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
     *    getPromotions().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.Promotions }
     * 
     * 
     */
    public List<CommitVamiFullType.Promotions> getPromotions() {
        if (promotions == null) {
            promotions = new ArrayList<CommitVamiFullType.Promotions>();
        }
        return this.promotions;
    }

    /**
     * Gets the value of the accountStats property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the accountStats property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccountStats().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.AccountStats }
     * 
     * 
     */
    public List<CommitVamiFullType.AccountStats> getAccountStats() {
        if (accountStats == null) {
            accountStats = new ArrayList<CommitVamiFullType.AccountStats>();
        }
        return this.accountStats;
    }

    /**
     * Gets the value of the othrApplicants property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the othrApplicants property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOthrApplicants().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.OthrApplicants }
     * 
     * 
     */
    public List<CommitVamiFullType.OthrApplicants> getOthrApplicants() {
        if (othrApplicants == null) {
            othrApplicants = new ArrayList<CommitVamiFullType.OthrApplicants>();
        }
        return this.othrApplicants;
    }

    /**
     * Gets the value of the holPeriods property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the holPeriods property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getHolPeriods().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.HolPeriods }
     * 
     * 
     */
    public List<CommitVamiFullType.HolPeriods> getHolPeriods() {
        if (holPeriods == null) {
            holPeriods = new ArrayList<CommitVamiFullType.HolPeriods>();
        }
        return this.holPeriods;
    }

    /**
     * Gets the value of the effecDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the effecDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEffecDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.EffecDate }
     * 
     * 
     */
    public List<CommitVamiFullType.EffecDate> getEffecDate() {
        if (effecDate == null) {
            effecDate = new ArrayList<CommitVamiFullType.EffecDate>();
        }
        return this.effecDate;
    }

    /**
     * Gets the value of the rollComp property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the rollComp property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRollComp().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.RollComp }
     * 
     * 
     */
    public List<CommitVamiFullType.RollComp> getRollComp() {
        if (rollComp == null) {
            rollComp = new ArrayList<CommitVamiFullType.RollComp>();
        }
        return this.rollComp;
    }

    /**
     * Gets the value of the udeRateDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the udeRateDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUdeRateDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.UdeRateDate }
     * 
     * 
     */
    public List<CommitVamiFullType.UdeRateDate> getUdeRateDate() {
        if (udeRateDate == null) {
            udeRateDate = new ArrayList<CommitVamiFullType.UdeRateDate>();
        }
        return this.udeRateDate;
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
     *    getChecklist().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.Checklist }
     * 
     * 
     */
    public List<CommitVamiFullType.Checklist> getChecklist() {
        if (checklist == null) {
            checklist = new ArrayList<CommitVamiFullType.Checklist>();
        }
        return this.checklist;
    }

    /**
     * Gets the value of the remarks property.
     * 
     * @return
     *     possible object is
     *     {@link CommitVamiFullType.Remarks }
     *     
     */
    public CommitVamiFullType.Remarks getRemarks() {
        return remarks;
    }

    /**
     * Sets the value of the remarks property.
     * 
     * @param value
     *     allowed object is
     *     {@link CommitVamiFullType.Remarks }
     *     
     */
    public void setRemarks(CommitVamiFullType.Remarks value) {
        this.remarks = value;
    }

    /**
     * Gets the value of the components property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the components property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComponents().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.Components }
     * 
     * 
     */
    public List<CommitVamiFullType.Components> getComponents() {
        if (components == null) {
            components = new ArrayList<CommitVamiFullType.Components>();
        }
        return this.components;
    }

    /**
     * Gets the value of the chgComp property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the chgComp property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChgComp().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.ChgComp }
     * 
     * 
     */
    public List<CommitVamiFullType.ChgComp> getChgComp() {
        if (chgComp == null) {
            chgComp = new ArrayList<CommitVamiFullType.ChgComp>();
        }
        return this.chgComp;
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
     *    getLinkages().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.Linkages }
     * 
     * 
     */
    public List<CommitVamiFullType.Linkages> getLinkages() {
        if (linkages == null) {
            linkages = new ArrayList<CommitVamiFullType.Linkages>();
        }
        return this.linkages;
    }

    /**
     * Gets the value of the advices property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the advices property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdvices().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.Advices }
     * 
     * 
     */
    public List<CommitVamiFullType.Advices> getAdvices() {
        if (advices == null) {
            advices = new ArrayList<CommitVamiFullType.Advices>();
        }
        return this.advices;
    }

    /**
     * Gets the value of the advSuppress property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the advSuppress property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdvSuppress().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.AdvSuppress }
     * 
     * 
     */
    public List<CommitVamiFullType.AdvSuppress> getAdvSuppress() {
        if (advSuppress == null) {
            advSuppress = new ArrayList<CommitVamiFullType.AdvSuppress>();
        }
        return this.advSuppress;
    }

    /**
     * Gets the value of the creditScore property.
     * 
     * @return
     *     possible object is
     *     {@link CommitVamiFullType.CreditScore }
     *     
     */
    public CommitVamiFullType.CreditScore getCreditScore() {
        return creditScore;
    }

    /**
     * Sets the value of the creditScore property.
     * 
     * @param value
     *     allowed object is
     *     {@link CommitVamiFullType.CreditScore }
     *     
     */
    public void setCreditScore(CommitVamiFullType.CreditScore value) {
        this.creditScore = value;
    }

    /**
     * Gets the value of the assetVehicle property.
     * 
     * @return
     *     possible object is
     *     {@link CommitVamiFullType.AssetVehicle }
     *     
     */
    public CommitVamiFullType.AssetVehicle getAssetVehicle() {
        return assetVehicle;
    }

    /**
     * Sets the value of the assetVehicle property.
     * 
     * @param value
     *     allowed object is
     *     {@link CommitVamiFullType.AssetVehicle }
     *     
     */
    public void setAssetVehicle(CommitVamiFullType.AssetVehicle value) {
        this.assetVehicle = value;
    }

    /**
     * Gets the value of the assetHome property.
     * 
     * @return
     *     possible object is
     *     {@link CommitVamiFullType.AssetHome }
     *     
     */
    public CommitVamiFullType.AssetHome getAssetHome() {
        return assetHome;
    }

    /**
     * Sets the value of the assetHome property.
     * 
     * @param value
     *     allowed object is
     *     {@link CommitVamiFullType.AssetHome }
     *     
     */
    public void setAssetHome(CommitVamiFullType.AssetHome value) {
        this.assetHome = value;
    }

    /**
     * Gets the value of the assetValuations property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the assetValuations property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAssetValuations().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.AssetValuations }
     * 
     * 
     */
    public List<CommitVamiFullType.AssetValuations> getAssetValuations() {
        if (assetValuations == null) {
            assetValuations = new ArrayList<CommitVamiFullType.AssetValuations>();
        }
        return this.assetValuations;
    }

    /**
     * Gets the value of the assetOthers property.
     * 
     * @return
     *     possible object is
     *     {@link CommitVamiFullType.AssetOthers }
     *     
     */
    public CommitVamiFullType.AssetOthers getAssetOthers() {
        return assetOthers;
    }

    /**
     * Sets the value of the assetOthers property.
     * 
     * @param value
     *     allowed object is
     *     {@link CommitVamiFullType.AssetOthers }
     *     
     */
    public void setAssetOthers(CommitVamiFullType.AssetOthers value) {
        this.assetOthers = value;
    }

    /**
     * Gets the value of the assetProp property.
     * 
     * @return
     *     possible object is
     *     {@link CommitVamiFullType.AssetProp }
     *     
     */
    public CommitVamiFullType.AssetProp getAssetProp() {
        return assetProp;
    }

    /**
     * Sets the value of the assetProp property.
     * 
     * @param value
     *     allowed object is
     *     {@link CommitVamiFullType.AssetProp }
     *     
     */
    public void setAssetProp(CommitVamiFullType.AssetProp value) {
        this.assetProp = value;
    }

    /**
     * Gets the value of the financials property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the financials property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFinancials().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.Financials }
     * 
     * 
     */
    public List<CommitVamiFullType.Financials> getFinancials() {
        if (financials == null) {
            financials = new ArrayList<CommitVamiFullType.Financials>();
        }
        return this.financials;
    }

    /**
     * Gets the value of the liabilities property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the liabilities property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLiabilities().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.Liabilities }
     * 
     * 
     */
    public List<CommitVamiFullType.Liabilities> getLiabilities() {
        if (liabilities == null) {
            liabilities = new ArrayList<CommitVamiFullType.Liabilities>();
        }
        return this.liabilities;
    }

    /**
     * Gets the value of the otherIncome property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the otherIncome property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOtherIncome().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.OtherIncome }
     * 
     * 
     */
    public List<CommitVamiFullType.OtherIncome> getOtherIncome() {
        if (otherIncome == null) {
            otherIncome = new ArrayList<CommitVamiFullType.OtherIncome>();
        }
        return this.otherIncome;
    }

    /**
     * Gets the value of the udf property.
     * 
     * @return
     *     possible object is
     *     {@link CommitVamiFullType.Udf }
     *     
     */
    public CommitVamiFullType.Udf getUdf() {
        return udf;
    }

    /**
     * Sets the value of the udf property.
     * 
     * @param value
     *     allowed object is
     *     {@link CommitVamiFullType.Udf }
     *     
     */
    public void setUdf(CommitVamiFullType.Udf value) {
        this.udf = value;
    }

    /**
     * Gets the value of the irr property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the irr property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIrr().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.Irr }
     * 
     * 
     */
    public List<CommitVamiFullType.Irr> getIrr() {
        if (irr == null) {
            irr = new ArrayList<CommitVamiFullType.Irr>();
        }
        return this.irr;
    }

    /**
     * Gets the value of the swift property.
     * 
     * @return
     *     possible object is
     *     {@link CommitVamiFullType.Swift }
     *     
     */
    public CommitVamiFullType.Swift getSwift() {
        return swift;
    }

    /**
     * Sets the value of the swift property.
     * 
     * @param value
     *     allowed object is
     *     {@link CommitVamiFullType.Swift }
     *     
     */
    public void setSwift(CommitVamiFullType.Swift value) {
        this.swift = value;
    }

    /**
     * Gets the value of the udfOthers property.
     * 
     * @return
     *     possible object is
     *     {@link CommitVamiFullType.UdfOthers }
     *     
     */
    public CommitVamiFullType.UdfOthers getUdfOthers() {
        return udfOthers;
    }

    /**
     * Sets the value of the udfOthers property.
     * 
     * @param value
     *     allowed object is
     *     {@link CommitVamiFullType.UdfOthers }
     *     
     */
    public void setUdfOthers(CommitVamiFullType.UdfOthers value) {
        this.udfOthers = value;
    }

    /**
     * Gets the value of the unappliedAmend property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the unappliedAmend property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUnappliedAmend().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.UnappliedAmend }
     * 
     * 
     */
    public List<CommitVamiFullType.UnappliedAmend> getUnappliedAmend() {
        if (unappliedAmend == null) {
            unappliedAmend = new ArrayList<CommitVamiFullType.UnappliedAmend>();
        }
        return this.unappliedAmend;
    }

    /**
     * Gets the value of the summary property.
     * 
     * @return
     *     possible object is
     *     {@link CommitVamiFullType.Summary }
     *     
     */
    public CommitVamiFullType.Summary getSummary() {
        return summary;
    }

    /**
     * Sets the value of the summary property.
     * 
     * @param value
     *     allowed object is
     *     {@link CommitVamiFullType.Summary }
     *     
     */
    public void setSummary(CommitVamiFullType.Summary value) {
        this.summary = value;
    }

    /**
     * Gets the value of the comit property.
     * 
     * @return
     *     possible object is
     *     {@link CommitVamiFullType.Comit }
     *     
     */
    public CommitVamiFullType.Comit getComit() {
        return comit;
    }

    /**
     * Sets the value of the comit property.
     * 
     * @param value
     *     allowed object is
     *     {@link CommitVamiFullType.Comit }
     *     
     */
    public void setComit(CommitVamiFullType.Comit value) {
        this.comit = value;
    }

    /**
     * Gets the value of the comitdtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the comitdtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComitdtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.Comitdtls }
     * 
     * 
     */
    public List<CommitVamiFullType.Comitdtls> getComitdtls() {
        if (comitdtls == null) {
            comitdtls = new ArrayList<CommitVamiFullType.Comitdtls>();
        }
        return this.comitdtls;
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
     * {@link CommitVamiFullType.ClvwsAccountUdfChar }
     * 
     * 
     */
    public List<CommitVamiFullType.ClvwsAccountUdfChar> getClvwsAccountUdfChar() {
        if (clvwsAccountUdfChar == null) {
            clvwsAccountUdfChar = new ArrayList<CommitVamiFullType.ClvwsAccountUdfChar>();
        }
        return this.clvwsAccountUdfChar;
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
     * {@link CommitVamiFullType.ClvwsAccountUdfNum }
     * 
     * 
     */
    public List<CommitVamiFullType.ClvwsAccountUdfNum> getClvwsAccountUdfNum() {
        if (clvwsAccountUdfNum == null) {
            clvwsAccountUdfNum = new ArrayList<CommitVamiFullType.ClvwsAccountUdfNum>();
        }
        return this.clvwsAccountUdfNum;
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
     * {@link CommitVamiFullType.ClvwsAccountUdfDat }
     * 
     * 
     */
    public List<CommitVamiFullType.ClvwsAccountUdfDat> getClvwsAccountUdfDat() {
        if (clvwsAccountUdfDat == null) {
            clvwsAccountUdfDat = new ArrayList<CommitVamiFullType.ClvwsAccountUdfDat>();
        }
        return this.clvwsAccountUdfDat;
    }

    /**
     * Gets the value of the accLiqOrder property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the accLiqOrder property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccLiqOrder().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CommitVamiFullType.AccLiqOrder }
     * 
     * 
     */
    public List<CommitVamiFullType.AccLiqOrder> getAccLiqOrder() {
        if (accLiqOrder == null) {
            accLiqOrder = new ArrayList<CommitVamiFullType.AccLiqOrder>();
        }
        return this.accLiqOrder;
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
     * Gets the value of the txnudfdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the txnudfdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTXNUDFDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TXNUDFDETAILSType }
     * 
     * 
     */
    public List<TXNUDFDETAILSType> getTXNUDFDETAILS() {
        if (txnudfdetails == null) {
            txnudfdetails = new ArrayList<TXNUDFDETAILSType>();
        }
        return this.txnudfdetails;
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
     *         &lt;element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="Liq-Order1" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LIQ_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "status",
        "liqOrder1"
    })
    public static class AccLiqOrder {

        @XmlElement(name = "STATUS")
        protected String status;
        @XmlElement(name = "Liq-Order1")
        protected List<CommitVamiFullType.AccLiqOrder.LiqOrder1> liqOrder1;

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
         * Gets the value of the liqOrder1 property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the liqOrder1 property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getLiqOrder1().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CommitVamiFullType.AccLiqOrder.LiqOrder1 }
         * 
         * 
         */
        public List<CommitVamiFullType.AccLiqOrder.LiqOrder1> getLiqOrder1() {
            if (liqOrder1 == null) {
                liqOrder1 = new ArrayList<CommitVamiFullType.AccLiqOrder.LiqOrder1>();
            }
            return this.liqOrder1;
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
         *         &lt;element name="LIQ_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "liqorder"
        })
        public static class LiqOrder1 {

            @XmlElement(name = "COMPONENT_NAME")
            protected String componentname;
            @XmlElement(name = "LIQ_ORDER")
            protected BigDecimal liqorder;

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
     *         &lt;element name="EXPECTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="OUTSTANDING" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ADVANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "expected",
        "overdue",
        "outstanding",
        "advance",
        "compccy"
    })
    public static class AccountStats {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "EXPECTED")
        protected BigDecimal expected;
        @XmlElement(name = "OVERDUE")
        protected BigDecimal overdue;
        @XmlElement(name = "OUTSTANDING")
        protected BigDecimal outstanding;
        @XmlElement(name = "ADVANCE")
        protected BigDecimal advance;
        @XmlElement(name = "COMPCCY")
        protected String compccy;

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
         * Gets the value of the expected property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXPECTED() {
            return expected;
        }

        /**
         * Sets the value of the expected property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXPECTED(BigDecimal value) {
            this.expected = value;
        }

        /**
         * Gets the value of the overdue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOVERDUE() {
            return overdue;
        }

        /**
         * Sets the value of the overdue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOVERDUE(BigDecimal value) {
            this.overdue = value;
        }

        /**
         * Gets the value of the outstanding property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOUTSTANDING() {
            return outstanding;
        }

        /**
         * Sets the value of the outstanding property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOUTSTANDING(BigDecimal value) {
            this.outstanding = value;
        }

        /**
         * Gets the value of the advance property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getADVANCE() {
            return advance;
        }

        /**
         * Sets the value of the advance property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setADVANCE(BigDecimal value) {
            this.advance = value;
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
     *         &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
    public static class AdvSuppress {

        @XmlElement(name = "MSGTYPE", required = true)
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
     *         &lt;element name="EVNT" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "evnt",
        "msgtype",
        "suppress",
        "priority"
    })
    public static class Advices {

        @XmlElement(name = "EVNT", required = true)
        protected String evnt;
        @XmlElement(name = "MSGTYPE", required = true)
        protected String msgtype;
        @XmlElement(name = "SUPPRESS")
        protected String suppress;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;

        /**
         * Gets the value of the evnt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVNT() {
            return evnt;
        }

        /**
         * Sets the value of the evnt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVNT(String value) {
            this.evnt = value;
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
     *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OCCUPANCYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETWIDTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETLENGTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PURCHASEORDERNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GEOCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BNACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MSACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "assetclass",
        "assettyp",
        "assetsubtyp",
        "assetstatus",
        "occupancytyp",
        "assetyear",
        "assetmake",
        "assetmodel",
        "assetwidth",
        "assetlength",
        "purchaseorderno",
        "geocode",
        "bnacode",
        "msacode",
        "address1",
        "address2",
        "address3",
        "address4"
    })
    public static class AssetHome {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "ASSETCLASS")
        protected String assetclass;
        @XmlElement(name = "ASSETTYP")
        protected String assettyp;
        @XmlElement(name = "ASSETSUBTYP")
        protected String assetsubtyp;
        @XmlElement(name = "ASSETSTATUS")
        protected String assetstatus;
        @XmlElement(name = "OCCUPANCYTYP")
        protected String occupancytyp;
        @XmlElement(name = "ASSETYEAR")
        protected String assetyear;
        @XmlElement(name = "ASSETMAKE")
        protected String assetmake;
        @XmlElement(name = "ASSETMODEL")
        protected String assetmodel;
        @XmlElement(name = "ASSETWIDTH")
        protected String assetwidth;
        @XmlElement(name = "ASSETLENGTH")
        protected String assetlength;
        @XmlElement(name = "PURCHASEORDERNO")
        protected String purchaseorderno;
        @XmlElement(name = "GEOCODE")
        protected String geocode;
        @XmlElement(name = "BNACODE")
        protected String bnacode;
        @XmlElement(name = "MSACODE")
        protected String msacode;
        @XmlElement(name = "ADDRESS1")
        protected String address1;
        @XmlElement(name = "ADDRESS2")
        protected String address2;
        @XmlElement(name = "ADDRESS3")
        protected String address3;
        @XmlElement(name = "ADDRESS4")
        protected String address4;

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
         * Gets the value of the assetclass property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETCLASS() {
            return assetclass;
        }

        /**
         * Sets the value of the assetclass property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETCLASS(String value) {
            this.assetclass = value;
        }

        /**
         * Gets the value of the assettyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETTYP() {
            return assettyp;
        }

        /**
         * Sets the value of the assettyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETTYP(String value) {
            this.assettyp = value;
        }

        /**
         * Gets the value of the assetsubtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSUBTYP() {
            return assetsubtyp;
        }

        /**
         * Sets the value of the assetsubtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSUBTYP(String value) {
            this.assetsubtyp = value;
        }

        /**
         * Gets the value of the assetstatus property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSTATUS() {
            return assetstatus;
        }

        /**
         * Sets the value of the assetstatus property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSTATUS(String value) {
            this.assetstatus = value;
        }

        /**
         * Gets the value of the occupancytyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOCCUPANCYTYP() {
            return occupancytyp;
        }

        /**
         * Sets the value of the occupancytyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOCCUPANCYTYP(String value) {
            this.occupancytyp = value;
        }

        /**
         * Gets the value of the assetyear property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETYEAR() {
            return assetyear;
        }

        /**
         * Sets the value of the assetyear property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETYEAR(String value) {
            this.assetyear = value;
        }

        /**
         * Gets the value of the assetmake property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMAKE() {
            return assetmake;
        }

        /**
         * Sets the value of the assetmake property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMAKE(String value) {
            this.assetmake = value;
        }

        /**
         * Gets the value of the assetmodel property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMODEL() {
            return assetmodel;
        }

        /**
         * Sets the value of the assetmodel property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMODEL(String value) {
            this.assetmodel = value;
        }

        /**
         * Gets the value of the assetwidth property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETWIDTH() {
            return assetwidth;
        }

        /**
         * Sets the value of the assetwidth property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETWIDTH(String value) {
            this.assetwidth = value;
        }

        /**
         * Gets the value of the assetlength property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETLENGTH() {
            return assetlength;
        }

        /**
         * Sets the value of the assetlength property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETLENGTH(String value) {
            this.assetlength = value;
        }

        /**
         * Gets the value of the purchaseorderno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPURCHASEORDERNO() {
            return purchaseorderno;
        }

        /**
         * Sets the value of the purchaseorderno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPURCHASEORDERNO(String value) {
            this.purchaseorderno = value;
        }

        /**
         * Gets the value of the geocode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGEOCODE() {
            return geocode;
        }

        /**
         * Sets the value of the geocode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGEOCODE(String value) {
            this.geocode = value;
        }

        /**
         * Gets the value of the bnacode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNACODE() {
            return bnacode;
        }

        /**
         * Sets the value of the bnacode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNACODE(String value) {
            this.bnacode = value;
        }

        /**
         * Gets the value of the msacode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSACODE() {
            return msacode;
        }

        /**
         * Sets the value of the msacode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSACODE(String value) {
            this.msacode = value;
        }

        /**
         * Gets the value of the address1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS1() {
            return address1;
        }

        /**
         * Sets the value of the address1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS1(String value) {
            this.address1 = value;
        }

        /**
         * Gets the value of the address2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS2() {
            return address2;
        }

        /**
         * Sets the value of the address2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS2(String value) {
            this.address2 = value;
        }

        /**
         * Gets the value of the address3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS3() {
            return address3;
        }

        /**
         * Sets the value of the address3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS3(String value) {
            this.address3 = value;
        }

        /**
         * Gets the value of the address4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS4() {
            return address4;
        }

        /**
         * Sets the value of the address4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS4(String value) {
            this.address4 = value;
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
     *         &lt;element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETBODY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="IDENTITYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "address3",
        "address4",
        "accno",
        "brn",
        "assetclass",
        "assettyp",
        "assetsubtyp",
        "assetstatus",
        "assetyear",
        "assetmake",
        "assetmodel",
        "assetbody",
        "identityno",
        "regno",
        "address1",
        "address2"
    })
    public static class AssetOthers {

        @XmlElement(name = "ADDRESS3")
        protected String address3;
        @XmlElement(name = "ADDRESS4")
        protected String address4;
        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "ASSETCLASS")
        protected String assetclass;
        @XmlElement(name = "ASSETTYP")
        protected String assettyp;
        @XmlElement(name = "ASSETSUBTYP")
        protected String assetsubtyp;
        @XmlElement(name = "ASSETSTATUS")
        protected String assetstatus;
        @XmlElement(name = "ASSETYEAR")
        protected String assetyear;
        @XmlElement(name = "ASSETMAKE")
        protected String assetmake;
        @XmlElement(name = "ASSETMODEL")
        protected String assetmodel;
        @XmlElement(name = "ASSETBODY")
        protected String assetbody;
        @XmlElement(name = "IDENTITYNO")
        protected String identityno;
        @XmlElement(name = "REGNO")
        protected String regno;
        @XmlElement(name = "ADDRESS1")
        protected String address1;
        @XmlElement(name = "ADDRESS2")
        protected String address2;

        /**
         * Gets the value of the address3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS3() {
            return address3;
        }

        /**
         * Sets the value of the address3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS3(String value) {
            this.address3 = value;
        }

        /**
         * Gets the value of the address4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS4() {
            return address4;
        }

        /**
         * Sets the value of the address4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS4(String value) {
            this.address4 = value;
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
         * Gets the value of the assetclass property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETCLASS() {
            return assetclass;
        }

        /**
         * Sets the value of the assetclass property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETCLASS(String value) {
            this.assetclass = value;
        }

        /**
         * Gets the value of the assettyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETTYP() {
            return assettyp;
        }

        /**
         * Sets the value of the assettyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETTYP(String value) {
            this.assettyp = value;
        }

        /**
         * Gets the value of the assetsubtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSUBTYP() {
            return assetsubtyp;
        }

        /**
         * Sets the value of the assetsubtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSUBTYP(String value) {
            this.assetsubtyp = value;
        }

        /**
         * Gets the value of the assetstatus property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSTATUS() {
            return assetstatus;
        }

        /**
         * Sets the value of the assetstatus property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSTATUS(String value) {
            this.assetstatus = value;
        }

        /**
         * Gets the value of the assetyear property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETYEAR() {
            return assetyear;
        }

        /**
         * Sets the value of the assetyear property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETYEAR(String value) {
            this.assetyear = value;
        }

        /**
         * Gets the value of the assetmake property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMAKE() {
            return assetmake;
        }

        /**
         * Sets the value of the assetmake property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMAKE(String value) {
            this.assetmake = value;
        }

        /**
         * Gets the value of the assetmodel property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMODEL() {
            return assetmodel;
        }

        /**
         * Sets the value of the assetmodel property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMODEL(String value) {
            this.assetmodel = value;
        }

        /**
         * Gets the value of the assetbody property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETBODY() {
            return assetbody;
        }

        /**
         * Sets the value of the assetbody property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETBODY(String value) {
            this.assetbody = value;
        }

        /**
         * Gets the value of the identityno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIDENTITYNO() {
            return identityno;
        }

        /**
         * Sets the value of the identityno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIDENTITYNO(String value) {
            this.identityno = value;
        }

        /**
         * Gets the value of the regno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGNO() {
            return regno;
        }

        /**
         * Sets the value of the regno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGNO(String value) {
            this.regno = value;
        }

        /**
         * Gets the value of the address1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS1() {
            return address1;
        }

        /**
         * Sets the value of the address1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS1(String value) {
            this.address1 = value;
        }

        /**
         * Gets the value of the address2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS2() {
            return address2;
        }

        /**
         * Sets the value of the address2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS2(String value) {
            this.address2 = value;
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
     *         &lt;element name="OFFSETMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="LENDMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VALCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPOWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PROPVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "offsetmargin",
        "lendmargin",
        "valccy",
        "accno",
        "brn",
        "propname",
        "propaddress1",
        "propaddress2",
        "propaddress3",
        "propaddress4",
        "country",
        "propowner",
        "propage",
        "propval"
    })
    public static class AssetProp {

        @XmlElement(name = "OFFSETMARGIN")
        protected BigDecimal offsetmargin;
        @XmlElement(name = "LENDMARGIN")
        protected BigDecimal lendmargin;
        @XmlElement(name = "VALCCY")
        protected String valccy;
        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "PROPNAME")
        protected String propname;
        @XmlElement(name = "PROPADDRESS1")
        protected String propaddress1;
        @XmlElement(name = "PROPADDRESS2")
        protected String propaddress2;
        @XmlElement(name = "PROPADDRESS3")
        protected String propaddress3;
        @XmlElement(name = "PROPADDRESS4")
        protected String propaddress4;
        @XmlElement(name = "COUNTRY")
        protected String country;
        @XmlElement(name = "PROPOWNER")
        protected String propowner;
        @XmlElement(name = "PROPAGE")
        protected BigDecimal propage;
        @XmlElement(name = "PROPVAL")
        protected BigDecimal propval;

        /**
         * Gets the value of the offsetmargin property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOFFSETMARGIN() {
            return offsetmargin;
        }

        /**
         * Sets the value of the offsetmargin property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOFFSETMARGIN(BigDecimal value) {
            this.offsetmargin = value;
        }

        /**
         * Gets the value of the lendmargin property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLENDMARGIN() {
            return lendmargin;
        }

        /**
         * Sets the value of the lendmargin property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLENDMARGIN(BigDecimal value) {
            this.lendmargin = value;
        }

        /**
         * Gets the value of the valccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALCCY() {
            return valccy;
        }

        /**
         * Sets the value of the valccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALCCY(String value) {
            this.valccy = value;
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
         * Gets the value of the propname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPNAME() {
            return propname;
        }

        /**
         * Sets the value of the propname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPNAME(String value) {
            this.propname = value;
        }

        /**
         * Gets the value of the propaddress1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPADDRESS1() {
            return propaddress1;
        }

        /**
         * Sets the value of the propaddress1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPADDRESS1(String value) {
            this.propaddress1 = value;
        }

        /**
         * Gets the value of the propaddress2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPADDRESS2() {
            return propaddress2;
        }

        /**
         * Sets the value of the propaddress2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPADDRESS2(String value) {
            this.propaddress2 = value;
        }

        /**
         * Gets the value of the propaddress3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPADDRESS3() {
            return propaddress3;
        }

        /**
         * Sets the value of the propaddress3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPADDRESS3(String value) {
            this.propaddress3 = value;
        }

        /**
         * Gets the value of the propaddress4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPADDRESS4() {
            return propaddress4;
        }

        /**
         * Sets the value of the propaddress4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPADDRESS4(String value) {
            this.propaddress4 = value;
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
         * Gets the value of the propowner property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPOWNER() {
            return propowner;
        }

        /**
         * Sets the value of the propowner property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPOWNER(String value) {
            this.propowner = value;
        }

        /**
         * Gets the value of the propage property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPROPAGE() {
            return propage;
        }

        /**
         * Sets the value of the propage property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPROPAGE(BigDecimal value) {
            this.propage = value;
        }

        /**
         * Gets the value of the propval property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPROPVAL() {
            return propval;
        }

        /**
         * Sets the value of the propval property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPROPVAL(BigDecimal value) {
            this.propval = value;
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
     *         &lt;element name="ASSET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="VALSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VALSUPPLEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VALEDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="WHOLESALEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="RETAILVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="USGLVL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="IMPACTUSGLVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="TOTVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "asset",
        "valdt",
        "valsource",
        "valsupplement",
        "valedition",
        "wholesalevalue",
        "retailvalue",
        "usglvl",
        "impactusglvl",
        "totval"
    })
    public static class AssetValuations {

        @XmlElement(name = "ASSET")
        protected String asset;
        @XmlElement(name = "VALDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "VALSOURCE")
        protected String valsource;
        @XmlElement(name = "VALSUPPLEMENT")
        protected String valsupplement;
        @XmlElement(name = "VALEDITION")
        protected String valedition;
        @XmlElement(name = "WHOLESALEVALUE")
        protected BigDecimal wholesalevalue;
        @XmlElement(name = "RETAILVALUE")
        protected BigDecimal retailvalue;
        @XmlElement(name = "USGLVL")
        protected String usglvl;
        @XmlElement(name = "IMPACTUSGLVL")
        protected BigDecimal impactusglvl;
        @XmlElement(name = "TOTVAL")
        protected BigDecimal totval;

        /**
         * Gets the value of the asset property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSET() {
            return asset;
        }

        /**
         * Sets the value of the asset property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSET(String value) {
            this.asset = value;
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
         * Gets the value of the valsource property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALSOURCE() {
            return valsource;
        }

        /**
         * Sets the value of the valsource property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALSOURCE(String value) {
            this.valsource = value;
        }

        /**
         * Gets the value of the valsupplement property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALSUPPLEMENT() {
            return valsupplement;
        }

        /**
         * Sets the value of the valsupplement property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALSUPPLEMENT(String value) {
            this.valsupplement = value;
        }

        /**
         * Gets the value of the valedition property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALEDITION() {
            return valedition;
        }

        /**
         * Sets the value of the valedition property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALEDITION(String value) {
            this.valedition = value;
        }

        /**
         * Gets the value of the wholesalevalue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getWHOLESALEVALUE() {
            return wholesalevalue;
        }

        /**
         * Sets the value of the wholesalevalue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setWHOLESALEVALUE(BigDecimal value) {
            this.wholesalevalue = value;
        }

        /**
         * Gets the value of the retailvalue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRETAILVALUE() {
            return retailvalue;
        }

        /**
         * Sets the value of the retailvalue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRETAILVALUE(BigDecimal value) {
            this.retailvalue = value;
        }

        /**
         * Gets the value of the usglvl property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUSGLVL() {
            return usglvl;
        }

        /**
         * Sets the value of the usglvl property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUSGLVL(String value) {
            this.usglvl = value;
        }

        /**
         * Gets the value of the impactusglvl property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getIMPACTUSGLVL() {
            return impactusglvl;
        }

        /**
         * Sets the value of the impactusglvl property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setIMPACTUSGLVL(BigDecimal value) {
            this.impactusglvl = value;
        }

        /**
         * Gets the value of the totval property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTVAL() {
            return totval;
        }

        /**
         * Sets the value of the totval property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTVAL(BigDecimal value) {
            this.totval = value;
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
     *         &lt;element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETBODY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="IDENTITYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "assetclass",
        "assettyp",
        "assetsubtyp",
        "assetstatus",
        "assetyear",
        "assetmake",
        "assetmodel",
        "assetbody",
        "identityno",
        "regno",
        "address1",
        "address2",
        "address3",
        "address4"
    })
    public static class AssetVehicle {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "ASSETCLASS")
        protected String assetclass;
        @XmlElement(name = "ASSETTYP")
        protected String assettyp;
        @XmlElement(name = "ASSETSUBTYP")
        protected String assetsubtyp;
        @XmlElement(name = "ASSETSTATUS")
        protected String assetstatus;
        @XmlElement(name = "ASSETYEAR")
        protected BigDecimal assetyear;
        @XmlElement(name = "ASSETMAKE")
        protected String assetmake;
        @XmlElement(name = "ASSETMODEL")
        protected String assetmodel;
        @XmlElement(name = "ASSETBODY")
        protected String assetbody;
        @XmlElement(name = "IDENTITYNO")
        protected String identityno;
        @XmlElement(name = "REGNO")
        protected String regno;
        @XmlElement(name = "ADDRESS1")
        protected String address1;
        @XmlElement(name = "ADDRESS2")
        protected String address2;
        @XmlElement(name = "ADDRESS3")
        protected String address3;
        @XmlElement(name = "ADDRESS4")
        protected String address4;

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
         * Gets the value of the assetclass property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETCLASS() {
            return assetclass;
        }

        /**
         * Sets the value of the assetclass property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETCLASS(String value) {
            this.assetclass = value;
        }

        /**
         * Gets the value of the assettyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETTYP() {
            return assettyp;
        }

        /**
         * Sets the value of the assettyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETTYP(String value) {
            this.assettyp = value;
        }

        /**
         * Gets the value of the assetsubtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSUBTYP() {
            return assetsubtyp;
        }

        /**
         * Sets the value of the assetsubtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSUBTYP(String value) {
            this.assetsubtyp = value;
        }

        /**
         * Gets the value of the assetstatus property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSTATUS() {
            return assetstatus;
        }

        /**
         * Sets the value of the assetstatus property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSTATUS(String value) {
            this.assetstatus = value;
        }

        /**
         * Gets the value of the assetyear property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSETYEAR() {
            return assetyear;
        }

        /**
         * Sets the value of the assetyear property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSETYEAR(BigDecimal value) {
            this.assetyear = value;
        }

        /**
         * Gets the value of the assetmake property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMAKE() {
            return assetmake;
        }

        /**
         * Sets the value of the assetmake property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMAKE(String value) {
            this.assetmake = value;
        }

        /**
         * Gets the value of the assetmodel property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMODEL() {
            return assetmodel;
        }

        /**
         * Sets the value of the assetmodel property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMODEL(String value) {
            this.assetmodel = value;
        }

        /**
         * Gets the value of the assetbody property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETBODY() {
            return assetbody;
        }

        /**
         * Sets the value of the assetbody property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETBODY(String value) {
            this.assetbody = value;
        }

        /**
         * Gets the value of the identityno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIDENTITYNO() {
            return identityno;
        }

        /**
         * Sets the value of the identityno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIDENTITYNO(String value) {
            this.identityno = value;
        }

        /**
         * Gets the value of the regno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGNO() {
            return regno;
        }

        /**
         * Sets the value of the regno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGNO(String value) {
            this.regno = value;
        }

        /**
         * Gets the value of the address1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS1() {
            return address1;
        }

        /**
         * Sets the value of the address1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS1(String value) {
            this.address1 = value;
        }

        /**
         * Gets the value of the address2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS2() {
            return address2;
        }

        /**
         * Sets the value of the address2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS2(String value) {
            this.address2 = value;
        }

        /**
         * Gets the value of the address3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS3() {
            return address3;
        }

        /**
         * Sets the value of the address3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS3(String value) {
            this.address3 = value;
        }

        /**
         * Gets the value of the address4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS4() {
            return address4;
        }

        /**
         * Sets the value of the address4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS4(String value) {
            this.address4 = value;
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
     *         &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
        "desc",
        "checked"
    })
    public static class Checklist {

        @XmlElement(name = "DESC", required = true)
        protected String desc;
        @XmlElement(name = "CHECKED")
        protected String checked;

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
     *         &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIROMODECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIROSERVICECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIRONUMBERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACCNAMECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBRNCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACCNAMEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBRNCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGPRODCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SECTORCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDDURINGINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDDURINGROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UPLDSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UPLDSOURCECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SVCACCAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="WAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIROMODEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIROSERVICEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIRONUMBERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTRUNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROUTINGNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDPOINTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGPRODCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SECTORCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTRUNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROUTINGNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDPOINTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SETTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="Chg-Sch" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="SETTLEMENTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ORGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="LCYEQUI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHLINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTREADJUST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ADJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LASTPMTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="READJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="LASTREADJRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SUSPAMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SUSPAMTCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SUSPREADSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="IRRAPPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="Chg-Dtls" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
     *                   &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *                   &lt;element name="RECORDROWID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "payeradd1DR",
        "payeradd2DR",
        "payeradd3DR",
        "payeradd4DR",
        "giromodecr",
        "giroservicecr",
        "gironumbercr",
        "payeraccnocr",
        "payerbankcdcr",
        "payerbrncr",
        "payeradd1CR",
        "payeradd2CR",
        "payeradd3CR",
        "payeradd4CR",
        "irrappl",
        "svcaccbrn",
        "extaccnocr",
        "extaccnamecr",
        "clgbankcdcr",
        "clgbrncdcr",
        "pccatcr",
        "extaccnodr",
        "extaccnamedr",
        "clgbankcddr",
        "clgbrncddr",
        "clgprodcddr",
        "sectorcddr",
        "fundduringinit",
        "fundduringroll",
        "compccy",
        "upldsourcedr",
        "upldsourcecr",
        "compname",
        "draccbrn",
        "craccbrn",
        "svcaccac",
        "waive",
        "giromodedr",
        "giroservicedr",
        "gironumberdr",
        "payeraccnodr",
        "payerbankcddr",
        "payerbrndr",
        "pccatdr",
        "cardno",
        "instrunocr",
        "routingnocr",
        "endpointcr",
        "clgprodcdcr",
        "sectorcdcr",
        "instrunodr",
        "routingnodr",
        "endpointdr",
        "settlccy",
        "cmptype",
        "maincomp",
        "splint",
        "splintamt",
        "penalbasiscomp",
        "capitalized",
        "drpaymode",
        "crpaymode",
        "effdt",
        "settlementseqnum",
        "crprodac",
        "drprodac",
        "chgSch",
        "chgDtls"
    })
    public static class ChgComp {

        @XmlElement(name = "PAYERADD1DR")
        protected String payeradd1DR;
        @XmlElement(name = "PAYERADD2DR")
        protected String payeradd2DR;
        @XmlElement(name = "PAYERADD3DR")
        protected String payeradd3DR;
        @XmlElement(name = "PAYERADD4DR")
        protected String payeradd4DR;
        @XmlElement(name = "GIROMODECR")
        protected String giromodecr;
        @XmlElement(name = "GIROSERVICECR")
        protected String giroservicecr;
        @XmlElement(name = "GIRONUMBERCR")
        protected String gironumbercr;
        @XmlElement(name = "PAYERACCNOCR")
        protected String payeraccnocr;
        @XmlElement(name = "PAYERBANKCDCR")
        protected String payerbankcdcr;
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
        @XmlElement(name = "SVCACCBRN")
        protected String svcaccbrn;
        @XmlElement(name = "EXTACCNOCR")
        protected String extaccnocr;
        @XmlElement(name = "EXTACCNAMECR")
        protected String extaccnamecr;
        @XmlElement(name = "CLGBANKCDCR")
        protected String clgbankcdcr;
        @XmlElement(name = "CLGBRNCDCR")
        protected String clgbrncdcr;
        @XmlElement(name = "PCCATCR")
        protected String pccatcr;
        @XmlElement(name = "EXTACCNODR")
        protected String extaccnodr;
        @XmlElement(name = "EXTACCNAMEDR")
        protected String extaccnamedr;
        @XmlElement(name = "CLGBANKCDDR")
        protected String clgbankcddr;
        @XmlElement(name = "CLGBRNCDDR")
        protected String clgbrncddr;
        @XmlElement(name = "CLGPRODCDDR")
        protected String clgprodcddr;
        @XmlElement(name = "SECTORCDDR")
        protected String sectorcddr;
        @XmlElement(name = "FUNDDURINGINIT")
        protected String fundduringinit;
        @XmlElement(name = "FUNDDURINGROLL")
        protected String fundduringroll;
        @XmlElement(name = "COMPCCY")
        protected String compccy;
        @XmlElement(name = "UPLDSOURCEDR")
        protected String upldsourcedr;
        @XmlElement(name = "UPLDSOURCECR")
        protected String upldsourcecr;
        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "SVCACCAC")
        protected String svcaccac;
        @XmlElement(name = "WAIVE")
        protected String waive;
        @XmlElement(name = "GIROMODEDR")
        protected String giromodedr;
        @XmlElement(name = "GIROSERVICEDR")
        protected String giroservicedr;
        @XmlElement(name = "GIRONUMBERDR")
        protected String gironumberdr;
        @XmlElement(name = "PAYERACCNODR")
        protected String payeraccnodr;
        @XmlElement(name = "PAYERBANKCDDR")
        protected String payerbankcddr;
        @XmlElement(name = "PAYERBRNDR")
        protected String payerbrndr;
        @XmlElement(name = "PCCATDR")
        protected String pccatdr;
        @XmlElement(name = "CARDNO")
        protected String cardno;
        @XmlElement(name = "INSTRUNOCR")
        protected String instrunocr;
        @XmlElement(name = "ROUTINGNOCR")
        protected String routingnocr;
        @XmlElement(name = "ENDPOINTCR")
        protected String endpointcr;
        @XmlElement(name = "CLGPRODCDCR")
        protected String clgprodcdcr;
        @XmlElement(name = "SECTORCDCR")
        protected String sectorcdcr;
        @XmlElement(name = "INSTRUNODR")
        protected String instrunodr;
        @XmlElement(name = "ROUTINGNODR")
        protected String routingnodr;
        @XmlElement(name = "ENDPOINTDR")
        protected String endpointdr;
        @XmlElement(name = "SETTLCCY")
        protected String settlccy;
        @XmlElement(name = "CMPTYPE")
        protected String cmptype;
        @XmlElement(name = "MAINCOMP")
        protected String maincomp;
        @XmlElement(name = "SPLINT")
        protected String splint;
        @XmlElement(name = "SPLINTAMT")
        protected BigDecimal splintamt;
        @XmlElement(name = "PENALBASISCOMP")
        protected String penalbasiscomp;
        @XmlElement(name = "CAPITALIZED")
        protected String capitalized;
        @XmlElement(name = "DRPAYMODE")
        protected String drpaymode;
        @XmlElement(name = "CRPAYMODE")
        protected String crpaymode;
        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM")
        protected BigDecimal settlementseqnum;
        @XmlElement(name = "CRPRODAC")
        protected String crprodac;
        @XmlElement(name = "DRPRODAC")
        protected String drprodac;
        @XmlElement(name = "Chg-Sch")
        protected List<CommitVamiFullType.ChgComp.ChgSch> chgSch;
        @XmlElement(name = "Chg-Dtls")
        protected List<CommitVamiFullType.ChgComp.ChgDtls> chgDtls;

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
         * Gets the value of the payerbankcdcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCDCR() {
            return payerbankcdcr;
        }

        /**
         * Sets the value of the payerbankcdcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCDCR(String value) {
            this.payerbankcdcr = value;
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
         * Gets the value of the extaccnamecr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNAMECR() {
            return extaccnamecr;
        }

        /**
         * Sets the value of the extaccnamecr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNAMECR(String value) {
            this.extaccnamecr = value;
        }

        /**
         * Gets the value of the clgbankcdcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBANKCDCR() {
            return clgbankcdcr;
        }

        /**
         * Sets the value of the clgbankcdcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBANKCDCR(String value) {
            this.clgbankcdcr = value;
        }

        /**
         * Gets the value of the clgbrncdcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNCDCR() {
            return clgbrncdcr;
        }

        /**
         * Sets the value of the clgbrncdcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNCDCR(String value) {
            this.clgbrncdcr = value;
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
         * Gets the value of the extaccnamedr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNAMEDR() {
            return extaccnamedr;
        }

        /**
         * Sets the value of the extaccnamedr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNAMEDR(String value) {
            this.extaccnamedr = value;
        }

        /**
         * Gets the value of the clgbankcddr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBANKCDDR() {
            return clgbankcddr;
        }

        /**
         * Sets the value of the clgbankcddr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBANKCDDR(String value) {
            this.clgbankcddr = value;
        }

        /**
         * Gets the value of the clgbrncddr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNCDDR() {
            return clgbrncddr;
        }

        /**
         * Sets the value of the clgbrncddr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNCDDR(String value) {
            this.clgbrncddr = value;
        }

        /**
         * Gets the value of the clgprodcddr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODCDDR() {
            return clgprodcddr;
        }

        /**
         * Sets the value of the clgprodcddr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODCDDR(String value) {
            this.clgprodcddr = value;
        }

        /**
         * Gets the value of the sectorcddr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCDDR() {
            return sectorcddr;
        }

        /**
         * Sets the value of the sectorcddr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCDDR(String value) {
            this.sectorcddr = value;
        }

        /**
         * Gets the value of the fundduringinit property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDDURINGINIT() {
            return fundduringinit;
        }

        /**
         * Sets the value of the fundduringinit property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDDURINGINIT(String value) {
            this.fundduringinit = value;
        }

        /**
         * Gets the value of the fundduringroll property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDDURINGROLL() {
            return fundduringroll;
        }

        /**
         * Sets the value of the fundduringroll property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDDURINGROLL(String value) {
            this.fundduringroll = value;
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
         * Gets the value of the upldsourcedr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPLDSOURCEDR() {
            return upldsourcedr;
        }

        /**
         * Sets the value of the upldsourcedr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPLDSOURCEDR(String value) {
            this.upldsourcedr = value;
        }

        /**
         * Gets the value of the upldsourcecr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPLDSOURCECR() {
            return upldsourcecr;
        }

        /**
         * Sets the value of the upldsourcecr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPLDSOURCECR(String value) {
            this.upldsourcecr = value;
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
         * Gets the value of the svcaccac property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSVCACCAC() {
            return svcaccac;
        }

        /**
         * Sets the value of the svcaccac property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSVCACCAC(String value) {
            this.svcaccac = value;
        }

        /**
         * Gets the value of the waive property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVE() {
            return waive;
        }

        /**
         * Sets the value of the waive property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVE(String value) {
            this.waive = value;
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
         * Gets the value of the payerbankcddr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCDDR() {
            return payerbankcddr;
        }

        /**
         * Sets the value of the payerbankcddr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCDDR(String value) {
            this.payerbankcddr = value;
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
         * Gets the value of the instrunocr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUNOCR() {
            return instrunocr;
        }

        /**
         * Sets the value of the instrunocr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUNOCR(String value) {
            this.instrunocr = value;
        }

        /**
         * Gets the value of the routingnocr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNOCR() {
            return routingnocr;
        }

        /**
         * Sets the value of the routingnocr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNOCR(String value) {
            this.routingnocr = value;
        }

        /**
         * Gets the value of the endpointcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPOINTCR() {
            return endpointcr;
        }

        /**
         * Sets the value of the endpointcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPOINTCR(String value) {
            this.endpointcr = value;
        }

        /**
         * Gets the value of the clgprodcdcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODCDCR() {
            return clgprodcdcr;
        }

        /**
         * Sets the value of the clgprodcdcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODCDCR(String value) {
            this.clgprodcdcr = value;
        }

        /**
         * Gets the value of the sectorcdcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCDCR() {
            return sectorcdcr;
        }

        /**
         * Sets the value of the sectorcdcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCDCR(String value) {
            this.sectorcdcr = value;
        }

        /**
         * Gets the value of the instrunodr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUNODR() {
            return instrunodr;
        }

        /**
         * Sets the value of the instrunodr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUNODR(String value) {
            this.instrunodr = value;
        }

        /**
         * Gets the value of the routingnodr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNODR() {
            return routingnodr;
        }

        /**
         * Sets the value of the routingnodr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNODR(String value) {
            this.routingnodr = value;
        }

        /**
         * Gets the value of the endpointdr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPOINTDR() {
            return endpointdr;
        }

        /**
         * Sets the value of the endpointdr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPOINTDR(String value) {
            this.endpointdr = value;
        }

        /**
         * Gets the value of the settlccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLCCY() {
            return settlccy;
        }

        /**
         * Sets the value of the settlccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLCCY(String value) {
            this.settlccy = value;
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
         * Gets the value of the maincomp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCOMP() {
            return maincomp;
        }

        /**
         * Sets the value of the maincomp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCOMP(String value) {
            this.maincomp = value;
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
         * Gets the value of the drpaymode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMODE() {
            return drpaymode;
        }

        /**
         * Sets the value of the drpaymode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMODE(String value) {
            this.drpaymode = value;
        }

        /**
         * Gets the value of the crpaymode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMODE() {
            return crpaymode;
        }

        /**
         * Sets the value of the crpaymode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMODE(String value) {
            this.crpaymode = value;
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
         * Gets the value of the chgSch property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the chgSch property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getChgSch().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CommitVamiFullType.ChgComp.ChgSch }
         * 
         * 
         */
        public List<CommitVamiFullType.ChgComp.ChgSch> getChgSch() {
            if (chgSch == null) {
                chgSch = new ArrayList<CommitVamiFullType.ChgComp.ChgSch>();
            }
            return this.chgSch;
        }

        /**
         * Gets the value of the chgDtls property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the chgDtls property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getChgDtls().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CommitVamiFullType.ChgComp.ChgDtls }
         * 
         * 
         */
        public List<CommitVamiFullType.ChgComp.ChgDtls> getChgDtls() {
            if (chgDtls == null) {
                chgDtls = new ArrayList<CommitVamiFullType.ChgComp.ChgDtls>();
            }
            return this.chgDtls;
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
         *         &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
         *         &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
         *         &lt;element name="RECORDROWID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "schduedt",
            "amtdue",
            "amtsettl",
            "waiverflg",
            "eventcd",
            "recordrowid"
        })
        public static class ChgDtls {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "SCHDUEDT", required = true)
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "WAIVERFLG")
            protected String waiverflg;
            @XmlElement(name = "EVENTCD", required = true)
            protected String eventcd;
            @XmlElement(name = "RECORDROWID")
            protected String recordrowid;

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
             * Gets the value of the waiverflg property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLG() {
                return waiverflg;
            }

            /**
             * Sets the value of the waiverflg property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLG(String value) {
                this.waiverflg = value;
            }

            /**
             * Gets the value of the eventcd property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEVENTCD() {
                return eventcd;
            }

            /**
             * Sets the value of the eventcd property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEVENTCD(String value) {
                this.eventcd = value;
            }

            /**
             * Gets the value of the recordrowid property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRECORDROWID() {
                return recordrowid;
            }

            /**
             * Sets the value of the recordrowid property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRECORDROWID(String value) {
                this.recordrowid = value;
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
         *         &lt;element name="SETTLEMENTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SCHSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ORGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="LCYEQUI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SCHLINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTREADJUST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ADJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="LASTPMTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="READJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="LASTREADJRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SUSPAMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SUSPAMTCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SUSPREADSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="IRRAPPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "settlementccy",
            "amtdue",
            "amtwaived",
            "formulaname",
            "schtype",
            "schstdate",
            "gracedays",
            "orgamt",
            "adjamt",
            "amtsettled",
            "amtoverdue",
            "accramt",
            "lcyequi",
            "dlyavgamt",
            "emiamt",
            "schflag",
            "waiver",
            "schlinkage",
            "capitalized",
            "processno",
            "amtreadjust",
            "adjsettled",
            "schstat",
            "accgl",
            "lastpmtvaldt",
            "retrystdt",
            "moraint",
            "schno",
            "writeoffamt",
            "readjsettled",
            "lastreadjrate",
            "suspamtdue",
            "suspamtsettled",
            "suspamtccy",
            "suspreadamt",
            "suspreadsettled",
            "lastsuspxrate",
            "irrapplicable",
            "listdays",
            "listavgamt"
        })
        public static class ChgSch {

            @XmlElement(name = "DUEDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar duedate;
            @XmlElement(name = "SETTLEMENTCCY")
            protected String settlementccy;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTWAIVED")
            protected BigDecimal amtwaived;
            @XmlElement(name = "FORMULANAME")
            protected String formulaname;
            @XmlElement(name = "SCHTYPE")
            protected String schtype;
            @XmlElement(name = "SCHSTDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdate;
            @XmlElement(name = "GRACEDAYS")
            protected BigDecimal gracedays;
            @XmlElement(name = "ORGAMT")
            protected BigDecimal orgamt;
            @XmlElement(name = "ADJAMT")
            protected BigDecimal adjamt;
            @XmlElement(name = "AMTSETTLED")
            protected BigDecimal amtsettled;
            @XmlElement(name = "AMTOVERDUE")
            protected BigDecimal amtoverdue;
            @XmlElement(name = "ACCRAMT")
            protected BigDecimal accramt;
            @XmlElement(name = "LCYEQUI")
            protected BigDecimal lcyequi;
            @XmlElement(name = "DLYAVGAMT")
            protected BigDecimal dlyavgamt;
            @XmlElement(name = "EMIAMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "SCHFLAG")
            protected String schflag;
            @XmlElement(name = "WAIVER")
            protected String waiver;
            @XmlElement(name = "SCHLINKAGE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schlinkage;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "PROCESSNO")
            protected BigDecimal processno;
            @XmlElement(name = "AMTREADJUST")
            protected BigDecimal amtreadjust;
            @XmlElement(name = "ADJSETTLED")
            protected BigDecimal adjsettled;
            @XmlElement(name = "SCHSTAT")
            protected String schstat;
            @XmlElement(name = "ACCGL")
            protected String accgl;
            @XmlElement(name = "LASTPMTVALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar lastpmtvaldt;
            @XmlElement(name = "RETRYSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar retrystdt;
            @XmlElement(name = "MORAINT")
            protected BigDecimal moraint;
            @XmlElement(name = "SCHNO")
            protected BigDecimal schno;
            @XmlElement(name = "WRITEOFFAMT")
            protected BigDecimal writeoffamt;
            @XmlElement(name = "READJSETTLED")
            protected BigDecimal readjsettled;
            @XmlElement(name = "LASTREADJRATE")
            protected BigDecimal lastreadjrate;
            @XmlElement(name = "SUSPAMTDUE")
            protected BigDecimal suspamtdue;
            @XmlElement(name = "SUSPAMTSETTLED")
            protected BigDecimal suspamtsettled;
            @XmlElement(name = "SUSPAMTCCY")
            protected BigDecimal suspamtccy;
            @XmlElement(name = "SUSPREADAMT")
            protected BigDecimal suspreadamt;
            @XmlElement(name = "SUSPREADSETTLED")
            protected BigDecimal suspreadsettled;
            @XmlElement(name = "LASTSUSPXRATE")
            protected BigDecimal lastsuspxrate;
            @XmlElement(name = "IRRAPPLICABLE")
            protected String irrapplicable;
            @XmlElement(name = "LISTDAYS")
            protected String listdays;
            @XmlElement(name = "LISTAVGAMT")
            protected String listavgamt;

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
             * Gets the value of the amtwaived property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTWAIVED() {
                return amtwaived;
            }

            /**
             * Sets the value of the amtwaived property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTWAIVED(BigDecimal value) {
                this.amtwaived = value;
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
             * Gets the value of the schstdate property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHSTDATE() {
                return schstdate;
            }

            /**
             * Sets the value of the schstdate property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHSTDATE(XMLGregorianCalendar value) {
                this.schstdate = value;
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
             * Gets the value of the orgamt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getORGAMT() {
                return orgamt;
            }

            /**
             * Sets the value of the orgamt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setORGAMT(BigDecimal value) {
                this.orgamt = value;
            }

            /**
             * Gets the value of the adjamt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJAMT() {
                return adjamt;
            }

            /**
             * Sets the value of the adjamt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJAMT(BigDecimal value) {
                this.adjamt = value;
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
             * Gets the value of the lcyequi property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYEQUI() {
                return lcyequi;
            }

            /**
             * Sets the value of the lcyequi property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYEQUI(BigDecimal value) {
                this.lcyequi = value;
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
             * Gets the value of the waiver property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVER() {
                return waiver;
            }

            /**
             * Sets the value of the waiver property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVER(String value) {
                this.waiver = value;
            }

            /**
             * Gets the value of the schlinkage property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHLINKAGE() {
                return schlinkage;
            }

            /**
             * Sets the value of the schlinkage property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHLINKAGE(XMLGregorianCalendar value) {
                this.schlinkage = value;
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
             * Gets the value of the amtreadjust property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTREADJUST() {
                return amtreadjust;
            }

            /**
             * Sets the value of the amtreadjust property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTREADJUST(BigDecimal value) {
                this.amtreadjust = value;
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
             * Gets the value of the schstat property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHSTAT() {
                return schstat;
            }

            /**
             * Sets the value of the schstat property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHSTAT(String value) {
                this.schstat = value;
            }

            /**
             * Gets the value of the accgl property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCGL() {
                return accgl;
            }

            /**
             * Sets the value of the accgl property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCGL(String value) {
                this.accgl = value;
            }

            /**
             * Gets the value of the lastpmtvaldt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getLASTPMTVALDT() {
                return lastpmtvaldt;
            }

            /**
             * Sets the value of the lastpmtvaldt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setLASTPMTVALDT(XMLGregorianCalendar value) {
                this.lastpmtvaldt = value;
            }

            /**
             * Gets the value of the retrystdt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getRETRYSTDT() {
                return retrystdt;
            }

            /**
             * Sets the value of the retrystdt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setRETRYSTDT(XMLGregorianCalendar value) {
                this.retrystdt = value;
            }

            /**
             * Gets the value of the moraint property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMORAINT() {
                return moraint;
            }

            /**
             * Sets the value of the moraint property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMORAINT(BigDecimal value) {
                this.moraint = value;
            }

            /**
             * Gets the value of the schno property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSCHNO() {
                return schno;
            }

            /**
             * Sets the value of the schno property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSCHNO(BigDecimal value) {
                this.schno = value;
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
             * Gets the value of the lastreadjrate property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLASTREADJRATE() {
                return lastreadjrate;
            }

            /**
             * Sets the value of the lastreadjrate property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLASTREADJRATE(BigDecimal value) {
                this.lastreadjrate = value;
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
             * Gets the value of the suspamtccy property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTCCY() {
                return suspamtccy;
            }

            /**
             * Sets the value of the suspamtccy property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTCCY(BigDecimal value) {
                this.suspamtccy = value;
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
     *         &lt;element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDNAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "fieldvalue",
        "fldnam"
    })
    public static class ClvwsAccountUdfChar {

        @XmlElement(name = "FIELD_VALUE")
        protected String fieldvalue;
        @XmlElement(name = "FLDNAM")
        protected String fldnam;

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

        /**
         * Gets the value of the fldnam property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDNAM() {
            return fldnam;
        }

        /**
         * Sets the value of the fldnam property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDNAM(String value) {
            this.fldnam = value;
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
     *         &lt;element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FLDNAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "fieldvalue",
        "fldnam"
    })
    public static class ClvwsAccountUdfDat {

        @XmlElement(name = "FIELD_VALUE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fieldvalue;
        @XmlElement(name = "FLDNAM")
        protected String fldnam;

        /**
         * Gets the value of the fieldvalue property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDVALUE() {
            return fieldvalue;
        }

        /**
         * Sets the value of the fieldvalue property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDVALUE(XMLGregorianCalendar value) {
            this.fieldvalue = value;
        }

        /**
         * Gets the value of the fldnam property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDNAM() {
            return fldnam;
        }

        /**
         * Sets the value of the fldnam property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDNAM(String value) {
            this.fldnam = value;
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
     *         &lt;element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FLDNAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "fieldvalue",
        "fldnam"
    })
    public static class ClvwsAccountUdfNum {

        @XmlElement(name = "FIELD_VALUE")
        protected BigDecimal fieldvalue;
        @XmlElement(name = "FLDNAM")
        protected String fldnam;

        /**
         * Gets the value of the fieldvalue property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDVALUE() {
            return fieldvalue;
        }

        /**
         * Sets the value of the fieldvalue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDVALUE(BigDecimal value) {
            this.fieldvalue = value;
        }

        /**
         * Gets the value of the fldnam property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDNAM() {
            return fldnam;
        }

        /**
         * Sets the value of the fldnam property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDNAM(String value) {
            this.fldnam = value;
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
     *         &lt;element name="DSBRFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MORTGAGEGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LSTDSBRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="LONMATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "dsbrflag",
        "mortgagegrp",
        "lstdsbrdt",
        "lonmatdt"
    })
    public static class Comit {

        @XmlElement(name = "DSBRFLAG")
        protected String dsbrflag;
        @XmlElement(name = "MORTGAGEGRP")
        protected String mortgagegrp;
        @XmlElement(name = "LSTDSBRDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lstdsbrdt;
        @XmlElement(name = "LONMATDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lonmatdt;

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

        /**
         * Gets the value of the mortgagegrp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMORTGAGEGRP() {
            return mortgagegrp;
        }

        /**
         * Sets the value of the mortgagegrp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMORTGAGEGRP(String value) {
            this.mortgagegrp = value;
        }

        /**
         * Gets the value of the lstdsbrdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLSTDSBRDT() {
            return lstdsbrdt;
        }

        /**
         * Sets the value of the lstdsbrdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLSTDSBRDT(XMLGregorianCalendar value) {
            this.lstdsbrdt = value;
        }

        /**
         * Gets the value of the lonmatdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLONMATDT() {
            return lonmatdt;
        }

        /**
         * Sets the value of the lonmatdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLONMATDT(XMLGregorianCalendar value) {
            this.lonmatdt = value;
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
     *         &lt;element name="COMSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="COMITEVNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LNKBRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LINKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="LINKEVNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LINKESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="LINKCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LINKCCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="COMTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="INCRFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMITBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "comseqno",
        "comitevnt",
        "lnkbrncode",
        "linkrefno",
        "linkdt",
        "linkevnt",
        "linkesn",
        "linkccy",
        "linkccyamt",
        "comtamt",
        "incrflg",
        "comitbal"
    })
    public static class Comitdtls {

        @XmlElement(name = "COMSEQNO")
        protected BigDecimal comseqno;
        @XmlElement(name = "COMITEVNT")
        protected String comitevnt;
        @XmlElement(name = "LNKBRNCODE")
        protected String lnkbrncode;
        @XmlElement(name = "LINKREFNO")
        protected String linkrefno;
        @XmlElement(name = "LINKDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar linkdt;
        @XmlElement(name = "LINKEVNT")
        protected String linkevnt;
        @XmlElement(name = "LINKESN")
        protected BigDecimal linkesn;
        @XmlElement(name = "LINKCCY")
        protected String linkccy;
        @XmlElement(name = "LINKCCYAMT")
        protected BigDecimal linkccyamt;
        @XmlElement(name = "COMTAMT")
        protected BigDecimal comtamt;
        @XmlElement(name = "INCRFLG")
        protected String incrflg;
        @XmlElement(name = "COMITBAL")
        protected BigDecimal comitbal;

        /**
         * Gets the value of the comseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCOMSEQNO() {
            return comseqno;
        }

        /**
         * Sets the value of the comseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCOMSEQNO(BigDecimal value) {
            this.comseqno = value;
        }

        /**
         * Gets the value of the comitevnt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMITEVNT() {
            return comitevnt;
        }

        /**
         * Sets the value of the comitevnt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMITEVNT(String value) {
            this.comitevnt = value;
        }

        /**
         * Gets the value of the lnkbrncode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLNKBRNCODE() {
            return lnkbrncode;
        }

        /**
         * Sets the value of the lnkbrncode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLNKBRNCODE(String value) {
            this.lnkbrncode = value;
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
         * Gets the value of the linkdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLINKDT() {
            return linkdt;
        }

        /**
         * Sets the value of the linkdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLINKDT(XMLGregorianCalendar value) {
            this.linkdt = value;
        }

        /**
         * Gets the value of the linkevnt property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEVNT() {
            return linkevnt;
        }

        /**
         * Sets the value of the linkevnt property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEVNT(String value) {
            this.linkevnt = value;
        }

        /**
         * Gets the value of the linkesn property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKESN() {
            return linkesn;
        }

        /**
         * Sets the value of the linkesn property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKESN(BigDecimal value) {
            this.linkesn = value;
        }

        /**
         * Gets the value of the linkccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKCCY() {
            return linkccy;
        }

        /**
         * Sets the value of the linkccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKCCY(String value) {
            this.linkccy = value;
        }

        /**
         * Gets the value of the linkccyamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKCCYAMT() {
            return linkccyamt;
        }

        /**
         * Sets the value of the linkccyamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKCCYAMT(BigDecimal value) {
            this.linkccyamt = value;
        }

        /**
         * Gets the value of the comtamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCOMTAMT() {
            return comtamt;
        }

        /**
         * Sets the value of the comtamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCOMTAMT(BigDecimal value) {
            this.comtamt = value;
        }

        /**
         * Gets the value of the incrflg property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINCRFLG() {
            return incrflg;
        }

        /**
         * Sets the value of the incrflg property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINCRFLG(String value) {
            this.incrflg = value;
        }

        /**
         * Gets the value of the comitbal property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCOMITBAL() {
            return comitbal;
        }

        /**
         * Sets the value of the comitbal property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCOMITBAL(BigDecimal value) {
            this.comitbal = value;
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
     *         &lt;element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIROMODECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIROSERVICECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIRONUMBERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACCNAMECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBRNCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTACCNAMEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGBRNCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGPRDCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SECTORCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDDURINGINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FUNDDURINGROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UPLDSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UPLDSOURCECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SVCACCAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="WAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIROMODEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIROSERVICEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GIRONUMBERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTRUNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROUTINGNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDPOINTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLGPRODCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SECTORCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSTRUNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ROUTINGNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENDPOINTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SETTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRPAYMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CRPAYMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="Comp-Sch" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="PAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PMNTPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PAYDTLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BENBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BENNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPOUNDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="COMPOUNDMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="COMPOUNDYEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SCHTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="Acc-Sch-Cmp" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SETTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ORIGAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="LCYEQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="EMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ADJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LASTPMNTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="READJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="LASTREADJXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SUSPAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SUSPAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SUSPREADSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="AMORTPRINC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="Disbursals" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="DTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="MANUALAMTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
     *                   &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="AMTTODSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="AMTTODSBR_CUR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="Revisions" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
     *                   &lt;element name="APPLIEDFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "payeradd1DR",
        "payeradd2DR",
        "payeradd3DR",
        "payeradd4DR",
        "giromodecr",
        "giroservicecr",
        "gironumbercr",
        "payeraccnocr",
        "payerbankcdcr",
        "payerbrncr",
        "payeradd1CR",
        "payeradd2CR",
        "payeradd3CR",
        "payeradd4CR",
        "irrappl",
        "svcaccbrn",
        "extaccnocr",
        "extaccnamecr",
        "clgbankcdcr",
        "clgbrncdcr",
        "pccatcr",
        "extaccnodr",
        "extaccnamedr",
        "clgbankcddr",
        "clgbrncddr",
        "clgprdcddr",
        "sectorcddr",
        "fundduringinit",
        "fundduringroll",
        "compccy",
        "upldsourcedr",
        "upldsourcecr",
        "compname",
        "draccbrn",
        "craccbrn",
        "svcaccac",
        "waive",
        "verifyfunds",
        "giromodedr",
        "giroservicedr",
        "gironumberdr",
        "payeraccnodr",
        "payerbankcddr",
        "payerbrndr",
        "pccatdr",
        "cardno",
        "instrunocr",
        "routingnocr",
        "endpointcr",
        "clgprodcdcr",
        "sectorcdcr",
        "instrunodr",
        "routingnodr",
        "endpointdr",
        "settlccy",
        "cmptype",
        "maincomp",
        "splint",
        "splintamt",
        "penalbasiscomp",
        "capitalized",
        "drpaymentmode",
        "crpaymentmode",
        "settlementseqnum",
        "crprodac",
        "drprodac",
        "liquidationmode",
        "compSch",
        "accSchCmp",
        "disbursals",
        "revisions"
    })
    public static class Components {

        @XmlElement(name = "PAYERADD1DR")
        protected String payeradd1DR;
        @XmlElement(name = "PAYERADD2DR")
        protected String payeradd2DR;
        @XmlElement(name = "PAYERADD3DR")
        protected String payeradd3DR;
        @XmlElement(name = "PAYERADD4DR")
        protected String payeradd4DR;
        @XmlElement(name = "GIROMODECR")
        protected String giromodecr;
        @XmlElement(name = "GIROSERVICECR")
        protected String giroservicecr;
        @XmlElement(name = "GIRONUMBERCR")
        protected String gironumbercr;
        @XmlElement(name = "PAYERACCNOCR")
        protected String payeraccnocr;
        @XmlElement(name = "PAYERBANKCDCR")
        protected String payerbankcdcr;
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
        @XmlElement(name = "SVCACCBRN")
        protected String svcaccbrn;
        @XmlElement(name = "EXTACCNOCR")
        protected String extaccnocr;
        @XmlElement(name = "EXTACCNAMECR")
        protected String extaccnamecr;
        @XmlElement(name = "CLGBANKCDCR")
        protected String clgbankcdcr;
        @XmlElement(name = "CLGBRNCDCR")
        protected String clgbrncdcr;
        @XmlElement(name = "PCCATCR")
        protected String pccatcr;
        @XmlElement(name = "EXTACCNODR")
        protected String extaccnodr;
        @XmlElement(name = "EXTACCNAMEDR")
        protected String extaccnamedr;
        @XmlElement(name = "CLGBANKCDDR")
        protected String clgbankcddr;
        @XmlElement(name = "CLGBRNCDDR")
        protected String clgbrncddr;
        @XmlElement(name = "CLGPRDCDDR")
        protected String clgprdcddr;
        @XmlElement(name = "SECTORCDDR")
        protected String sectorcddr;
        @XmlElement(name = "FUNDDURINGINIT")
        protected String fundduringinit;
        @XmlElement(name = "FUNDDURINGROLL")
        protected String fundduringroll;
        @XmlElement(name = "COMPCCY")
        protected String compccy;
        @XmlElement(name = "UPLDSOURCEDR")
        protected String upldsourcedr;
        @XmlElement(name = "UPLDSOURCECR")
        protected String upldsourcecr;
        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "SVCACCAC")
        protected String svcaccac;
        @XmlElement(name = "WAIVE")
        protected String waive;
        @XmlElement(name = "VERIFYFUNDS")
        protected String verifyfunds;
        @XmlElement(name = "GIROMODEDR")
        protected String giromodedr;
        @XmlElement(name = "GIROSERVICEDR")
        protected String giroservicedr;
        @XmlElement(name = "GIRONUMBERDR")
        protected String gironumberdr;
        @XmlElement(name = "PAYERACCNODR")
        protected String payeraccnodr;
        @XmlElement(name = "PAYERBANKCDDR")
        protected String payerbankcddr;
        @XmlElement(name = "PAYERBRNDR")
        protected String payerbrndr;
        @XmlElement(name = "PCCATDR")
        protected String pccatdr;
        @XmlElement(name = "CARDNO")
        protected String cardno;
        @XmlElement(name = "INSTRUNOCR")
        protected String instrunocr;
        @XmlElement(name = "ROUTINGNOCR")
        protected String routingnocr;
        @XmlElement(name = "ENDPOINTCR")
        protected String endpointcr;
        @XmlElement(name = "CLGPRODCDCR")
        protected String clgprodcdcr;
        @XmlElement(name = "SECTORCDCR")
        protected String sectorcdcr;
        @XmlElement(name = "INSTRUNODR")
        protected String instrunodr;
        @XmlElement(name = "ROUTINGNODR")
        protected String routingnodr;
        @XmlElement(name = "ENDPOINTDR")
        protected String endpointdr;
        @XmlElement(name = "SETTLCCY")
        protected String settlccy;
        @XmlElement(name = "CMPTYPE")
        protected String cmptype;
        @XmlElement(name = "MAINCOMP")
        protected String maincomp;
        @XmlElement(name = "SPLINT")
        protected String splint;
        @XmlElement(name = "SPLINTAMT")
        protected BigDecimal splintamt;
        @XmlElement(name = "PENALBASISCOMP")
        protected String penalbasiscomp;
        @XmlElement(name = "CAPITALIZED")
        protected String capitalized;
        @XmlElement(name = "DRPAYMENTMODE")
        protected String drpaymentmode;
        @XmlElement(name = "CRPAYMENTMODE")
        protected String crpaymentmode;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM")
        protected BigDecimal settlementseqnum;
        @XmlElement(name = "CRPRODAC")
        protected String crprodac;
        @XmlElement(name = "DRPRODAC")
        protected String drprodac;
        @XmlElement(name = "LIQUIDATION_MODE")
        protected String liquidationmode;
        @XmlElement(name = "Comp-Sch")
        protected List<CommitVamiFullType.Components.CompSch> compSch;
        @XmlElement(name = "Acc-Sch-Cmp")
        protected List<CommitVamiFullType.Components.AccSchCmp> accSchCmp;
        @XmlElement(name = "Disbursals")
        protected List<CommitVamiFullType.Components.Disbursals> disbursals;
        @XmlElement(name = "Revisions")
        protected List<CommitVamiFullType.Components.Revisions> revisions;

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
         * Gets the value of the payerbankcdcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCDCR() {
            return payerbankcdcr;
        }

        /**
         * Sets the value of the payerbankcdcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCDCR(String value) {
            this.payerbankcdcr = value;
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
         * Gets the value of the extaccnamecr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNAMECR() {
            return extaccnamecr;
        }

        /**
         * Sets the value of the extaccnamecr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNAMECR(String value) {
            this.extaccnamecr = value;
        }

        /**
         * Gets the value of the clgbankcdcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBANKCDCR() {
            return clgbankcdcr;
        }

        /**
         * Sets the value of the clgbankcdcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBANKCDCR(String value) {
            this.clgbankcdcr = value;
        }

        /**
         * Gets the value of the clgbrncdcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNCDCR() {
            return clgbrncdcr;
        }

        /**
         * Sets the value of the clgbrncdcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNCDCR(String value) {
            this.clgbrncdcr = value;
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
         * Gets the value of the extaccnamedr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNAMEDR() {
            return extaccnamedr;
        }

        /**
         * Sets the value of the extaccnamedr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNAMEDR(String value) {
            this.extaccnamedr = value;
        }

        /**
         * Gets the value of the clgbankcddr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBANKCDDR() {
            return clgbankcddr;
        }

        /**
         * Sets the value of the clgbankcddr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBANKCDDR(String value) {
            this.clgbankcddr = value;
        }

        /**
         * Gets the value of the clgbrncddr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNCDDR() {
            return clgbrncddr;
        }

        /**
         * Sets the value of the clgbrncddr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNCDDR(String value) {
            this.clgbrncddr = value;
        }

        /**
         * Gets the value of the clgprdcddr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRDCDDR() {
            return clgprdcddr;
        }

        /**
         * Sets the value of the clgprdcddr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRDCDDR(String value) {
            this.clgprdcddr = value;
        }

        /**
         * Gets the value of the sectorcddr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCDDR() {
            return sectorcddr;
        }

        /**
         * Sets the value of the sectorcddr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCDDR(String value) {
            this.sectorcddr = value;
        }

        /**
         * Gets the value of the fundduringinit property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDDURINGINIT() {
            return fundduringinit;
        }

        /**
         * Sets the value of the fundduringinit property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDDURINGINIT(String value) {
            this.fundduringinit = value;
        }

        /**
         * Gets the value of the fundduringroll property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDDURINGROLL() {
            return fundduringroll;
        }

        /**
         * Sets the value of the fundduringroll property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDDURINGROLL(String value) {
            this.fundduringroll = value;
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
         * Gets the value of the upldsourcedr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPLDSOURCEDR() {
            return upldsourcedr;
        }

        /**
         * Sets the value of the upldsourcedr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPLDSOURCEDR(String value) {
            this.upldsourcedr = value;
        }

        /**
         * Gets the value of the upldsourcecr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPLDSOURCECR() {
            return upldsourcecr;
        }

        /**
         * Sets the value of the upldsourcecr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPLDSOURCECR(String value) {
            this.upldsourcecr = value;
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
         * Gets the value of the svcaccac property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSVCACCAC() {
            return svcaccac;
        }

        /**
         * Sets the value of the svcaccac property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSVCACCAC(String value) {
            this.svcaccac = value;
        }

        /**
         * Gets the value of the waive property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVE() {
            return waive;
        }

        /**
         * Sets the value of the waive property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVE(String value) {
            this.waive = value;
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
         * Gets the value of the payerbankcddr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCDDR() {
            return payerbankcddr;
        }

        /**
         * Sets the value of the payerbankcddr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCDDR(String value) {
            this.payerbankcddr = value;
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
         * Gets the value of the instrunocr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUNOCR() {
            return instrunocr;
        }

        /**
         * Sets the value of the instrunocr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUNOCR(String value) {
            this.instrunocr = value;
        }

        /**
         * Gets the value of the routingnocr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNOCR() {
            return routingnocr;
        }

        /**
         * Sets the value of the routingnocr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNOCR(String value) {
            this.routingnocr = value;
        }

        /**
         * Gets the value of the endpointcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPOINTCR() {
            return endpointcr;
        }

        /**
         * Sets the value of the endpointcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPOINTCR(String value) {
            this.endpointcr = value;
        }

        /**
         * Gets the value of the clgprodcdcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODCDCR() {
            return clgprodcdcr;
        }

        /**
         * Sets the value of the clgprodcdcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODCDCR(String value) {
            this.clgprodcdcr = value;
        }

        /**
         * Gets the value of the sectorcdcr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCDCR() {
            return sectorcdcr;
        }

        /**
         * Sets the value of the sectorcdcr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCDCR(String value) {
            this.sectorcdcr = value;
        }

        /**
         * Gets the value of the instrunodr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUNODR() {
            return instrunodr;
        }

        /**
         * Sets the value of the instrunodr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUNODR(String value) {
            this.instrunodr = value;
        }

        /**
         * Gets the value of the routingnodr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNODR() {
            return routingnodr;
        }

        /**
         * Sets the value of the routingnodr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNODR(String value) {
            this.routingnodr = value;
        }

        /**
         * Gets the value of the endpointdr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPOINTDR() {
            return endpointdr;
        }

        /**
         * Sets the value of the endpointdr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPOINTDR(String value) {
            this.endpointdr = value;
        }

        /**
         * Gets the value of the settlccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLCCY() {
            return settlccy;
        }

        /**
         * Sets the value of the settlccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLCCY(String value) {
            this.settlccy = value;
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
         * Gets the value of the maincomp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCOMP() {
            return maincomp;
        }

        /**
         * Sets the value of the maincomp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCOMP(String value) {
            this.maincomp = value;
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
         * Gets the value of the compSch property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the compSch property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCompSch().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CommitVamiFullType.Components.CompSch }
         * 
         * 
         */
        public List<CommitVamiFullType.Components.CompSch> getCompSch() {
            if (compSch == null) {
                compSch = new ArrayList<CommitVamiFullType.Components.CompSch>();
            }
            return this.compSch;
        }

        /**
         * Gets the value of the accSchCmp property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the accSchCmp property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAccSchCmp().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CommitVamiFullType.Components.AccSchCmp }
         * 
         * 
         */
        public List<CommitVamiFullType.Components.AccSchCmp> getAccSchCmp() {
            if (accSchCmp == null) {
                accSchCmp = new ArrayList<CommitVamiFullType.Components.AccSchCmp>();
            }
            return this.accSchCmp;
        }

        /**
         * Gets the value of the disbursals property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the disbursals property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDisbursals().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CommitVamiFullType.Components.Disbursals }
         * 
         * 
         */
        public List<CommitVamiFullType.Components.Disbursals> getDisbursals() {
            if (disbursals == null) {
                disbursals = new ArrayList<CommitVamiFullType.Components.Disbursals>();
            }
            return this.disbursals;
        }

        /**
         * Gets the value of the revisions property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the revisions property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getRevisions().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CommitVamiFullType.Components.Revisions }
         * 
         * 
         */
        public List<CommitVamiFullType.Components.Revisions> getRevisions() {
            if (revisions == null) {
                revisions = new ArrayList<CommitVamiFullType.Components.Revisions>();
            }
            return this.revisions;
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
         *         &lt;element name="SETTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ORIGAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="LCYEQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="EMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ADJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="LASTPMNTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="READJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="LASTREADJXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SUSPAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SUSPAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SUSPREADSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="AMORTPRINC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "gracedays",
            "settlccy",
            "origamtdue",
            "amtdue",
            "adjamt",
            "amtsettl",
            "amtoverdue",
            "accramt",
            "lcyequiv",
            "dlyavgamt",
            "emamt",
            "schflg",
            "waiverflg",
            "schlink",
            "capitalized",
            "processno",
            "amtreadj",
            "adjsettl",
            "schstatus",
            "accgl",
            "lastpmntvaldt",
            "retrystdt",
            "moraint",
            "schno",
            "writeoffamt",
            "readjsettl",
            "lastreadjxrate",
            "suspamtdue",
            "suspamtsettl",
            "suspamtlcy",
            "suspreadamt",
            "suspreadsettl",
            "lastsuspxrate",
            "amtwaived",
            "irrappl",
            "listdays",
            "listavgamt",
            "amortprinc"
        })
        public static class AccSchCmp {

            @XmlElement(name = "SCHDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "GRACEDAYS")
            protected BigDecimal gracedays;
            @XmlElement(name = "SETTLCCY")
            protected String settlccy;
            @XmlElement(name = "ORIGAMTDUE")
            protected BigDecimal origamtdue;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "ADJAMT")
            protected BigDecimal adjamt;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "AMTOVERDUE")
            protected BigDecimal amtoverdue;
            @XmlElement(name = "ACCRAMT")
            protected BigDecimal accramt;
            @XmlElement(name = "LCYEQUIV")
            protected BigDecimal lcyequiv;
            @XmlElement(name = "DLYAVGAMT")
            protected BigDecimal dlyavgamt;
            @XmlElement(name = "EMAMT")
            protected BigDecimal emamt;
            @XmlElement(name = "SCHFLG")
            protected String schflg;
            @XmlElement(name = "WAIVERFLG")
            protected String waiverflg;
            @XmlElement(name = "SCHLINK")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schlink;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "PROCESSNO")
            protected BigDecimal processno;
            @XmlElement(name = "AMTREADJ")
            protected BigDecimal amtreadj;
            @XmlElement(name = "ADJSETTL")
            protected BigDecimal adjsettl;
            @XmlElement(name = "SCHSTATUS")
            protected String schstatus;
            @XmlElement(name = "ACCGL")
            protected String accgl;
            @XmlElement(name = "LASTPMNTVALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar lastpmntvaldt;
            @XmlElement(name = "RETRYSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar retrystdt;
            @XmlElement(name = "MORAINT")
            protected BigDecimal moraint;
            @XmlElement(name = "SCHNO")
            protected BigDecimal schno;
            @XmlElement(name = "WRITEOFFAMT")
            protected BigDecimal writeoffamt;
            @XmlElement(name = "READJSETTL")
            protected BigDecimal readjsettl;
            @XmlElement(name = "LASTREADJXRATE")
            protected BigDecimal lastreadjxrate;
            @XmlElement(name = "SUSPAMTDUE")
            protected BigDecimal suspamtdue;
            @XmlElement(name = "SUSPAMTSETTL")
            protected BigDecimal suspamtsettl;
            @XmlElement(name = "SUSPAMTLCY")
            protected BigDecimal suspamtlcy;
            @XmlElement(name = "SUSPREADAMT")
            protected BigDecimal suspreadamt;
            @XmlElement(name = "SUSPREADSETTL")
            protected BigDecimal suspreadsettl;
            @XmlElement(name = "LASTSUSPXRATE")
            protected BigDecimal lastsuspxrate;
            @XmlElement(name = "AMTWAIVED")
            protected BigDecimal amtwaived;
            @XmlElement(name = "IRRAPPL")
            protected String irrappl;
            @XmlElement(name = "LISTDAYS")
            protected String listdays;
            @XmlElement(name = "LISTAVGAMT")
            protected String listavgamt;
            @XmlElement(name = "AMORTPRINC")
            protected String amortprinc;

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

            /**
             * Gets the value of the settlccy property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSETTLCCY() {
                return settlccy;
            }

            /**
             * Sets the value of the settlccy property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSETTLCCY(String value) {
                this.settlccy = value;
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
             * Gets the value of the adjamt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJAMT() {
                return adjamt;
            }

            /**
             * Sets the value of the adjamt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJAMT(BigDecimal value) {
                this.adjamt = value;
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
             * Gets the value of the lcyequiv property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYEQUIV() {
                return lcyequiv;
            }

            /**
             * Sets the value of the lcyequiv property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYEQUIV(BigDecimal value) {
                this.lcyequiv = value;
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
             * Gets the value of the emamt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMAMT() {
                return emamt;
            }

            /**
             * Sets the value of the emamt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMAMT(BigDecimal value) {
                this.emamt = value;
            }

            /**
             * Gets the value of the schflg property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHFLG() {
                return schflg;
            }

            /**
             * Sets the value of the schflg property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHFLG(String value) {
                this.schflg = value;
            }

            /**
             * Gets the value of the waiverflg property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLG() {
                return waiverflg;
            }

            /**
             * Sets the value of the waiverflg property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLG(String value) {
                this.waiverflg = value;
            }

            /**
             * Gets the value of the schlink property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHLINK() {
                return schlink;
            }

            /**
             * Sets the value of the schlink property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHLINK(XMLGregorianCalendar value) {
                this.schlink = value;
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
             * Gets the value of the adjsettl property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJSETTL() {
                return adjsettl;
            }

            /**
             * Sets the value of the adjsettl property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJSETTL(BigDecimal value) {
                this.adjsettl = value;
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
             * Gets the value of the accgl property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCGL() {
                return accgl;
            }

            /**
             * Sets the value of the accgl property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCGL(String value) {
                this.accgl = value;
            }

            /**
             * Gets the value of the lastpmntvaldt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getLASTPMNTVALDT() {
                return lastpmntvaldt;
            }

            /**
             * Sets the value of the lastpmntvaldt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setLASTPMNTVALDT(XMLGregorianCalendar value) {
                this.lastpmntvaldt = value;
            }

            /**
             * Gets the value of the retrystdt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getRETRYSTDT() {
                return retrystdt;
            }

            /**
             * Sets the value of the retrystdt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setRETRYSTDT(XMLGregorianCalendar value) {
                this.retrystdt = value;
            }

            /**
             * Gets the value of the moraint property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMORAINT() {
                return moraint;
            }

            /**
             * Sets the value of the moraint property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMORAINT(BigDecimal value) {
                this.moraint = value;
            }

            /**
             * Gets the value of the schno property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSCHNO() {
                return schno;
            }

            /**
             * Sets the value of the schno property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSCHNO(BigDecimal value) {
                this.schno = value;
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
             * Gets the value of the readjsettl property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getREADJSETTL() {
                return readjsettl;
            }

            /**
             * Sets the value of the readjsettl property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setREADJSETTL(BigDecimal value) {
                this.readjsettl = value;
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
             * Gets the value of the suspamtsettl property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTSETTL() {
                return suspamtsettl;
            }

            /**
             * Sets the value of the suspamtsettl property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTSETTL(BigDecimal value) {
                this.suspamtsettl = value;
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
             * Gets the value of the suspreadsettl property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPREADSETTL() {
                return suspreadsettl;
            }

            /**
             * Sets the value of the suspreadsettl property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPREADSETTL(BigDecimal value) {
                this.suspreadsettl = value;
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
             * Gets the value of the amtwaived property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTWAIVED() {
                return amtwaived;
            }

            /**
             * Sets the value of the amtwaived property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTWAIVED(BigDecimal value) {
                this.amtwaived = value;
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
             *     {@link String }
             *     
             */
            public String getAMORTPRINC() {
                return amortprinc;
            }

            /**
             * Sets the value of the amortprinc property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMORTPRINC(String value) {
                this.amortprinc = value;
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
         *         &lt;element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SCHENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="PAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PMNTPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="PAYDTLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="BENBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="BENNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPOUNDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="COMPOUNDMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="COMPOUNDYEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SCHTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
            "unit",
            "schenddt",
            "amt",
            "paymode",
            "pmntprodac",
            "paydtls",
            "benacc",
            "benbank",
            "benname",
            "capitalized",
            "firstduedt",
            "waiverflg",
            "compounddays",
            "compoundmonths",
            "compoundyears",
            "emiamt",
            "duedateson",
            "daysmth",
            "daysyear",
            "freq",
            "formulaname",
            "noofsch",
            "schtyp",
            "schflg"
        })
        public static class CompSch {

            @XmlElement(name = "UNIT")
            protected String unit;
            @XmlElement(name = "SCHENDDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schenddt;
            @XmlElement(name = "AMT")
            protected BigDecimal amt;
            @XmlElement(name = "PAYMODE")
            protected String paymode;
            @XmlElement(name = "PMNTPRODAC")
            protected String pmntprodac;
            @XmlElement(name = "PAYDTLS")
            protected String paydtls;
            @XmlElement(name = "BENACC")
            protected String benacc;
            @XmlElement(name = "BENBANK")
            protected String benbank;
            @XmlElement(name = "BENNAME")
            protected String benname;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "FIRSTDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar firstduedt;
            @XmlElement(name = "WAIVERFLG")
            protected String waiverflg;
            @XmlElement(name = "COMPOUNDDAYS")
            protected BigDecimal compounddays;
            @XmlElement(name = "COMPOUNDMONTHS")
            protected BigDecimal compoundmonths;
            @XmlElement(name = "COMPOUNDYEARS")
            protected BigDecimal compoundyears;
            @XmlElement(name = "EMIAMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "DUEDATESON")
            protected BigDecimal duedateson;
            @XmlElement(name = "DAYSMTH")
            protected String daysmth;
            @XmlElement(name = "DAYSYEAR")
            protected String daysyear;
            @XmlElement(name = "FREQ")
            protected BigDecimal freq;
            @XmlElement(name = "FORMULANAME")
            protected String formulaname;
            @XmlElement(name = "NOOFSCH")
            protected BigDecimal noofsch;
            @XmlElement(name = "SCHTYP")
            protected String schtyp;
            @XmlElement(name = "SCHFLG")
            protected String schflg;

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
             * Gets the value of the schenddt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHENDDT() {
                return schenddt;
            }

            /**
             * Sets the value of the schenddt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHENDDT(XMLGregorianCalendar value) {
                this.schenddt = value;
            }

            /**
             * Gets the value of the amt property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMT() {
                return amt;
            }

            /**
             * Sets the value of the amt property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMT(BigDecimal value) {
                this.amt = value;
            }

            /**
             * Gets the value of the paymode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYMODE() {
                return paymode;
            }

            /**
             * Sets the value of the paymode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYMODE(String value) {
                this.paymode = value;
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
             * Gets the value of the paydtls property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYDTLS() {
                return paydtls;
            }

            /**
             * Sets the value of the paydtls property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYDTLS(String value) {
                this.paydtls = value;
            }

            /**
             * Gets the value of the benacc property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENACC() {
                return benacc;
            }

            /**
             * Sets the value of the benacc property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENACC(String value) {
                this.benacc = value;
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
             * Gets the value of the waiverflg property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLG() {
                return waiverflg;
            }

            /**
             * Sets the value of the waiverflg property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLG(String value) {
                this.waiverflg = value;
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
             * Gets the value of the schtyp property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHTYP() {
                return schtyp;
            }

            /**
             * Sets the value of the schtyp property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHTYP(String value) {
                this.schtyp = value;
            }

            /**
             * Gets the value of the schflg property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHFLG() {
                return schflg;
            }

            /**
             * Sets the value of the schflg property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHFLG(String value) {
                this.schflg = value;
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
         *         &lt;element name="DTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="MANUALAMTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
         *         &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="AMTTODSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="AMTTODSBR_CUR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "dtype",
            "manualamtdsbr",
            "accno",
            "brn",
            "compname",
            "schstdt",
            "schduedt",
            "amttodsbr",
            "schlink",
            "amttodsbrcur"
        })
        public static class Disbursals {

            @XmlElement(name = "DTYPE")
            protected String dtype;
            @XmlElement(name = "MANUALAMTDSBR")
            protected BigDecimal manualamtdsbr;
            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "SCHSTDT", required = true)
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdt;
            @XmlElement(name = "SCHDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "AMTTODSBR")
            protected BigDecimal amttodsbr;
            @XmlElement(name = "SCHLINK")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schlink;
            @XmlElement(name = "AMTTODSBR_CUR")
            protected BigDecimal amttodsbrcur;

            /**
             * Gets the value of the dtype property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDTYPE() {
                return dtype;
            }

            /**
             * Sets the value of the dtype property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDTYPE(String value) {
                this.dtype = value;
            }

            /**
             * Gets the value of the manualamtdsbr property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMANUALAMTDSBR() {
                return manualamtdsbr;
            }

            /**
             * Sets the value of the manualamtdsbr property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMANUALAMTDSBR(BigDecimal value) {
                this.manualamtdsbr = value;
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
             * Gets the value of the amttodsbr property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTTODSBR() {
                return amttodsbr;
            }

            /**
             * Sets the value of the amttodsbr property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTTODSBR(BigDecimal value) {
                this.amttodsbr = value;
            }

            /**
             * Gets the value of the schlink property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHLINK() {
                return schlink;
            }

            /**
             * Sets the value of the schlink property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHLINK(XMLGregorianCalendar value) {
                this.schlink = value;
            }

            /**
             * Gets the value of the amttodsbrcur property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTTODSBRCUR() {
                return amttodsbrcur;
            }

            /**
             * Sets the value of the amttodsbrcur property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTTODSBRCUR(BigDecimal value) {
                this.amttodsbrcur = value;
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
         *         &lt;element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
         *         &lt;element name="APPLIEDFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
            "compname",
            "schstdt",
            "schduedt",
            "appliedflg",
            "schlink"
        })
        public static class Revisions {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "SCHSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdt;
            @XmlElement(name = "SCHDUEDT", required = true)
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "APPLIEDFLG")
            protected String appliedflg;
            @XmlElement(name = "SCHLINK")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schlink;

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
             * Gets the value of the appliedflg property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAPPLIEDFLG() {
                return appliedflg;
            }

            /**
             * Sets the value of the appliedflg property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAPPLIEDFLG(String value) {
                this.appliedflg = value;
            }

            /**
             * Gets the value of the schlink property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHLINK() {
                return schlink;
            }

            /**
             * Sets the value of the schlink property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHLINK(XMLGregorianCalendar value) {
                this.schlink = value;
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
     *         &lt;element name="CREDIRSCORE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AUTOCRSCORE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AGENCYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXTCRSCORE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RULENAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "credirscore",
        "autocrscore",
        "agencycd",
        "extcrscore",
        "rulename"
    })
    public static class CreditScore {

        @XmlElement(name = "CREDIRSCORE")
        protected BigDecimal credirscore;
        @XmlElement(name = "AUTOCRSCORE")
        protected BigDecimal autocrscore;
        @XmlElement(name = "AGENCYCD")
        protected String agencycd;
        @XmlElement(name = "EXTCRSCORE")
        protected String extcrscore;
        @XmlElement(name = "RULENAME")
        protected String rulename;

        /**
         * Gets the value of the credirscore property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCREDIRSCORE() {
            return credirscore;
        }

        /**
         * Sets the value of the credirscore property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCREDIRSCORE(BigDecimal value) {
            this.credirscore = value;
        }

        /**
         * Gets the value of the autocrscore property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAUTOCRSCORE() {
            return autocrscore;
        }

        /**
         * Sets the value of the autocrscore property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAUTOCRSCORE(BigDecimal value) {
            this.autocrscore = value;
        }

        /**
         * Gets the value of the agencycd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAGENCYCD() {
            return agencycd;
        }

        /**
         * Sets the value of the agencycd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAGENCYCD(String value) {
            this.agencycd = value;
        }

        /**
         * Gets the value of the extcrscore property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTCRSCORE() {
            return extcrscore;
        }

        /**
         * Sets the value of the extcrscore property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTCRSCORE(String value) {
            this.extcrscore = value;
        }

        /**
         * Gets the value of the rulename property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRULENAME() {
            return rulename;
        }

        /**
         * Sets the value of the rulename property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRULENAME(String value) {
            this.rulename = value;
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
     *         &lt;element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
     *         &lt;element name="Ude-Vals" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *                   &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CODEUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="RESOLVEDVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "udeVals"
    })
    public static class EffecDate {

        @XmlElement(name = "EFFDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "Ude-Vals")
        protected List<CommitVamiFullType.EffecDate.UdeVals> udeVals;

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
         * Gets the value of the udeVals property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the udeVals property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUdeVals().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CommitVamiFullType.EffecDate.UdeVals }
         * 
         * 
         */
        public List<CommitVamiFullType.EffecDate.UdeVals> getUdeVals() {
            if (udeVals == null) {
                udeVals = new ArrayList<CommitVamiFullType.EffecDate.UdeVals>();
            }
            return this.udeVals;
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
         *         &lt;element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
         *         &lt;element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CODEUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="RESOLVEDVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
            "ratecode",
            "codeusage",
            "resolvedval"
        })
        public static class UdeVals {

            @XmlElement(name = "UDEID", required = true)
            protected String udeid;
            @XmlElement(name = "UDEVAL")
            protected BigDecimal udeval;
            @XmlElement(name = "RATECODE")
            protected String ratecode;
            @XmlElement(name = "CODEUSAGE")
            protected String codeusage;
            @XmlElement(name = "RESOLVEDVAL")
            protected BigDecimal resolvedval;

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
             * Gets the value of the codeusage property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCODEUSAGE() {
                return codeusage;
            }

            /**
             * Sets the value of the codeusage property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCODEUSAGE(String value) {
                this.codeusage = value;
            }

            /**
             * Gets the value of the resolvedval property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRESOLVEDVAL() {
                return resolvedval;
            }

            /**
             * Sets the value of the resolvedval property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRESOLVEDVAL(BigDecimal value) {
                this.resolvedval = value;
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
     *         &lt;element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FINANCETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FINSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="COMMENTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "seqno",
        "financetyp",
        "finsource",
        "ccy",
        "amt",
        "commentdet"
    })
    public static class Financials {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "SEQNO")
        protected BigDecimal seqno;
        @XmlElement(name = "FINANCETYP")
        protected String financetyp;
        @XmlElement(name = "FINSOURCE")
        protected String finsource;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMT")
        protected BigDecimal amt;
        @XmlElement(name = "COMMENTDET")
        protected String commentdet;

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
         * Gets the value of the financetyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFINANCETYP() {
            return financetyp;
        }

        /**
         * Sets the value of the financetyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFINANCETYP(String value) {
            this.financetyp = value;
        }

        /**
         * Gets the value of the finsource property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFINSOURCE() {
            return finsource;
        }

        /**
         * Sets the value of the finsource property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFINSOURCE(String value) {
            this.finsource = value;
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
         * Gets the value of the amt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMT() {
            return amt;
        }

        /**
         * Sets the value of the amt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMT(BigDecimal value) {
            this.amt = value;
        }

        /**
         * Gets the value of the commentdet property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMMENTDET() {
            return commentdet;
        }

        /**
         * Sets the value of the commentdet property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMMENTDET(String value) {
            this.commentdet = value;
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
     *         &lt;element name="HOLPERDS" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
        "holperds"
    })
    public static class HolPeriods {

        @XmlElement(name = "HOLPERDS", required = true)
        protected String holperds;

        /**
         * Gets the value of the holperds property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLPERDS() {
            return holperds;
        }

        /**
         * Sets the value of the holperds property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLPERDS(String value) {
            this.holperds = value;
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
     *         &lt;element name="IRR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="NPV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ACQTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CURNPVACCR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CALCNPV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="NPVCALCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "irr",
        "accramt",
        "npv",
        "acqtyp",
        "curnpvaccr",
        "calcnpv",
        "npvcalcdt"
    })
    public static class Irr {

        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "IRR")
        protected BigDecimal irr;
        @XmlElement(name = "ACCRAMT")
        protected BigDecimal accramt;
        @XmlElement(name = "NPV")
        protected BigDecimal npv;
        @XmlElement(name = "ACQTYP")
        protected String acqtyp;
        @XmlElement(name = "CURNPVACCR")
        protected BigDecimal curnpvaccr;
        @XmlElement(name = "CALCNPV")
        protected BigDecimal calcnpv;
        @XmlElement(name = "NPVCALCDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar npvcalcdt;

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
         * Gets the value of the irr property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getIRR() {
            return irr;
        }

        /**
         * Sets the value of the irr property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setIRR(BigDecimal value) {
            this.irr = value;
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
         * Gets the value of the npv property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNPV() {
            return npv;
        }

        /**
         * Sets the value of the npv property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNPV(BigDecimal value) {
            this.npv = value;
        }

        /**
         * Gets the value of the acqtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACQTYP() {
            return acqtyp;
        }

        /**
         * Sets the value of the acqtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACQTYP(String value) {
            this.acqtyp = value;
        }

        /**
         * Gets the value of the curnpvaccr property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCURNPVACCR() {
            return curnpvaccr;
        }

        /**
         * Sets the value of the curnpvaccr property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCURNPVACCR(BigDecimal value) {
            this.curnpvaccr = value;
        }

        /**
         * Gets the value of the calcnpv property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCALCNPV() {
            return calcnpv;
        }

        /**
         * Sets the value of the calcnpv property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCALCNPV(BigDecimal value) {
            this.calcnpv = value;
        }

        /**
         * Gets the value of the npvcalcdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getNPVCALCDT() {
            return npvcalcdt;
        }

        /**
         * Sets the value of the npvcalcdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setNPVCALCDT(XMLGregorianCalendar value) {
            this.npvcalcdt = value;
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
     *         &lt;element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="COMMENTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "seqno",
        "liabtyp",
        "acctyp",
        "ccy",
        "amt",
        "freq",
        "bal",
        "commentdet"
    })
    public static class Liabilities {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "SEQNO")
        protected BigDecimal seqno;
        @XmlElement(name = "LIABTYP")
        protected String liabtyp;
        @XmlElement(name = "ACCTYP")
        protected String acctyp;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMT")
        protected BigDecimal amt;
        @XmlElement(name = "FREQ")
        protected String freq;
        @XmlElement(name = "BAL")
        protected BigDecimal bal;
        @XmlElement(name = "COMMENTDET")
        protected String commentdet;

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
         * Gets the value of the liabtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIABTYP() {
            return liabtyp;
        }

        /**
         * Sets the value of the liabtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIABTYP(String value) {
            this.liabtyp = value;
        }

        /**
         * Gets the value of the acctyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCTYP() {
            return acctyp;
        }

        /**
         * Sets the value of the acctyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCTYP(String value) {
            this.acctyp = value;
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
         * Gets the value of the amt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMT() {
            return amt;
        }

        /**
         * Sets the value of the amt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMT(BigDecimal value) {
            this.amt = value;
        }

        /**
         * Gets the value of the freq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFREQ() {
            return freq;
        }

        /**
         * Sets the value of the freq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFREQ(String value) {
            this.freq = value;
        }

        /**
         * Gets the value of the bal property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBAL() {
            return bal;
        }

        /**
         * Sets the value of the bal property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBAL(BigDecimal value) {
            this.bal = value;
        }

        /**
         * Gets the value of the commentdet property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMMENTDET() {
            return commentdet;
        }

        /**
         * Sets the value of the commentdet property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMMENTDET(String value) {
            this.commentdet = value;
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
     *         &lt;element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LINKTYP" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMTBLKNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SECUREDPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LINKBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LINKSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="LINKCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CONVERTLINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CONVERTPAIDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "linktyp",
        "linkrefno",
        "linkamt",
        "amtblkno",
        "securedportion",
        "custid",
        "linkbrn",
        "linkseqno",
        "linkccy",
        "exrate",
        "convertlinkamt",
        "convertpaidamt"
    })
    public static class Linkages {

        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "LINKTYP", required = true)
        protected String linktyp;
        @XmlElement(name = "LINKREFNO", required = true)
        protected String linkrefno;
        @XmlElement(name = "LINKAMT")
        protected BigDecimal linkamt;
        @XmlElement(name = "AMTBLKNO")
        protected String amtblkno;
        @XmlElement(name = "SECUREDPORTION")
        protected BigDecimal securedportion;
        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "LINKBRN")
        protected String linkbrn;
        @XmlElement(name = "LINKSEQNO")
        protected BigDecimal linkseqno;
        @XmlElement(name = "LINKCCY")
        protected String linkccy;
        @XmlElement(name = "EXRATE")
        protected BigDecimal exrate;
        @XmlElement(name = "CONVERTLINKAMT")
        protected BigDecimal convertlinkamt;
        @XmlElement(name = "CONVERTPAIDAMT")
        protected BigDecimal convertpaidamt;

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
         * Gets the value of the linktyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKTYP() {
            return linktyp;
        }

        /**
         * Sets the value of the linktyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKTYP(String value) {
            this.linktyp = value;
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
         * Gets the value of the amtblkno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMTBLKNO() {
            return amtblkno;
        }

        /**
         * Sets the value of the amtblkno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMTBLKNO(String value) {
            this.amtblkno = value;
        }

        /**
         * Gets the value of the securedportion property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSECUREDPORTION() {
            return securedportion;
        }

        /**
         * Sets the value of the securedportion property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSECUREDPORTION(BigDecimal value) {
            this.securedportion = value;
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
         * Gets the value of the linkbrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKBRN() {
            return linkbrn;
        }

        /**
         * Sets the value of the linkbrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKBRN(String value) {
            this.linkbrn = value;
        }

        /**
         * Gets the value of the linkseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKSEQNO() {
            return linkseqno;
        }

        /**
         * Sets the value of the linkseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKSEQNO(BigDecimal value) {
            this.linkseqno = value;
        }

        /**
         * Gets the value of the linkccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKCCY() {
            return linkccy;
        }

        /**
         * Sets the value of the linkccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKCCY(String value) {
            this.linkccy = value;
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
         * Gets the value of the convertlinkamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONVERTLINKAMT() {
            return convertlinkamt;
        }

        /**
         * Sets the value of the convertlinkamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONVERTLINKAMT(BigDecimal value) {
            this.convertlinkamt = value;
        }

        /**
         * Gets the value of the convertpaidamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONVERTPAIDAMT() {
            return convertpaidamt;
        }

        /**
         * Sets the value of the convertpaidamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONVERTPAIDAMT(BigDecimal value) {
            this.convertpaidamt = value;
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
     *         &lt;element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="INCOMETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "seqno",
        "incometyp",
        "ccy",
        "amt",
        "freq"
    })
    public static class OtherIncome {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "SEQNO")
        protected BigDecimal seqno;
        @XmlElement(name = "INCOMETYP")
        protected String incometyp;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMT")
        protected BigDecimal amt;
        @XmlElement(name = "FREQ")
        protected String freq;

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
         * Gets the value of the incometyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINCOMETYP() {
            return incometyp;
        }

        /**
         * Sets the value of the incometyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINCOMETYP(String value) {
            this.incometyp = value;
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
         * Gets the value of the amt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMT() {
            return amt;
        }

        /**
         * Sets the value of the amt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMT(BigDecimal value) {
            this.amt = value;
        }

        /**
         * Gets the value of the freq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFREQ() {
            return freq;
        }

        /**
         * Sets the value of the freq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFREQ(String value) {
            this.freq = value;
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
     *         &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RESPONSIBILITY" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="LIABILITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="LIABILITYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EFFECDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "responsibility",
        "liability",
        "liabilityamt",
        "effecdate"
    })
    public static class OthrApplicants {

        @XmlElement(name = "CUSTID", required = true)
        protected String custid;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "RESPONSIBILITY", required = true)
        protected String responsibility;
        @XmlElement(name = "LIABILITY")
        protected BigDecimal liability;
        @XmlElement(name = "LIABILITYAMT")
        protected BigDecimal liabilityamt;
        @XmlElement(name = "EFFECDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effecdate;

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
         * Gets the value of the responsibility property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRESPONSIBILITY() {
            return responsibility;
        }

        /**
         * Sets the value of the responsibility property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRESPONSIBILITY(String value) {
            this.responsibility = value;
        }

        /**
         * Gets the value of the liability property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIABILITY() {
            return liability;
        }

        /**
         * Sets the value of the liability property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIABILITY(BigDecimal value) {
            this.liability = value;
        }

        /**
         * Gets the value of the liabilityamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIABILITYAMT() {
            return liabilityamt;
        }

        /**
         * Sets the value of the liabilityamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIABILITYAMT(BigDecimal value) {
            this.liabilityamt = value;
        }

        /**
         * Gets the value of the effecdate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFECDATE() {
            return effecdate;
        }

        /**
         * Sets the value of the effecdate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFECDATE(XMLGregorianCalendar value) {
            this.effecdate = value;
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
     *         &lt;element name="BENCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PROMOTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROMOID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "bencif",
        "priority",
        "promotyp",
        "promoid"
    })
    public static class Promotions {

        @XmlElement(name = "BENCIF")
        protected String bencif;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;
        @XmlElement(name = "PROMOTYP")
        protected String promotyp;
        @XmlElement(name = "PROMOID")
        protected String promoid;

        /**
         * Gets the value of the bencif property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENCIF() {
            return bencif;
        }

        /**
         * Sets the value of the bencif property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENCIF(String value) {
            this.bencif = value;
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
         * Gets the value of the promotyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROMOTYP() {
            return promotyp;
        }

        /**
         * Sets the value of the promotyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROMOTYP(String value) {
            this.promotyp = value;
        }

        /**
         * Gets the value of the promoid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROMOID() {
            return promoid;
        }

        /**
         * Sets the value of the promoid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROMOID(String value) {
            this.promoid = value;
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
    public static class Remarks {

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
     *         &lt;element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
    public static class RollComp {

        @XmlElement(name = "COMPNAME", required = true)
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
     *         &lt;element name="ACCNOVAMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BRNVAMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="APPLNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="UDFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CONTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "accnovamd",
        "brnvamd",
        "applno",
        "custid",
        "prd",
        "valdt",
        "matdt",
        "ccy",
        "amt",
        "udfstat",
        "contstat",
        "authstat",
        "altaccno"
    })
    public static class Summary {

        @XmlElement(name = "ACCNOVAMD")
        protected String accnovamd;
        @XmlElement(name = "BRNVAMD")
        protected String brnvamd;
        @XmlElement(name = "APPLNO")
        protected String applno;
        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "PRD")
        protected String prd;
        @XmlElement(name = "VALDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "MATDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar matdt;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMT")
        protected BigDecimal amt;
        @XmlElement(name = "UDFSTAT")
        protected String udfstat;
        @XmlElement(name = "CONTSTAT")
        protected String contstat;
        @XmlElement(name = "AUTHSTAT")
        protected String authstat;
        @XmlElement(name = "ALTACCNO")
        protected String altaccno;

        /**
         * Gets the value of the accnovamd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNOVAMD() {
            return accnovamd;
        }

        /**
         * Sets the value of the accnovamd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNOVAMD(String value) {
            this.accnovamd = value;
        }

        /**
         * Gets the value of the brnvamd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRNVAMD() {
            return brnvamd;
        }

        /**
         * Sets the value of the brnvamd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRNVAMD(String value) {
            this.brnvamd = value;
        }

        /**
         * Gets the value of the applno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLNO() {
            return applno;
        }

        /**
         * Sets the value of the applno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLNO(String value) {
            this.applno = value;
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
         * Gets the value of the amt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMT() {
            return amt;
        }

        /**
         * Sets the value of the amt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMT(BigDecimal value) {
            this.amt = value;
        }

        /**
         * Gets the value of the udfstat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDFSTAT() {
            return udfstat;
        }

        /**
         * Sets the value of the udfstat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDFSTAT(String value) {
            this.udfstat = value;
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
     *         &lt;element name="BRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TRNSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COVRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHRGDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OURCORRESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RECVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTRIMINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTRIMINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTRIMINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTRIMINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTRIMINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RCVRCORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RCVRCORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RCVRCORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RCVRCORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RCVRCORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTRMDRY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTRMDRY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTRMDRY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTRMDRY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INTRMDRY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACCINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PYMTDTLS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PYMTDTLS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PYMTDTLS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PYMTDTLS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDRRCVRINFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDRRCVRINFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDRRCVRINFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDRRCVRINFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDRRCVRINFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SNDRRCVRINFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDRINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDRINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDRINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDRINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDRINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDRCUST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDRCUST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDRCUST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDRCUST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ORDRCUST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BNFINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BNFINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BNFINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BNFINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BNFINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ULTBENF1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ULTBENF2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ULTBENF3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ULTBENF4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ULTBENF5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BNFINST1CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BNFINST2CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BNFINST3CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BNFINST4CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BNFINST5CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "accno",
        "brncode",
        "acccy",
        "trnstyp",
        "covrreq",
        "chrgdet",
        "ourcorresp",
        "recvr",
        "intriminst1",
        "intriminst2",
        "intriminst3",
        "intriminst4",
        "intriminst5",
        "rcvrcorresp1",
        "rcvrcorresp2",
        "rcvrcorresp3",
        "rcvrcorresp4",
        "rcvrcorresp5",
        "intrmdry1",
        "intrmdry2",
        "intrmdry3",
        "intrmdry4",
        "intrmdry5",
        "accinst1",
        "accinst2",
        "accinst3",
        "accinst4",
        "accinst5",
        "pymtdtls1",
        "pymtdtls2",
        "pymtdtls3",
        "pymtdtls4",
        "sndrrcvrinfo1",
        "sndrrcvrinfo2",
        "sndrrcvrinfo3",
        "sndrrcvrinfo4",
        "sndrrcvrinfo5",
        "sndrrcvrinfo6",
        "ordrinstutn1",
        "ordrinstutn2",
        "ordrinstutn3",
        "ordrinstutn4",
        "ordrinstutn5",
        "ordrcust1",
        "ordrcust2",
        "ordrcust3",
        "ordrcust4",
        "ordrcust5",
        "bnfinstutn1",
        "bnfinstutn2",
        "bnfinstutn3",
        "bnfinstutn4",
        "bnfinstutn5",
        "ultbenf1",
        "ultbenf2",
        "ultbenf3",
        "ultbenf4",
        "ultbenf5",
        "bnfinst1CVR",
        "bnfinst2CVR",
        "bnfinst3CVR",
        "bnfinst4CVR",
        "bnfinst5CVR",
        "regrep1",
        "regrep2",
        "regrep3"
    })
    public static class Swift {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRNCODE")
        protected String brncode;
        @XmlElement(name = "ACCCY")
        protected String acccy;
        @XmlElement(name = "TRNSTYP")
        protected String trnstyp;
        @XmlElement(name = "COVRREQ")
        protected String covrreq;
        @XmlElement(name = "CHRGDET")
        protected String chrgdet;
        @XmlElement(name = "OURCORRESP")
        protected String ourcorresp;
        @XmlElement(name = "RECVR")
        protected String recvr;
        @XmlElement(name = "INTRIMINST1")
        protected String intriminst1;
        @XmlElement(name = "INTRIMINST2")
        protected String intriminst2;
        @XmlElement(name = "INTRIMINST3")
        protected String intriminst3;
        @XmlElement(name = "INTRIMINST4")
        protected String intriminst4;
        @XmlElement(name = "INTRIMINST5")
        protected String intriminst5;
        @XmlElement(name = "RCVRCORRESP1")
        protected String rcvrcorresp1;
        @XmlElement(name = "RCVRCORRESP2")
        protected String rcvrcorresp2;
        @XmlElement(name = "RCVRCORRESP3")
        protected String rcvrcorresp3;
        @XmlElement(name = "RCVRCORRESP4")
        protected String rcvrcorresp4;
        @XmlElement(name = "RCVRCORRESP5")
        protected String rcvrcorresp5;
        @XmlElement(name = "INTRMDRY1")
        protected String intrmdry1;
        @XmlElement(name = "INTRMDRY2")
        protected String intrmdry2;
        @XmlElement(name = "INTRMDRY3")
        protected String intrmdry3;
        @XmlElement(name = "INTRMDRY4")
        protected String intrmdry4;
        @XmlElement(name = "INTRMDRY5")
        protected String intrmdry5;
        @XmlElement(name = "ACCINST1")
        protected String accinst1;
        @XmlElement(name = "ACCINST2")
        protected String accinst2;
        @XmlElement(name = "ACCINST3")
        protected String accinst3;
        @XmlElement(name = "ACCINST4")
        protected String accinst4;
        @XmlElement(name = "ACCINST5")
        protected String accinst5;
        @XmlElement(name = "PYMTDTLS1")
        protected String pymtdtls1;
        @XmlElement(name = "PYMTDTLS2")
        protected String pymtdtls2;
        @XmlElement(name = "PYMTDTLS3")
        protected String pymtdtls3;
        @XmlElement(name = "PYMTDTLS4")
        protected String pymtdtls4;
        @XmlElement(name = "SNDRRCVRINFO1")
        protected String sndrrcvrinfo1;
        @XmlElement(name = "SNDRRCVRINFO2")
        protected String sndrrcvrinfo2;
        @XmlElement(name = "SNDRRCVRINFO3")
        protected String sndrrcvrinfo3;
        @XmlElement(name = "SNDRRCVRINFO4")
        protected String sndrrcvrinfo4;
        @XmlElement(name = "SNDRRCVRINFO5")
        protected String sndrrcvrinfo5;
        @XmlElement(name = "SNDRRCVRINFO6")
        protected String sndrrcvrinfo6;
        @XmlElement(name = "ORDRINSTUTN1")
        protected String ordrinstutn1;
        @XmlElement(name = "ORDRINSTUTN2")
        protected String ordrinstutn2;
        @XmlElement(name = "ORDRINSTUTN3")
        protected String ordrinstutn3;
        @XmlElement(name = "ORDRINSTUTN4")
        protected String ordrinstutn4;
        @XmlElement(name = "ORDRINSTUTN5")
        protected String ordrinstutn5;
        @XmlElement(name = "ORDRCUST1")
        protected String ordrcust1;
        @XmlElement(name = "ORDRCUST2")
        protected String ordrcust2;
        @XmlElement(name = "ORDRCUST3")
        protected String ordrcust3;
        @XmlElement(name = "ORDRCUST4")
        protected String ordrcust4;
        @XmlElement(name = "ORDRCUST5")
        protected String ordrcust5;
        @XmlElement(name = "BNFINSTUTN1")
        protected String bnfinstutn1;
        @XmlElement(name = "BNFINSTUTN2")
        protected String bnfinstutn2;
        @XmlElement(name = "BNFINSTUTN3")
        protected String bnfinstutn3;
        @XmlElement(name = "BNFINSTUTN4")
        protected String bnfinstutn4;
        @XmlElement(name = "BNFINSTUTN5")
        protected String bnfinstutn5;
        @XmlElement(name = "ULTBENF1")
        protected String ultbenf1;
        @XmlElement(name = "ULTBENF2")
        protected String ultbenf2;
        @XmlElement(name = "ULTBENF3")
        protected String ultbenf3;
        @XmlElement(name = "ULTBENF4")
        protected String ultbenf4;
        @XmlElement(name = "ULTBENF5")
        protected String ultbenf5;
        @XmlElement(name = "BNFINST1CVR")
        protected String bnfinst1CVR;
        @XmlElement(name = "BNFINST2CVR")
        protected String bnfinst2CVR;
        @XmlElement(name = "BNFINST3CVR")
        protected String bnfinst3CVR;
        @XmlElement(name = "BNFINST4CVR")
        protected String bnfinst4CVR;
        @XmlElement(name = "BNFINST5CVR")
        protected String bnfinst5CVR;
        @XmlElement(name = "REGREP1")
        protected String regrep1;
        @XmlElement(name = "REGREP2")
        protected String regrep2;
        @XmlElement(name = "REGREP3")
        protected String regrep3;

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
         * Gets the value of the brncode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRNCODE() {
            return brncode;
        }

        /**
         * Sets the value of the brncode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRNCODE(String value) {
            this.brncode = value;
        }

        /**
         * Gets the value of the acccy property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCCY() {
            return acccy;
        }

        /**
         * Sets the value of the acccy property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCCY(String value) {
            this.acccy = value;
        }

        /**
         * Gets the value of the trnstyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRNSTYP() {
            return trnstyp;
        }

        /**
         * Sets the value of the trnstyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRNSTYP(String value) {
            this.trnstyp = value;
        }

        /**
         * Gets the value of the covrreq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOVRREQ() {
            return covrreq;
        }

        /**
         * Sets the value of the covrreq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOVRREQ(String value) {
            this.covrreq = value;
        }

        /**
         * Gets the value of the chrgdet property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHRGDET() {
            return chrgdet;
        }

        /**
         * Sets the value of the chrgdet property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHRGDET(String value) {
            this.chrgdet = value;
        }

        /**
         * Gets the value of the ourcorresp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOURCORRESP() {
            return ourcorresp;
        }

        /**
         * Sets the value of the ourcorresp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOURCORRESP(String value) {
            this.ourcorresp = value;
        }

        /**
         * Gets the value of the recvr property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRECVR() {
            return recvr;
        }

        /**
         * Sets the value of the recvr property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRECVR(String value) {
            this.recvr = value;
        }

        /**
         * Gets the value of the intriminst1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST1() {
            return intriminst1;
        }

        /**
         * Sets the value of the intriminst1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST1(String value) {
            this.intriminst1 = value;
        }

        /**
         * Gets the value of the intriminst2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST2() {
            return intriminst2;
        }

        /**
         * Sets the value of the intriminst2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST2(String value) {
            this.intriminst2 = value;
        }

        /**
         * Gets the value of the intriminst3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST3() {
            return intriminst3;
        }

        /**
         * Sets the value of the intriminst3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST3(String value) {
            this.intriminst3 = value;
        }

        /**
         * Gets the value of the intriminst4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST4() {
            return intriminst4;
        }

        /**
         * Sets the value of the intriminst4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST4(String value) {
            this.intriminst4 = value;
        }

        /**
         * Gets the value of the intriminst5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST5() {
            return intriminst5;
        }

        /**
         * Sets the value of the intriminst5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST5(String value) {
            this.intriminst5 = value;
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
         * Gets the value of the intrmdry1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY1() {
            return intrmdry1;
        }

        /**
         * Sets the value of the intrmdry1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY1(String value) {
            this.intrmdry1 = value;
        }

        /**
         * Gets the value of the intrmdry2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY2() {
            return intrmdry2;
        }

        /**
         * Sets the value of the intrmdry2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY2(String value) {
            this.intrmdry2 = value;
        }

        /**
         * Gets the value of the intrmdry3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY3() {
            return intrmdry3;
        }

        /**
         * Sets the value of the intrmdry3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY3(String value) {
            this.intrmdry3 = value;
        }

        /**
         * Gets the value of the intrmdry4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY4() {
            return intrmdry4;
        }

        /**
         * Sets the value of the intrmdry4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY4(String value) {
            this.intrmdry4 = value;
        }

        /**
         * Gets the value of the intrmdry5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY5() {
            return intrmdry5;
        }

        /**
         * Sets the value of the intrmdry5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY5(String value) {
            this.intrmdry5 = value;
        }

        /**
         * Gets the value of the accinst1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST1() {
            return accinst1;
        }

        /**
         * Sets the value of the accinst1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST1(String value) {
            this.accinst1 = value;
        }

        /**
         * Gets the value of the accinst2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST2() {
            return accinst2;
        }

        /**
         * Sets the value of the accinst2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST2(String value) {
            this.accinst2 = value;
        }

        /**
         * Gets the value of the accinst3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST3() {
            return accinst3;
        }

        /**
         * Sets the value of the accinst3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST3(String value) {
            this.accinst3 = value;
        }

        /**
         * Gets the value of the accinst4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST4() {
            return accinst4;
        }

        /**
         * Sets the value of the accinst4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST4(String value) {
            this.accinst4 = value;
        }

        /**
         * Gets the value of the accinst5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST5() {
            return accinst5;
        }

        /**
         * Sets the value of the accinst5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST5(String value) {
            this.accinst5 = value;
        }

        /**
         * Gets the value of the pymtdtls1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS1() {
            return pymtdtls1;
        }

        /**
         * Sets the value of the pymtdtls1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS1(String value) {
            this.pymtdtls1 = value;
        }

        /**
         * Gets the value of the pymtdtls2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS2() {
            return pymtdtls2;
        }

        /**
         * Sets the value of the pymtdtls2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS2(String value) {
            this.pymtdtls2 = value;
        }

        /**
         * Gets the value of the pymtdtls3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS3() {
            return pymtdtls3;
        }

        /**
         * Sets the value of the pymtdtls3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS3(String value) {
            this.pymtdtls3 = value;
        }

        /**
         * Gets the value of the pymtdtls4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS4() {
            return pymtdtls4;
        }

        /**
         * Sets the value of the pymtdtls4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS4(String value) {
            this.pymtdtls4 = value;
        }

        /**
         * Gets the value of the sndrrcvrinfo1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO1() {
            return sndrrcvrinfo1;
        }

        /**
         * Sets the value of the sndrrcvrinfo1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO1(String value) {
            this.sndrrcvrinfo1 = value;
        }

        /**
         * Gets the value of the sndrrcvrinfo2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO2() {
            return sndrrcvrinfo2;
        }

        /**
         * Sets the value of the sndrrcvrinfo2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO2(String value) {
            this.sndrrcvrinfo2 = value;
        }

        /**
         * Gets the value of the sndrrcvrinfo3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO3() {
            return sndrrcvrinfo3;
        }

        /**
         * Sets the value of the sndrrcvrinfo3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO3(String value) {
            this.sndrrcvrinfo3 = value;
        }

        /**
         * Gets the value of the sndrrcvrinfo4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO4() {
            return sndrrcvrinfo4;
        }

        /**
         * Sets the value of the sndrrcvrinfo4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO4(String value) {
            this.sndrrcvrinfo4 = value;
        }

        /**
         * Gets the value of the sndrrcvrinfo5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO5() {
            return sndrrcvrinfo5;
        }

        /**
         * Sets the value of the sndrrcvrinfo5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO5(String value) {
            this.sndrrcvrinfo5 = value;
        }

        /**
         * Gets the value of the sndrrcvrinfo6 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO6() {
            return sndrrcvrinfo6;
        }

        /**
         * Sets the value of the sndrrcvrinfo6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO6(String value) {
            this.sndrrcvrinfo6 = value;
        }

        /**
         * Gets the value of the ordrinstutn1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN1() {
            return ordrinstutn1;
        }

        /**
         * Sets the value of the ordrinstutn1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN1(String value) {
            this.ordrinstutn1 = value;
        }

        /**
         * Gets the value of the ordrinstutn2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN2() {
            return ordrinstutn2;
        }

        /**
         * Sets the value of the ordrinstutn2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN2(String value) {
            this.ordrinstutn2 = value;
        }

        /**
         * Gets the value of the ordrinstutn3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN3() {
            return ordrinstutn3;
        }

        /**
         * Sets the value of the ordrinstutn3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN3(String value) {
            this.ordrinstutn3 = value;
        }

        /**
         * Gets the value of the ordrinstutn4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN4() {
            return ordrinstutn4;
        }

        /**
         * Sets the value of the ordrinstutn4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN4(String value) {
            this.ordrinstutn4 = value;
        }

        /**
         * Gets the value of the ordrinstutn5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN5() {
            return ordrinstutn5;
        }

        /**
         * Sets the value of the ordrinstutn5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN5(String value) {
            this.ordrinstutn5 = value;
        }

        /**
         * Gets the value of the ordrcust1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST1() {
            return ordrcust1;
        }

        /**
         * Sets the value of the ordrcust1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST1(String value) {
            this.ordrcust1 = value;
        }

        /**
         * Gets the value of the ordrcust2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST2() {
            return ordrcust2;
        }

        /**
         * Sets the value of the ordrcust2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST2(String value) {
            this.ordrcust2 = value;
        }

        /**
         * Gets the value of the ordrcust3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST3() {
            return ordrcust3;
        }

        /**
         * Sets the value of the ordrcust3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST3(String value) {
            this.ordrcust3 = value;
        }

        /**
         * Gets the value of the ordrcust4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST4() {
            return ordrcust4;
        }

        /**
         * Sets the value of the ordrcust4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST4(String value) {
            this.ordrcust4 = value;
        }

        /**
         * Gets the value of the ordrcust5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST5() {
            return ordrcust5;
        }

        /**
         * Sets the value of the ordrcust5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST5(String value) {
            this.ordrcust5 = value;
        }

        /**
         * Gets the value of the bnfinstutn1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN1() {
            return bnfinstutn1;
        }

        /**
         * Sets the value of the bnfinstutn1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN1(String value) {
            this.bnfinstutn1 = value;
        }

        /**
         * Gets the value of the bnfinstutn2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN2() {
            return bnfinstutn2;
        }

        /**
         * Sets the value of the bnfinstutn2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN2(String value) {
            this.bnfinstutn2 = value;
        }

        /**
         * Gets the value of the bnfinstutn3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN3() {
            return bnfinstutn3;
        }

        /**
         * Sets the value of the bnfinstutn3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN3(String value) {
            this.bnfinstutn3 = value;
        }

        /**
         * Gets the value of the bnfinstutn4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN4() {
            return bnfinstutn4;
        }

        /**
         * Sets the value of the bnfinstutn4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN4(String value) {
            this.bnfinstutn4 = value;
        }

        /**
         * Gets the value of the bnfinstutn5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN5() {
            return bnfinstutn5;
        }

        /**
         * Sets the value of the bnfinstutn5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN5(String value) {
            this.bnfinstutn5 = value;
        }

        /**
         * Gets the value of the ultbenf1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF1() {
            return ultbenf1;
        }

        /**
         * Sets the value of the ultbenf1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF1(String value) {
            this.ultbenf1 = value;
        }

        /**
         * Gets the value of the ultbenf2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF2() {
            return ultbenf2;
        }

        /**
         * Sets the value of the ultbenf2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF2(String value) {
            this.ultbenf2 = value;
        }

        /**
         * Gets the value of the ultbenf3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF3() {
            return ultbenf3;
        }

        /**
         * Sets the value of the ultbenf3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF3(String value) {
            this.ultbenf3 = value;
        }

        /**
         * Gets the value of the ultbenf4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF4() {
            return ultbenf4;
        }

        /**
         * Sets the value of the ultbenf4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF4(String value) {
            this.ultbenf4 = value;
        }

        /**
         * Gets the value of the ultbenf5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF5() {
            return ultbenf5;
        }

        /**
         * Sets the value of the ultbenf5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF5(String value) {
            this.ultbenf5 = value;
        }

        /**
         * Gets the value of the bnfinst1CVR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST1CVR() {
            return bnfinst1CVR;
        }

        /**
         * Sets the value of the bnfinst1CVR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST1CVR(String value) {
            this.bnfinst1CVR = value;
        }

        /**
         * Gets the value of the bnfinst2CVR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST2CVR() {
            return bnfinst2CVR;
        }

        /**
         * Sets the value of the bnfinst2CVR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST2CVR(String value) {
            this.bnfinst2CVR = value;
        }

        /**
         * Gets the value of the bnfinst3CVR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST3CVR() {
            return bnfinst3CVR;
        }

        /**
         * Sets the value of the bnfinst3CVR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST3CVR(String value) {
            this.bnfinst3CVR = value;
        }

        /**
         * Gets the value of the bnfinst4CVR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST4CVR() {
            return bnfinst4CVR;
        }

        /**
         * Sets the value of the bnfinst4CVR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST4CVR(String value) {
            this.bnfinst4CVR = value;
        }

        /**
         * Gets the value of the bnfinst5CVR property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST5CVR() {
            return bnfinst5CVR;
        }

        /**
         * Sets the value of the bnfinst5CVR property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST5CVR(String value) {
            this.bnfinst5CVR = value;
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
     *         &lt;element name="PERIODSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="PERIODENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
    public static class UdeRateDate {

        @XmlElement(name = "PERIODSTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar periodstdt;
        @XmlElement(name = "PERIODENDDT")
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
     *         &lt;element name="FLDCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="FLDDATE6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FLDDATE7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "fldchar1",
        "fldchar2",
        "fldchar6",
        "fldchar7",
        "fldchar8",
        "fldchar9",
        "fldchar10",
        "flddate6",
        "flddate7"
    })
    public static class Udf {

        @XmlElement(name = "FLDCHAR1")
        protected String fldchar1;
        @XmlElement(name = "FLDCHAR2")
        protected String fldchar2;
        @XmlElement(name = "FLDCHAR6")
        protected String fldchar6;
        @XmlElement(name = "FLDCHAR7")
        protected String fldchar7;
        @XmlElement(name = "FLDCHAR8")
        protected String fldchar8;
        @XmlElement(name = "FLDCHAR9")
        protected String fldchar9;
        @XmlElement(name = "FLDCHAR10")
        protected String fldchar10;
        @XmlElement(name = "FLDDATE6")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddate6;
        @XmlElement(name = "FLDDATE7")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddate7;

        /**
         * Gets the value of the fldchar1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR1() {
            return fldchar1;
        }

        /**
         * Sets the value of the fldchar1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR1(String value) {
            this.fldchar1 = value;
        }

        /**
         * Gets the value of the fldchar2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR2() {
            return fldchar2;
        }

        /**
         * Sets the value of the fldchar2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR2(String value) {
            this.fldchar2 = value;
        }

        /**
         * Gets the value of the fldchar6 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR6() {
            return fldchar6;
        }

        /**
         * Sets the value of the fldchar6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR6(String value) {
            this.fldchar6 = value;
        }

        /**
         * Gets the value of the fldchar7 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR7() {
            return fldchar7;
        }

        /**
         * Sets the value of the fldchar7 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR7(String value) {
            this.fldchar7 = value;
        }

        /**
         * Gets the value of the fldchar8 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR8() {
            return fldchar8;
        }

        /**
         * Sets the value of the fldchar8 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR8(String value) {
            this.fldchar8 = value;
        }

        /**
         * Gets the value of the fldchar9 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR9() {
            return fldchar9;
        }

        /**
         * Sets the value of the fldchar9 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR9(String value) {
            this.fldchar9 = value;
        }

        /**
         * Gets the value of the fldchar10 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR10() {
            return fldchar10;
        }

        /**
         * Sets the value of the fldchar10 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR10(String value) {
            this.fldchar10 = value;
        }

        /**
         * Gets the value of the flddate6 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDATE6() {
            return flddate6;
        }

        /**
         * Sets the value of the flddate6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDATE6(XMLGregorianCalendar value) {
            this.flddate6 = value;
        }

        /**
         * Gets the value of the flddate7 property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDATE7() {
            return flddate7;
        }

        /**
         * Sets the value of the flddate7 property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDATE7(XMLGregorianCalendar value) {
            this.flddate7 = value;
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
     *         &lt;element name="DESCCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR22" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR23" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR24" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR25" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR26" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR27" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR28" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR29" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR30" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR31" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR32" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR33" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR34" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR36" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR37" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR38" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR39" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR40" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR41" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR42" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR43" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR45" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR46" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR47" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR48" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESCCHAR49" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "descchar1",
        "descchar2",
        "descchar3",
        "descchar4",
        "descchar5",
        "descchar6",
        "descchar7",
        "descchar8",
        "descchar9",
        "descchar10",
        "descchar11",
        "descchar12",
        "descchar13",
        "descchar14",
        "descchar15",
        "descchar16",
        "descchar17",
        "descchar18",
        "descchar19",
        "descchar20",
        "descchar22",
        "descchar23",
        "descchar24",
        "descchar25",
        "descchar26",
        "descchar27",
        "descchar28",
        "descchar29",
        "descchar30",
        "descchar31",
        "descchar32",
        "descchar33",
        "descchar34",
        "descchar36",
        "descchar37",
        "descchar38",
        "descchar39",
        "descchar40",
        "descchar41",
        "descchar42",
        "descchar43",
        "descchar45",
        "descchar46",
        "descchar47",
        "descchar48",
        "descchar49"
    })
    public static class UdfOthers {

        @XmlElement(name = "DESCCHAR1")
        protected String descchar1;
        @XmlElement(name = "DESCCHAR2")
        protected String descchar2;
        @XmlElement(name = "DESCCHAR3")
        protected String descchar3;
        @XmlElement(name = "DESCCHAR4")
        protected String descchar4;
        @XmlElement(name = "DESCCHAR5")
        protected String descchar5;
        @XmlElement(name = "DESCCHAR6")
        protected String descchar6;
        @XmlElement(name = "DESCCHAR7")
        protected String descchar7;
        @XmlElement(name = "DESCCHAR8")
        protected String descchar8;
        @XmlElement(name = "DESCCHAR9")
        protected String descchar9;
        @XmlElement(name = "DESCCHAR10")
        protected String descchar10;
        @XmlElement(name = "DESCCHAR11")
        protected String descchar11;
        @XmlElement(name = "DESCCHAR12")
        protected String descchar12;
        @XmlElement(name = "DESCCHAR13")
        protected String descchar13;
        @XmlElement(name = "DESCCHAR14")
        protected String descchar14;
        @XmlElement(name = "DESCCHAR15")
        protected String descchar15;
        @XmlElement(name = "DESCCHAR16")
        protected String descchar16;
        @XmlElement(name = "DESCCHAR17")
        protected String descchar17;
        @XmlElement(name = "DESCCHAR18")
        protected String descchar18;
        @XmlElement(name = "DESCCHAR19")
        protected String descchar19;
        @XmlElement(name = "DESCCHAR20")
        protected String descchar20;
        @XmlElement(name = "DESCCHAR22")
        protected String descchar22;
        @XmlElement(name = "DESCCHAR23")
        protected String descchar23;
        @XmlElement(name = "DESCCHAR24")
        protected String descchar24;
        @XmlElement(name = "DESCCHAR25")
        protected String descchar25;
        @XmlElement(name = "DESCCHAR26")
        protected String descchar26;
        @XmlElement(name = "DESCCHAR27")
        protected String descchar27;
        @XmlElement(name = "DESCCHAR28")
        protected String descchar28;
        @XmlElement(name = "DESCCHAR29")
        protected String descchar29;
        @XmlElement(name = "DESCCHAR30")
        protected String descchar30;
        @XmlElement(name = "DESCCHAR31")
        protected String descchar31;
        @XmlElement(name = "DESCCHAR32")
        protected String descchar32;
        @XmlElement(name = "DESCCHAR33")
        protected String descchar33;
        @XmlElement(name = "DESCCHAR34")
        protected String descchar34;
        @XmlElement(name = "DESCCHAR36")
        protected String descchar36;
        @XmlElement(name = "DESCCHAR37")
        protected String descchar37;
        @XmlElement(name = "DESCCHAR38")
        protected String descchar38;
        @XmlElement(name = "DESCCHAR39")
        protected String descchar39;
        @XmlElement(name = "DESCCHAR40")
        protected String descchar40;
        @XmlElement(name = "DESCCHAR41")
        protected String descchar41;
        @XmlElement(name = "DESCCHAR42")
        protected String descchar42;
        @XmlElement(name = "DESCCHAR43")
        protected String descchar43;
        @XmlElement(name = "DESCCHAR45")
        protected String descchar45;
        @XmlElement(name = "DESCCHAR46")
        protected String descchar46;
        @XmlElement(name = "DESCCHAR47")
        protected String descchar47;
        @XmlElement(name = "DESCCHAR48")
        protected String descchar48;
        @XmlElement(name = "DESCCHAR49")
        protected String descchar49;

        /**
         * Gets the value of the descchar1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR1() {
            return descchar1;
        }

        /**
         * Sets the value of the descchar1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR1(String value) {
            this.descchar1 = value;
        }

        /**
         * Gets the value of the descchar2 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR2() {
            return descchar2;
        }

        /**
         * Sets the value of the descchar2 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR2(String value) {
            this.descchar2 = value;
        }

        /**
         * Gets the value of the descchar3 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR3() {
            return descchar3;
        }

        /**
         * Sets the value of the descchar3 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR3(String value) {
            this.descchar3 = value;
        }

        /**
         * Gets the value of the descchar4 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR4() {
            return descchar4;
        }

        /**
         * Sets the value of the descchar4 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR4(String value) {
            this.descchar4 = value;
        }

        /**
         * Gets the value of the descchar5 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR5() {
            return descchar5;
        }

        /**
         * Sets the value of the descchar5 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR5(String value) {
            this.descchar5 = value;
        }

        /**
         * Gets the value of the descchar6 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR6() {
            return descchar6;
        }

        /**
         * Sets the value of the descchar6 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR6(String value) {
            this.descchar6 = value;
        }

        /**
         * Gets the value of the descchar7 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR7() {
            return descchar7;
        }

        /**
         * Sets the value of the descchar7 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR7(String value) {
            this.descchar7 = value;
        }

        /**
         * Gets the value of the descchar8 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR8() {
            return descchar8;
        }

        /**
         * Sets the value of the descchar8 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR8(String value) {
            this.descchar8 = value;
        }

        /**
         * Gets the value of the descchar9 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR9() {
            return descchar9;
        }

        /**
         * Sets the value of the descchar9 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR9(String value) {
            this.descchar9 = value;
        }

        /**
         * Gets the value of the descchar10 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR10() {
            return descchar10;
        }

        /**
         * Sets the value of the descchar10 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR10(String value) {
            this.descchar10 = value;
        }

        /**
         * Gets the value of the descchar11 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR11() {
            return descchar11;
        }

        /**
         * Sets the value of the descchar11 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR11(String value) {
            this.descchar11 = value;
        }

        /**
         * Gets the value of the descchar12 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR12() {
            return descchar12;
        }

        /**
         * Sets the value of the descchar12 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR12(String value) {
            this.descchar12 = value;
        }

        /**
         * Gets the value of the descchar13 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR13() {
            return descchar13;
        }

        /**
         * Sets the value of the descchar13 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR13(String value) {
            this.descchar13 = value;
        }

        /**
         * Gets the value of the descchar14 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR14() {
            return descchar14;
        }

        /**
         * Sets the value of the descchar14 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR14(String value) {
            this.descchar14 = value;
        }

        /**
         * Gets the value of the descchar15 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR15() {
            return descchar15;
        }

        /**
         * Sets the value of the descchar15 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR15(String value) {
            this.descchar15 = value;
        }

        /**
         * Gets the value of the descchar16 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR16() {
            return descchar16;
        }

        /**
         * Sets the value of the descchar16 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR16(String value) {
            this.descchar16 = value;
        }

        /**
         * Gets the value of the descchar17 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR17() {
            return descchar17;
        }

        /**
         * Sets the value of the descchar17 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR17(String value) {
            this.descchar17 = value;
        }

        /**
         * Gets the value of the descchar18 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR18() {
            return descchar18;
        }

        /**
         * Sets the value of the descchar18 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR18(String value) {
            this.descchar18 = value;
        }

        /**
         * Gets the value of the descchar19 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR19() {
            return descchar19;
        }

        /**
         * Sets the value of the descchar19 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR19(String value) {
            this.descchar19 = value;
        }

        /**
         * Gets the value of the descchar20 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR20() {
            return descchar20;
        }

        /**
         * Sets the value of the descchar20 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR20(String value) {
            this.descchar20 = value;
        }

        /**
         * Gets the value of the descchar22 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR22() {
            return descchar22;
        }

        /**
         * Sets the value of the descchar22 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR22(String value) {
            this.descchar22 = value;
        }

        /**
         * Gets the value of the descchar23 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR23() {
            return descchar23;
        }

        /**
         * Sets the value of the descchar23 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR23(String value) {
            this.descchar23 = value;
        }

        /**
         * Gets the value of the descchar24 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR24() {
            return descchar24;
        }

        /**
         * Sets the value of the descchar24 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR24(String value) {
            this.descchar24 = value;
        }

        /**
         * Gets the value of the descchar25 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR25() {
            return descchar25;
        }

        /**
         * Sets the value of the descchar25 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR25(String value) {
            this.descchar25 = value;
        }

        /**
         * Gets the value of the descchar26 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR26() {
            return descchar26;
        }

        /**
         * Sets the value of the descchar26 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR26(String value) {
            this.descchar26 = value;
        }

        /**
         * Gets the value of the descchar27 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR27() {
            return descchar27;
        }

        /**
         * Sets the value of the descchar27 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR27(String value) {
            this.descchar27 = value;
        }

        /**
         * Gets the value of the descchar28 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR28() {
            return descchar28;
        }

        /**
         * Sets the value of the descchar28 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR28(String value) {
            this.descchar28 = value;
        }

        /**
         * Gets the value of the descchar29 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR29() {
            return descchar29;
        }

        /**
         * Sets the value of the descchar29 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR29(String value) {
            this.descchar29 = value;
        }

        /**
         * Gets the value of the descchar30 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR30() {
            return descchar30;
        }

        /**
         * Sets the value of the descchar30 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR30(String value) {
            this.descchar30 = value;
        }

        /**
         * Gets the value of the descchar31 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR31() {
            return descchar31;
        }

        /**
         * Sets the value of the descchar31 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR31(String value) {
            this.descchar31 = value;
        }

        /**
         * Gets the value of the descchar32 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR32() {
            return descchar32;
        }

        /**
         * Sets the value of the descchar32 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR32(String value) {
            this.descchar32 = value;
        }

        /**
         * Gets the value of the descchar33 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR33() {
            return descchar33;
        }

        /**
         * Sets the value of the descchar33 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR33(String value) {
            this.descchar33 = value;
        }

        /**
         * Gets the value of the descchar34 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR34() {
            return descchar34;
        }

        /**
         * Sets the value of the descchar34 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR34(String value) {
            this.descchar34 = value;
        }

        /**
         * Gets the value of the descchar36 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR36() {
            return descchar36;
        }

        /**
         * Sets the value of the descchar36 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR36(String value) {
            this.descchar36 = value;
        }

        /**
         * Gets the value of the descchar37 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR37() {
            return descchar37;
        }

        /**
         * Sets the value of the descchar37 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR37(String value) {
            this.descchar37 = value;
        }

        /**
         * Gets the value of the descchar38 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR38() {
            return descchar38;
        }

        /**
         * Sets the value of the descchar38 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR38(String value) {
            this.descchar38 = value;
        }

        /**
         * Gets the value of the descchar39 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR39() {
            return descchar39;
        }

        /**
         * Sets the value of the descchar39 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR39(String value) {
            this.descchar39 = value;
        }

        /**
         * Gets the value of the descchar40 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR40() {
            return descchar40;
        }

        /**
         * Sets the value of the descchar40 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR40(String value) {
            this.descchar40 = value;
        }

        /**
         * Gets the value of the descchar41 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR41() {
            return descchar41;
        }

        /**
         * Sets the value of the descchar41 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR41(String value) {
            this.descchar41 = value;
        }

        /**
         * Gets the value of the descchar42 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR42() {
            return descchar42;
        }

        /**
         * Sets the value of the descchar42 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR42(String value) {
            this.descchar42 = value;
        }

        /**
         * Gets the value of the descchar43 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR43() {
            return descchar43;
        }

        /**
         * Sets the value of the descchar43 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR43(String value) {
            this.descchar43 = value;
        }

        /**
         * Gets the value of the descchar45 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR45() {
            return descchar45;
        }

        /**
         * Sets the value of the descchar45 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR45(String value) {
            this.descchar45 = value;
        }

        /**
         * Gets the value of the descchar46 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR46() {
            return descchar46;
        }

        /**
         * Sets the value of the descchar46 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR46(String value) {
            this.descchar46 = value;
        }

        /**
         * Gets the value of the descchar47 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR47() {
            return descchar47;
        }

        /**
         * Sets the value of the descchar47 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR47(String value) {
            this.descchar47 = value;
        }

        /**
         * Gets the value of the descchar48 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR48() {
            return descchar48;
        }

        /**
         * Sets the value of the descchar48 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR48(String value) {
            this.descchar48 = value;
        }

        /**
         * Gets the value of the descchar49 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR49() {
            return descchar49;
        }

        /**
         * Sets the value of the descchar49 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR49(String value) {
            this.descchar49 = value;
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
     *         &lt;element name="EFFDTUNAPP" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="VAMBESNUNAPP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="AMNDAPPUNAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AUTHSTATUNAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ACTSTATUSUNAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "effdtunapp",
        "vambesnunapp",
        "amndappunapp",
        "authstatunapp",
        "actstatusunapp"
    })
    public static class UnappliedAmend {

        @XmlElement(name = "EFFDTUNAPP")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdtunapp;
        @XmlElement(name = "VAMBESNUNAPP")
        protected BigDecimal vambesnunapp;
        @XmlElement(name = "AMNDAPPUNAPP")
        protected String amndappunapp;
        @XmlElement(name = "AUTHSTATUNAPP")
        protected String authstatunapp;
        @XmlElement(name = "ACTSTATUSUNAPP")
        protected String actstatusunapp;

        /**
         * Gets the value of the effdtunapp property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDTUNAPP() {
            return effdtunapp;
        }

        /**
         * Sets the value of the effdtunapp property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDTUNAPP(XMLGregorianCalendar value) {
            this.effdtunapp = value;
        }

        /**
         * Gets the value of the vambesnunapp property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getVAMBESNUNAPP() {
            return vambesnunapp;
        }

        /**
         * Sets the value of the vambesnunapp property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setVAMBESNUNAPP(BigDecimal value) {
            this.vambesnunapp = value;
        }

        /**
         * Gets the value of the amndappunapp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMNDAPPUNAPP() {
            return amndappunapp;
        }

        /**
         * Sets the value of the amndappunapp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMNDAPPUNAPP(String value) {
            this.amndappunapp = value;
        }

        /**
         * Gets the value of the authstatunapp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTHSTATUNAPP() {
            return authstatunapp;
        }

        /**
         * Sets the value of the authstatunapp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTHSTATUNAPP(String value) {
            this.authstatunapp = value;
        }

        /**
         * Gets the value of the actstatusunapp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACTSTATUSUNAPP() {
            return actstatusunapp;
        }

        /**
         * Sets the value of the actstatusunapp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACTSTATUSUNAPP(String value) {
            this.actstatusunapp = value;
        }

    }

}
