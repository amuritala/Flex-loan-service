
package com.techstackng.corebanking.stub;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Splitrollover-Authorize-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Splitrollover-Authorize-IO-Type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="SPLIT_TXN_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Splitrollover-Authorize-IO-Type", propOrder = {
    "splittxnrefno"
})
public class SplitrolloverAuthorizeIOType {

    @XmlElement(name = "SPLIT_TXN_REF_NO")
    protected String splittxnrefno;

    /**
     * Gets the value of the splittxnrefno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSPLITTXNREFNO() {
        return splittxnrefno;
    }

    /**
     * Sets the value of the splittxnrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSPLITTXNREFNO(String value) {
        this.splittxnrefno = value;
    }

}
