package com.medallia.digital.mobilesdk;

/* JADX INFO: loaded from: classes3.dex */
public enum FormViewType {
    full,
    modal,
    custom,
    none;

    public static FormViewType fromString(String str) {
        FormViewType formViewType = modal;
        if (formViewType.name().equals(str)) {
            return formViewType;
        }
        FormViewType formViewType2 = full;
        if (formViewType2.name().equals(str)) {
            return formViewType2;
        }
        FormViewType formViewType3 = custom;
        return formViewType3.name().equals(str) ? formViewType3 : none;
    }
}
