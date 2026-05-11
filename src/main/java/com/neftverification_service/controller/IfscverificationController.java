package com.neftverification_service.controller;


import com.neftverification_service.dto.Ifsc_MasterDTO;
import com.neftverification_service.exception.IsfcverficationFailedException;
import com.neftverification_service.service.IfscverficationServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/")
public class IfscverificationController {

    @Autowired
    IfscverficationServiceImpl ifscverficationServiceImpl;

    @GetMapping("/validateifsc/{ifscCode}")
    public ResponseEntity<Ifsc_MasterDTO> validateIfsc(@PathVariable String ifscCode) throws    IsfcverficationFailedException {

            Ifsc_MasterDTO response = ifscverficationServiceImpl.getBankDetailsByIfsc(ifscCode);
            return ResponseEntity.ok(response);
        }


}

