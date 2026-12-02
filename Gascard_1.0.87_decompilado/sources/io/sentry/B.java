package io.sentry;

import java.net.InetAddress;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class B implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8472a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8473b;

    public /* synthetic */ B(int i6, Object obj) {
        this.f8472a = i6;
        this.f8473b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f8472a) {
            case 0:
                C c6 = (C) this.f8473b;
                try {
                    c6.f8484e.getClass();
                    c6.f8481b = InetAddress.getLocalHost().getCanonicalHostName();
                    c6.f8482c = System.currentTimeMillis() + c6.f8480a;
                    c6.f8483d.set(false);
                    return null;
                } catch (Throwable th) {
                    c6.f8483d.set(false);
                    throw th;
                }
            case 1:
                return (Integer) ((AtomicReference) this.f8473b).get();
            default:
                return (Integer) this.f8473b;
        }
    }
}
