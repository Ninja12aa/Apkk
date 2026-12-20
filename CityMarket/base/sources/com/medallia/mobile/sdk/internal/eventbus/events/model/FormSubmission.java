package com.medallia.mobile.sdk.internal.eventbus.events.model;

import B.l;
import Dc.a;
import com.medallia.mobile.sdk.internal.eventbus.events.model.FormField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: FormSubmission.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u00020\u0003B5\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\nHÆ\u0003JG\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormSubmission;", "T", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", "feedbackUuid", "", "ccid", "formId", "formType", "formFields", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Iterable;)V", "getFeedbackUuid", "()Ljava/lang/String;", "getCcid", "getFormId", "getFormType", "getFormFields", "()Ljava/lang/Iterable;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FormSubmission<T extends FormField<?>> {

    @NotNull
    private final String ccid;

    @NotNull
    private final String feedbackUuid;

    @NotNull
    private final Iterable<T> formFields;

    @NotNull
    private final String formId;

    @NotNull
    private final String formType;

    /* JADX WARN: Multi-variable type inference failed */
    public FormSubmission(@NotNull String feedbackUuid, @NotNull String ccid, @NotNull String formId, @NotNull String formType, @NotNull Iterable<? extends T> formFields) {
        Intrinsics.checkNotNullParameter(feedbackUuid, "feedbackUuid");
        Intrinsics.checkNotNullParameter(ccid, "ccid");
        Intrinsics.checkNotNullParameter(formId, "formId");
        Intrinsics.checkNotNullParameter(formType, "formType");
        Intrinsics.checkNotNullParameter(formFields, "formFields");
        this.feedbackUuid = feedbackUuid;
        this.ccid = ccid;
        this.formId = formId;
        this.formType = formType;
        this.formFields = formFields;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FormSubmission copy$default(FormSubmission formSubmission, String str, String str2, String str3, String str4, Iterable iterable, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = formSubmission.feedbackUuid;
        }
        if ((i10 & 2) != 0) {
            str2 = formSubmission.ccid;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = formSubmission.formId;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = formSubmission.formType;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            iterable = formSubmission.formFields;
        }
        return formSubmission.copy(str, str5, str6, str7, iterable);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFeedbackUuid() {
        return this.feedbackUuid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCcid() {
        return this.ccid;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFormId() {
        return this.formId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFormType() {
        return this.formType;
    }

    @NotNull
    public final Iterable<T> component5() {
        return this.formFields;
    }

    @NotNull
    public final FormSubmission<T> copy(@NotNull String feedbackUuid, @NotNull String ccid, @NotNull String formId, @NotNull String formType, @NotNull Iterable<? extends T> formFields) {
        Intrinsics.checkNotNullParameter(feedbackUuid, "feedbackUuid");
        Intrinsics.checkNotNullParameter(ccid, "ccid");
        Intrinsics.checkNotNullParameter(formId, "formId");
        Intrinsics.checkNotNullParameter(formType, "formType");
        Intrinsics.checkNotNullParameter(formFields, "formFields");
        return new FormSubmission<>(feedbackUuid, ccid, formId, formType, formFields);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormSubmission)) {
            return false;
        }
        FormSubmission formSubmission = (FormSubmission) other;
        return Intrinsics.a(this.feedbackUuid, formSubmission.feedbackUuid) && Intrinsics.a(this.ccid, formSubmission.ccid) && Intrinsics.a(this.formId, formSubmission.formId) && Intrinsics.a(this.formType, formSubmission.formType) && Intrinsics.a(this.formFields, formSubmission.formFields);
    }

    @NotNull
    public final String getCcid() {
        return this.ccid;
    }

    @NotNull
    public final String getFeedbackUuid() {
        return this.feedbackUuid;
    }

    @NotNull
    public final Iterable<T> getFormFields() {
        return this.formFields;
    }

    @NotNull
    public final String getFormId() {
        return this.formId;
    }

    @NotNull
    public final String getFormType() {
        return this.formType;
    }

    public int hashCode() {
        return this.formFields.hashCode() + i.a(i.a(i.a(this.feedbackUuid.hashCode() * 31, 31, this.ccid), 31, this.formId), 31, this.formType);
    }

    @NotNull
    public String toString() {
        String str = this.feedbackUuid;
        String str2 = this.ccid;
        String str3 = this.formId;
        String str4 = this.formType;
        Iterable<T> iterable = this.formFields;
        StringBuilder sbM = l.m("FormSubmission(feedbackUuid=", str, ", ccid=", str2, ", formId=");
        a.q(sbM, str3, ", formType=", str4, ", formFields=");
        sbM.append(iterable);
        sbM.append(")");
        return sbM.toString();
    }
}
