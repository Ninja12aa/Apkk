package R0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v0.C1348K;
import v0.C1372o;

/* loaded from: classes.dex */
public final class c implements N0.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f5676a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5677b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5678c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5679d;

    /* renamed from: e, reason: collision with root package name */
    public final a f5680e;

    /* renamed from: f, reason: collision with root package name */
    public final b[] f5681f;

    /* renamed from: g, reason: collision with root package name */
    public final long f5682g;

    /* renamed from: h, reason: collision with root package name */
    public final long f5683h;

    public c(int i9, int i10, long j9, long j10, int i11, boolean z8, a aVar, b[] bVarArr) {
        this.f5676a = i9;
        this.f5677b = i10;
        this.f5682g = j9;
        this.f5683h = j10;
        this.f5678c = i11;
        this.f5679d = z8;
        this.f5680e = aVar;
        this.f5681f = bVarArr;
    }

    @Override // N0.a
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i9 = 0;
        while (i9 < arrayList.size()) {
            C1348K c1348k = (C1348K) arrayList.get(i9);
            b bVar2 = this.f5681f[c1348k.f16778b];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.a((C1372o[]) arrayList3.toArray(new C1372o[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f5671j[c1348k.f16779c]);
            i9++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.a((C1372o[]) arrayList3.toArray(new C1372o[0])));
        }
        return new c(this.f5676a, this.f5677b, this.f5682g, this.f5683h, this.f5678c, this.f5679d, this.f5680e, (b[]) arrayList2.toArray(new b[0]));
    }
}
