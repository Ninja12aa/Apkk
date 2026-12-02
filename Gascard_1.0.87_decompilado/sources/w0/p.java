package w0;

import android.util.SparseArray;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f13906a;

    /* renamed from: b, reason: collision with root package name */
    public s f13907b;

    public p(int i6) {
        this.f13906a = new SparseArray(i6);
    }

    public final void a(s sVar, int i6, int i7) {
        p pVar;
        int a6 = sVar.a(i6);
        SparseArray sparseArray = this.f13906a;
        if (sparseArray == null) {
            pVar = null;
        } else {
            pVar = (p) sparseArray.get(a6);
        }
        if (pVar == null) {
            pVar = new p(1);
            sparseArray.put(sVar.a(i6), pVar);
        }
        if (i7 > i6) {
            pVar.a(sVar, i6 + 1, i7);
        } else {
            pVar.f13907b = sVar;
        }
    }
}
