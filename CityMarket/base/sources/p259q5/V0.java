package p259q5;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import p227o5.C3125b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V0 implements InterfaceC3206m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X0 f35022a;

    public /* synthetic */ V0(X0 x10, byte[] bArr) {
        Objects.requireNonNull(x10);
        this.f35022a = x10;
    }

    @Override // p259q5.InterfaceC3206m0
    public final void a(@NonNull C3125b c3125b) {
        X0 x10 = this.f35022a;
        x10.f35051p.lock();
        try {
            x10.f35048m = c3125b;
            x10.j();
        } finally {
            x10.f35051p.unlock();
        }
    }

    @Override // p259q5.InterfaceC3206m0
    public final void b(Bundle bundle) {
        X0 x10 = this.f35022a;
        x10.f35051p.lock();
        try {
            Bundle bundle2 = x10.f35047l;
            if (bundle2 == null) {
                x10.f35047l = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            x10.f35048m = C3125b.f33886f;
            x10.j();
        } finally {
            x10.f35051p.unlock();
        }
    }

    @Override // p259q5.InterfaceC3206m0
    public final void c(int i10, boolean z10) {
        C3125b c3125b;
        X0 x10 = this.f35022a;
        Lock lock = x10.f35051p;
        Lock lock2 = x10.f35051p;
        lock.lock();
        try {
            if (!x10.f35050o && (c3125b = x10.f35049n) != null && c3125b.v()) {
                x10.f35050o = true;
                x10.f35043h.onConnectionSuspended(i10);
                return;
            }
            x10.f35050o = false;
            x10.f35041f.c(i10, z10);
            x10.f35049n = null;
            x10.f35048m = null;
        } finally {
            lock2.unlock();
        }
    }
}
