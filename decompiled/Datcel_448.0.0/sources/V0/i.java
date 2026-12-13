package V0;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
import v0.C1356T;

/* loaded from: classes.dex */
public final class i extends C1356T {

    /* renamed from: A, reason: collision with root package name */
    public final SparseArray f6955A;

    /* renamed from: B, reason: collision with root package name */
    public final SparseBooleanArray f6956B;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f6957t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f6958u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f6959v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f6960w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f6961x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f6962y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f6963z;

    public i(j jVar) {
        a(jVar);
        this.f6957t = jVar.f6967t;
        this.f6958u = jVar.f6968u;
        this.f6959v = jVar.f6969v;
        this.f6960w = jVar.f6970w;
        this.f6961x = jVar.f6971x;
        this.f6962y = jVar.f6972y;
        this.f6963z = jVar.f6973z;
        SparseArray sparseArray = new SparseArray();
        int i9 = 0;
        while (true) {
            SparseArray sparseArray2 = jVar.f6965A;
            if (i9 >= sparseArray2.size()) {
                this.f6955A = sparseArray;
                this.f6956B = jVar.f6966B.clone();
                return;
            } else {
                sparseArray.put(sparseArray2.keyAt(i9), new HashMap((Map) sparseArray2.valueAt(i9)));
                i9++;
            }
        }
    }

    public i() {
        this.f6955A = new SparseArray();
        this.f6956B = new SparseBooleanArray();
        this.f6957t = true;
        this.f6958u = true;
        this.f6959v = true;
        this.f6960w = true;
        this.f6961x = true;
        this.f6962y = true;
        this.f6963z = true;
    }
}
