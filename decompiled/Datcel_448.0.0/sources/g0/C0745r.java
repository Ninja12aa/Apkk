package g0;

import android.util.SparseArray;

/* renamed from: g0.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0745r {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f12081a;

    /* renamed from: b, reason: collision with root package name */
    public C0748u f12082b;

    public C0745r(int i9) {
        this.f12081a = new SparseArray(i9);
    }

    public final void a(C0748u c0748u, int i9, int i10) {
        int a2 = c0748u.a(i9);
        SparseArray sparseArray = this.f12081a;
        C0745r c0745r = sparseArray == null ? null : (C0745r) sparseArray.get(a2);
        if (c0745r == null) {
            c0745r = new C0745r(1);
            sparseArray.put(c0748u.a(i9), c0745r);
        }
        if (i10 > i9) {
            c0745r.a(c0748u, i9 + 1, i10);
        } else {
            c0745r.f12082b = c0748u;
        }
    }
}
