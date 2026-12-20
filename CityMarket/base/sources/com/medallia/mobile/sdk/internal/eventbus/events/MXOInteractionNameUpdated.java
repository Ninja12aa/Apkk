package com.medallia.mobile.sdk.internal.eventbus.events;

import android.support.v4.media.session.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MXOEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/MXOInteractionNameUpdated;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/MXOEvent;", "", "payload", "<init>", "(Ljava/lang/String;)V", "getPayload", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MXOInteractionNameUpdated extends MXOEvent<String> {

    @NotNull
    private final String payload;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MXOInteractionNameUpdated(@NotNull String payload) {
        super(null);
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payload = payload;
    }

    public static /* synthetic */ MXOInteractionNameUpdated copy$default(MXOInteractionNameUpdated mXOInteractionNameUpdated, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mXOInteractionNameUpdated.payload;
        }
        return mXOInteractionNameUpdated.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    @NotNull
    public final MXOInteractionNameUpdated copy(@NotNull String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new MXOInteractionNameUpdated(payload);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MXOInteractionNameUpdated) && Intrinsics.a(this.payload, ((MXOInteractionNameUpdated) other).payload);
    }

    @Override // com.medallia.mobile.sdk.internal.eventbus.Event
    @NotNull
    public String getPayload() {
        return this.payload;
    }

    public int hashCode() {
        return this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return c.k("MXOInteractionNameUpdated(payload=", this.payload, ")");
    }
}
