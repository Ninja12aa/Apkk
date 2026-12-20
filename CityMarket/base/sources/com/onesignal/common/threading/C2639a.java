package com.onesignal.common.threading;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onesignal.common.threading.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BootstrapDispatcherPools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/common/threading/a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C2639a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ConcurrentLinkedQueue<C2650l> f25666a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f25667b = new AtomicBoolean(false);

    public final void a(@NotNull C2650l gate) {
        Intrinsics.checkNotNullParameter(gate, "gate");
        this.f25666a.add(gate);
        b();
    }

    public final void b() {
        AtomicBoolean atomicBoolean = this.f25667b;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        try {
            Thread thread = new Thread(new F6.m(this, 23), "OneSignal-bootstrap");
            thread.setDaemon(true);
            thread.setPriority(5);
            thread.start();
        } catch (Throwable th) {
            atomicBoolean.set(false);
            z.f25743a.d("bootstrap thread failed to start", th);
            while (true) {
                C2650l c2650lPoll = this.f25666a.poll();
                if (c2650lPoll == null) {
                    return;
                } else {
                    c2650lPoll.f1("OneSignal dispatcher bootstrap thread failed to start");
                }
            }
        }
    }
}
