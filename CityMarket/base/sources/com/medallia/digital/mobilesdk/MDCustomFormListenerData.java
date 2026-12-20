package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class MDCustomFormListenerData {

    @Nullable
    private final String formId;

    @Nullable
    private final FormTriggerType formTriggerType;
    private final long timestamp;

    public MDCustomFormListenerData(long j10, @Nullable String str, @Nullable FormTriggerType formTriggerType) {
        this.timestamp = j10;
        this.formId = str;
        this.formTriggerType = formTriggerType;
    }

    public static /* synthetic */ MDCustomFormListenerData copy$default(MDCustomFormListenerData mDCustomFormListenerData, long j10, String str, FormTriggerType formTriggerType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = mDCustomFormListenerData.timestamp;
        }
        if ((i10 & 2) != 0) {
            str = mDCustomFormListenerData.formId;
        }
        if ((i10 & 4) != 0) {
            formTriggerType = mDCustomFormListenerData.formTriggerType;
        }
        return mDCustomFormListenerData.copy(j10, str, formTriggerType);
    }

    public final long component1() {
        return this.timestamp;
    }

    @Nullable
    public final String component2() {
        return this.formId;
    }

    @Nullable
    public final FormTriggerType component3() {
        return this.formTriggerType;
    }

    @NotNull
    public final MDCustomFormListenerData copy(long j10, @Nullable String str, @Nullable FormTriggerType formTriggerType) {
        return new MDCustomFormListenerData(j10, str, formTriggerType);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDCustomFormListenerData)) {
            return false;
        }
        MDCustomFormListenerData mDCustomFormListenerData = (MDCustomFormListenerData) obj;
        return this.timestamp == mDCustomFormListenerData.timestamp && Intrinsics.a(this.formId, mDCustomFormListenerData.formId) && this.formTriggerType == mDCustomFormListenerData.formTriggerType;
    }

    @Nullable
    public final String getFormId() {
        return this.formId;
    }

    @Nullable
    public final FormTriggerType getFormTriggerType() {
        return this.formTriggerType;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.timestamp) * 31;
        String str = this.formId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        FormTriggerType formTriggerType = this.formTriggerType;
        return iHashCode2 + (formTriggerType != null ? formTriggerType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MDCustomFormListenerData(timestamp=" + this.timestamp + ", formId=" + this.formId + ", formTriggerType=" + this.formTriggerType + ")";
    }
}
