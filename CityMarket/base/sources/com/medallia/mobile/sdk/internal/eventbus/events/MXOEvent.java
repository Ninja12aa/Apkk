package com.medallia.mobile.sdk.internal.eventbus.events;

import com.medallia.mobile.sdk.internal.eventbus.Event;
import com.medallia.mobile.sdk.internal.time.AndroidTimestampKt;
import io.flutter.plugins.firebase.crashlytics.Constants;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MXOEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/MXOEvent;", "T", "Lcom/medallia/mobile/sdk/internal/eventbus/Event;", "<init>", "()V", "id", "", "getId", "()I", Constants.TIMESTAMP, "", "getTimestamp", "()J", "Lcom/medallia/mobile/sdk/internal/eventbus/events/MXOInteractionNameUpdated;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/MXOTidUpdated;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/MXOWebviewUrlUpdated;", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MXOEvent<T> implements Event<T> {
    private final int id;
    private final long timestamp;

    private MXOEvent() {
        this.id = EventIdGenerator.INSTANCE.nextId();
        this.timestamp = AndroidTimestampKt.getTimestamp();
    }

    public /* synthetic */ MXOEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // com.medallia.mobile.sdk.internal.eventbus.Event
    public int getId() {
        return this.id;
    }

    @Override // com.medallia.mobile.sdk.internal.eventbus.Event
    public long getTimestamp() {
        return this.timestamp;
    }
}
