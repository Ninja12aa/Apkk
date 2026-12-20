package com.medallia.mobile.sdk.internal.eventbus.events.model;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormSubmission.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u001a\u0018\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0007¨\u0006\u0003"}, d2 = {"withValueAsAnyObject", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", "medallia-mobile-bridge-sdk_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FormSubmissionKt {
    @NotNull
    public static final FormField<Object> withValueAsAnyObject(@NotNull FormField<?> formField) {
        Intrinsics.checkNotNullParameter(formField, "<this>");
        return formField;
    }
}
