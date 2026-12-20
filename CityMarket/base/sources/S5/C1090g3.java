package S5;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1090g3 extends p080f0.g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1151o3 f7298g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1090g3(C1151o3 c1151o3, int i10) {
        super(20);
        Objects.requireNonNull(c1151o3);
        this.f7298g = c1151o3;
    }

    @Override // p080f0.g
    public final Object a(Object obj) {
        String str = (String) obj;
        C3247p.e(str);
        C1151o3 c1151o3 = this.f7298g;
        c1151o3.i();
        C3247p.e(str);
        com.google.android.gms.internal.measurement.G6 g10 = c1151o3.f7088b.f7507c;
        p6.V(g10);
        com.google.android.gms.internal.measurement.A6 a6O = g10.o(str);
        if (a6O == null) {
            return null;
        }
        N2 n10 = c1151o3.f7124a.f7580f;
        C1178s3.m(n10);
        n10.f7003n.b(str, "Populate EES config from database on cache miss. appId");
        c1151o3.o(str, c1151o3.p(str, a6O.f17276a));
        C1090g3 c1090g3 = c1151o3.f7472k;
        c1090g3.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (c1090g3.f27208c) {
            try {
                Set<Map.Entry> setEntrySet = c1090g3.f27207b.f27430a.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "map.entries");
                for (Map.Entry entry : setEntrySet) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return (com.google.android.gms.internal.measurement.Z4) linkedHashMap.get(str);
    }
}
