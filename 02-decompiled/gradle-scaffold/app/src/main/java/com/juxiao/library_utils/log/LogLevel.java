package com.juxiao.library_utils.log;

public enum LogLevel {
    LEVEL_ALL(0),
    LEVEL_VERBOSE(2),
    LEVEL_DEBUG(3),
    LEVEL_INFO(4),
    LEVEL_WARNING(5),
    LEVEL_ERROR(6),
    LEVEL_NONE(99);

    public int levelInt;

    LogLevel(int i) {
        this.levelInt = i;
    }
}