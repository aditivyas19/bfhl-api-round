package com.aditivyas.bfhl.service;

import com.aditivyas.bfhl.dto.BfhlRequest;
import com.aditivyas.bfhl.dto.BfhlResponse;

public interface BfhlService {

    BfhlResponse processData(BfhlRequest request);
}
