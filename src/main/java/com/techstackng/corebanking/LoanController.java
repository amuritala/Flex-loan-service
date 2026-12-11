package com.techstackng.corebanking;


import com.techstackng.corebanking.dto.LoanQueryRequest;
import com.techstackng.corebanking.dto.LoanRequest;
import com.techstackng.corebanking.service.LoanService;
import com.techstackng.corebanking.stub.CREATEACCOUNTFSFSRES;
import com.techstackng.corebanking.stub.MODIFYACCOUNTFSFSRES;
import com.techstackng.corebanking.stub.QUERYACCOUNTIOFSRES;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoanController {

    @Autowired
    private LoanService loanservice ;

    @PostMapping("/api/v1/bookloan")
    public CREATEACCOUNTFSFSRES BookLoan (@Valid @RequestBody LoanRequest request) {
        CREATEACCOUNTFSFSRES responseMsg =  loanservice.bookloan(request);
        return responseMsg;

    }

    @PostMapping("/api/v1/queryLoan")
    public QUERYACCOUNTIOFSRES queryLoan (@Valid @RequestBody LoanQueryRequest request) {
        QUERYACCOUNTIOFSRES responseMsg =  loanservice.querycontractiofsreq(request);
        return responseMsg;

    }

    @PostMapping("/api/v1/modifyLoan")
    public MODIFYACCOUNTFSFSRES queryLoan (@Valid @RequestBody LoanRequest request) {
        MODIFYACCOUNTFSFSRES responseMsg =  loanservice.modifyLoan(request);
        return responseMsg;

    }


}
