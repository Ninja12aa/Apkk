package p197m7;

import S5.S4;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.BinderC1707j5;
import com.google.android.gms.internal.measurement.C1573b6;
import com.google.android.gms.internal.measurement.C1675h6;
import com.google.android.gms.internal.measurement.C1860s6;
import com.google.android.gms.internal.measurement.E5;
import com.google.android.gms.internal.measurement.F5;
import com.google.android.gms.internal.measurement.G5;
import com.google.android.gms.internal.measurement.O5;
import com.google.android.gms.internal.measurement.P5;
import com.google.android.gms.internal.measurement.S5;
import com.google.android.gms.internal.measurement.T5;
import com.google.android.gms.internal.measurement.V5;
import com.google.android.gms.internal.measurement.W5;
import com.google.android.gms.internal.measurement.X5;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements S4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f33389a;

    public d(C1860s6 c1860s6) {
        this.f33389a = c1860s6;
    }

    @Override // S5.S4
    public final String a() {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        c1860s6.a(new W5(c1860s6, binderC1707j5));
        return binderC1707j5.M3(500L);
    }

    @Override // S5.S4
    public final void b(String str, String str2, Bundle bundle) {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        c1860s6.a(new C1675h6(c1860s6, null, null, str, str2, bundle, true, true));
    }

    @Override // S5.S4
    public final void c(Bundle bundle) {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        c1860s6.a(new E5(c1860s6, bundle));
    }

    @Override // S5.S4
    public final long d() {
        return this.f33389a.d();
    }

    @Override // S5.S4
    public final String e() {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        c1860s6.a(new S5(c1860s6, binderC1707j5));
        return binderC1707j5.M3(500L);
    }

    @Override // S5.S4
    public final void f(String str) {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        c1860s6.a(new P5(c1860s6, str));
    }

    @Override // S5.S4
    public final void g(String str) {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        c1860s6.a(new O5(c1860s6, str));
    }

    @Override // S5.S4
    public final void h(String str, String str2, Bundle bundle) {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        c1860s6.a(new F5(c1860s6, str, str2, bundle));
    }

    @Override // S5.S4
    public final String i() {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        c1860s6.a(new T5(c1860s6, binderC1707j5));
        return binderC1707j5.M3(50L);
    }

    @Override // S5.S4
    public final List j(String str, String str2) {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        c1860s6.a(new G5(c1860s6, str, str2, binderC1707j5));
        List list = (List) BinderC1707j5.U3(binderC1707j5.T3(5000L), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    @Override // S5.S4
    public final int k(String str) {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        c1860s6.a(new C1573b6(c1860s6, str, binderC1707j5));
        Integer num = (Integer) BinderC1707j5.U3(binderC1707j5.T3(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    @Override // S5.S4
    public final Map l(String str, String str2, boolean z10) {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        c1860s6.a(new X5(c1860s6, str, str2, z10, binderC1707j5));
        Bundle bundleT3 = binderC1707j5.T3(5000L);
        if (bundleT3 == null || bundleT3.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(bundleT3.size());
        for (String str3 : bundleT3.keySet()) {
            Object obj = bundleT3.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    @Override // S5.S4
    public final String zzh() {
        C1860s6 c1860s6 = this.f33389a;
        c1860s6.getClass();
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        c1860s6.a(new V5(c1860s6, binderC1707j5));
        return binderC1707j5.M3(500L);
    }
}
