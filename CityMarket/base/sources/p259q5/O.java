package p259q5;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.a;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import p227o5.C3125b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class O implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f34980a;

    public O(X x10) {
        this.f34980a = x10;
    }

    @Override // p259q5.U
    public final void a() {
        X x10 = this.f34980a;
        Lock lock = x10.f35025e;
        lock.lock();
        try {
            x10.f35035o = new N(x10, x10.f35032l, x10.f35033m, x10.f35028h, x10.f35034n, lock, x10.f35027g);
            x10.f35035o.d();
            x10.f35026f.signalAll();
        } finally {
            x10.f35025e.unlock();
        }
    }

    @Override // p259q5.U
    public final a b(a aVar) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // p259q5.U
    public final boolean c() {
        return true;
    }

    @Override // p259q5.U
    public final void d() {
        X x10 = this.f34980a;
        Iterator it = x10.f35030j.values().iterator();
        while (it.hasNext()) {
            ((p5.a.f) it.next()).disconnect();
        }
        x10.f35038r.f35008p = Collections.emptySet();
    }

    @Override // p259q5.U
    public final void e(Bundle bundle) {
    }

    @Override // p259q5.U
    public final void f(C3125b c3125b, p243p5.a aVar, boolean z10) {
    }

    @Override // p259q5.U
    public final void g(int i10) {
    }
}
