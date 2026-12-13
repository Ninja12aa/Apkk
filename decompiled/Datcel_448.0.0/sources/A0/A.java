package A0;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class A implements h {

    /* renamed from: a, reason: collision with root package name */
    public final h f1a;

    /* renamed from: b, reason: collision with root package name */
    public long f2b;

    /* renamed from: c, reason: collision with root package name */
    public Uri f3c;

    public A(h hVar) {
        hVar.getClass();
        this.f1a = hVar;
        this.f3c = Uri.EMPTY;
        Map map = Collections.EMPTY_MAP;
    }

    @Override // A0.h
    public final void close() {
        this.f1a.close();
    }

    @Override // A0.h
    public final void i(B b9) {
        b9.getClass();
        this.f1a.i(b9);
    }

    @Override // A0.h
    public final Map l() {
        return this.f1a.l();
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        int read = this.f1a.read(bArr, i9, i10);
        if (read != -1) {
            this.f2b += read;
        }
        return read;
    }

    @Override // A0.h
    public final Uri s() {
        return this.f1a.s();
    }

    @Override // A0.h
    public final long z(k kVar) {
        h hVar = this.f1a;
        this.f3c = kVar.f40a;
        Map map = Collections.EMPTY_MAP;
        try {
            return hVar.z(kVar);
        } finally {
            Uri s5 = hVar.s();
            if (s5 != null) {
                this.f3c = s5;
            }
            hVar.l();
        }
    }
}
