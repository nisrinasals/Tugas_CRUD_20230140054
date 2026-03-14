package com.example.crud.service;

import com.example.crud.model.dto.KtpAddRequest;
import com.example.crud.model.dto.KtpDto;

import java.util.List;

public interface KtpService {
    KtpDto AddKtp(KtpAddRequest request);
    List<KtpDto> getAllKtp();
    KtpDto getKtpById(Integer id);
    KtpDto UpdateKtp(Integer id, KtpAddRequest request);
    void DeleteKtp(Integer id);
}