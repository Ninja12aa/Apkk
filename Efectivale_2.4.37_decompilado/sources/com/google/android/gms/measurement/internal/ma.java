package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.google.android.gms.internal.measurement.zzej;
import com.google.android.gms.internal.measurement.zzel;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzny;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class ma extends na {

    /* renamed from: g, reason: collision with root package name */
    private final zzej f8449g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ b f8450h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma(b bVar, String str, int i6, zzej zzejVar) {
        super(str, i6);
        this.f8450h = bVar;
        this.f8449g = zzejVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.na
    public final int a() {
        return this.f8449g.zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.na
    public final boolean b() {
        return this.f8449g.zzo();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.na
    public final boolean c() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x03f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(Long l6, Long l7, zzfs zzfsVar, long j6, r rVar, boolean z6) {
        Boolean i6;
        zzny.zzc();
        boolean B = this.f8450h.f8546a.z().B(this.f8497a, b3.Y);
        long j7 = this.f8449g.zzn() ? rVar.f8591e : j6;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        Boolean bool = null;
        if (Log.isLoggable(this.f8450h.f8546a.b().C(), 2)) {
            this.f8450h.f8546a.b().v().d("Evaluating filter. audience, filter, event", Integer.valueOf(this.f8498b), this.f8449g.zzp() ? Integer.valueOf(this.f8449g.zzb()) : null, this.f8450h.f8546a.D().d(this.f8449g.zzg()));
            this.f8450h.f8546a.b().v().b("Filter definition", this.f8450h.f8317b.g0().E(this.f8449g));
        }
        if (!this.f8449g.zzp() || this.f8449g.zzb() > 256) {
            this.f8450h.f8546a.b().w().c("Invalid event filter ID. appId, id", m3.z(this.f8497a), String.valueOf(this.f8449g.zzp() ? Integer.valueOf(this.f8449g.zzb()) : null));
            return false;
        }
        Object[] objArr = this.f8449g.zzk() || this.f8449g.zzm() || this.f8449g.zzn();
        if (z6 && objArr == false) {
            this.f8450h.f8546a.b().v().c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f8498b), this.f8449g.zzp() ? Integer.valueOf(this.f8449g.zzb()) : null);
            return true;
        }
        zzej zzejVar = this.f8449g;
        String zzh = zzfsVar.zzh();
        if (zzejVar.zzo()) {
            Boolean h6 = na.h(j7, zzejVar.zzf());
            if (h6 != null) {
                if (!h6.booleanValue()) {
                    bool = Boolean.FALSE;
                }
            }
            this.f8450h.f8546a.b().v().b("Event filter result", bool != null ? "null" : bool);
            if (bool != null) {
                return false;
            }
            Boolean bool2 = Boolean.TRUE;
            this.f8499c = bool2;
            if (!bool.booleanValue()) {
                return true;
            }
            this.f8500d = bool2;
            if (objArr != false && zzfsVar.zzu()) {
                Long valueOf = Long.valueOf(zzfsVar.zzd());
                if (this.f8449g.zzm()) {
                    if (!B || !this.f8449g.zzo()) {
                        l6 = valueOf;
                    }
                    this.f8502f = l6;
                } else {
                    if (B && this.f8449g.zzo()) {
                        valueOf = l7;
                    }
                    this.f8501e = valueOf;
                }
            }
            return true;
        }
        HashSet hashSet = new HashSet();
        Iterator it = zzejVar.zzh().iterator();
        while (true) {
            if (it.hasNext()) {
                zzel zzelVar = (zzel) it.next();
                if (zzelVar.zze().isEmpty()) {
                    this.f8450h.f8546a.b().w().b("null or empty param name in filter. event", this.f8450h.f8546a.D().d(zzh));
                    break;
                }
                hashSet.add(zzelVar.zze());
            } else {
                k.a aVar = new k.a();
                Iterator it2 = zzfsVar.zzi().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        zzfw zzfwVar = (zzfw) it2.next();
                        if (hashSet.contains(zzfwVar.zzg())) {
                            if (zzfwVar.zzw()) {
                                aVar.put(zzfwVar.zzg(), zzfwVar.zzw() ? Long.valueOf(zzfwVar.zzd()) : null);
                            } else if (zzfwVar.zzu()) {
                                aVar.put(zzfwVar.zzg(), zzfwVar.zzu() ? Double.valueOf(zzfwVar.zza()) : null);
                            } else if (zzfwVar.zzy()) {
                                aVar.put(zzfwVar.zzg(), zzfwVar.zzh());
                            } else {
                                this.f8450h.f8546a.b().w().c("Unknown value for param. event, param", this.f8450h.f8546a.D().d(zzh), this.f8450h.f8546a.D().e(zzfwVar.zzg()));
                                break;
                            }
                        }
                    } else {
                        Iterator it3 = zzejVar.zzh().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                zzel zzelVar2 = (zzel) it3.next();
                                boolean z7 = zzelVar2.zzh() && zzelVar2.zzg();
                                String zze = zzelVar2.zze();
                                if (zze.isEmpty()) {
                                    this.f8450h.f8546a.b().w().b("Event has empty param name. event", this.f8450h.f8546a.D().d(zzh));
                                    break;
                                }
                                Object obj = aVar.get(zze);
                                if (obj instanceof Long) {
                                    if (!zzelVar2.zzi()) {
                                        this.f8450h.f8546a.b().w().c("No number filter for long param. event, param", this.f8450h.f8546a.D().d(zzh), this.f8450h.f8546a.D().e(zze));
                                        break;
                                    }
                                    Boolean h7 = na.h(((Long) obj).longValue(), zzelVar2.zzc());
                                    if (h7 == null) {
                                        break;
                                    }
                                    if (h7.booleanValue() == z7) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj instanceof Double) {
                                    if (!zzelVar2.zzi()) {
                                        this.f8450h.f8546a.b().w().c("No number filter for double param. event, param", this.f8450h.f8546a.D().d(zzh), this.f8450h.f8546a.D().e(zze));
                                        break;
                                    }
                                    Boolean g6 = na.g(((Double) obj).doubleValue(), zzelVar2.zzc());
                                    if (g6 == null) {
                                        break;
                                    }
                                    if (g6.booleanValue() == z7) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj instanceof String) {
                                    if (zzelVar2.zzk()) {
                                        i6 = na.f((String) obj, zzelVar2.zzd(), this.f8450h.f8546a.b());
                                    } else if (zzelVar2.zzi()) {
                                        String str = (String) obj;
                                        if (x9.N(str)) {
                                            i6 = na.i(str, zzelVar2.zzc());
                                        } else {
                                            this.f8450h.f8546a.b().w().c("Invalid param value for number filter. event, param", this.f8450h.f8546a.D().d(zzh), this.f8450h.f8546a.D().e(zze));
                                            break;
                                        }
                                    } else {
                                        this.f8450h.f8546a.b().w().c("No filter for String param. event, param", this.f8450h.f8546a.D().d(zzh), this.f8450h.f8546a.D().e(zze));
                                        break;
                                    }
                                    if (i6 == null) {
                                        break;
                                    }
                                    if (i6.booleanValue() == z7) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj == null) {
                                    this.f8450h.f8546a.b().v().c("Missing param for filter. event, param", this.f8450h.f8546a.D().d(zzh), this.f8450h.f8546a.D().e(zze));
                                    bool = Boolean.FALSE;
                                } else {
                                    this.f8450h.f8546a.b().w().c("Unknown param type. event, param", this.f8450h.f8546a.D().d(zzh), this.f8450h.f8546a.D().e(zze));
                                }
                            } else {
                                bool = Boolean.TRUE;
                                break;
                            }
                        }
                    }
                }
            }
        }
        this.f8450h.f8546a.b().v().b("Event filter result", bool != null ? "null" : bool);
        if (bool != null) {
        }
    }
}
