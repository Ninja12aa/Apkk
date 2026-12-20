package com.google.android.gms.internal.measurement;

import S5.C1181t;
import S5.C1198v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class N6 implements Q6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S5.R4 f17585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f17586c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f17587d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17588e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public L6 f17589f;

    public N6(S5.R4 r10) {
        this.f17585b = r10;
    }

    @Override // com.google.android.gms.internal.measurement.Q6
    public final synchronized void a(String str, String str2) {
        b("param_dropped_count", str2, 1, 0L);
    }

    public final synchronized void b(String str, String str2, int i10, long j10) {
        try {
            HashMap map = this.f17586c;
            Map map2 = (Map) map.get(str);
            if (map2 == null) {
                map2 = new HashMap();
                map.put(str, map2);
            }
            if (str2 == null) {
                str2 = "";
            }
            Integer num = (Integer) map2.get(str2);
            map2.put(str2, Integer.valueOf(num == null ? i10 : num.intValue() + i10));
            S5.R4 r10 = this.f17585b;
            if (r10.f7124a.f7578d.q(null, C1198v2.f7746k1) && j10 != 0) {
                HashMap map3 = this.f17587d;
                Map map4 = (Map) map3.get(str);
                if (map4 == null) {
                    map4 = new HashMap();
                    map3.put(str, map4);
                }
                Long l9 = (Long) map4.get(str2);
                if (l9 != null) {
                    j10 += l9.longValue();
                }
                map4.put(str2, Long.valueOf(j10));
            }
            int i11 = this.f17588e + i10;
            this.f17588e = i11;
            if (i11 >= 50) {
                L6 l10 = this.f17589f;
                if (l10 != null) {
                    l10.d();
                }
                r10.e().q(new Runnable() { // from class: com.google.android.gms.internal.measurement.M6
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f17569a.c();
                    }
                });
                return;
            }
            if (this.f17589f == null) {
                this.f17589f = new L6(this, this.f17585b);
            }
            if (this.f17589f.c()) {
                return;
            }
            if (this.f17589f == null) {
                this.f17589f = new L6(this, this.f17585b);
            }
            this.f17589f.b(5000L);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        this.f17585b.g();
        synchronized (this) {
            try {
                L6 l9 = this.f17589f;
                if (l9 != null) {
                    l9.d();
                }
                HashMap map = this.f17586c;
                if (map.isEmpty()) {
                    this.f17587d.clear();
                    return;
                }
                S5.R4 r10 = this.f17585b;
                Map map2 = null;
                boolean zQ = r10.f7124a.f7578d.q(null, C1198v2.f7746k1);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    Map map3 = zQ ? (Map) this.f17587d.get(str) : map2;
                    for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                        String str2 = (String) entry2.getKey();
                        int iIntValue = ((Integer) entry2.getValue()).intValue();
                        if (zQ) {
                            long jLongValue = 0;
                            if (map3 != null && map3.containsKey(str2)) {
                                jLongValue = ((Long) map3.get(str2)).longValue();
                            }
                            arrayList.add(new C1181t(str, str2, iIntValue, jLongValue));
                        } else {
                            arrayList.add(new C1181t(str, str2, iIntValue, 0L));
                        }
                        map2 = null;
                    }
                }
                map.clear();
                this.f17587d.clear();
                this.f17588e = 0;
                r10.f7124a.q().z(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
