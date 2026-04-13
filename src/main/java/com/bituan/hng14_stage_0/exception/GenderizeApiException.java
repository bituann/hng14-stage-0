package com.bituan.hng14_stage_0.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class GenderizeApiException extends RuntimeException {
    private final int status;
    private final String message;
}
