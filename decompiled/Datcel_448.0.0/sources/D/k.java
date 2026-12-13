package D;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public m f1225a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f1226b;

    public static long a(f fVar, long j9) {
        m mVar = fVar.f1216d;
        if (mVar instanceof i) {
            return j9;
        }
        ArrayList arrayList = fVar.f1223k;
        int size = arrayList.size();
        long j10 = j9;
        for (int i9 = 0; i9 < size; i9++) {
            d dVar = (d) arrayList.get(i9);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f1216d != mVar) {
                    j10 = Math.min(j10, a(fVar2, fVar2.f1218f + j9));
                }
            }
        }
        if (fVar != mVar.f1236i) {
            return j10;
        }
        long j11 = mVar.j();
        long j12 = j9 - j11;
        return Math.min(Math.min(j10, a(mVar.f1235h, j12)), j12 - r9.f1218f);
    }

    public static long b(f fVar, long j9) {
        m mVar = fVar.f1216d;
        if (mVar instanceof i) {
            return j9;
        }
        ArrayList arrayList = fVar.f1223k;
        int size = arrayList.size();
        long j10 = j9;
        for (int i9 = 0; i9 < size; i9++) {
            d dVar = (d) arrayList.get(i9);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f1216d != mVar) {
                    j10 = Math.max(j10, b(fVar2, fVar2.f1218f + j9));
                }
            }
        }
        if (fVar != mVar.f1235h) {
            return j10;
        }
        long j11 = mVar.j();
        long j12 = j9 + j11;
        return Math.max(Math.max(j10, b(mVar.f1236i, j12)), j12 - r9.f1218f);
    }
}
