package com.usdk.android;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes3.dex */
enum UIType implements e0 {
    TEXT(HiAnalyticsConstant.KeyAndValue.NUMBER_01),
    SINGLE_SELECT("02"),
    MULTI_SELECT("03"),
    OOB("04"),
    HTML("05");

    private final String value;

    UIType(String str) {
        this.value = str;
    }

    @Override // com.usdk.android.e0
    public String getValue() {
        return this.value;
    }
}
