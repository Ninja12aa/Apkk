package p259q5;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import p227o5.C3125b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W0 implements InterfaceC3206m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X0 f35024a;

    public /* synthetic */ W0(X0 x10, byte[] bArr) {
        Objects.requireNonNull(x10);
        this.f35024a = x10;
    }

    @Override // p259q5.InterfaceC3206m0
    public final void a(@NonNull C3125b c3125b) {
        X0 x10 = this.f35024a;
        x10.f35051p.lock();
        try {
            x10.f35049n = c3125b;
            x10.j();
        } finally {
            x10.f35051p.unlock();
        }
    }

    @Override // p259q5.InterfaceC3206m0
    public final void b(Bundle bundle) {
        X0 x10 = this.f35024a;
        x10.f35051p.lock();
        try {
            x10.f35049n = C3125b.f33886f;
            x10.j();
        } finally {
            x10.f35051p.unlock();
        }
    }

    @Override // p259q5.InterfaceC3206m0
    public final void c(int i10, boolean z10) {
        X0 x10 = this.f35024a;
        Lock lock = x10.f35051p;
        Lock lock2 = x10.f35051p;
        lock.lock();
        try {
            if (x10.f35050o) {
                x10.f35050o = false;
                x10.f35041f.c(i10, z10);
                x10.f35049n = null;
                x10.f35048m = null;
            } else {
                x10.f35050o = true;
                x10.f35042g.onConnectionSuspended(i10);
            }
        } finally {
            lock2.unlock();
        }
    }
}
