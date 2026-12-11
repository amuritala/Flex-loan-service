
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
 *                   &lt;element name="Save-AdhocChg-Res-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveCLPKAdhocResponse" maxOccurs="unbounded" minOccurs="0"/&gt;
 *                   &lt;element name="CL-Save-AdhocChg-Req-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveCLAdhoc" maxOccurs="unbounded" minOccurs="0"/&gt;
 *                   &lt;element name="CL-Save-AdhocChg-Req" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveCLAdhoc" maxOccurs="unbounded" minOccurs="0"/&gt;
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
@XmlRootElement(name = "SAVECLADHOC_IOPK_RES")
public class SAVECLADHOCIOPKRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected SAVECLADHOCIOPKRES.FCUBSBODY fcubsbody;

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
     *     {@link SAVECLADHOCIOPKRES.FCUBSBODY }
     *     
     */
    public SAVECLADHOCIOPKRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Sets the value of the fcubsbody property.
     * 
     * @param value
     *     allowed object is
     *     {@link SAVECLADHOCIOPKRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(SAVECLADHOCIOPKRES.FCUBSBODY value) {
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
     *         &lt;element name="Save-AdhocChg-Res-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveCLPKAdhocResponse" maxOccurs="unbounded" minOccurs="0"/&gt;
     *         &lt;element name="CL-Save-AdhocChg-Req-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveCLAdhoc" maxOccurs="unbounded" minOccurs="0"/&gt;
     *         &lt;element name="CL-Save-AdhocChg-Req" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveCLAdhoc" maxOccurs="unbounded" minOccurs="0"/&gt;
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
        "saveAdhocChgResPK",
        "clSaveAdhocChgReqFULL",
        "clSaveAdhocChgReq",
        "fcubswarningresp",
        "fcubserrorresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "Save-AdhocChg-Res-PK")
        protected List<SaveCLPKAdhocResponse> saveAdhocChgResPK;
        @XmlElement(name = "CL-Save-AdhocChg-Req-FULL")
        protected List<SaveCLAdhoc> clSaveAdhocChgReqFULL;
        @XmlElement(name = "CL-Save-AdhocChg-Req")
        protected List<SaveCLAdhoc> clSaveAdhocChgReq;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;

        /**
         * Gets the value of the saveAdhocChgResPK property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the saveAdhocChgResPK property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getSaveAdhocChgResPK().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveCLPKAdhocResponse }
         * 
         * 
         */
        public List<SaveCLPKAdhocResponse> getSaveAdhocChgResPK() {
            if (saveAdhocChgResPK == null) {
                saveAdhocChgResPK = new ArrayList<SaveCLPKAdhocResponse>();
            }
            return this.saveAdhocChgResPK;
        }

        /**
         * Gets the value of the clSaveAdhocChgReqFULL property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the clSaveAdhocChgReqFULL property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLSaveAdhocChgReqFULL().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveCLAdhoc }
         * 
         * 
         */
        public List<SaveCLAdhoc> getCLSaveAdhocChgReqFULL() {
            if (clSaveAdhocChgReqFULL == null) {
                clSaveAdhocChgReqFULL = new ArrayList<SaveCLAdhoc>();
            }
            return this.clSaveAdhocChgReqFULL;
        }

        /**
         * Gets the value of the clSaveAdhocChgReq property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a <CODE>set</CODE> method for the clSaveAdhocChgReq property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLSaveAdhocChgReq().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveCLAdhoc }
         * 
         * 
         */
        public List<SaveCLAdhoc> getCLSaveAdhocChgReq() {
            if (clSaveAdhocChgReq == null) {
                clSaveAdhocChgReq = new ArrayList<SaveCLAdhoc>();
            }
            return this.clSaveAdhocChgReq;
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
