package p259q5;

import T5.f;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import p227o5.C3125b;
import p243p5.h;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L implements h.b, h.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N f34950e;

    public /* synthetic */ L(N n10, byte[] bArr) {
        Objects.requireNonNull(n10);
        this.f34950e = n10;
    }

    @Override // p259q5.InterfaceC3189e
    public final void M3(Bundle bundle) {
        N n10 = this.f34950e;
        C3247p.h(n10.f34971r);
        f fVar = n10.f34964k;
        C3247p.h(fVar);
        fVar.f(new K(n10));
    }

    @Override // p259q5.InterfaceC3207n
    public final void l(@NonNull C3125b c3125b) {
        N n10 = this.f34950e;
        Lock lock = n10.f34955b;
        Lock lock2 = n10.f34955b;
        lock.lock();
        try {
            if (n10.f34965l && !c3125b.t()) {
                n10.k();
                n10.h();
            } else {
                n10.l(c3125b);
            }
        } finally {
            lock2.unlock();
        }
    }

    @Override // p259q5.InterfaceC3189e
    public final void onConnectionSuspended(int i10) {
    }
}
