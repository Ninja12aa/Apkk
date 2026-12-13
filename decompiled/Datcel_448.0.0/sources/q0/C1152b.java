package q0;

import D2.p;
import androidx.lifecycle.V;
import l0.C0932O;
import s3.d;
import x.C1433k;

/* renamed from: q0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1152b extends V {

    /* renamed from: d, reason: collision with root package name */
    public static final C0932O f15422d = new C0932O(1);

    /* renamed from: b, reason: collision with root package name */
    public final C1433k f15423b = new C1433k();

    /* renamed from: c, reason: collision with root package name */
    public boolean f15424c = false;

    @Override // androidx.lifecycle.V
    public final void b() {
        C1433k c1433k = this.f15423b;
        int i9 = c1433k.f17367c;
        for (int i10 = 0; i10 < i9; i10++) {
            C1151a c1151a = (C1151a) c1433k.f17366b[i10];
            d dVar = c1151a.l;
            dVar.a();
            dVar.f16003c = true;
            p pVar = c1151a.f15421n;
            if (pVar != null) {
                c1151a.i(pVar);
            }
            C1151a c1151a2 = dVar.f16001a;
            if (c1151a2 == null) {
                throw new IllegalStateException("No listener register");
            }
            if (c1151a2 != c1151a) {
                throw new IllegalArgumentException("Attempting to unregister the wrong listener");
            }
            dVar.f16001a = null;
            if (pVar != null) {
                boolean z8 = pVar.f1424b;
            }
            dVar.f16004d = true;
            dVar.f16002b = false;
            dVar.f16003c = false;
            dVar.f16005e = false;
        }
        int i11 = c1433k.f17367c;
        Object[] objArr = c1433k.f17366b;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        c1433k.f17367c = 0;
    }
}
