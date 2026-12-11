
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
 * <p>Java class for Cicmtast-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Cicmtast-Full-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="Vhc-Dtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="REGEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="DELIVERYDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="VENDORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AGENTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AGENTBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AGENTSALESNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REQFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VHCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="MAINTCOST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="INSUAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PERCENTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="INSUREDBYBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSURANCECOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PREMIUMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="APPRAISERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="APPRAISERVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="APPRAISERDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ASSETCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="YEAROFMANU" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="APPLNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MAKERCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SUBMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="YEARMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COLOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="NOOFCYL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ENGINENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CHASSISNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VEHICLECOND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Prop-Dtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPTYPNEW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPAREAIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AREAINEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DISTORAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AREAINANOCOUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TITLEDEEDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TITLEDEEDISSUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="TITLEDEEDISSUEFROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="VENDORCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BUILDERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BUILDINGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROJECTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VILLAORAPTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BUILDINGCOMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="WINGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STREETNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="POBOXNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REGDONNAMEOF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="REQUESTEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PROPVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="PROPUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MORTAGEDEGREE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="LOTNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="INSUCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INSUVALU" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="INSUPAIDBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PREMIUMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="INSUEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="INSUNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MANAGEDBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COMPANYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CONTACTPERSON" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CONTACTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROPSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DATEOFCOMPLETION" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="Prop-Evaldtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                           &lt;/sequence&gt;
 *                         &lt;/restriction&gt;
 *                       &lt;/complexContent&gt;
 *                     &lt;/complexType&gt;
 *                   &lt;/element&gt;
 *                   &lt;element name="Prop-Vendtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="VENDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="ACCSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="ACCENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
 *         &lt;element name="Proj-Dtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INVESTSECCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EXPECPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="EXPECEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="FEASIBILITYSTDINI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="Proj-Venddtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="VENDORTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="VENDORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="ACCSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                             &lt;element name="ACCENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
 *         &lt;element name="Gooddtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRANDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="QUANTITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="DELIVERY_LOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DELIVERY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="VENDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Builddtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GOODSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROFORMAINVOICENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROFORMAINVOICEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Serijadtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SERVTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="GOODSTYPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BRANDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="QUNATITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="DELLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DELDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="COURSENAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EDUBENEF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EDUSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="EDUENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="RENTLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="UNITNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RENTPLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RENTBUILDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="PROJNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RENTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="RENTEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="TOTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="BUILTUPAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="NOOFSTOREY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="RENTSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="RENTENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="EVENTTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EVENTLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EVENTPLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EVENTBUILDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EVENTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EVENTEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="HOTELTOTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CAPACITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="MEDICALBENEF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="MEDICALSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="MEDICALENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VENDCOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="Equipdtls" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="ENGINENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="EQUIPLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="STREET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="AREACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CITYCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="SELLDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="INVOICENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="INVOICEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *                   &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                   &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                   &lt;element name="Equipvals" maxOccurs="unbounded" minOccurs="0"&gt;
 *                     &lt;complexType&gt;
 *                       &lt;complexContent&gt;
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                           &lt;sequence&gt;
 *                             &lt;element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *                             &lt;element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *                             &lt;element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
@XmlType(name = "Cicmtast-Full-Type", propOrder = {
    "verno",
    "accno",
    "vhcDtls",
    "propDtls",
    "projDtls",
    "gooddtls",
    "builddtls",
    "serijadtls",
    "equipdtls"
})
public class CicmtastFullType {

