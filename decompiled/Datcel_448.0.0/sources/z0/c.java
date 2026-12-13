package z0;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class c extends B0.a {

    /* renamed from: c, reason: collision with root package name */
    public final long f17905c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f17906d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f17907e;

    public c(int i9, long j9) {
        super(i9, 3);
        this.f17905c = j9;
        this.f17906d = new ArrayList();
        this.f17907e = new ArrayList();
    }

    public final c A(int i9) {
        ArrayList arrayList = this.f17907e;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = (c) arrayList.get(i10);
            if (cVar.f240b == i9) {
                return cVar;
            }
        }
        return null;
    }

    public final d B(int i9) {
        ArrayList arrayList = this.f17906d;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) arrayList.get(i10);
            if (dVar.f240b == i9) {
                return dVar;
            }
        }
        return null;
    }

    @Override // B0.a
    public final String toString() {
        return B0.a.k(this.f240b) + " leaves: " + Arrays.toString(this.f17906d.toArray()) + " containers: " + Arrays.toString(this.f17907e.toArray());
    }
}
