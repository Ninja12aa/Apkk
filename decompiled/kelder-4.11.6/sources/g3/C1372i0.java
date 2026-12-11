package g3;

import com.google.android.gms.internal.measurement.Q2;
import h0.C1438i;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: g3.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1372i0 extends C1438i {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1378k0 f9595g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1372i0(C1378k0 c1378k0) {
        super(20);
        Objects.requireNonNull(c1378k0);
        this.f9595g = c1378k0;
    }

    @Override // h0.C1438i
    public final Object a(Object obj) {
        String str = (String) obj;
        F2.C.e(str);
        C1378k0 c1378k0 = this.f9595g;
        c1378k0.D();
        F2.C.e(str);
        C1383m c1383m = c1378k0.f9019T.f9220U;
        N1.T(c1383m);
        B.B0 K02 = c1383m.K0(str);
        if (K02 == null) {
            return null;
        }
        X x6 = ((C1396q0) c1378k0.f2277S).f9713X;
        C1396q0.i(x6);
        x6.f9403f0.b(str, "Populate EES config from database on cache miss. appId");
        c1378k0.K(str, c1378k0.L(str, (byte[]) K02.f63T));
        C1372i0 c1372i0 = c1378k0.f9625c0;
        c1372i0.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (c1372i0.f9893c) {
            Set<Map.Entry> entrySet = ((LinkedHashMap) c1372i0.f9892b.f3142T).entrySet();
            kotlin.jvm.internal.l.e(entrySet, "map.entries");
            for (Map.Entry entry : entrySet) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (Q2) linkedHashMap.get(str);
    }
}
