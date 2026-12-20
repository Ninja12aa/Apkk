package p107gc;

import java.io.IOException;

/* JADX INFO: renamed from: gc.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2835w3 extends o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f28488a;

    public C2835w3(char[] cArr) {
        this.f28488a = cArr;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.b(30);
        char[] cArr = this.f28488a;
        w10.g(cArr.length * 2);
        for (int i10 = 0; i10 != cArr.length; i10++) {
            char c10 = cArr[i10];
            w10.b((byte) (c10 >> '\b'));
            w10.b((byte) c10);
        }
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (!(o5Var instanceof C2835w3)) {
            return false;
        }
        char[] cArr = ((C2835w3) o5Var).f28488a;
        char[] cArr2 = this.f28488a;
        if (cArr2 != cArr) {
            if (cArr2 == null || cArr == null || cArr2.length != cArr.length) {
                return false;
            }
            for (int i10 = 0; i10 != cArr2.length; i10++) {
                if (cArr2[i10] != cArr[i10]) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p107gc.o5
    public final int h() {
        char[] cArr = this.f28488a;
        return (cArr.length * 2) + C2849z.a(cArr.length * 2) + 1;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        char[] cArr = this.f28488a;
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ cArr[length];
        }
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }

    public final String toString() {
        return new String(this.f28488a);
    }
}
