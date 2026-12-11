
package com.techstackng.corebanking.stub;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CLDPINSM-Query-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CLDPINSM-Query-IO-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ACTIVATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *         &lt;element name="ACCOUNT_NUM" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="INSTR_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CLDPINSM-Query-IO-Type", propOrder = {
    "activationdate",
    "accountnum",
    "instrrefno"
})
public class CLDPINSMQueryIOType {

    @XmlElement(name = "ACTIVATION_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar activationdate;
    @XmlElement(name = "ACCOUNT_NUM", required = true)
    protected String accountnum;
    @XmlElement(name = "INSTR_REF_NO")
    protected String instrrefno;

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

}
