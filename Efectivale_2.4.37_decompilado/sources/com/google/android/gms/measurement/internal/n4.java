package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzfa;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.internal.measurement.zzfd;
import com.google.android.gms.internal.measurement.zzfe;
import com.google.android.gms.internal.measurement.zzfi;
import com.google.android.gms.internal.measurement.zzgq;
import com.google.android.gms.internal.measurement.zzgs;
import com.google.android.gms.internal.measurement.zzko;
import com.google.android.gms.internal.measurement.zzn;
import com.google.android.gms.internal.measurement.zzow;
import com.google.android.gms.internal.measurement.zzr;
import com.google.android.gms.internal.measurement.zzt;
import com.google.android.gms.internal.measurement.zzu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n4 extends i9 implements zzaf {

    /* renamed from: d, reason: collision with root package name */
    private final Map f8460d;

    /* renamed from: e, reason: collision with root package name */
    final Map f8461e;

    /* renamed from: f, reason: collision with root package name */
    final Map f8462f;

    /* renamed from: g, reason: collision with root package name */
    final Map f8463g;

    /* renamed from: h, reason: collision with root package name */
    private final Map f8464h;

    /* renamed from: i, reason: collision with root package name */
    private final Map f8465i;

    /* renamed from: j, reason: collision with root package name */
    final k.e f8466j;

    /* renamed from: k, reason: collision with root package name */
    final zzr f8467k;

    /* renamed from: l, reason: collision with root package name */
    private final Map f8468l;

    /* renamed from: m, reason: collision with root package name */
    private final Map f8469m;

    /* renamed from: n, reason: collision with root package name */
    private final Map f8470n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n4(u9 u9Var) {
        super(u9Var);
        this.f8460d = new k.a();
        this.f8461e = new k.a();
        this.f8462f = new k.a();
        this.f8463g = new k.a();
        this.f8464h = new k.a();
        this.f8468l = new k.a();
        this.f8469m = new k.a();
        this.f8470n = new k.a();
        this.f8465i = new k.a();
        this.f8466j = new k4(this, 20);
        this.f8467k = new l4(this);
    }

    private final zzfe m(String str, byte[] bArr) {
        Long l6;
        if (bArr == null) {
            return zzfe.zzg();
        }
        try {
            zzfe zzfeVar = (zzfe) ((zzfd) x9.C(zzfe.zze(), bArr)).zzaE();
            k3 v6 = this.f8546a.b().v();
            String str2 = null;
            if (zzfeVar.zzs()) {
                l6 = Long.valueOf(zzfeVar.zzc());
            } else {
                l6 = null;
            }
            if (zzfeVar.zzr()) {
                str2 = zzfeVar.zzh();
            }
            v6.c("Parsed config. version, gmp_app_id", l6, str2);
            return zzfeVar;
        } catch (zzko e6) {
            this.f8546a.b().w().c("Unable to merge remote config. appId", m3.z(str), e6);
            return zzfe.zzg();
        } catch (RuntimeException e7) {
            this.f8546a.b().w().c("Unable to merge remote config. appId", m3.z(str), e7);
            return zzfe.zzg();
        }
    }

    private final void n(String str, zzfd zzfdVar) {
        HashSet hashSet = new HashSet();
        k.a aVar = new k.a();
        k.a aVar2 = new k.a();
        k.a aVar3 = new k.a();
        if (zzfdVar != null) {
            zzow.zzc();
            if (this.f8546a.z().B(null, b3.f8089n0)) {
                Iterator it = zzfdVar.zzg().iterator();
                while (it.hasNext()) {
                    hashSet.add(((zzfa) it.next()).zzb());
                }
            }
            for (int i6 = 0; i6 < zzfdVar.zza(); i6++) {
                zzfb zzfbVar = (zzfb) zzfdVar.zzb(i6).zzby();
                if (zzfbVar.zzc().isEmpty()) {
                    this.f8546a.b().w().a("EventConfig contained null event name");
                } else {
                    String zzc = zzfbVar.zzc();
                    String b7 = s5.b(zzfbVar.zzc());
                    if (!TextUtils.isEmpty(b7)) {
                        zzfbVar.zzb(b7);
                        zzfdVar.zzd(i6, zzfbVar);
                    }
                    if (zzfbVar.zzf() && zzfbVar.zzd()) {
                        aVar.put(zzc, Boolean.TRUE);
                    }
                    if (zzfbVar.zzg() && zzfbVar.zze()) {
                        aVar2.put(zzfbVar.zzc(), Boolean.TRUE);
                    }
                    if (zzfbVar.zzh()) {
                        if (zzfbVar.zza() >= 2 && zzfbVar.zza() <= 65535) {
                            aVar3.put(zzfbVar.zzc(), Integer.valueOf(zzfbVar.zza()));
                        } else {
                            this.f8546a.b().w().c("Invalid sampling rate. Event name, sample rate", zzfbVar.zzc(), Integer.valueOf(zzfbVar.zza()));
                        }
                    }
                }
            }
        }
        this.f8461e.put(str, hashSet);
        this.f8462f.put(str, aVar);
        this.f8463g.put(str, aVar2);
        this.f8465i.put(str, aVar3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
    
        if (r3 == null) goto L9;
     */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0093: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:148), block:B:37:0x0093 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void o(String str) {
        Throwable th;
        Cursor cursor;
        Cursor cursor2;
        i iVar;
        String str2;
        i();
        h();
        t1.e.g(str);
        if (this.f8464h.get(str) == null) {
            l W = this.f8317b.W();
            t1.e.g(str);
            W.h();
            W.i();
            Cursor cursor3 = null;
            try {
                try {
                    cursor = W.P().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                    try {
                    } catch (SQLiteException e6) {
                        e = e6;
                        W.f8546a.b().r().c("Error querying remote config. appId", m3.z(str), e);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor3 = cursor2;
                    if (cursor3 == null) {
                        cursor3.close();
                        throw th;
                    }
                    throw th;
                }
            } catch (SQLiteException e7) {
                e = e7;
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor3 == null) {
                }
            }
            if (cursor.moveToFirst()) {
                byte[] blob = cursor.getBlob(0);
                String string = cursor.getString(1);
                if (W.f8546a.z().B(null, b3.f8111y0)) {
                    str2 = cursor.getString(2);
                } else {
                    str2 = null;
                }
                if (cursor.moveToNext()) {
                    W.f8546a.b().r().b("Got multiple records for app config, expected one. appId", m3.z(str));
                }
                if (blob != null) {
                    iVar = new i(blob, string, str2);
                    cursor.close();
                    if (iVar != null) {
                        this.f8460d.put(str, null);
                        this.f8462f.put(str, null);
                        this.f8461e.put(str, null);
                        this.f8463g.put(str, null);
                        this.f8464h.put(str, null);
                        this.f8468l.put(str, null);
                        this.f8469m.put(str, null);
                        this.f8470n.put(str, null);
                        this.f8465i.put(str, null);
                        return;
                    }
                    zzfd zzfdVar = (zzfd) m(str, iVar.f8319a).zzby();
                    n(str, zzfdVar);
                    this.f8460d.put(str, q((zzfe) zzfdVar.zzaE()));
                    this.f8464h.put(str, (zzfe) zzfdVar.zzaE());
                    p(str, (zzfe) zzfdVar.zzaE());
                    this.f8468l.put(str, zzfdVar.zze());
                    this.f8469m.put(str, iVar.f8320b);
                    this.f8470n.put(str, iVar.f8321c);
                    return;
                }
            }
            cursor.close();
            iVar = null;
            if (iVar != null) {
            }
        }
    }

    private final void p(final String str, zzfe zzfeVar) {
        if (zzfeVar.zza() != 0) {
            this.f8546a.b().v().b("EES programs found", Integer.valueOf(zzfeVar.zza()));
            zzgs zzgsVar = (zzgs) zzfeVar.zzm().get(0);
            try {
                zzc zzcVar = new zzc();
                zzcVar.zzd("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.h4
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return new zzn("internal.remoteConfig", new m4(n4.this, str));
                    }
                });
                zzcVar.zzd("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.i4
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        final n4 n4Var = n4.this;
                        final String str2 = str;
                        return new zzu("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.g4
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                n4 n4Var2 = n4.this;
                                String str3 = str2;
                                v5 R = n4Var2.f8317b.W().R(str3);
                                HashMap hashMap = new HashMap();
                                hashMap.put("platform", "android");
                                hashMap.put("package_name", str3);
                                n4Var2.f8546a.z().q();
                                hashMap.put("gmp_version", 73000L);
                                if (R != null) {
                                    String g02 = R.g0();
                                    if (g02 != null) {
                                        hashMap.put("app_version", g02);
                                    }
                                    hashMap.put("app_version_int", Long.valueOf(R.L()));
                                    hashMap.put("dynamite_version", Long.valueOf(R.U()));
                                }
                                return hashMap;
                            }
                        });
                    }
                });
                zzcVar.zzd("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.j4
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return new zzt(n4.this.f8467k);
                    }
                });
                zzcVar.zzc(zzgsVar);
                this.f8466j.d(str, zzcVar);
                this.f8546a.b().v().c("EES program loaded for appId, activities", str, Integer.valueOf(zzgsVar.zza().zza()));
                Iterator it = zzgsVar.zza().zzd().iterator();
                while (it.hasNext()) {
                    this.f8546a.b().v().b("EES program activity", ((zzgq) it.next()).zzb());
                }
                return;
            } catch (zzd unused) {
                this.f8546a.b().r().b("Failed to load EES program. appId", str);
                return;
            }
        }
        this.f8466j.e(str);
    }

    private static final Map q(zzfe zzfeVar) {
        k.a aVar = new k.a();
        if (zzfeVar != null) {
            for (zzfi zzfiVar : zzfeVar.zzn()) {
                aVar.put(zzfiVar.zzb(), zzfiVar.zzc());
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ zzc s(n4 n4Var, String str) {
        n4Var.i();
        t1.e.g(str);
        if (!n4Var.C(str)) {
            return null;
        }
        if (n4Var.f8464h.containsKey(str) && n4Var.f8464h.get(str) != null) {
            n4Var.p(str, (zzfe) n4Var.f8464h.get(str));
        } else {
            n4Var.o(str);
        }
        return (zzc) n4Var.f8466j.h().get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void A(String str) {
        h();
        this.f8464h.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean B(String str) {
        h();
        zzfe t6 = t(str);
        if (t6 == null) {
            return false;
        }
        return t6.zzq();
    }

    public final boolean C(String str) {
        zzfe zzfeVar;
        if (TextUtils.isEmpty(str) || (zzfeVar = (zzfe) this.f8464h.get(str)) == null || zzfeVar.zza() == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean D(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_internal"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean E(String str, String str2) {
        Boolean bool;
        h();
        o(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f8463g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean F(String str, String str2) {
        Boolean bool;
        h();
        o(str);
        if (D(str) && ba.W(str2)) {
            return true;
        }
        if (G(str) && ba.X(str2)) {
            return true;
        }
        Map map = (Map) this.f8462f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean G(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_public"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean H(String str, byte[] bArr, String str2, String str3) {
        i();
        h();
        t1.e.g(str);
        zzfd zzfdVar = (zzfd) m(str, bArr).zzby();
        if (zzfdVar == null) {
            return false;
        }
        n(str, zzfdVar);
        p(str, (zzfe) zzfdVar.zzaE());
        this.f8464h.put(str, (zzfe) zzfdVar.zzaE());
        this.f8468l.put(str, zzfdVar.zze());
        this.f8469m.put(str, str2);
        this.f8470n.put(str, str3);
        this.f8460d.put(str, q((zzfe) zzfdVar.zzaE()));
        this.f8317b.W().n(str, new ArrayList(zzfdVar.zzf()));
        try {
            zzfdVar.zzc();
            bArr = ((zzfe) zzfdVar.zzaE()).zzbv();
        } catch (RuntimeException e6) {
            this.f8546a.b().w().c("Unable to serialize reduced-size config. Storing full config instead. appId", m3.z(str), e6);
        }
        l W = this.f8317b.W();
        t1.e.g(str);
        W.h();
        W.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        if (W.f8546a.z().B(null, b3.f8111y0)) {
            contentValues.put("e_tag", str3);
        }
        try {
            if (W.P().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                W.f8546a.b().r().b("Failed to update remote config (got 0). appId", m3.z(str));
            }
        } catch (SQLiteException e7) {
            W.f8546a.b().r().c("Error storing remote config. appId", m3.z(str), e7);
        }
        this.f8464h.put(str, (zzfe) zzfdVar.zzaE());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean I(String str) {
        h();
        o(str);
        if (this.f8461e.get(str) != null && ((Set) this.f8461e.get(str)).contains("app_instance_id")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean J(String str) {
        h();
        o(str);
        if (this.f8461e.get(str) == null) {
            return false;
        }
        if (!((Set) this.f8461e.get(str)).contains("device_model") && !((Set) this.f8461e.get(str)).contains("device_info")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean K(String str) {
        h();
        o(str);
        if (this.f8461e.get(str) != null && ((Set) this.f8461e.get(str)).contains("enhanced_user_id")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean L(String str) {
        h();
        o(str);
        if (this.f8461e.get(str) != null && ((Set) this.f8461e.get(str)).contains("google_signals")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean M(String str) {
        h();
        o(str);
        if (this.f8461e.get(str) == null) {
            return false;
        }
        if (!((Set) this.f8461e.get(str)).contains("os_version") && !((Set) this.f8461e.get(str)).contains("device_info")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean N(String str) {
        h();
        o(str);
        if (this.f8461e.get(str) != null && ((Set) this.f8461e.get(str)).contains("user_id")) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzaf
    public final String e(String str, String str2) {
        h();
        o(str);
        Map map = (Map) this.f8460d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.i9
    protected final boolean l() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int r(String str, String str2) {
        Integer num;
        h();
        o(str);
        Map map = (Map) this.f8465i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final zzfe t(String str) {
        i();
        h();
        t1.e.g(str);
        o(str);
        return (zzfe) this.f8464h.get(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String u(String str) {
        h();
        return (String) this.f8470n.get(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String v(String str) {
        h();
        return (String) this.f8469m.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String w(String str) {
        h();
        o(str);
        return (String) this.f8468l.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Set y(String str) {
        h();
        o(str);
        return (Set) this.f8461e.get(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void z(String str) {
        h();
        this.f8469m.put(str, null);
    }
}
