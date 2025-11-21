package com.samar.makeup.service;

import com.samar.makeup.dto.APIResponseDto;
import com.samar.makeup.dto.MakeupDto;

public interface MakeupService {
    APIResponseDto getMakeupById(Long idMakeup);
}

