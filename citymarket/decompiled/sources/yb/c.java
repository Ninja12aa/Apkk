package yb;

import java.util.Vector;
import wb.q;
import wb.t;

/* loaded from: classes3.dex */
public class c implements h {

    /* renamed from: a, reason: collision with root package name */
    private final t[] f36647a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean[] f36648b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f36649c;

    /* renamed from: d, reason: collision with root package name */
    private int f36650d = 0;

    public c(boolean z10, int i10) {
        this.f36649c = z10;
        this.f36647a = new t[i10];
        this.f36648b = new boolean[i10];
    }

    @Override // yb.h
    public int[] a(int[] iArr) {
        return null;
    }

    @Override // yb.h
    public Vector b(int[] iArr) {
        Vector vector = new Vector();
        int i10 = 0;
        while (i10 < this.f36650d) {
            int i11 = i10 + 1;
            if (iArr[i11] == 0) {
                vector.addElement(this.f36647a[i10]);
            }
            i10 = i11;
        }
        return vector;
    }

    @Override // yb.h
    public boolean c(int[] iArr) {
        int i10 = iArr[0];
        if (i10 == -1 || i10 == -2) {
            return false;
        }
        if (this.f36649c && i10 == 0) {
            return true;
        }
        for (int i11 = 0; i11 < this.f36650d; i11++) {
            if (!this.f36648b[i11] && iArr[i11 + 1] == 0) {
                return false;
            }
        }
        return true;
    }

    @Override // yb.h
    public boolean d() {
        return false;
    }

    @Override // yb.h
    public boolean e(wb.h hVar) {
        int i10 = 0;
        while (i10 < this.f36650d) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f36650d; i12++) {
                t[] tVarArr = this.f36647a;
                if (q.w(tVarArr[i10], tVarArr[i12], hVar)) {
                    throw new wb.i("cos-nonambig", new Object[]{this.f36647a[i10].toString(), this.f36647a[i12].toString()});
                }
            }
            i10 = i11;
        }
        return false;
    }

    @Override // yb.h
    public int[] f() {
        int[] iArr = new int[this.f36650d + 1];
        for (int i10 = 0; i10 <= this.f36650d; i10++) {
            iArr[i10] = 0;
        }
        return iArr;
    }

    @Override // yb.h
    public String g(int i10) {
        return null;
    }

    @Override // yb.h
    public Object h(ic.c cVar, int[] iArr, wb.h hVar) {
        t c10;
        if (iArr[0] < 0) {
            iArr[0] = -2;
        } else {
            iArr[0] = 1;
            int i10 = 0;
            while (i10 < this.f36650d) {
                int i11 = i10 + 1;
                if (iArr[i11] == 0 && (c10 = hVar.c(cVar, this.f36647a[i10])) != null) {
                    iArr[i11] = 1;
                    return c10;
                }
                i10 = i11;
            }
            iArr[0] = -1;
        }
        return j(cVar, hVar);
    }

    public void i(t tVar, boolean z10) {
        t[] tVarArr = this.f36647a;
        int i10 = this.f36650d;
        tVarArr[i10] = tVar;
        this.f36648b[i10] = z10;
        this.f36650d = i10 + 1;
    }

    Object j(ic.c cVar, wb.h hVar) {
        t tVar = null;
        for (int i10 = 0; i10 < this.f36650d && (tVar = hVar.c(cVar, this.f36647a[i10])) == null; i10++) {
        }
        return tVar;
    }
}
