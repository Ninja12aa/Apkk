package N1;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public SparseArray f4454a;

    /* renamed from: b, reason: collision with root package name */
    public int f4455b;

    public final M a(int i9) {
        SparseArray sparseArray = this.f4454a;
        M m = (M) sparseArray.get(i9);
        if (m != null) {
            return m;
        }
        M m2 = new M();
        sparseArray.put(i9, m2);
        return m2;
    }
}
