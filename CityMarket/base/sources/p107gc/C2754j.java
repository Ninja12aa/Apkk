package p107gc;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: renamed from: gc.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2754j implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2729e4 f28274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o5 f28275b = a();

    public C2754j(byte[] bArr) {
        this.f28274a = new C2729e4(bArr, true);
    }

    public final o5 a() {
        try {
            return this.f28274a.l();
        } catch (IOException e10) {
            throw new h5("malformed DER construction: " + e10, e10);
        }
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f28275b != null;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        o5 o5Var = this.f28275b;
        this.f28275b = a();
        return o5Var;
    }
}
