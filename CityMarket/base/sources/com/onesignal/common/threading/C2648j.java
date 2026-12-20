package com.onesignal.common.threading;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onesignal.common.threading.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BootstrapDispatcherPools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onesignal/common/threading/j;", "", "Lte/C;", "dispatcher", "<init>", "(Lte/C;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C2648j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p316te.C f25678a;

    public C2648j(@NotNull p316te.C dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.f25678a = dispatcher;
    }
}
