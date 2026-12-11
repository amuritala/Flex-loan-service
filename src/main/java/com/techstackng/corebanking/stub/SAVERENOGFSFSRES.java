
package com.techstackng.corebanking.stub;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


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
 *         &lt;element name="FCUBS_HEADER" type="{http://fcubs.ofss.com/service/FCUBSCLService}FCUBS_HEADERType"/&gt;
 *         &lt;element name="FCUBS_BODY"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="RENOG-RES-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogFSResponse" maxOccurs="unbounded" minOccurs="0"/&gt;
 *                   &lt;element name="CL-RENOG-REQ-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogFS" maxOccurs="unbounded" minOccurs="0"/&gt;
 *                   &lt;element name="CL-RENOG-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogIO" maxOccurs="unbounded" minOccurs="0"/&gt;
 *                   &lt;element name="CL-RENOG-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogPK" maxOccurs="unbounded" minOccurs="0"/&gt;
 *                   &lt;element name="FCUBS_WARNING_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}WARNINGType" maxOccurs="unbounded" minOccurs="0"/&gt;
 *                   &lt;element name="FCUBS_ERROR_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}ERRORType" maxOccurs="unbounded" minOccurs="0"/&gt;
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
    "fcubsheader",
    "fcubsbody"
})
@XmlRootElement(name = "SAVERENOG_FSFS_RES")
public class SAVERENOGFSFSRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected SAVERENOGFSFSRES.FCUBSBODY fcubsbody;

    /**
     * Gets the value of the fcubsheader property.
     * 
     * @return
     *     possible object is
     *     {@link FCUBSHEADERType }
     *     
     */
    public FCUBSHEADERType getFCUBSHEADER() {
        return fcubsheader;
    }

    /**
     * Sets the value of the fcubsheader property.
     * 
     * @param value
     *     allowed object is
     *     {@link FCUBSHEADERType }
     *     
     */
    public void setFCUBSHEADER(FCUBSHEADERType value) {
        this.fcubsheader = value;
    }

    /**
     * Gets the value of the fcubsbody property.
     * 
     * @return
     *     possible object is
     *     {@link SAVERENOGFSFSRES.FCUBSBODY }
     *     
     */
    public SAVERENOGFSFSRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Sets the value of the fcubsbody property.
     * 
     * @param value
     *     allowed object is
     *     {@link SAVERENOGFSFSRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(SAVERENOGFSFSRES.FCUBSBODY value) {
        this.fcubsbody = value;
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
     *         &lt;element name="RENOG-RES-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogFSResponse" maxOccurs="unbounded" minOccurs="0"/&gt;
     *         &lt;element name="CL-RENOG-REQ-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogFS" maxOccurs="unbounded" minOccurs="0"/&gt;
     *         &lt;element name="CL-RENOG-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogIO" maxOccurs="unbounded" minOccurs="0"/&gt;
     *         &lt;element name="CL-RENOG-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogPK" maxOccurs="unbounded" minOccurs="0"/&gt;
     *         &lt;element name="FCUBS_WARNING_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}WARNINGType" maxOccurs="unbounded" minOccurs="0"/&gt;
     *         &lt;element name="FCUBS_ERROR_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}ERRORType" maxOccurs="unbounded" minOccurs="0"/&gt;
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
        "renogresfull",
        "clrenogreqfull",
        "clrenogreqio",
        "clrenogreqpk",
        "fcubswarningresp",
        "fcubserrorresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "RENOG-RES-FULL")
        protected List<SaveRenogFSResponse> renogresfull;
        @XmlElement(name = "CL-RENOG-REQ-FULL")
        protected List<SaveRenogFS> clrenogreqfull;
        @XmlElement(name = "CL-RENOG-REQ-IO")
        protected List<SaveRenogIO> clrenogreqio;
        @XmlElement(name = "CL-RENOG-REQ-PK")
        protected List<SaveRenogPK> clrenogreqpk;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;

        /**
         * Gets the value of the renogresfull property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the renogresfull property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getRENOGRESFULL().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFSResponse }
         * 
         * 
         */
        public List<SaveRenogFSResponse> getRENOGRESFULL() {
            if (renogresfull == null) {
                renogresfull = new ArrayList<SaveRenogFSResponse>();
            }
            return this.renogresfull;
        }

        /**
         * Gets the value of the clrenogreqfull property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the clrenogreqfull property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLRENOGREQFULL().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFS }
         * 
         * 
         */
        public List<SaveRenogFS> getCLRENOGREQFULL() {
            if (clrenogreqfull == null) {
                clrenogreqfull = new ArrayList<SaveRenogFS>();
            }
            return this.clrenogreqfull;
        }

        /**
         * Gets the value of the clrenogreqio property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the clrenogreqio property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLRENOGREQIO().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogIO }
         * 
         * 
         */
        public List<SaveRenogIO> getCLRENOGREQIO() {
            if (clrenogreqio == null) {
                clrenogreqio = new ArrayList<SaveRenogIO>();
            }
            return this.clrenogreqio;
        }

        /**
         * Gets the value of the clrenogreqpk property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the clrenogreqpk property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLRENOGREQPK().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogPK }
         * 
         * 
         */
        public List<SaveRenogPK> getCLRENOGREQPK() {
            if (clrenogreqpk == null) {
                clrenogreqpk = new ArrayList<SaveRenogPK>();
            }
            return this.clrenogreqpk;
        }

        /**
         * Gets the value of the fcubswarningresp property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the fcubswarningresp property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFCUBSWARNINGRESP().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link WARNINGType }
         * 
         * 
         */
        public List<WARNINGType> getFCUBSWARNINGRESP() {
            if (fcubswarningresp == null) {
                fcubswarningresp = new ArrayList<WARNINGType>();
            }
            return this.fcubswarningresp;
        }

        /**
         * Gets the value of the fcubserrorresp property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the fcubserrorresp property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFCUBSERRORRESP().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ERRORType }
         * 
         * 
         */
        public List<ERRORType> getFCUBSERRORRESP() {
            if (fcubserrorresp == null) {
                fcubserrorresp = new ArrayList<ERRORType>();
            }
            return this.fcubserrorresp;
        }

    }

}
