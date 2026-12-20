package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC2395t;
import com.google.common.collect.C2385i;
import java.util.ArrayList;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.xf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1954xf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f18482a = new WeakHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f18483b = new WeakHashMap();

    public static void a(Throwable th) {
        Throwable cause;
        eg egVar;
        Vf vfZzb;
        WeakHashMap weakHashMap = f18483b;
        synchronized (weakHashMap) {
            cause = th;
            while (cause != null) {
                try {
                    if (weakHashMap.containsKey(cause)) {
                        break;
                    } else {
                        cause = cause.getCause();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            weakHashMap.put(th, Boolean.valueOf(cause != null));
        }
        if (cause != null) {
            return;
        }
        WeakHashMap weakHashMap2 = f18482a;
        synchronized (weakHashMap2) {
            Throwable cause2 = th;
            while (cause2 != null) {
                try {
                    if (weakHashMap2.containsKey(cause2)) {
                        break;
                    } else {
                        cause2 = cause2.getCause();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (cause2 == null) {
                egVar = null;
            } else {
                Yf yf = (Yf) weakHashMap2.get(cause2);
                weakHashMap2.put(th, yf);
                egVar = new eg(cause2, yf);
            }
        }
        if (egVar != null || (vfZzb = Cf.b().f17749b) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (vfZzb = Cf.b().f17749b; vfZzb != null; vfZzb = vfZzb.zzb()) {
            arrayList.add(vfZzb);
        }
        C1852rf c1852rf = new C1852rf();
        UUID uuidZzc = ((Vf) arrayList.get(0)).zzc();
        if (uuidZzc == null) {
            throw new NullPointerException("Null rootTraceId");
        }
        c1852rf.f18313c = uuidZzc;
        ((Vf) arrayList.get(0)).getClass();
        c1852rf.f18314d = -1L;
        c1852rf.f18315e = (byte) 1;
        int size = arrayList.size();
        AbstractC2395t.b bVar = AbstractC2395t.f20876b;
        C2385i.b(size, "expectedSize");
        AbstractC2395t.a aVar = new AbstractC2395t.a(size);
        int size2 = arrayList.size();
        C2385i.b(size2, "expectedSize");
        AbstractC2395t.a aVar2 = new AbstractC2395t.a(size2);
        for (Vf vf : com.google.common.collect.H.a(arrayList)) {
            aVar2.e(vf.zze());
            aVar.e(vf.zzh());
        }
        WeakHashMap weakHashMap3 = f18482a;
        synchronized (weakHashMap3) {
            try {
                com.google.common.collect.V vF = aVar2.f();
                if (vF == null) {
                    throw new NullPointerException("Null spansNames");
                }
                c1852rf.f18311a = vF;
                com.google.common.collect.V vF2 = aVar.f();
                if (vF2 == null) {
                    throw new NullPointerException("Null extras");
                }
                c1852rf.f18312b = vF2;
                weakHashMap3.put(th, c1852rf.a());
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
