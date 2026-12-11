package com.techstackng.corebanking.service;


import com.techstackng.corebanking.dto.LoanQueryRequest;
import com.techstackng.corebanking.dto.LoanRequest;
import com.techstackng.corebanking.stub.*;
import com.techstackng.corebanking.util.DataConverterXmlGre;
import com.techstackng.corebanking.util.FlexcubeDateUtil;
import com.techstackng.corebanking.util.RequestUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

import javax.xml.datatype.XMLGregorianCalendar;

@Service
public class LoanService {

    @Autowired
    private Jaxb2Marshaller marshaller;

    @Autowired
    private RequestUtil requestUtil;

    @Value("${fcubs.loanServiceUrl}")
    private  String LOAN_SERVICE_URL;

    private WebServiceTemplate template;


    public CREATEACCOUNTFSFSRES bookloan(LoanRequest request) {

        XMLGregorianCalendar valdt ;
        XMLGregorianCalendar matdt;


        CREATEACCOUNTFSFSREQ fcubsMainHeader = new CREATEACCOUNTFSFSREQ();
        FCUBSHEADERType fcubsHeader = requestUtil.createHeader();
        fcubsHeader.setOPERATION("CreateAccount");
        fcubsHeader.setBRANCH(request.getBrn());
        fcubsMainHeader.setFCUBSHEADER(fcubsHeader);

        AccountFullType acccountFullType = new AccountFullType();

        if (request.getValdt() != null ) {

            try {
                valdt = DataConverterXmlGre.convertToXmlCalendar(request.getValdt());
                acccountFullType.setVALDT(valdt);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (request.getMatdt() != null ) {

            try {
                matdt = DataConverterXmlGre.convertToXmlCalendar(request.getMatdt());
                acccountFullType.setMATDT(matdt);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

//acccountFullType.setACCNO(request.getAccno());
        acccountFullType.setBRN(request.getBrn());
        acccountFullType.setPROD(request.getProd());
        acccountFullType.setCUSTID(request.getCustid());
        acccountFullType.setCCY(request.getCcy());
        acccountFullType.setAMTFINANCED(request.getAmtfinanced());
        acccountFullType.setMATTYP("F");
        acccountFullType.setCOMMITTYP("N");
        acccountFullType.setAUTOMANROLL("M");
        acccountFullType.setSCHBASIS("P");
        acccountFullType.setINTERINIT("N");
        acccountFullType.setAUTOMANROLL("M");
        acccountFullType.setFREQUNIT("B");
        acccountFullType.setDRPAYMODE("ACC");
        acccountFullType.setCRPAYMODE("ACC");
        acccountFullType.setCRACCBRN(request.getBrn());
        acccountFullType.setDRACCBRN(request.getBrn());
        acccountFullType.setLOANTYPE("L");
        acccountFullType.setAMTDSBR(request.getAmtdsbr());
        acccountFullType.setSTOPDSBR("N");
        acccountFullType.setUSEGUARANTOR("N");
        acccountFullType.setPROJECTACCOUNT("N");
        acccountFullType.setAMOUNTBLOCKFLAG("N");
        acccountFullType.setRATECHANGEACTION("E");
        acccountFullType.setCRACCBRN(request.getBrn());
        acccountFullType.setDRACCBRN(request.getBrn());
        acccountFullType.setUSERREFNO(request.getUserrefno());
        acccountFullType.setCRPRODAC(request.getCrprodac());
        acccountFullType.setDRPRODAC(request.getDrprodac());

        CREATEACCOUNTFSFSREQ.FCUBSBODY flexbosy = new CREATEACCOUNTFSFSREQ.FCUBSBODY();
        flexbosy.setAccountMasterFull(acccountFullType);
        fcubsMainHeader.setFCUBSBODY(flexbosy);
        template = new WebServiceTemplate(marshaller);
        CREATEACCOUNTFSFSRES response = (CREATEACCOUNTFSFSRES) template.marshalSendAndReceive(LOAN_SERVICE_URL,fcubsMainHeader);
        return response ;


    }

    public QUERYACCOUNTIOFSRES querycontractiofsreq(LoanQueryRequest request) {


        QUERYACCOUNTIOFSREQ fcubsMainHeader = new QUERYACCOUNTIOFSREQ();
        FCUBSHEADERType fcubsHeader = requestUtil.createHeader();
        fcubsHeader.setOPERATION("QueryAccount");
        fcubsHeader.setBRANCH(request.getBrn());

        fcubsMainHeader.setFCUBSHEADER(fcubsHeader);

        AccountQueryIOType accountQuery = new AccountQueryIOType();
        accountQuery.setACCNO(request.getAccno());
        accountQuery.setBRN(request.getBrn());
        accountQuery.setUSERREFNO(request.getUserrefno());


        QUERYACCOUNTIOFSREQ.FCUBSBODY flexbosy = new QUERYACCOUNTIOFSREQ.FCUBSBODY();
        flexbosy.setAccountMasterIO(accountQuery);
        fcubsMainHeader.setFCUBSBODY(flexbosy);
        template = new WebServiceTemplate(marshaller);
        QUERYACCOUNTIOFSRES response = (QUERYACCOUNTIOFSRES) template.marshalSendAndReceive(LOAN_SERVICE_URL,fcubsMainHeader);
        return response ;



    }

    public MODIFYACCOUNTFSFSRES modifyLoan(LoanRequest request) {

        MODIFYACCOUNTFSFSREQ fcubsMainHeader = new MODIFYACCOUNTFSFSREQ();
        FCUBSHEADERType fcubsHeader = requestUtil.createHeader();
        fcubsHeader.setOPERATION("QueryAccount");
        fcubsHeader.setBRANCH(request.getBrn());
        fcubsMainHeader.setFCUBSHEADER(fcubsHeader);

        AccountFullType acccountFullType = new AccountFullType();

        acccountFullType.setBRN(request.getBrn());
        acccountFullType.setPROD(request.getProd());
        acccountFullType.setCUSTID(request.getCustid());
        acccountFullType.setCCY(request.getCcy());
        acccountFullType.setAMTFINANCED(request.getAmtfinanced());
        acccountFullType.setMATTYP("F");
        acccountFullType.setCOMMITTYP("N");
        acccountFullType.setAUTOMANROLL("M");
        acccountFullType.setSCHBASIS("P");
        acccountFullType.setINTERINIT("N");
        acccountFullType.setAUTOMANROLL("M");
        acccountFullType.setFREQUNIT("B");
        acccountFullType.setDRPAYMODE("ACC");
        acccountFullType.setCRPAYMODE("ACC");
        acccountFullType.setCRACCBRN(request.getBrn());
        acccountFullType.setDRACCBRN(request.getBrn());
        acccountFullType.setLOANTYPE("L");
        acccountFullType.setAMTDSBR(request.getAmtdsbr());
        acccountFullType.setSTOPDSBR("N");
        acccountFullType.setUSEGUARANTOR("N");
        acccountFullType.setPROJECTACCOUNT("N");
        acccountFullType.setAMOUNTBLOCKFLAG("N");
        acccountFullType.setRATECHANGEACTION("E");
        acccountFullType.setCRACCBRN(request.getBrn());
        acccountFullType.setDRACCBRN(request.getBrn());
        acccountFullType.setUSERREFNO(request.getUserrefno());
        acccountFullType.setCRPRODAC(request.getCrprodac());
        acccountFullType.setDRPRODAC(request.getDrprodac());
        MODIFYACCOUNTFSFSREQ.FCUBSBODY flexbosy = new MODIFYACCOUNTFSFSREQ.FCUBSBODY();
        flexbosy.setAccountMasterFull(acccountFullType);
        fcubsMainHeader.setFCUBSBODY(flexbosy);
        template = new WebServiceTemplate(marshaller);
        MODIFYACCOUNTFSFSRES response = (MODIFYACCOUNTFSFSRES) template.marshalSendAndReceive(LOAN_SERVICE_URL,fcubsMainHeader);
        return response ;



    }

}
