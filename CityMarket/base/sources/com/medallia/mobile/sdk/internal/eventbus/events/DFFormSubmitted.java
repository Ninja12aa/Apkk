package com.medallia.mobile.sdk.internal.eventbus.events;

import com.medallia.mobile.sdk.internal.eventbus.events.model.FormSubmission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DFEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0002HÆ\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/DFFormSubmitted;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/DFEvent;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormSubmission;", "payload", "<init>", "(Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormSubmission;)V", "getPayload", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormSubmission;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DFFormSubmitted extends DFEvent<FormSubmission<?>> {

    @NotNull
    private final FormSubmission<?> payload;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DFFormSubmitted(@NotNull FormSubmission<?> payload) {
        super(null);
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payload = payload;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DFFormSubmitted copy$default(DFFormSubmitted dFFormSubmitted, FormSubmission formSubmission, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            formSubmission = dFFormSubmitted.payload;
        }
        return dFFormSubmitted.copy(formSubmission);
    }

    @NotNull
    public final FormSubmission<?> component1() {
        return this.payload;
    }

    @NotNull
    public final DFFormSubmitted copy(@NotNull FormSubmission<?> payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new DFFormSubmitted(payload);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DFFormSubmitted) && Intrinsics.a(this.payload, ((DFFormSubmitted) other).payload);
    }

    @Override // com.medallia.mobile.sdk.internal.eventbus.Event
    @NotNull
    public FormSubmission<?> getPayload() {
        return this.payload;
    }

    public int hashCode() {
        return this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "DFFormSubmitted(payload=" + this.payload + ")";
    }
}
