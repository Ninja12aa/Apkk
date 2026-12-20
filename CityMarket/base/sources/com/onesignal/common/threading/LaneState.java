package com.onesignal.common.threading;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: BootstrapDispatcherPools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/onesignal/common/threading/LaneState;", "", "(Ljava/lang/String;I)V", "COLD", "STARTING", "DRAINING", "READY", "CLOSED", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
enum LaneState {
    COLD,
    STARTING,
    DRAINING,
    READY,
    CLOSED;

    private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

    @NotNull
    public static p092fd.a<LaneState> getEntries() {
        return $ENTRIES;
    }
}
