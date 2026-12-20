package com.onesignal.common.threading;

import java.util.concurrent.ThreadPoolExecutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BootstrapDispatcherPools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/onesignal/common/threading/p;", "", "Lte/C;", "dispatcher", "Ljava/util/concurrent/ThreadPoolExecutor;", "executor", "<init>", "(Lte/C;Ljava/util/concurrent/ThreadPoolExecutor;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p316te.C f25704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final ThreadPoolExecutor f25705b;

    public p(@NotNull p316te.C dispatcher, @Nullable ThreadPoolExecutor threadPoolExecutor) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.f25704a = dispatcher;
        this.f25705b = threadPoolExecutor;
    }
}
