package com.bituan.hng14_stage_0.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class UnprocessableEntity extends RuntimeException{
    private final String message;
}
