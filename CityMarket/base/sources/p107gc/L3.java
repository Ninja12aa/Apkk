package p107gc;

import Dc.a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class L3 extends o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4 f27859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2777m4 f27860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o5 f27861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o5 f27863e;

    public L3(B3 b10) {
        int i10 = 0;
        o5 o5VarS = s(0, b10);
        if (o5VarS instanceof C4) {
            this.f27859a = (C4) o5VarS;
            o5VarS = s(1, b10);
            i10 = 1;
        }
        if (o5VarS instanceof C2777m4) {
            this.f27860b = (C2777m4) o5VarS;
            i10++;
            o5VarS = s(i10, b10);
        }
        if (!(o5VarS instanceof A)) {
            this.f27861c = o5VarS;
            i10++;
            o5VarS = s(i10, b10);
        }
        if (b10.f27639a.size() != i10 + 1) {
            throw new IllegalArgumentException("input vector too large");
        }
        if (!(o5VarS instanceof A)) {
            throw new IllegalArgumentException("No tagged object found in vector. Structure doesn't seem to be of type External");
        }
        A a10 = (A) o5VarS;
        int i11 = a10.f27612a;
        if (i11 < 0 || i11 > 2) {
            throw new IllegalArgumentException(a.k(i11, "invalid encoding value: "));
        }
        this.f27862d = i11;
        this.f27863e = a10.t();
    }

    public static o5 s(int i10, B3 b10) {
        if (b10.f27639a.size() > i10) {
            return b10.a(i10).c();
        }
        throw new IllegalArgumentException("too few objects in input vector");
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C4 c10 = this.f27859a;
        if (c10 != null) {
            byteArrayOutputStream.write(c10.b("DER"));
        }
        C2777m4 c2777m4 = this.f27860b;
        if (c2777m4 != null) {
            byteArrayOutputStream.write(c2777m4.b("DER"));
        }
        o5 o5Var = this.f27861c;
        if (o5Var != null) {
            byteArrayOutputStream.write(o5Var.b("DER"));
        }
        byteArrayOutputStream.write(new C(true, this.f27862d, this.f27863e).b("DER"));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        w10.c(32, 8);
        w10.g(byteArray.length);
        w10.f28076a.write(byteArray);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        o5 o5Var2;
        C2777m4 c2777m4;
        C4 c10;
        if (!(o5Var instanceof L3)) {
            return false;
        }
        if (this == o5Var) {
            return true;
        }
        L3 l9 = (L3) o5Var;
        C4 c11 = this.f27859a;
        if (c11 != null && ((c10 = l9.f27859a) == null || !c10.equals(c11))) {
            return false;
        }
        C2777m4 c2777m5 = this.f27860b;
        if (c2777m5 != null && ((c2777m4 = l9.f27860b) == null || !c2777m4.equals(c2777m5))) {
            return false;
        }
        o5 o5Var3 = this.f27861c;
        if (o5Var3 == null || ((o5Var2 = l9.f27861c) != null && o5Var2.equals(o5Var3))) {
            return this.f27863e.equals(l9.f27863e);
        }
        return false;
    }

    @Override // p107gc.o5
    public final int h() {
        return d().length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        C4 c10 = this.f27859a;
        int iHashCode = c10 != null ? c10.f27645a.hashCode() : 0;
        C2777m4 c2777m4 = this.f27860b;
        if (c2777m4 != null) {
            iHashCode ^= c2777m4.hashCode();
        }
        o5 o5Var = this.f27861c;
        if (o5Var != null) {
            iHashCode ^= o5Var.hashCode();
        }
        return iHashCode ^ this.f27863e.hashCode();
    }

    @Override // p107gc.o5
    public final boolean i() {
        return true;
    }
}
