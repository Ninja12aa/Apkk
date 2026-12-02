package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzfn;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfp;
import com.google.android.gms.internal.measurement.zzfq;
import com.google.android.gms.internal.measurement.zzgg;
import com.google.android.gms.internal.measurement.zzgh;
import com.google.android.gms.internal.measurement.zzgi;
import com.google.android.gms.internal.measurement.zzgj;
import com.google.android.gms.internal.measurement.zzny;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class ja {

    /* renamed from: a, reason: collision with root package name */
    private String f8365a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f8366b;

    /* renamed from: c, reason: collision with root package name */
    private zzgh f8367c;

    /* renamed from: d, reason: collision with root package name */
    private BitSet f8368d;

    /* renamed from: e, reason: collision with root package name */
    private BitSet f8369e;

    /* renamed from: f, reason: collision with root package name */
    private Map f8370f;

    /* renamed from: g, reason: collision with root package name */
    private Map f8371g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ b f8372h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ ja(b bVar, String str, ia iaVar) {
        this.f8372h = bVar;
        this.f8365a = str;
        this.f8366b = true;
        this.f8368d = new BitSet();
        this.f8369e = new BitSet();
        this.f8370f = new k.a();
        this.f8371g = new k.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ BitSet b(ja jaVar) {
        return jaVar.f8368d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzfo a(int i6) {
        ArrayList arrayList;
        List list;
        zzfn zzb = zzfo.zzb();
        zzb.zza(i6);
        zzb.zzc(this.f8366b);
        zzgh zzghVar = this.f8367c;
        if (zzghVar != null) {
            zzb.zzd(zzghVar);
        }
        zzgg zzf = zzgh.zzf();
        zzf.zzb(x9.H(this.f8368d));
        zzf.zzd(x9.H(this.f8369e));
        Map map = this.f8370f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f8370f.keySet()) {
                int intValue = num.intValue();
                Long l6 = (Long) this.f8370f.get(num);
                if (l6 != null) {
                    zzfp zzc = zzfq.zzc();
                    zzc.zzb(intValue);
                    zzc.zza(l6.longValue());
                    arrayList2.add((zzfq) zzc.zzaE());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            zzf.zza(arrayList);
        }
        Map map2 = this.f8371g;
        if (map2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.f8371g.keySet()) {
                zzgi zzd = zzgj.zzd();
                zzd.zzb(num2.intValue());
                List list2 = (List) this.f8371g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    zzd.zza(list2);
                }
                arrayList3.add((zzgj) zzd.zzaE());
            }
            list = arrayList3;
        }
        zzf.zzc(list);
        zzb.zzb(zzf);
        return (zzfo) zzb.zzaE();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(na naVar) {
        int a7 = naVar.a();
        Boolean bool = naVar.f8499c;
        if (bool != null) {
            this.f8369e.set(a7, bool.booleanValue());
        }
        Boolean bool2 = naVar.f8500d;
        if (bool2 != null) {
            this.f8368d.set(a7, bool2.booleanValue());
        }
        if (naVar.f8501e != null) {
            Map map = this.f8370f;
            Integer valueOf = Integer.valueOf(a7);
            Long l6 = (Long) map.get(valueOf);
            long longValue = naVar.f8501e.longValue() / 1000;
            if (l6 == null || longValue > l6.longValue()) {
                this.f8370f.put(valueOf, Long.valueOf(longValue));
            }
        }
        if (naVar.f8502f != null) {
            Map map2 = this.f8371g;
            Integer valueOf2 = Integer.valueOf(a7);
            List list = (List) map2.get(valueOf2);
            if (list == null) {
                list = new ArrayList();
                this.f8371g.put(valueOf2, list);
            }
            if (naVar.c()) {
                list.clear();
            }
            zzny.zzc();
            f z6 = this.f8372h.f8546a.z();
            String str = this.f8365a;
            a3 a3Var = b3.Y;
            if (z6.B(str, a3Var) && naVar.b()) {
                list.clear();
            }
            zzny.zzc();
            if (this.f8372h.f8546a.z().B(this.f8365a, a3Var)) {
                Long valueOf3 = Long.valueOf(naVar.f8502f.longValue() / 1000);
                if (!list.contains(valueOf3)) {
                    list.add(valueOf3);
                    return;
                }
                return;
            }
            list.add(Long.valueOf(naVar.f8502f.longValue() / 1000));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ ja(b bVar, String str, zzgh zzghVar, BitSet bitSet, BitSet bitSet2, Map map, Map map2, ia iaVar) {
        this.f8372h = bVar;
        this.f8365a = str;
        this.f8368d = bitSet;
        this.f8369e = bitSet2;
        this.f8370f = map;
        this.f8371g = new k.a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.f8371g.put(num, arrayList);
        }
        this.f8366b = false;
        this.f8367c = zzghVar;
    }
}
