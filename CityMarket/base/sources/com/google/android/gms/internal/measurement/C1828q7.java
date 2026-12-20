package com.google.android.gms.internal.measurement;

import com.google.common.collect.C2401z;
import com.google.common.collect.MapMaker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1828q7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.common.collect.A f18269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f18270b;

    static {
        MapMaker mapMaker = new C2401z().f20899a;
        mapMaker.d();
        f18269a = new com.google.common.collect.A(mapMaker);
        f18270b = false;
    }

    public static void a(String str, int i10, List list) {
        if (list.size() == i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires " + i10 + " parameters found " + list.size());
    }

    public static void b(String str, int i10, List list) {
        if (list.size() >= i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at least " + i10 + " parameters found " + list.size());
    }

    public static void c(String str, int i10, ArrayList arrayList) {
        if (arrayList.size() <= i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at most " + i10 + " parameters found " + arrayList.size());
    }

    public static boolean d(InterfaceC1858s4 interfaceC1858s4) {
        if (interfaceC1858s4 == null) {
            return false;
        }
        Double dZzd = interfaceC1858s4.zzd();
        return !dZzd.isNaN() && dZzd.doubleValue() >= 0.0d && dZzd.equals(Double.valueOf(Math.floor(dZzd.doubleValue())));
    }

    public static zzbk e(String str) {
        zzbk zzbkVarZza = null;
        if (str != null && !str.isEmpty()) {
            zzbkVarZza = zzbk.zza(Integer.parseInt(str));
        }
        if (zzbkVarZza != null) {
            return zzbkVarZza;
        }
        throw new IllegalArgumentException(B.l.k("Unsupported commandId ", str));
    }

    public static boolean f(InterfaceC1858s4 interfaceC1858s4, InterfaceC1858s4 interfaceC1858s5) {
        if (!interfaceC1858s4.getClass().equals(interfaceC1858s5.getClass())) {
            return false;
        }
        if ((interfaceC1858s4 instanceof C1943x4) || (interfaceC1858s4 instanceof C1825q4)) {
            return true;
        }
        if (interfaceC1858s4 instanceof C1839r2) {
            if (Double.isNaN(interfaceC1858s4.zzd().doubleValue()) || Double.isNaN(interfaceC1858s5.zzd().doubleValue())) {
                return false;
            }
            return interfaceC1858s4.zzd().equals(interfaceC1858s5.zzd());
        }
        if (interfaceC1858s4 instanceof C1926w4) {
            return interfaceC1858s4.zzc().equals(interfaceC1858s5.zzc());
        }
        if (interfaceC1858s4 instanceof C1889u1) {
            return interfaceC1858s4.zze().equals(interfaceC1858s5.zze());
        }
        return interfaceC1858s4 == interfaceC1858s5;
    }

    public static int g(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10) || d10 == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d10 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d10))) % 4.294967296E9d);
    }

    public static double h(double d10) {
        if (Double.isNaN(d10)) {
            return 0.0d;
        }
        if (Double.isInfinite(d10) || d10 == 0.0d || d10 == 0.0d) {
            return d10;
        }
        return ((double) (d10 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d10));
    }

    public static Object i(InterfaceC1858s4 interfaceC1858s4) {
        if (InterfaceC1858s4.f18328Y2.equals(interfaceC1858s4)) {
            return null;
        }
        if (InterfaceC1858s4.f18327X2.equals(interfaceC1858s4)) {
            return "";
        }
        if (interfaceC1858s4 instanceof C1808p4) {
            return j((C1808p4) interfaceC1858s4);
        }
        if (!(interfaceC1858s4 instanceof X0)) {
            return !interfaceC1858s4.zzd().isNaN() ? interfaceC1858s4.zzd() : interfaceC1858s4.zzc();
        }
        ArrayList arrayList = new ArrayList();
        X0 x10 = (X0) interfaceC1858s4;
        x10.getClass();
        B0 b10 = new B0(x10);
        while (b10.hasNext()) {
            Object objI = i((InterfaceC1858s4) b10.next());
            if (objI != null) {
                arrayList.add(objI);
            }
        }
        return arrayList;
    }

    public static HashMap j(C1808p4 c1808p4) {
        HashMap map = new HashMap();
        for (String str : new ArrayList(c1808p4.f18225a.keySet())) {
            Object objI = i(c1808p4.b(str));
            if (objI != null) {
                map.put(str, objI);
            }
        }
        return map;
    }

    public static void k(P6 p10) {
        int iG = g(p10.g("runtime.counter").zzd().doubleValue() + 1.0d);
        if (iG > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        p10.e("runtime.counter", new C1839r2(Double.valueOf(iG)));
    }
}
