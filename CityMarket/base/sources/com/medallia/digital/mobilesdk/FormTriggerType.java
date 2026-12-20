package com.medallia.digital.mobilesdk;

/* JADX INFO: loaded from: classes3.dex */
public enum FormTriggerType {
    code,
    mobileInvitation;

    public static FormTriggerType fromString(String str) {
        FormTriggerType formTriggerType = code;
        if (formTriggerType.name().equals(str)) {
            return formTriggerType;
        }
        FormTriggerType formTriggerType2 = mobileInvitation;
        if (formTriggerType2.name().equals(str)) {
            return formTriggerType2;
        }
        return null;
    }
}
