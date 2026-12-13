package T0;

import R2.C;
import a1.I;
import a1.q;
import a1.s;
import a1.u;
import android.util.SparseArray;
import v0.C1372o;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class d implements s {

    /* renamed from: w, reason: collision with root package name */
    public static final u f6366w = new u();

    /* renamed from: a, reason: collision with root package name */
    public final q f6367a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6368b;

    /* renamed from: c, reason: collision with root package name */
    public final C1372o f6369c;

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f6370d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public boolean f6371e;

    /* renamed from: f, reason: collision with root package name */
    public C f6372f;

    /* renamed from: t, reason: collision with root package name */
    public long f6373t;

    /* renamed from: u, reason: collision with root package name */
    public a1.C f6374u;

    /* renamed from: v, reason: collision with root package name */
    public C1372o[] f6375v;

    public d(q qVar, int i9, C1372o c1372o) {
        this.f6367a = qVar;
        this.f6368b = i9;
        this.f6369c = c1372o;
    }

    public final void a(C c3, long j9, long j10) {
        this.f6372f = c3;
        this.f6373t = j10;
        boolean z8 = this.f6371e;
        q qVar = this.f6367a;
        if (!z8) {
            qVar.l(this);
            if (j9 != -9223372036854775807L) {
                qVar.a(0L, j9);
            }
            this.f6371e = true;
            return;
        }
        if (j9 == -9223372036854775807L) {
            j9 = 0;
        }
        qVar.a(0L, j9);
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f6370d;
            if (i9 >= sparseArray.size()) {
                return;
            }
            c cVar = (c) sparseArray.valueAt(i9);
            if (c3 == null) {
                cVar.f6364e = cVar.f6362c;
            } else {
                cVar.f6365f = j10;
                I n2 = c3.n(cVar.f6360a);
                cVar.f6364e = n2;
                C1372o c1372o = cVar.f6363d;
                if (c1372o != null) {
                    n2.c(c1372o);
                }
            }
            i9++;
        }
    }

    @Override // a1.s
    public final void h(a1.C c3) {
        this.f6374u = c3;
    }

    @Override // a1.s
    public final void j() {
        SparseArray sparseArray = this.f6370d;
        C1372o[] c1372oArr = new C1372o[sparseArray.size()];
        for (int i9 = 0; i9 < sparseArray.size(); i9++) {
            C1372o c1372o = ((c) sparseArray.valueAt(i9)).f6363d;
            AbstractC1506a.j(c1372o);
            c1372oArr[i9] = c1372o;
        }
        this.f6375v = c1372oArr;
    }

    @Override // a1.s
    public final I w(int i9, int i10) {
        SparseArray sparseArray = this.f6370d;
        c cVar = (c) sparseArray.get(i9);
        if (cVar == null) {
            AbstractC1506a.i(this.f6375v == null);
            cVar = new c(i9, i10, i10 == this.f6368b ? this.f6369c : null);
            C c3 = this.f6372f;
            long j9 = this.f6373t;
            if (c3 == null) {
                cVar.f6364e = cVar.f6362c;
            } else {
                cVar.f6365f = j9;
                I n2 = c3.n(i10);
                cVar.f6364e = n2;
                C1372o c1372o = cVar.f6363d;
                if (c1372o != null) {
                    n2.c(c1372o);
                }
            }
            sparseArray.put(i9, cVar);
        }
        return cVar;
    }
}
