package p166k7;

import V6.p;
import p055d7.G;

/* JADX INFO: compiled from: SecretBytes.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f31070a;

    private b(a aVar) {
        this.f31070a = aVar;
    }

    public static b a(byte[] bArr, p pVar) {
        if (pVar != null) {
            return new b(a.b(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    public static b b(int i10) {
        return new b(a.b(G.a(i10)));
    }

    public final byte[] c(p pVar) {
        if (pVar != null) {
            return this.f31070a.c();
        }
        throw new NullPointerException("SecretKeyAccess required");
    }
}
