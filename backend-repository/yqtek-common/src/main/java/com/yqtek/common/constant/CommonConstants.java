package com.yqtek.common.constant;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public final class CommonConstants {

    public static final Charset UTF_8 = StandardCharsets.UTF_8;
    public static final String EMPTY = "";
    public static final String COMMA = ",";
    public static final String DOT = ".";
    public static final String SLASH = "/";

    public static final long DEFAULT_PAGE = 1L;
    public static final long DEFAULT_PAGE_SIZE = 10L;
    public static final long MAX_PAGE_SIZE = 100L;

    private CommonConstants() {
        throw new UnsupportedOperationException("CommonConstants cannot be instantiated");
    }
}
