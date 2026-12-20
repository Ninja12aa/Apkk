package com.onesignal.common.threading;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DispatcherLanes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onesignal/common/threading/q;", "Ljava/util/concurrent/ThreadFactory;", "Lcom/onesignal/common/threading/Lane;", "lane", "<init>", "(Lcom/onesignal/common/threading/Lane;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class q implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Lane f25706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AtomicInteger f25707b;

    public q(@NotNull Lane lane) {
        Intrinsics.checkNotNullParameter(lane, "lane");
        this.f25706a = lane;
        this.f25707b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    @NotNull
    public final Thread newThread(@NotNull Runnable r10) {
        Intrinsics.checkNotNullParameter(r10, "r");
        StringBuilder sb2 = new StringBuilder();
        Lane lane = this.f25706a;
        sb2.append(lane.getThreadName());
        sb2.append('-');
        sb2.append(this.f25707b.getAndIncrement());
        Thread thread = new Thread(r10, sb2.toString());
        thread.setDaemon(true);
        thread.setPriority(lane.getPriority());
        return thread;
    }
}
