package H0;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f1811a;

    /* renamed from: b, reason: collision with root package name */
    public v f1812b;

    public s(int i5) {
        this.f1811a = new SparseArray(i5);
    }

    public final void a(v vVar, int i5, int i6) {
        int a3 = vVar.a(i5);
        SparseArray sparseArray = this.f1811a;
        s sVar = sparseArray == null ? null : (s) sparseArray.get(a3);
        if (sVar == null) {
            sVar = new s(1);
            sparseArray.put(vVar.a(i5), sVar);
        }
        if (i6 > i5) {
            sVar.a(vVar, i5 + 1, i6);
        } else {
            sVar.f1812b = vVar;
        }
    }
}
