package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes.dex */
public enum JsonParser$Feature {
    AUTO_CLOSE_SOURCE(true),
    ALLOW_COMMENTS(false),
    ALLOW_YAML_COMMENTS(false),
    ALLOW_UNQUOTED_FIELD_NAMES(false),
    ALLOW_SINGLE_QUOTES(false),
    ALLOW_UNQUOTED_CONTROL_CHARS(false),
    ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false),
    ALLOW_NUMERIC_LEADING_ZEROS(false),
    ALLOW_NON_NUMERIC_NUMBERS(false),
    ALLOW_MISSING_VALUES(false),
    ALLOW_TRAILING_COMMA(false),
    STRICT_DUPLICATE_DETECTION(false),
    IGNORE_UNDEFINED(false),
    INCLUDE_SOURCE_IN_LOCATION(true);

    private final boolean _defaultState;
    private final int _mask = 1 << ordinal();

    JsonParser$Feature(boolean z10) {
        this._defaultState = z10;
    }

    public static int collectDefaults() {
        int mask = 0;
        for (JsonParser$Feature jsonParser$Feature : values()) {
            if (jsonParser$Feature.enabledByDefault()) {
                mask |= jsonParser$Feature.getMask();
            }
        }
        return mask;
    }

    public boolean enabledByDefault() {
        return this._defaultState;
    }

    public boolean enabledIn(int i10) {
        return (i10 & this._mask) != 0;
    }

    public int getMask() {
        return this._mask;
    }
}
