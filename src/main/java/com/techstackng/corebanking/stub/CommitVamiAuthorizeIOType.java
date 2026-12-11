
package com.techstackng.corebanking.stub;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CommitVami-Authorize-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CommitVami-Authorize-IO-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ACCNOVAMD" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="BRNVAMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CommitVami-Authorize-IO-Type", propOrder = {
    "accnovamd",
    "brnvamd"
})
public class CommitVamiAuthorizeIOType {

    @XmlElement(name = "ACCNOVAMD", required = true)
    protected String accnovamd;
    @XmlElement(name = "BRNVAMD")
    protected String brnvamd;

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

}
