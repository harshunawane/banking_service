package com.neftverification_service.service;

import com.neftverification_service.dto.Ifsc_MasterDTO;
import com.neftverification_service.entity.Ifsc_Master;
import com.neftverification_service.exception.IsfcverficationFailedException;
import com.neftverification_service.repository.IfscVerficationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class IfscverficationServiceImpl {

    private static final Logger logger = LoggerFactory.getLogger(IfscverficationServiceImpl.class);

    @Autowired
    IfscVerficationRepository ifscVerficationRepository;


    public Ifsc_MasterDTO getBankDetailsByIfsc(String ifscCode)
            throws IsfcverficationFailedException {

        logger.info("Searching for IFSC Code: {}", ifscCode);

        Optional<Ifsc_Master> ii =
                ifscVerficationRepository.findById(ifscCode);

        if (ii.isEmpty()) {
            logger.error("IFSC Code not found: {}", ifscCode);

            throw new IsfcverficationFailedException(
                    "Invalid IFSC code");
        }

        Ifsc_Master ifsc = ii.get();

        logger.info("Found IFSC record: Code={}", ifscCode);

        Ifsc_MasterDTO ifscDto = new Ifsc_MasterDTO();

        ifscDto.setIfscCode(ifsc.getIfscCode());
        ifscDto.setBankName(ifsc.getBankName());
        ifscDto.setBranchName(ifsc.getBranchName());
        ifscDto.setStatus("VALID");
        return ifscDto;
    }
}