    @XmlElement(name = "VERNO")
    protected BigDecimal verno;
    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "Vhc-Dtls")
    protected List<CicmtastFullType.VhcDtls> vhcDtls;
    @XmlElement(name = "Prop-Dtls")
    protected List<CicmtastFullType.PropDtls> propDtls;
    @XmlElement(name = "Proj-Dtls")
    protected List<CicmtastFullType.ProjDtls> projDtls;
    @XmlElement(name = "Gooddtls")
    protected List<CicmtastFullType.Gooddtls> gooddtls;
    @XmlElement(name = "Builddtls")
    protected List<CicmtastFullType.Builddtls> builddtls;
    @XmlElement(name = "Serijadtls")
    protected List<CicmtastFullType.Serijadtls> serijadtls;
    @XmlElement(name = "Equipdtls")
    protected List<CicmtastFullType.Equipdtls> equipdtls;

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
     * Gets the value of the vhcDtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the vhcDtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getVhcDtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.VhcDtls }
     * 
     * 
     */
    public List<CicmtastFullType.VhcDtls> getVhcDtls() {
        if (vhcDtls == null) {
            vhcDtls = new ArrayList<CicmtastFullType.VhcDtls>();
        }
        return this.vhcDtls;
    }

    /**
     * Gets the value of the propDtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the propDtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPropDtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.PropDtls }
     * 
     * 
     */
    public List<CicmtastFullType.PropDtls> getPropDtls() {
        if (propDtls == null) {
            propDtls = new ArrayList<CicmtastFullType.PropDtls>();
        }
        return this.propDtls;
    }

    /**
     * Gets the value of the projDtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the projDtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProjDtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.ProjDtls }
     * 
     * 
     */
    public List<CicmtastFullType.ProjDtls> getProjDtls() {
        if (projDtls == null) {
            projDtls = new ArrayList<CicmtastFullType.ProjDtls>();
        }
        return this.projDtls;
    }

    /**
     * Gets the value of the gooddtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the gooddtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getGooddtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.Gooddtls }
     * 
     * 
     */
    public List<CicmtastFullType.Gooddtls> getGooddtls() {
        if (gooddtls == null) {
            gooddtls = new ArrayList<CicmtastFullType.Gooddtls>();
        }
        return this.gooddtls;
    }

    /**
     * Gets the value of the builddtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the builddtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBuilddtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.Builddtls }
     * 
     * 
     */
    public List<CicmtastFullType.Builddtls> getBuilddtls() {
        if (builddtls == null) {
            builddtls = new ArrayList<CicmtastFullType.Builddtls>();
        }
        return this.builddtls;
    }

    /**
     * Gets the value of the serijadtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the serijadtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSerijadtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.Serijadtls }
     * 
     * 
     */
    public List<CicmtastFullType.Serijadtls> getSerijadtls() {
        if (serijadtls == null) {
            serijadtls = new ArrayList<CicmtastFullType.Serijadtls>();
        }
        return this.serijadtls;
    }

    /**
     * Gets the value of the equipdtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the equipdtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEquipdtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.Equipdtls }
     * 
     * 
     */
    public List<CicmtastFullType.Equipdtls> getEquipdtls() {
        if (equipdtls == null) {
            equipdtls = new ArrayList<CicmtastFullType.Equipdtls>();
        }
        return this.equipdtls;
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
     *         &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GOODSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROFORMAINVOICENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROFORMAINVOICEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "asstseqno",
        "asststat",
        "goodstyp",
        "desc",
        "ccy",
        "downamt",
        "asstfinamt",
        "vendcode",
        "proformainvoiceno",
        "proformainvoicedt",
        "osprinc",
        "osprof",
        "vendname"
    })
    public static class Builddtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "GOODSTYP")
        protected String goodstyp;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "VENDCODE")
        protected String vendcode;
        @XmlElement(name = "PROFORMAINVOICENO")
        protected String proformainvoiceno;
        @XmlElement(name = "PROFORMAINVOICEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar proformainvoicedt;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "VENDNAME")
        protected String vendname;

        /**
         * Gets the value of the asstseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Sets the value of the asstseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Gets the value of the asststat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Sets the value of the asststat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Gets the value of the goodstyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSTYP() {
            return goodstyp;
        }

        /**
         * Sets the value of the goodstyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSTYP(String value) {
            this.goodstyp = value;
        }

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
         * Gets the value of the downamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Sets the value of the downamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Gets the value of the asstfinamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Sets the value of the asstfinamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

        /**
         * Gets the value of the vendcode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDCODE() {
            return vendcode;
        }

        /**
         * Sets the value of the vendcode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDCODE(String value) {
            this.vendcode = value;
        }

        /**
         * Gets the value of the proformainvoiceno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROFORMAINVOICENO() {
            return proformainvoiceno;
        }

        /**
         * Sets the value of the proformainvoiceno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROFORMAINVOICENO(String value) {
            this.proformainvoiceno = value;
        }

        /**
         * Gets the value of the proformainvoicedt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPROFORMAINVOICEDT() {
            return proformainvoicedt;
        }

        /**
         * Sets the value of the proformainvoicedt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPROFORMAINVOICEDT(XMLGregorianCalendar value) {
            this.proformainvoicedt = value;
        }

        /**
         * Gets the value of the osprinc property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Sets the value of the osprinc property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Gets the value of the osprof property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Sets the value of the osprof property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Gets the value of the vendname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Sets the value of the vendname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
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
     *         &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ENGINENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EQUIPLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STREET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AREACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CITYCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SELLDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="INVOICENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INVOICEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="Equipvals" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "asstseqno",
        "asststat",
        "engineno",
        "equiploc",
        "street",
        "areacode",
        "citycode",
        "country",
        "owner",
        "ccy",
        "downamt",
        "asstfinamt",
        "desc",
        "vendcode",
        "selldate",
        "invoiceno",
        "invoicedt",
        "vendname",
        "osprinc",
        "osprof",
        "equipvals"
    })
    public static class Equipdtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "ENGINENO")
        protected String engineno;
        @XmlElement(name = "EQUIPLOC")
        protected String equiploc;
        @XmlElement(name = "STREET")
        protected String street;
        @XmlElement(name = "AREACODE")
        protected String areacode;
        @XmlElement(name = "CITYCODE")
        protected String citycode;
        @XmlElement(name = "COUNTRY")
        protected String country;
        @XmlElement(name = "OWNER")
        protected String owner;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "VENDCODE")
        protected String vendcode;
        @XmlElement(name = "SELLDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar selldate;
        @XmlElement(name = "INVOICENO")
        protected String invoiceno;
        @XmlElement(name = "INVOICEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar invoicedt;
        @XmlElement(name = "VENDNAME")
        protected String vendname;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "Equipvals")
        protected List<CicmtastFullType.Equipdtls.Equipvals> equipvals;

        /**
         * Gets the value of the asstseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Sets the value of the asstseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Gets the value of the asststat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Sets the value of the asststat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Gets the value of the engineno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENGINENO() {
            return engineno;
        }

        /**
         * Sets the value of the engineno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENGINENO(String value) {
            this.engineno = value;
        }

        /**
         * Gets the value of the equiploc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEQUIPLOC() {
            return equiploc;
        }

        /**
         * Sets the value of the equiploc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEQUIPLOC(String value) {
            this.equiploc = value;
        }

        /**
         * Gets the value of the street property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTREET() {
            return street;
        }

        /**
         * Sets the value of the street property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTREET(String value) {
            this.street = value;
        }

        /**
         * Gets the value of the areacode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAREACODE() {
            return areacode;
        }

        /**
         * Sets the value of the areacode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAREACODE(String value) {
            this.areacode = value;
        }

        /**
         * Gets the value of the citycode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCITYCODE() {
            return citycode;
        }

        /**
         * Sets the value of the citycode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCITYCODE(String value) {
            this.citycode = value;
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
         * Gets the value of the owner property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOWNER() {
            return owner;
        }

        /**
         * Sets the value of the owner property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOWNER(String value) {
            this.owner = value;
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
         * Gets the value of the downamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Sets the value of the downamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Gets the value of the asstfinamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Sets the value of the asstfinamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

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
         * Gets the value of the vendcode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDCODE() {
            return vendcode;
        }

        /**
         * Sets the value of the vendcode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDCODE(String value) {
            this.vendcode = value;
        }

        /**
         * Gets the value of the selldate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSELLDATE() {
            return selldate;
        }

        /**
         * Sets the value of the selldate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSELLDATE(XMLGregorianCalendar value) {
            this.selldate = value;
        }

        /**
         * Gets the value of the invoiceno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINVOICENO() {
            return invoiceno;
        }

        /**
         * Sets the value of the invoiceno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINVOICENO(String value) {
            this.invoiceno = value;
        }

        /**
         * Gets the value of the invoicedt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getINVOICEDT() {
            return invoicedt;
        }

        /**
         * Sets the value of the invoicedt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setINVOICEDT(XMLGregorianCalendar value) {
            this.invoicedt = value;
        }

        /**
         * Gets the value of the vendname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Sets the value of the vendname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
        }

        /**
         * Gets the value of the osprinc property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Sets the value of the osprinc property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Gets the value of the osprof property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Sets the value of the osprof property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Gets the value of the equipvals property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the equipvals property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getEquipvals().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CicmtastFullType.Equipdtls.Equipvals }
         * 
         * 
         */
        public List<CicmtastFullType.Equipdtls.Equipvals> getEquipvals() {
            if (equipvals == null) {
                equipvals = new ArrayList<CicmtastFullType.Equipdtls.Equipvals>();
            }
            return this.equipvals;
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
         *         &lt;element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
            "evalname",
            "evalval",
            "evaldt"
        })
        public static class Equipvals {

            @XmlElement(name = "EVALNAME")
            protected String evalname;
            @XmlElement(name = "EVALVAL")
            protected BigDecimal evalval;
            @XmlElement(name = "EVALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar evaldt;

            /**
             * Gets the value of the evalname property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEVALNAME() {
                return evalname;
            }

            /**
             * Sets the value of the evalname property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEVALNAME(String value) {
                this.evalname = value;
            }

            /**
             * Gets the value of the evalval property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEVALVAL() {
                return evalval;
            }

            /**
             * Sets the value of the evalval property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEVALVAL(BigDecimal value) {
                this.evalval = value;
            }

            /**
             * Gets the value of the evaldt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getEVALDT() {
                return evaldt;
            }

            /**
             * Sets the value of the evaldt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setEVALDT(XMLGregorianCalendar value) {
                this.evaldt = value;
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
     *         &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BRANDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="QUANTITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="DELIVERY_LOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DELIVERY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="VENDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "asstseqno",
        "asststat",
        "brandcode",
        "desc",
        "quantity",
        "ccy",
        "downamt",
        "asstfinamt",
        "deliveryloc",
        "deliverydate",
        "vendcd",
        "osprinc",
        "osprof",
        "vendname"
    })
    public static class Gooddtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "BRANDCODE")
        protected String brandcode;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "QUANTITY")
        protected BigDecimal quantity;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "DELIVERY_LOC")
        protected String deliveryloc;
        @XmlElement(name = "DELIVERY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar deliverydate;
        @XmlElement(name = "VENDCD")
        protected String vendcd;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "VENDNAME")
        protected String vendname;

        /**
         * Gets the value of the asstseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Sets the value of the asstseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Gets the value of the asststat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Sets the value of the asststat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Gets the value of the brandcode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRANDCODE() {
            return brandcode;
        }

        /**
         * Sets the value of the brandcode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRANDCODE(String value) {
            this.brandcode = value;
        }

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
         * Gets the value of the quantity property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getQUANTITY() {
            return quantity;
        }

        /**
         * Sets the value of the quantity property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setQUANTITY(BigDecimal value) {
            this.quantity = value;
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
         * Gets the value of the downamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Sets the value of the downamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Gets the value of the asstfinamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Sets the value of the asstfinamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

        /**
         * Gets the value of the deliveryloc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDELIVERYLOC() {
            return deliveryloc;
        }

        /**
         * Sets the value of the deliveryloc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDELIVERYLOC(String value) {
            this.deliveryloc = value;
        }

        /**
         * Gets the value of the deliverydate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDELIVERYDATE() {
            return deliverydate;
        }

        /**
         * Sets the value of the deliverydate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDELIVERYDATE(XMLGregorianCalendar value) {
            this.deliverydate = value;
        }

        /**
         * Gets the value of the vendcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDCD() {
            return vendcd;
        }

        /**
         * Sets the value of the vendcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDCD(String value) {
            this.vendcd = value;
        }

        /**
         * Gets the value of the osprinc property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Sets the value of the osprinc property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Gets the value of the osprof property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Sets the value of the osprof property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Gets the value of the vendname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Sets the value of the vendname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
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
     *         &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INVESTSECCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EXPECPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="EXPECEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="FEASIBILITYSTDINI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="Proj-Venddtls" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="VENDORTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="VENDORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="ACCSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="ACCENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "asstseqno",
        "asststat",
        "investseccd",
        "desc",
        "ccy",
        "expecprof",
        "expecexpdt",
        "feasibilitystdini",
        "downamt",
        "asstfinamt",
        "osprinc",
        "osprof",
        "projVenddtls"
    })
    public static class ProjDtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "INVESTSECCD")
        protected String investseccd;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "EXPECPROF")
        protected BigDecimal expecprof;
        @XmlElement(name = "EXPECEXPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar expecexpdt;
        @XmlElement(name = "FEASIBILITYSTDINI")
        protected String feasibilitystdini;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "Proj-Venddtls")
        protected List<CicmtastFullType.ProjDtls.ProjVenddtls> projVenddtls;

        /**
         * Gets the value of the asstseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Sets the value of the asstseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Gets the value of the asststat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Sets the value of the asststat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Gets the value of the investseccd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINVESTSECCD() {
            return investseccd;
        }

        /**
         * Sets the value of the investseccd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINVESTSECCD(String value) {
            this.investseccd = value;
        }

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
         * Gets the value of the expecprof property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXPECPROF() {
            return expecprof;
        }

        /**
         * Sets the value of the expecprof property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXPECPROF(BigDecimal value) {
            this.expecprof = value;
        }

        /**
         * Gets the value of the expecexpdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEXPECEXPDT() {
            return expecexpdt;
        }

        /**
         * Sets the value of the expecexpdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEXPECEXPDT(XMLGregorianCalendar value) {
            this.expecexpdt = value;
        }

        /**
         * Gets the value of the feasibilitystdini property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFEASIBILITYSTDINI() {
            return feasibilitystdini;
        }

        /**
         * Sets the value of the feasibilitystdini property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFEASIBILITYSTDINI(String value) {
            this.feasibilitystdini = value;
        }

        /**
         * Gets the value of the downamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Sets the value of the downamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Gets the value of the asstfinamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Sets the value of the asstfinamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

        /**
         * Gets the value of the osprinc property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Sets the value of the osprinc property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Gets the value of the osprof property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Sets the value of the osprof property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Gets the value of the projVenddtls property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the projVenddtls property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getProjVenddtls().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CicmtastFullType.ProjDtls.ProjVenddtls }
         * 
         * 
         */
        public List<CicmtastFullType.ProjDtls.ProjVenddtls> getProjVenddtls() {
            if (projVenddtls == null) {
                projVenddtls = new ArrayList<CicmtastFullType.ProjDtls.ProjVenddtls>();
            }
            return this.projVenddtls;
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
         *         &lt;element name="VENDORTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="VENDORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="ACCSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="ACCENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
            "vendortyp",
            "vendorcd",
            "chosenby",
            "accval",
            "accdt",
            "accstartdt",
            "accenddt"
        })
        public static class ProjVenddtls {

            @XmlElement(name = "VENDORTYP")
            protected String vendortyp;
            @XmlElement(name = "VENDORCD")
            protected String vendorcd;
            @XmlElement(name = "CHOSENBY")
            protected String chosenby;
            @XmlElement(name = "ACCVAL")
            protected BigDecimal accval;
            @XmlElement(name = "ACCDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accdt;
            @XmlElement(name = "ACCSTARTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accstartdt;
            @XmlElement(name = "ACCENDDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accenddt;

            /**
             * Gets the value of the vendortyp property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVENDORTYP() {
                return vendortyp;
            }

            /**
             * Sets the value of the vendortyp property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVENDORTYP(String value) {
                this.vendortyp = value;
            }

            /**
             * Gets the value of the vendorcd property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVENDORCD() {
                return vendorcd;
            }

            /**
             * Sets the value of the vendorcd property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVENDORCD(String value) {
                this.vendorcd = value;
            }

            /**
             * Gets the value of the chosenby property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHOSENBY() {
                return chosenby;
            }

            /**
             * Sets the value of the chosenby property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHOSENBY(String value) {
                this.chosenby = value;
            }

            /**
             * Gets the value of the accval property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCVAL() {
                return accval;
            }

            /**
             * Sets the value of the accval property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCVAL(BigDecimal value) {
                this.accval = value;
            }

            /**
             * Gets the value of the accdt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCDT() {
                return accdt;
            }

            /**
             * Sets the value of the accdt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCDT(XMLGregorianCalendar value) {
                this.accdt = value;
            }

            /**
             * Gets the value of the accstartdt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCSTARTDT() {
                return accstartdt;
            }

            /**
             * Sets the value of the accstartdt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCSTARTDT(XMLGregorianCalendar value) {
                this.accstartdt = value;
            }

            /**
             * Gets the value of the accenddt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCENDDT() {
                return accenddt;
            }

            /**
             * Sets the value of the accenddt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCENDDT(XMLGregorianCalendar value) {
                this.accenddt = value;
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
     *         &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPTYPNEW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPAREAIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AREAINEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DISTORAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AREAINANOCOUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TITLEDEEDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TITLEDEEDISSUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="TITLEDEEDISSUEFROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="VENDORCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BUILDERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BUILDINGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROJECTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VILLAORAPTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BUILDINGCOMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="WINGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="STREETNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="POBOXNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGDONNAMEOF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REQUESTEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PROPVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PROPUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MORTAGEDEGREE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="LOTNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="INSUCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSUVALU" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="INSUPAIDBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PREMIUMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="INSUEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="INSUNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MANAGEDBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COMPANYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CONTACTPERSON" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CONTACTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROPSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DATEOFCOMPLETION" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="Prop-Evaldtls" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                 &lt;/sequence&gt;
     *               &lt;/restriction&gt;
     *             &lt;/complexContent&gt;
     *           &lt;/complexType&gt;
     *         &lt;/element&gt;
     *         &lt;element name="Prop-Vendtls" maxOccurs="unbounded" minOccurs="0"&gt;
     *           &lt;complexType&gt;
     *             &lt;complexContent&gt;
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
     *                 &lt;sequence&gt;
     *                   &lt;element name="VENDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *                   &lt;element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *                   &lt;element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="ACCSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *                   &lt;element name="ACCENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
        "asstseqno",
        "asststat",
        "proptypnew",
        "proptyp",
        "desc",
        "proparea",
        "propareain",
        "emirate",
        "areainemirate",
        "distorarea",
        "areainanocountry",
        "city",
        "country",
        "plotno",
        "titledeedno",
        "titledeedissuedt",
        "titledeedissuefrom",
        "regno",
        "regdt",
        "vendorcode",
        "currency",
        "buildername",
        "buildingname",
        "projectname",
        "villaoraptno",
        "buildingcompname",
        "wingname",
        "streetname",
        "poboxno",
        "regdonnameof",
        "requestedamt",
        "downamt",
        "propval",
        "asstfinamt",
        "propusage",
        "mortagedegree",
        "lotno",
        "insucomp",
        "insuvalu",
        "insupaidby",
        "premiumamt",
        "insuexpdt",
        "insuname",
        "managedby",
        "companyname",
        "contactperson",
        "contactno",
        "propstatus",
        "dateofcompletion",
        "osprinc",
        "osprof",
        "vendname",
        "propEvaldtls",
        "propVendtls"
    })
    public static class PropDtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "PROPTYPNEW")
        protected String proptypnew;
        @XmlElement(name = "PROPTYP")
        protected String proptyp;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "PROPAREA")
        protected String proparea;
        @XmlElement(name = "PROPAREAIN")
        protected String propareain;
        @XmlElement(name = "EMIRATE")
        protected String emirate;
        @XmlElement(name = "AREAINEMIRATE")
        protected String areainemirate;
        @XmlElement(name = "DISTORAREA")
        protected String distorarea;
        @XmlElement(name = "AREAINANOCOUNTRY")
        protected String areainanocountry;
        @XmlElement(name = "CITY")
        protected String city;
        @XmlElement(name = "COUNTRY")
        protected String country;
        @XmlElement(name = "PLOTNO")
        protected String plotno;
        @XmlElement(name = "TITLEDEEDNO")
        protected String titledeedno;
        @XmlElement(name = "TITLEDEEDISSUEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar titledeedissuedt;
        @XmlElement(name = "TITLEDEEDISSUEFROM")
        protected String titledeedissuefrom;
        @XmlElement(name = "REGNO")
        protected String regno;
        @XmlElement(name = "REGDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar regdt;
        @XmlElement(name = "VENDORCODE")
        protected String vendorcode;
        @XmlElement(name = "CURRENCY")
        protected String currency;
        @XmlElement(name = "BUILDERNAME")
        protected String buildername;
        @XmlElement(name = "BUILDINGNAME")
        protected String buildingname;
        @XmlElement(name = "PROJECTNAME")
        protected String projectname;
        @XmlElement(name = "VILLAORAPTNO")
        protected String villaoraptno;
        @XmlElement(name = "BUILDINGCOMPNAME")
        protected String buildingcompname;
        @XmlElement(name = "WINGNAME")
        protected String wingname;
        @XmlElement(name = "STREETNAME")
        protected String streetname;
        @XmlElement(name = "POBOXNO")
        protected String poboxno;
        @XmlElement(name = "REGDONNAMEOF")
        protected String regdonnameof;
        @XmlElement(name = "REQUESTEDAMT")
        protected BigDecimal requestedamt;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "PROPVAL")
        protected BigDecimal propval;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "PROPUSAGE")
        protected String propusage;
        @XmlElement(name = "MORTAGEDEGREE")
        protected String mortagedegree;
        @XmlElement(name = "LOTNO")
        protected BigDecimal lotno;
        @XmlElement(name = "INSUCOMP")
        protected String insucomp;
        @XmlElement(name = "INSUVALU")
        protected BigDecimal insuvalu;
        @XmlElement(name = "INSUPAIDBY")
        protected String insupaidby;
        @XmlElement(name = "PREMIUMAMT")
        protected BigDecimal premiumamt;
        @XmlElement(name = "INSUEXPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar insuexpdt;
        @XmlElement(name = "INSUNAME")
        protected String insuname;
        @XmlElement(name = "MANAGEDBY")
        protected String managedby;
        @XmlElement(name = "COMPANYNAME")
        protected String companyname;
        @XmlElement(name = "CONTACTPERSON")
        protected String contactperson;
        @XmlElement(name = "CONTACTNO")
        protected String contactno;
        @XmlElement(name = "PROPSTATUS")
        protected String propstatus;
        @XmlElement(name = "DATEOFCOMPLETION")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar dateofcompletion;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "VENDNAME")
        protected String vendname;
        @XmlElement(name = "Prop-Evaldtls")
        protected List<CicmtastFullType.PropDtls.PropEvaldtls> propEvaldtls;
        @XmlElement(name = "Prop-Vendtls")
        protected List<CicmtastFullType.PropDtls.PropVendtls> propVendtls;

        /**
         * Gets the value of the asstseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Sets the value of the asstseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Gets the value of the asststat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Sets the value of the asststat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Gets the value of the proptypnew property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPTYPNEW() {
            return proptypnew;
        }

        /**
         * Sets the value of the proptypnew property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPTYPNEW(String value) {
            this.proptypnew = value;
        }

        /**
         * Gets the value of the proptyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPTYP() {
            return proptyp;
        }

        /**
         * Sets the value of the proptyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPTYP(String value) {
            this.proptyp = value;
        }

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
         * Gets the value of the proparea property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPAREA() {
            return proparea;
        }

        /**
         * Sets the value of the proparea property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPAREA(String value) {
            this.proparea = value;
        }

        /**
         * Gets the value of the propareain property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPAREAIN() {
            return propareain;
        }

        /**
         * Sets the value of the propareain property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPAREAIN(String value) {
            this.propareain = value;
        }

        /**
         * Gets the value of the emirate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEMIRATE() {
            return emirate;
        }

        /**
         * Sets the value of the emirate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEMIRATE(String value) {
            this.emirate = value;
        }

        /**
         * Gets the value of the areainemirate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAREAINEMIRATE() {
            return areainemirate;
        }

        /**
         * Sets the value of the areainemirate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAREAINEMIRATE(String value) {
            this.areainemirate = value;
        }

        /**
         * Gets the value of the distorarea property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDISTORAREA() {
            return distorarea;
        }

        /**
         * Sets the value of the distorarea property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDISTORAREA(String value) {
            this.distorarea = value;
        }

        /**
         * Gets the value of the areainanocountry property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAREAINANOCOUNTRY() {
            return areainanocountry;
        }

        /**
         * Sets the value of the areainanocountry property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAREAINANOCOUNTRY(String value) {
            this.areainanocountry = value;
        }

        /**
         * Gets the value of the city property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCITY() {
            return city;
        }

        /**
         * Sets the value of the city property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCITY(String value) {
            this.city = value;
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
         * Gets the value of the plotno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPLOTNO() {
            return plotno;
        }

        /**
         * Sets the value of the plotno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPLOTNO(String value) {
            this.plotno = value;
        }

        /**
         * Gets the value of the titledeedno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTITLEDEEDNO() {
            return titledeedno;
        }

        /**
         * Sets the value of the titledeedno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTITLEDEEDNO(String value) {
            this.titledeedno = value;
        }

        /**
         * Gets the value of the titledeedissuedt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getTITLEDEEDISSUEDT() {
            return titledeedissuedt;
        }

        /**
         * Sets the value of the titledeedissuedt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setTITLEDEEDISSUEDT(XMLGregorianCalendar value) {
            this.titledeedissuedt = value;
        }

        /**
         * Gets the value of the titledeedissuefrom property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTITLEDEEDISSUEFROM() {
            return titledeedissuefrom;
        }

        /**
         * Sets the value of the titledeedissuefrom property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTITLEDEEDISSUEFROM(String value) {
            this.titledeedissuefrom = value;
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
         * Gets the value of the regdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getREGDT() {
            return regdt;
        }

        /**
         * Sets the value of the regdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setREGDT(XMLGregorianCalendar value) {
            this.regdt = value;
        }

        /**
         * Gets the value of the vendorcode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDORCODE() {
            return vendorcode;
        }

        /**
         * Sets the value of the vendorcode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDORCODE(String value) {
            this.vendorcode = value;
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
         * Gets the value of the buildername property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBUILDERNAME() {
            return buildername;
        }

        /**
         * Sets the value of the buildername property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBUILDERNAME(String value) {
            this.buildername = value;
        }

        /**
         * Gets the value of the buildingname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBUILDINGNAME() {
            return buildingname;
        }

        /**
         * Sets the value of the buildingname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBUILDINGNAME(String value) {
            this.buildingname = value;
        }

        /**
         * Gets the value of the projectname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROJECTNAME() {
            return projectname;
        }

        /**
         * Sets the value of the projectname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROJECTNAME(String value) {
            this.projectname = value;
        }

        /**
         * Gets the value of the villaoraptno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVILLAORAPTNO() {
            return villaoraptno;
        }

        /**
         * Sets the value of the villaoraptno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVILLAORAPTNO(String value) {
            this.villaoraptno = value;
        }

        /**
         * Gets the value of the buildingcompname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBUILDINGCOMPNAME() {
            return buildingcompname;
        }

        /**
         * Sets the value of the buildingcompname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBUILDINGCOMPNAME(String value) {
            this.buildingcompname = value;
        }

        /**
         * Gets the value of the wingname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWINGNAME() {
            return wingname;
        }

        /**
         * Sets the value of the wingname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWINGNAME(String value) {
            this.wingname = value;
        }

        /**
         * Gets the value of the streetname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTREETNAME() {
            return streetname;
        }

        /**
         * Sets the value of the streetname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTREETNAME(String value) {
            this.streetname = value;
        }

        /**
         * Gets the value of the poboxno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPOBOXNO() {
            return poboxno;
        }

        /**
         * Sets the value of the poboxno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPOBOXNO(String value) {
            this.poboxno = value;
        }

        /**
         * Gets the value of the regdonnameof property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGDONNAMEOF() {
            return regdonnameof;
        }

        /**
         * Sets the value of the regdonnameof property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGDONNAMEOF(String value) {
            this.regdonnameof = value;
        }

        /**
         * Gets the value of the requestedamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREQUESTEDAMT() {
            return requestedamt;
        }

        /**
         * Sets the value of the requestedamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREQUESTEDAMT(BigDecimal value) {
            this.requestedamt = value;
        }

        /**
         * Gets the value of the downamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Sets the value of the downamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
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

        /**
         * Gets the value of the asstfinamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Sets the value of the asstfinamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

        /**
         * Gets the value of the propusage property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPUSAGE() {
            return propusage;
        }

        /**
         * Sets the value of the propusage property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPUSAGE(String value) {
            this.propusage = value;
        }

        /**
         * Gets the value of the mortagedegree property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMORTAGEDEGREE() {
            return mortagedegree;
        }

        /**
         * Sets the value of the mortagedegree property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMORTAGEDEGREE(String value) {
            this.mortagedegree = value;
        }

        /**
         * Gets the value of the lotno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOTNO() {
            return lotno;
        }

        /**
         * Sets the value of the lotno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOTNO(BigDecimal value) {
            this.lotno = value;
        }

        /**
         * Gets the value of the insucomp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUCOMP() {
            return insucomp;
        }

        /**
         * Sets the value of the insucomp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUCOMP(String value) {
            this.insucomp = value;
        }

        /**
         * Gets the value of the insuvalu property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSUVALU() {
            return insuvalu;
        }

        /**
         * Sets the value of the insuvalu property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSUVALU(BigDecimal value) {
            this.insuvalu = value;
        }

        /**
         * Gets the value of the insupaidby property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUPAIDBY() {
            return insupaidby;
        }

        /**
         * Sets the value of the insupaidby property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUPAIDBY(String value) {
            this.insupaidby = value;
        }

        /**
         * Gets the value of the premiumamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPREMIUMAMT() {
            return premiumamt;
        }

        /**
         * Sets the value of the premiumamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPREMIUMAMT(BigDecimal value) {
            this.premiumamt = value;
        }

        /**
         * Gets the value of the insuexpdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getINSUEXPDT() {
            return insuexpdt;
        }

        /**
         * Sets the value of the insuexpdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setINSUEXPDT(XMLGregorianCalendar value) {
            this.insuexpdt = value;
        }

        /**
         * Gets the value of the insuname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUNAME() {
            return insuname;
        }

        /**
         * Sets the value of the insuname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUNAME(String value) {
            this.insuname = value;
        }

        /**
         * Gets the value of the managedby property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMANAGEDBY() {
            return managedby;
        }

        /**
         * Sets the value of the managedby property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMANAGEDBY(String value) {
            this.managedby = value;
        }

        /**
         * Gets the value of the companyname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPANYNAME() {
            return companyname;
        }

        /**
         * Sets the value of the companyname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPANYNAME(String value) {
            this.companyname = value;
        }

        /**
         * Gets the value of the contactperson property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTACTPERSON() {
            return contactperson;
        }

        /**
         * Sets the value of the contactperson property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTACTPERSON(String value) {
            this.contactperson = value;
        }

        /**
         * Gets the value of the contactno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTACTNO() {
            return contactno;
        }

        /**
         * Sets the value of the contactno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTACTNO(String value) {
            this.contactno = value;
        }

        /**
         * Gets the value of the propstatus property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPSTATUS() {
            return propstatus;
        }

        /**
         * Sets the value of the propstatus property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPSTATUS(String value) {
            this.propstatus = value;
        }

        /**
         * Gets the value of the dateofcompletion property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDATEOFCOMPLETION() {
            return dateofcompletion;
        }

        /**
         * Sets the value of the dateofcompletion property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDATEOFCOMPLETION(XMLGregorianCalendar value) {
            this.dateofcompletion = value;
        }

        /**
         * Gets the value of the osprinc property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Sets the value of the osprinc property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Gets the value of the osprof property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Sets the value of the osprof property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Gets the value of the vendname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Sets the value of the vendname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
        }

        /**
         * Gets the value of the propEvaldtls property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the propEvaldtls property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPropEvaldtls().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CicmtastFullType.PropDtls.PropEvaldtls }
         * 
         * 
         */
        public List<CicmtastFullType.PropDtls.PropEvaldtls> getPropEvaldtls() {
            if (propEvaldtls == null) {
                propEvaldtls = new ArrayList<CicmtastFullType.PropDtls.PropEvaldtls>();
            }
            return this.propEvaldtls;
        }

        /**
         * Gets the value of the propVendtls property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the propVendtls property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPropVendtls().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CicmtastFullType.PropDtls.PropVendtls }
         * 
         * 
         */
        public List<CicmtastFullType.PropDtls.PropVendtls> getPropVendtls() {
            if (propVendtls == null) {
                propVendtls = new ArrayList<CicmtastFullType.PropDtls.PropVendtls>();
            }
            return this.propVendtls;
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
         *         &lt;element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
            "evalname",
            "evalval",
            "evaldt"
        })
        public static class PropEvaldtls {

            @XmlElement(name = "EVALNAME")
            protected String evalname;
            @XmlElement(name = "EVALVAL")
            protected BigDecimal evalval;
            @XmlElement(name = "EVALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar evaldt;

            /**
             * Gets the value of the evalname property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEVALNAME() {
                return evalname;
            }

            /**
             * Sets the value of the evalname property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEVALNAME(String value) {
                this.evalname = value;
            }

            /**
             * Gets the value of the evalval property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEVALVAL() {
                return evalval;
            }

            /**
             * Sets the value of the evalval property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEVALVAL(BigDecimal value) {
                this.evalval = value;
            }

            /**
             * Gets the value of the evaldt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getEVALDT() {
                return evaldt;
            }

            /**
             * Sets the value of the evaldt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setEVALDT(XMLGregorianCalendar value) {
                this.evaldt = value;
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
         *         &lt;element name="VENDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
         *         &lt;element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
         *         &lt;element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="ACCSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
         *         &lt;element name="ACCENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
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
            "vendtyp",
            "vendcode",
            "chosenby",
            "accval",
            "accdt",
            "accstdate",
            "accenddate"
        })
        public static class PropVendtls {

            @XmlElement(name = "VENDTYP")
            protected String vendtyp;
            @XmlElement(name = "VENDCODE")
            protected String vendcode;
            @XmlElement(name = "CHOSENBY")
            protected String chosenby;
            @XmlElement(name = "ACCVAL")
            protected BigDecimal accval;
            @XmlElement(name = "ACCDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accdt;
            @XmlElement(name = "ACCSTDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accstdate;
            @XmlElement(name = "ACCENDDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accenddate;

            /**
             * Gets the value of the vendtyp property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVENDTYP() {
                return vendtyp;
            }

            /**
             * Sets the value of the vendtyp property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVENDTYP(String value) {
                this.vendtyp = value;
            }

            /**
             * Gets the value of the vendcode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVENDCODE() {
                return vendcode;
            }

            /**
             * Sets the value of the vendcode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVENDCODE(String value) {
                this.vendcode = value;
            }

            /**
             * Gets the value of the chosenby property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHOSENBY() {
                return chosenby;
            }

            /**
             * Sets the value of the chosenby property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHOSENBY(String value) {
                this.chosenby = value;
            }

            /**
             * Gets the value of the accval property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCVAL() {
                return accval;
            }

            /**
             * Sets the value of the accval property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCVAL(BigDecimal value) {
                this.accval = value;
            }

            /**
             * Gets the value of the accdt property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCDT() {
                return accdt;
            }

            /**
             * Sets the value of the accdt property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCDT(XMLGregorianCalendar value) {
                this.accdt = value;
            }

            /**
             * Gets the value of the accstdate property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCSTDATE() {
                return accstdate;
            }

            /**
             * Sets the value of the accstdate property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCSTDATE(XMLGregorianCalendar value) {
                this.accstdate = value;
            }

            /**
             * Gets the value of the accenddate property.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCENDDATE() {
                return accenddate;
            }

            /**
             * Sets the value of the accenddate property.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCENDDATE(XMLGregorianCalendar value) {
                this.accenddate = value;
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
     *         &lt;element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SERVTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="GOODSTYPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BRANDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="QUNATITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="DELLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DELDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="COURSENAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EDUBENEF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EDUSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="EDUENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="RENTLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="UNITNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RENTPLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RENTBUILDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PROJNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RENTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="RENTEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="TOTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="BUILTUPAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="NOOFSTOREY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="RENTSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="RENTENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="EVENTTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EVENTLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EVENTPLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EVENTBUILDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EVENTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="EVENTEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="HOTELTOTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CAPACITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="MEDICALBENEF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MEDICALSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="MEDICALENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VENDCOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
        "asstseqno",
        "asststat",
        "servtyp",
        "goodstypcd",
        "brandcode",
        "qunatity",
        "delloc",
        "deldate",
        "coursename",
        "edubenef",
        "edustartdt",
        "eduenddt",
        "rentloc",
        "unitno",
        "rentplotno",
        "rentbuildname",
        "projname",
        "rentarea",
        "rentemirate",
        "totarea",
        "builtuparea",
        "noofstorey",
        "rentstdt",
        "rentenddt",
        "eventtyp",
        "eventloc",
        "eventplotno",
        "eventbuildname",
        "eventarea",
        "eventemirate",
        "hoteltotarea",
        "capacity",
        "medicalbenef",
        "medicalstdt",
        "medicalenddt",
        "ccy",
        "downamt",
        "asstfinamt",
        "desc",
        "vendcod",
        "osprinc",
        "osprof",
        "vendname"
    })
    public static class Serijadtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "SERVTYP")
        protected String servtyp;
        @XmlElement(name = "GOODSTYPCD")
        protected String goodstypcd;
        @XmlElement(name = "BRANDCODE")
        protected String brandcode;
        @XmlElement(name = "QUNATITY")
        protected BigDecimal qunatity;
        @XmlElement(name = "DELLOC")
        protected String delloc;
        @XmlElement(name = "DELDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar deldate;
        @XmlElement(name = "COURSENAME")
        protected String coursename;
        @XmlElement(name = "EDUBENEF")
        protected String edubenef;
        @XmlElement(name = "EDUSTARTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar edustartdt;
        @XmlElement(name = "EDUENDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar eduenddt;
        @XmlElement(name = "RENTLOC")
        protected String rentloc;
        @XmlElement(name = "UNITNO")
        protected String unitno;
        @XmlElement(name = "RENTPLOTNO")
        protected String rentplotno;
        @XmlElement(name = "RENTBUILDNAME")
        protected String rentbuildname;
        @XmlElement(name = "PROJNAME")
        protected String projname;
        @XmlElement(name = "RENTAREA")
        protected String rentarea;
        @XmlElement(name = "RENTEMIRATE")
        protected String rentemirate;
        @XmlElement(name = "TOTAREA")
        protected String totarea;
        @XmlElement(name = "BUILTUPAREA")
        protected String builtuparea;
        @XmlElement(name = "NOOFSTOREY")
        protected BigDecimal noofstorey;
        @XmlElement(name = "RENTSTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar rentstdt;
        @XmlElement(name = "RENTENDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar rentenddt;
        @XmlElement(name = "EVENTTYP")
        protected String eventtyp;
        @XmlElement(name = "EVENTLOC")
        protected String eventloc;
        @XmlElement(name = "EVENTPLOTNO")
        protected String eventplotno;
        @XmlElement(name = "EVENTBUILDNAME")
        protected String eventbuildname;
        @XmlElement(name = "EVENTAREA")
        protected String eventarea;
        @XmlElement(name = "EVENTEMIRATE")
        protected String eventemirate;
        @XmlElement(name = "HOTELTOTAREA")
        protected String hoteltotarea;
        @XmlElement(name = "CAPACITY")
        protected BigDecimal capacity;
        @XmlElement(name = "MEDICALBENEF")
        protected String medicalbenef;
        @XmlElement(name = "MEDICALSTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar medicalstdt;
        @XmlElement(name = "MEDICALENDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar medicalenddt;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "VENDCOD")
        protected String vendcod;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "VENDNAME")
        protected String vendname;

        /**
         * Gets the value of the asstseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Sets the value of the asstseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Gets the value of the asststat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Sets the value of the asststat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Gets the value of the servtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSERVTYP() {
            return servtyp;
        }

        /**
         * Sets the value of the servtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSERVTYP(String value) {
            this.servtyp = value;
        }

        /**
         * Gets the value of the goodstypcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSTYPCD() {
            return goodstypcd;
        }

        /**
         * Sets the value of the goodstypcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSTYPCD(String value) {
            this.goodstypcd = value;
        }

        /**
         * Gets the value of the brandcode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRANDCODE() {
            return brandcode;
        }

        /**
         * Sets the value of the brandcode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRANDCODE(String value) {
            this.brandcode = value;
        }

        /**
         * Gets the value of the qunatity property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getQUNATITY() {
            return qunatity;
        }

        /**
         * Sets the value of the qunatity property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setQUNATITY(BigDecimal value) {
            this.qunatity = value;
        }

        /**
         * Gets the value of the delloc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDELLOC() {
            return delloc;
        }

        /**
         * Sets the value of the delloc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDELLOC(String value) {
            this.delloc = value;
        }

        /**
         * Gets the value of the deldate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDELDATE() {
            return deldate;
        }

        /**
         * Sets the value of the deldate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDELDATE(XMLGregorianCalendar value) {
            this.deldate = value;
        }

        /**
         * Gets the value of the coursename property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOURSENAME() {
            return coursename;
        }

        /**
         * Sets the value of the coursename property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOURSENAME(String value) {
            this.coursename = value;
        }

        /**
         * Gets the value of the edubenef property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEDUBENEF() {
            return edubenef;
        }

        /**
         * Sets the value of the edubenef property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEDUBENEF(String value) {
            this.edubenef = value;
        }

        /**
         * Gets the value of the edustartdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEDUSTARTDT() {
            return edustartdt;
        }

        /**
         * Sets the value of the edustartdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEDUSTARTDT(XMLGregorianCalendar value) {
            this.edustartdt = value;
        }

        /**
         * Gets the value of the eduenddt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEDUENDDT() {
            return eduenddt;
        }

        /**
         * Sets the value of the eduenddt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEDUENDDT(XMLGregorianCalendar value) {
            this.eduenddt = value;
        }

        /**
         * Gets the value of the rentloc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRENTLOC() {
            return rentloc;
        }

        /**
         * Sets the value of the rentloc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRENTLOC(String value) {
            this.rentloc = value;
        }

        /**
         * Gets the value of the unitno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUNITNO() {
            return unitno;
        }

        /**
         * Sets the value of the unitno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUNITNO(String value) {
            this.unitno = value;
        }

        /**
         * Gets the value of the rentplotno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRENTPLOTNO() {
            return rentplotno;
        }

        /**
         * Sets the value of the rentplotno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRENTPLOTNO(String value) {
            this.rentplotno = value;
        }

        /**
         * Gets the value of the rentbuildname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRENTBUILDNAME() {
            return rentbuildname;
        }

        /**
         * Sets the value of the rentbuildname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRENTBUILDNAME(String value) {
            this.rentbuildname = value;
        }

        /**
         * Gets the value of the projname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROJNAME() {
            return projname;
        }

        /**
         * Sets the value of the projname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROJNAME(String value) {
            this.projname = value;
        }

        /**
         * Gets the value of the rentarea property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRENTAREA() {
            return rentarea;
        }

        /**
         * Sets the value of the rentarea property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRENTAREA(String value) {
            this.rentarea = value;
        }

        /**
         * Gets the value of the rentemirate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRENTEMIRATE() {
            return rentemirate;
        }

        /**
         * Sets the value of the rentemirate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRENTEMIRATE(String value) {
            this.rentemirate = value;
        }

        /**
         * Gets the value of the totarea property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTOTAREA() {
            return totarea;
        }

        /**
         * Sets the value of the totarea property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTOTAREA(String value) {
            this.totarea = value;
        }

        /**
         * Gets the value of the builtuparea property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBUILTUPAREA() {
            return builtuparea;
        }

        /**
         * Sets the value of the builtuparea property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBUILTUPAREA(String value) {
            this.builtuparea = value;
        }

        /**
         * Gets the value of the noofstorey property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOOFSTOREY() {
            return noofstorey;
        }

        /**
         * Sets the value of the noofstorey property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOOFSTOREY(BigDecimal value) {
            this.noofstorey = value;
        }

        /**
         * Gets the value of the rentstdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getRENTSTDT() {
            return rentstdt;
        }

        /**
         * Sets the value of the rentstdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setRENTSTDT(XMLGregorianCalendar value) {
            this.rentstdt = value;
        }

        /**
         * Gets the value of the rentenddt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getRENTENDDT() {
            return rentenddt;
        }

        /**
         * Sets the value of the rentenddt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setRENTENDDT(XMLGregorianCalendar value) {
            this.rentenddt = value;
        }

        /**
         * Gets the value of the eventtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTTYP() {
            return eventtyp;
        }

        /**
         * Sets the value of the eventtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTTYP(String value) {
            this.eventtyp = value;
        }

        /**
         * Gets the value of the eventloc property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTLOC() {
            return eventloc;
        }

        /**
         * Sets the value of the eventloc property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTLOC(String value) {
            this.eventloc = value;
        }

        /**
         * Gets the value of the eventplotno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTPLOTNO() {
            return eventplotno;
        }

        /**
         * Sets the value of the eventplotno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTPLOTNO(String value) {
            this.eventplotno = value;
        }

        /**
         * Gets the value of the eventbuildname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTBUILDNAME() {
            return eventbuildname;
        }

        /**
         * Sets the value of the eventbuildname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTBUILDNAME(String value) {
            this.eventbuildname = value;
        }

        /**
         * Gets the value of the eventarea property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTAREA() {
            return eventarea;
        }

        /**
         * Sets the value of the eventarea property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTAREA(String value) {
            this.eventarea = value;
        }

        /**
         * Gets the value of the eventemirate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTEMIRATE() {
            return eventemirate;
        }

        /**
         * Sets the value of the eventemirate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTEMIRATE(String value) {
            this.eventemirate = value;
        }

        /**
         * Gets the value of the hoteltotarea property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOTELTOTAREA() {
            return hoteltotarea;
        }

        /**
         * Sets the value of the hoteltotarea property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOTELTOTAREA(String value) {
            this.hoteltotarea = value;
        }

        /**
         * Gets the value of the capacity property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCAPACITY() {
            return capacity;
        }

        /**
         * Sets the value of the capacity property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCAPACITY(BigDecimal value) {
            this.capacity = value;
        }

        /**
         * Gets the value of the medicalbenef property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMEDICALBENEF() {
            return medicalbenef;
        }

        /**
         * Sets the value of the medicalbenef property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMEDICALBENEF(String value) {
            this.medicalbenef = value;
        }

        /**
         * Gets the value of the medicalstdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMEDICALSTDT() {
            return medicalstdt;
        }

        /**
         * Sets the value of the medicalstdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMEDICALSTDT(XMLGregorianCalendar value) {
            this.medicalstdt = value;
        }

        /**
         * Gets the value of the medicalenddt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMEDICALENDDT() {
            return medicalenddt;
        }

        /**
         * Sets the value of the medicalenddt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMEDICALENDDT(XMLGregorianCalendar value) {
            this.medicalenddt = value;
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
         * Gets the value of the downamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Sets the value of the downamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Gets the value of the asstfinamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Sets the value of the asstfinamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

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
         * Gets the value of the vendcod property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDCOD() {
            return vendcod;
        }

        /**
         * Sets the value of the vendcod property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDCOD(String value) {
            this.vendcod = value;
        }

        /**
         * Gets the value of the osprinc property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Sets the value of the osprinc property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Gets the value of the osprof property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Sets the value of the osprof property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Gets the value of the vendname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Sets the value of the vendname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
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
     *         &lt;element name="REGEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="DELIVERYDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="VENDORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AGENTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AGENTBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="AGENTSALESNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REQFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="VHCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="MAINTCOST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="INSUAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="PERCENTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="INSUREDBYBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="INSURANCECOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="PREMIUMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="APPRAISERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="APPRAISERVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="APPRAISERDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
     *         &lt;element name="ASSETSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ASSETSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="ASSETCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="YEAROFMANU" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="APPLNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="MAKERCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="SUBMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="YEARMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="COLOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="NOOFCYL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="ENGINENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="CHASSISNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VEHICLECOND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="REGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
     *         &lt;element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
     *         &lt;element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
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
        "regemirate",
        "regno",
        "regdt",
        "deliverydt",
        "vendorcd",
        "agentname",
        "agentbrn",
        "agentsalesname",
        "ccy",
        "reqfinamt",
        "downamt",
        "vhcval",
        "maintcost",
        "insuamt",
        "asstfinamt",
        "percentamt",
        "insuredbybank",
        "insurancecomp",
        "premiumamt",
        "appraisername",
        "appraiserval",
        "appraiserdt",
        "assetseqno",
        "assetstat",
        "assettyp",
        "assetcat",
        "desc",
        "yearofmanu",
        "applno",
        "makercd",
        "submodel",
        "yearmodel",
        "_class",
        "color",
        "noofcyl",
        "engineno",
        "chassisno",
        "vehiclecond",
        "regtyp",
        "regname",
        "vendname",
        "osprinc",
        "osprof"
    })
    public static class VhcDtls {

        @XmlElement(name = "REGEMIRATE")
        protected String regemirate;
        @XmlElement(name = "REGNO")
        protected String regno;
        @XmlElement(name = "REGDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar regdt;
        @XmlElement(name = "DELIVERYDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar deliverydt;
        @XmlElement(name = "VENDORCD")
        protected String vendorcd;
        @XmlElement(name = "AGENTNAME")
        protected String agentname;
        @XmlElement(name = "AGENTBRN")
        protected String agentbrn;
        @XmlElement(name = "AGENTSALESNAME")
        protected String agentsalesname;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "REQFINAMT")
        protected BigDecimal reqfinamt;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "VHCVAL")
        protected BigDecimal vhcval;
        @XmlElement(name = "MAINTCOST")
        protected BigDecimal maintcost;
        @XmlElement(name = "INSUAMT")
        protected BigDecimal insuamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "PERCENTAMT")
        protected BigDecimal percentamt;
        @XmlElement(name = "INSUREDBYBANK")
        protected String insuredbybank;
        @XmlElement(name = "INSURANCECOMP")
        protected String insurancecomp;
        @XmlElement(name = "PREMIUMAMT")
        protected BigDecimal premiumamt;
        @XmlElement(name = "APPRAISERNAME")
        protected String appraisername;
        @XmlElement(name = "APPRAISERVAL")
        protected BigDecimal appraiserval;
        @XmlElement(name = "APPRAISERDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar appraiserdt;
        @XmlElement(name = "ASSETSEQNO")
        protected BigDecimal assetseqno;
        @XmlElement(name = "ASSETSTAT")
        protected String assetstat;
        @XmlElement(name = "ASSETTYP")
        protected String assettyp;
        @XmlElement(name = "ASSETCAT")
        protected String assetcat;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "YEAROFMANU")
        protected String yearofmanu;
        @XmlElement(name = "APPLNO")
        protected String applno;
        @XmlElement(name = "MAKERCD")
        protected String makercd;
        @XmlElement(name = "SUBMODEL")
        protected String submodel;
        @XmlElement(name = "YEARMODEL")
        protected String yearmodel;
        @XmlElement(name = "CLASS")
        protected String _class;
        @XmlElement(name = "COLOR")
        protected String color;
        @XmlElement(name = "NOOFCYL")
        protected BigDecimal noofcyl;
        @XmlElement(name = "ENGINENO")
        protected String engineno;
        @XmlElement(name = "CHASSISNO")
        protected String chassisno;
        @XmlElement(name = "VEHICLECOND")
        protected String vehiclecond;
        @XmlElement(name = "REGTYP")
        protected String regtyp;
        @XmlElement(name = "REGNAME")
        protected String regname;
        @XmlElement(name = "VENDNAME")
        protected String vendname;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;

        /**
         * Gets the value of the regemirate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGEMIRATE() {
            return regemirate;
        }

        /**
         * Sets the value of the regemirate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGEMIRATE(String value) {
            this.regemirate = value;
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
         * Gets the value of the regdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getREGDT() {
            return regdt;
        }

        /**
         * Sets the value of the regdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setREGDT(XMLGregorianCalendar value) {
            this.regdt = value;
        }

        /**
         * Gets the value of the deliverydt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDELIVERYDT() {
            return deliverydt;
        }

        /**
         * Sets the value of the deliverydt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDELIVERYDT(XMLGregorianCalendar value) {
            this.deliverydt = value;
        }

        /**
         * Gets the value of the vendorcd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDORCD() {
            return vendorcd;
        }

        /**
         * Sets the value of the vendorcd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDORCD(String value) {
            this.vendorcd = value;
        }

        /**
         * Gets the value of the agentname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAGENTNAME() {
            return agentname;
        }

        /**
         * Sets the value of the agentname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAGENTNAME(String value) {
            this.agentname = value;
        }

        /**
         * Gets the value of the agentbrn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAGENTBRN() {
            return agentbrn;
        }

        /**
         * Sets the value of the agentbrn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAGENTBRN(String value) {
            this.agentbrn = value;
        }

        /**
         * Gets the value of the agentsalesname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAGENTSALESNAME() {
            return agentsalesname;
        }

        /**
         * Sets the value of the agentsalesname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAGENTSALESNAME(String value) {
            this.agentsalesname = value;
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
         * Gets the value of the reqfinamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREQFINAMT() {
            return reqfinamt;
        }

        /**
         * Sets the value of the reqfinamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREQFINAMT(BigDecimal value) {
            this.reqfinamt = value;
        }

        /**
         * Gets the value of the downamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Sets the value of the downamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Gets the value of the vhcval property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getVHCVAL() {
            return vhcval;
        }

        /**
         * Sets the value of the vhcval property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setVHCVAL(BigDecimal value) {
            this.vhcval = value;
        }

        /**
         * Gets the value of the maintcost property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAINTCOST() {
            return maintcost;
        }

        /**
         * Sets the value of the maintcost property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAINTCOST(BigDecimal value) {
            this.maintcost = value;
        }

        /**
         * Gets the value of the insuamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSUAMT() {
            return insuamt;
        }

        /**
         * Sets the value of the insuamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSUAMT(BigDecimal value) {
            this.insuamt = value;
        }

        /**
         * Gets the value of the asstfinamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Sets the value of the asstfinamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

        /**
         * Gets the value of the percentamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPERCENTAMT() {
            return percentamt;
        }

        /**
         * Sets the value of the percentamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPERCENTAMT(BigDecimal value) {
            this.percentamt = value;
        }

        /**
         * Gets the value of the insuredbybank property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUREDBYBANK() {
            return insuredbybank;
        }

        /**
         * Sets the value of the insuredbybank property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUREDBYBANK(String value) {
            this.insuredbybank = value;
        }

        /**
         * Gets the value of the insurancecomp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSURANCECOMP() {
            return insurancecomp;
        }

        /**
         * Sets the value of the insurancecomp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSURANCECOMP(String value) {
            this.insurancecomp = value;
        }

        /**
         * Gets the value of the premiumamt property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPREMIUMAMT() {
            return premiumamt;
        }

        /**
         * Sets the value of the premiumamt property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPREMIUMAMT(BigDecimal value) {
            this.premiumamt = value;
        }

        /**
         * Gets the value of the appraisername property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPRAISERNAME() {
            return appraisername;
        }

        /**
         * Sets the value of the appraisername property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPRAISERNAME(String value) {
            this.appraisername = value;
        }

        /**
         * Gets the value of the appraiserval property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAPPRAISERVAL() {
            return appraiserval;
        }

        /**
         * Sets the value of the appraiserval property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAPPRAISERVAL(BigDecimal value) {
            this.appraiserval = value;
        }

        /**
         * Gets the value of the appraiserdt property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getAPPRAISERDT() {
            return appraiserdt;
        }

        /**
         * Sets the value of the appraiserdt property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setAPPRAISERDT(XMLGregorianCalendar value) {
            this.appraiserdt = value;
        }

        /**
         * Gets the value of the assetseqno property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSETSEQNO() {
            return assetseqno;
        }

        /**
         * Sets the value of the assetseqno property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSETSEQNO(BigDecimal value) {
            this.assetseqno = value;
        }

        /**
         * Gets the value of the assetstat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSTAT() {
            return assetstat;
        }

        /**
         * Sets the value of the assetstat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSTAT(String value) {
            this.assetstat = value;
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
         * Gets the value of the assetcat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETCAT() {
            return assetcat;
        }

        /**
         * Sets the value of the assetcat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETCAT(String value) {
            this.assetcat = value;
        }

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
         * Gets the value of the yearofmanu property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getYEAROFMANU() {
            return yearofmanu;
        }

        /**
         * Sets the value of the yearofmanu property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setYEAROFMANU(String value) {
            this.yearofmanu = value;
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
         * Gets the value of the makercd property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAKERCD() {
            return makercd;
        }

        /**
         * Sets the value of the makercd property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAKERCD(String value) {
            this.makercd = value;
        }

        /**
         * Gets the value of the submodel property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSUBMODEL() {
            return submodel;
        }

        /**
         * Sets the value of the submodel property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSUBMODEL(String value) {
            this.submodel = value;
        }

        /**
         * Gets the value of the yearmodel property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getYEARMODEL() {
            return yearmodel;
        }

        /**
         * Sets the value of the yearmodel property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setYEARMODEL(String value) {
            this.yearmodel = value;
        }

        /**
         * Gets the value of the class property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLASS() {
            return _class;
        }

        /**
         * Sets the value of the class property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLASS(String value) {
            this._class = value;
        }

        /**
         * Gets the value of the color property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOLOR() {
            return color;
        }

        /**
         * Sets the value of the color property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOLOR(String value) {
            this.color = value;
        }

        /**
         * Gets the value of the noofcyl property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOOFCYL() {
            return noofcyl;
        }

        /**
         * Sets the value of the noofcyl property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOOFCYL(BigDecimal value) {
            this.noofcyl = value;
        }

        /**
         * Gets the value of the engineno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENGINENO() {
            return engineno;
        }

        /**
         * Sets the value of the engineno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENGINENO(String value) {
            this.engineno = value;
        }

        /**
         * Gets the value of the chassisno property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHASSISNO() {
            return chassisno;
        }

        /**
         * Sets the value of the chassisno property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHASSISNO(String value) {
            this.chassisno = value;
        }

        /**
         * Gets the value of the vehiclecond property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVEHICLECOND() {
            return vehiclecond;
        }

        /**
         * Sets the value of the vehiclecond property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVEHICLECOND(String value) {
            this.vehiclecond = value;
        }

        /**
         * Gets the value of the regtyp property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGTYP() {
            return regtyp;
        }

        /**
         * Sets the value of the regtyp property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGTYP(String value) {
            this.regtyp = value;
        }

        /**
         * Gets the value of the regname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGNAME() {
            return regname;
        }

        /**
         * Sets the value of the regname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGNAME(String value) {
            this.regname = value;
        }

        /**
         * Gets the value of the vendname property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Sets the value of the vendname property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
        }

        /**
         * Gets the value of the osprinc property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Sets the value of the osprinc property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Gets the value of the osprof property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Sets the value of the osprof property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

    }

}
