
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
 *                   &lt;element name="ROLLOVER-RES-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRolloverFSResponse" maxOccurs="unbounded" minOccurs="0"/&gt;
 *                   &lt;element name="CL-ROLLOVER-REQ-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRolloverFS" maxOccurs="unbounded" minOccurs="0"/&gt;
 *                   &lt;element name="CL-ROLLOVER-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRolloverIO" maxOccurs="unbounded" minOccurs="0"/&gt;
 *                   &lt;element name="CL-ROLLOVER-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRolloverPK" maxOccurs="unbounded" minOccurs="0"/&gt;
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
@XmlRootElement(name = "SAVEROLLOVER_FSFS_RES")
public class SAVEROLLOVERFSFSRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected SAVEROLLOVERFSFSRES.FCUBSBODY fcubsbody;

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
     *     {@link SAVEROLLOVERFSFSRES.FCUBSBODY }
     *     
     */
    public SAVEROLLOVERFSFSRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Sets the value of the fcubsbody property.
     * 
     * @param value
     *     allowed object is
     *     {@link SAVEROLLOVERFSFSRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(SAVEROLLOVERFSFSRES.FCUBSBODY value) {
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
     *         &lt;element name="ROLLOVER-RES-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRolloverFSResponse" maxOccurs="unbounded" minOccurs="0"/&gt;
     *         &lt;element name="CL-ROLLOVER-REQ-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRolloverFS" maxOccurs="unbounded" minOccurs="0"/&gt;
     *         &lt;element name="CL-ROLLOVER-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRolloverIO" maxOccurs="unbounded" minOccurs="0"/&gt;
     *         &lt;element name="CL-ROLLOVER-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRolloverPK" maxOccurs="unbounded" minOccurs="0"/&gt;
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
        "rolloverresfull",
        "clrolloverreqfull",
        "clrolloverreqio",
        "clrolloverreqpk",
        "fcubswarningresp",
        "fcubserrorresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "ROLLOVER-RES-FULL")
        protected List<SaveRolloverFSResponse> rolloverresfull;
        @XmlElement(name = "CL-ROLLOVER-REQ-FULL")
        protected List<SaveRolloverFS> clrolloverreqfull;
        @XmlElement(name = "CL-ROLLOVER-REQ-IO")
        protected List<SaveRolloverIO> clrolloverreqio;
        @XmlElement(name = "CL-ROLLOVER-REQ-PK")
        protected List<SaveRolloverPK> clrolloverreqpk;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;

        /**
         * Gets the value of the rolloverresfull property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the rolloverresfull property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getROLLOVERRESFULL().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRolloverFSResponse }
         * 
         * 
         */
        public List<SaveRolloverFSResponse> getROLLOVERRESFULL() {
            if (rolloverresfull == null) {
                rolloverresfull = new ArrayList<SaveRolloverFSResponse>();
            }
            return this.rolloverresfull;
        }

        /**
         * Gets the value of the clrolloverreqfull property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the clrolloverreqfull property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLROLLOVERREQFULL().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRolloverFS }
         * 
         * 
         */
        public List<SaveRolloverFS> getCLROLLOVERREQFULL() {
            if (clrolloverreqfull == null) {
                clrolloverreqfull = new ArrayList<SaveRolloverFS>();
            }
            return this.clrolloverreqfull;
        }

        /**
         * Gets the value of the clrolloverreqio property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the clrolloverreqio property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLROLLOVERREQIO().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRolloverIO }
         * 
         * 
         */
        public List<SaveRolloverIO> getCLROLLOVERREQIO() {
            if (clrolloverreqio == null) {
                clrolloverreqio = new ArrayList<SaveRolloverIO>();
            }
            return this.clrolloverreqio;
        }

        /**
         * Gets the value of the clrolloverreqpk property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the clrolloverreqpk property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLROLLOVERREQPK().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRolloverPK }
         * 
         * 
         */
        public List<SaveRolloverPK> getCLROLLOVERREQPK() {
            if (clrolloverreqpk == null) {
                clrolloverreqpk = new ArrayList<SaveRolloverPK>();
            }
            return this.clrolloverreqpk;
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
