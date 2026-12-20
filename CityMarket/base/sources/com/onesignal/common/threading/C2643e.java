package com.onesignal.common.threading;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onesignal.common.threading.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatcherLanes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2643e {
    @NotNull
    public static final ThreadPoolExecutor a(@NotNull Lane lane) {
        Intrinsics.checkNotNullParameter(lane, "lane");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(lane.getCore(), lane.getMax(), 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(lane.getQueueCapacity()), new q(lane));
        threadPoolExecutor.allowCoreThreadTimeOut(false);
        return threadPoolExecutor;
    }
}
