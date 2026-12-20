package p107gc;

import java.io.IOException;

/* JADX INFO: renamed from: gc.m3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2776m3 extends o5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f28339b = {-1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f28340c = {0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2776m3 f28341d = new C2776m3(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2776m3 f28342e = new C2776m3(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28343a;

    public C2776m3(boolean z10) {
        this.f28343a = z10 ? f28339b : f28340c;
    }

    public C2776m3(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("byte value should have 1 byte in it");
        }
        byte b10 = bArr[0];
        if (b10 == 0) {
            this.f28343a = f28340c;
        } else if ((b10 & 255) == 255) {
            this.f28343a = f28339b;
        } else {
            this.f28343a = C2761k0.d(bArr);
        }
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.d(1, this.f28343a);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        return (o5Var instanceof C2776m3) && this.f28343a[0] == ((C2776m3) o5Var).f28343a[0];
    }

    @Override // p107gc.o5
    public final int h() {
        return 3;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        return this.f28343a[0];
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }

    public final String toString() {
        return this.f28343a[0] != 0 ? "TRUE" : "FALSE";
    }
}
