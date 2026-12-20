package com.google.android.gms.measurement.internal;

import android.util.Log;
import androidx.collection.a;
import com.google.android.gms.internal.measurement.zzlr;
import com.google.maps.android.BuildConfig;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes2.dex */
final class zzv extends zzw {
    final /* synthetic */ zzy zza;
    private final com.google.android.gms.internal.measurement.zzbx zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzv(zzy zzyVar, String str, int i10, com.google.android.gms.internal.measurement.zzbx zzbxVar) {
        super(str, i10);
        this.zza = zzyVar;
        this.zzh = zzbxVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzw
    final int zza() {
        return this.zzh.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzw
    final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzw
    final boolean zzc() {
        return this.zzh.zzg();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x010e, code lost:
    
        if (r2.booleanValue() == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0110, code lost:
    
        r5 = java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x03d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03ca  */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean zzd(Long l10, Long l11, com.google.android.gms.internal.measurement.zzdc zzdcVar, long j10, zzao zzaoVar, boolean z10) {
        zzek zze;
        String zzc;
        String str;
        zzek zze2;
        String zzc2;
        String zzd;
        String str2;
        Boolean zzi;
        String zzb;
        String str3;
        zzlr.zzb();
        boolean zzn = this.zza.zzs.zzc().zzn(this.zzb, zzea.zzZ);
        long j11 = this.zzh.zzm() ? zzaoVar.zze : j10;
        r5 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        Boolean bool = null;
        if (Log.isLoggable(this.zza.zzs.zzau().zzn(), 2)) {
            this.zza.zzs.zzau().zzk().zzd("Evaluating filter. audience, filter, event", Integer.valueOf(this.zzc), this.zzh.zza() ? Integer.valueOf(this.zzh.zzb()) : null, this.zza.zzs.zzm().zzc(this.zzh.zzc()));
            this.zza.zzs.zzau().zzk().zzb("Filter definition", this.zza.zzf.zzm().zzi(this.zzh));
        }
        if (!this.zzh.zza() || this.zzh.zzb() > 256) {
            this.zza.zzs.zzau().zze().zzc("Invalid event filter ID. appId, id", zzem.zzl(this.zzb), String.valueOf(this.zzh.zza() ? Integer.valueOf(this.zzh.zzb()) : null));
            return false;
        }
        boolean z11 = this.zzh.zzi() || this.zzh.zzj() || this.zzh.zzm();
        if (z10 && !z11) {
            this.zza.zzs.zzau().zzk().zzc("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzc), this.zzh.zza() ? Integer.valueOf(this.zzh.zzb()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.zzbx zzbxVar = this.zzh;
        String zzd2 = zzdcVar.zzd();
        if (zzbxVar.zzg()) {
            Boolean zzg = zzw.zzg(j11, zzbxVar.zzh());
            if (zzg != null) {
            }
            this.zza.zzs.zzau().zzk().zzb("Event filter result", bool != null ? BuildConfig.TRAVIS : bool);
            if (bool != null) {
                return false;
            }
            Boolean bool2 = Boolean.TRUE;
            this.zzd = bool2;
            if (!bool.booleanValue()) {
                return true;
            }
            this.zze = bool2;
            if (z11 && zzdcVar.zze()) {
                Long valueOf = Long.valueOf(zzdcVar.zzf());
                if (this.zzh.zzj()) {
                    if (zzn && this.zzh.zzg()) {
                        valueOf = l10;
                    }
                    this.zzg = valueOf;
                } else {
                    if (zzn && this.zzh.zzg()) {
                        valueOf = l11;
                    }
                    this.zzf = valueOf;
                }
            }
            return true;
        }
        HashSet hashSet = new HashSet();
        Iterator<com.google.android.gms.internal.measurement.zzbz> it = zzbxVar.zzd().iterator();
        while (true) {
            if (it.hasNext()) {
                com.google.android.gms.internal.measurement.zzbz next = it.next();
                if (next.zzh().isEmpty()) {
                    zze = this.zza.zzs.zzau().zze();
                    zzc = this.zza.zzs.zzm().zzc(zzd2);
                    str = "null or empty param name in filter. event";
                    break;
                }
                hashSet.add(next.zzh());
            } else {
                a aVar = new a();
                Iterator<com.google.android.gms.internal.measurement.zzdg> it2 = zzdcVar.zza().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        Iterator<com.google.android.gms.internal.measurement.zzbz> it3 = zzbxVar.zzd().iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                bool = Boolean.TRUE;
                                break;
                            }
                            com.google.android.gms.internal.measurement.zzbz next2 = it3.next();
                            boolean z12 = next2.zze() && next2.zzf();
                            String zzh = next2.zzh();
                            if (zzh.isEmpty()) {
                                zze = this.zza.zzs.zzau().zze();
                                zzc = this.zza.zzs.zzm().zzc(zzd2);
                                str = "Event has empty param name. event";
                                break;
                            }
                            Object obj = aVar.get(zzh);
                            if (obj instanceof Long) {
                                if (!next2.zzc()) {
                                    zze2 = this.zza.zzs.zzau().zze();
                                    zzc2 = this.zza.zzs.zzm().zzc(zzd2);
                                    zzd = this.zza.zzs.zzm().zzd(zzh);
                                    str2 = "No number filter for long param. event, param";
                                    break;
                                }
                                Boolean zzg2 = zzw.zzg(((Long) obj).longValue(), next2.zzd());
                                if (zzg2 == null) {
                                    break;
                                }
                                if (zzg2.booleanValue() == z12) {
                                    break;
                                }
                            } else if (obj instanceof Double) {
                                if (!next2.zzc()) {
                                    zze2 = this.zza.zzs.zzau().zze();
                                    zzc2 = this.zza.zzs.zzm().zzc(zzd2);
                                    zzd = this.zza.zzs.zzm().zzd(zzh);
                                    str2 = "No number filter for double param. event, param";
                                    break;
                                }
                                Boolean zzh2 = zzw.zzh(((Double) obj).doubleValue(), next2.zzd());
                                if (zzh2 == null) {
                                    break;
                                }
                                if (zzh2.booleanValue() == z12) {
                                    break;
                                }
                            } else if (obj instanceof String) {
                                if (!next2.zza()) {
                                    if (!next2.zzc()) {
                                        zze2 = this.zza.zzs.zzau().zze();
                                        zzc2 = this.zza.zzs.zzm().zzc(zzd2);
                                        zzd = this.zza.zzs.zzm().zzd(zzh);
                                        str2 = "No filter for String param. event, param";
                                        break;
                                    }
                                    String str4 = (String) obj;
                                    if (!zzkk.zzl(str4)) {
                                        zze2 = this.zza.zzs.zzau().zze();
                                        zzc2 = this.zza.zzs.zzm().zzc(zzd2);
                                        zzd = this.zza.zzs.zzm().zzd(zzh);
                                        str2 = "Invalid param value for number filter. event, param";
                                        break;
                                    }
                                    zzi = zzw.zzi(str4, next2.zzd());
                                } else {
                                    zzi = zzw.zzf((String) obj, next2.zzb(), this.zza.zzs.zzau());
                                }
                                if (zzi == null) {
                                    break;
                                }
                                if (zzi.booleanValue() == z12) {
                                    break;
                                }
                            } else {
                                zzem zzau = this.zza.zzs.zzau();
                                if (obj == null) {
                                    zzau.zzk().zzc("Missing param for filter. event, param", this.zza.zzs.zzm().zzc(zzd2), this.zza.zzs.zzm().zzd(zzh));
                                } else {
                                    zze2 = zzau.zze();
                                    zzc2 = this.zza.zzs.zzm().zzc(zzd2);
                                    zzd = this.zza.zzs.zzm().zzd(zzh);
                                    str2 = "Unknown param type. event, param";
                                }
                            }
                        }
                    } else {
                        com.google.android.gms.internal.measurement.zzdg next3 = it2.next();
                        if (hashSet.contains(next3.zzb())) {
                            if (next3.zze()) {
                                zzb = next3.zzb();
                                if (next3.zze()) {
                                    str3 = Long.valueOf(next3.zzf());
                                    aVar.put(zzb, str3);
                                }
                                str3 = null;
                                aVar.put(zzb, str3);
                            } else {
                                if (!next3.zzi()) {
                                    if (!next3.zzc()) {
                                        zze2 = this.zza.zzs.zzau().zze();
                                        zzc2 = this.zza.zzs.zzm().zzc(zzd2);
                                        zzd = this.zza.zzs.zzm().zzd(next3.zzb());
                                        str2 = "Unknown value for param. event, param";
                                        break;
                                    }
                                    zzb = next3.zzb();
                                    str3 = next3.zzd();
                                } else {
                                    zzb = next3.zzb();
                                    if (next3.zzi()) {
                                        str3 = Double.valueOf(next3.zzj());
                                    }
                                    str3 = null;
                                }
                                aVar.put(zzb, str3);
                            }
                        }
                    }
                }
                zze2.zzc(str2, zzc2, zzd);
            }
        }
        zze.zzb(str, zzc);
        this.zza.zzs.zzau().zzk().zzb("Event filter result", bool != null ? BuildConfig.TRAVIS : bool);
        if (bool != null) {
        }
    }
}
