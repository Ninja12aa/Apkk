package com.huawei.wisesecurity.kfs.interceptors;

import androidx.exifinterface.media.ExifInterface;

/* loaded from: classes5.dex */
public enum TerminalType {
    ANDROID("1"),
    WINDOWS(ExifInterface.GPS_MEASUREMENT_2D),
    IOS(ExifInterface.GPS_MEASUREMENT_3D);

    private String value;

    TerminalType(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
