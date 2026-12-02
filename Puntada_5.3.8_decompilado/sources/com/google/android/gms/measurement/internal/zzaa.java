package com.google.android.gms.measurement.internal;

import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.zzff$zzb;
import com.google.android.gms.internal.measurement.zzff$zzc;
import com.google.android.gms.internal.measurement.zzfn$zzf;
import com.google.android.gms.internal.measurement.zzfn$zzh;
import com.google.android.gms.internal.measurement.zzoc;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzaa extends zzz {
    private zzff$zzb zzg;
    private final /* synthetic */ zzu zzh;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzz
    public final int zza() {
        return this.zzg.zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzz
    public final boolean zzc() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaa(zzu zzuVar, String str, int i, zzff$zzb zzff_zzb) {
        super(str, i);
        this.zzh = zzuVar;
        this.zzg = zzff_zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzz
    public final boolean zzb() {
        return this.zzg.zzk();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x03b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zza(Long l, Long l2, zzfn$zzf zzfn_zzf, long j, zzaz zzazVar, boolean z) {
        Boolean zza;
        boolean z2 = zzoc.zza() && this.zzh.zze().zzf(this.zza, zzbf.zzbk);
        long j2 = this.zzg.zzj() ? zzazVar.zze : j;
        r7 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        Boolean bool = null;
        if (this.zzh.zzj().zza(2)) {
            this.zzh.zzj().zzp().zza("Evaluating filter. audience, filter, event", Integer.valueOf(this.zzb), this.zzg.zzl() ? Integer.valueOf(this.zzg.zzb()) : null, this.zzh.zzi().zza(this.zzg.zzf()));
            this.zzh.zzj().zzp().zza("Filter definition", this.zzh.g_().zza(this.zzg));
        }
        if (!this.zzg.zzl() || this.zzg.zzb() > 256) {
            this.zzh.zzj().zzu().zza("Invalid event filter ID. appId, id", zzfw.zza(this.zza), String.valueOf(this.zzg.zzl() ? Integer.valueOf(this.zzg.zzb()) : null));
            return false;
        }
        boolean z3 = this.zzg.zzh() || this.zzg.zzi() || this.zzg.zzj();
        if (z && !z3) {
            this.zzh.zzj().zzp().zza("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzb), this.zzg.zzl() ? Integer.valueOf(this.zzg.zzb()) : null);
            return true;
        }
        zzff$zzb zzff_zzb = this.zzg;
        String zzg = zzfn_zzf.zzg();
        if (zzff_zzb.zzk()) {
            Boolean zza2 = zzz.zza(j2, zzff_zzb.zze());
            if (zza2 != null) {
                if (!zza2.booleanValue()) {
                    bool = Boolean.FALSE;
                }
            }
            this.zzh.zzj().zzp().zza("Event filter result", bool != null ? "null" : bool);
            if (bool != null) {
                return false;
            }
            Boolean bool2 = Boolean.TRUE;
            this.zzc = bool2;
            if (!bool.booleanValue()) {
                return true;
            }
            this.zzd = bool2;
            if (z3 && zzfn_zzf.zzk()) {
                Long valueOf = Long.valueOf(zzfn_zzf.zzd());
                if (this.zzg.zzi()) {
                    if (z2 && this.zzg.zzk()) {
                        valueOf = l;
                    }
                    this.zzf = valueOf;
                } else {
                    if (z2 && this.zzg.zzk()) {
                        valueOf = l2;
                    }
                    this.zze = valueOf;
                }
            }
            return true;
        }
        HashSet hashSet = new HashSet();
        Iterator it = zzff_zzb.zzg().iterator();
        while (true) {
            if (it.hasNext()) {
                zzff$zzc zzff_zzc = (zzff$zzc) it.next();
                if (zzff_zzc.zze().isEmpty()) {
                    this.zzh.zzj().zzu().zza("null or empty param name in filter. event", this.zzh.zzi().zza(zzg));
                    break;
                }
                hashSet.add(zzff_zzc.zze());
            } else {
                ArrayMap arrayMap = new ArrayMap();
                Iterator it2 = zzfn_zzf.zzh().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        zzfn$zzh zzfn_zzh = (zzfn$zzh) it2.next();
                        if (hashSet.contains(zzfn_zzh.zzg())) {
                            if (zzfn_zzh.zzl()) {
                                arrayMap.put(zzfn_zzh.zzg(), zzfn_zzh.zzl() ? Long.valueOf(zzfn_zzh.zzd()) : null);
                            } else if (zzfn_zzh.zzj()) {
                                arrayMap.put(zzfn_zzh.zzg(), zzfn_zzh.zzj() ? Double.valueOf(zzfn_zzh.zza()) : null);
                            } else if (zzfn_zzh.zzn()) {
                                arrayMap.put(zzfn_zzh.zzg(), zzfn_zzh.zzh());
                            } else {
                                this.zzh.zzj().zzu().zza("Unknown value for param. event, param", this.zzh.zzi().zza(zzg), this.zzh.zzi().zzb(zzfn_zzh.zzg()));
                                break;
                            }
                        }
                    } else {
                        Iterator it3 = zzff_zzb.zzg().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                zzff$zzc zzff_zzc2 = (zzff$zzc) it3.next();
                                boolean z4 = zzff_zzc2.zzg() && zzff_zzc2.zzf();
                                String zze = zzff_zzc2.zze();
                                if (zze.isEmpty()) {
                                    this.zzh.zzj().zzu().zza("Event has empty param name. event", this.zzh.zzi().zza(zzg));
                                    break;
                                }
                                Object obj = arrayMap.get(zze);
                                if (obj instanceof Long) {
                                    if (!zzff_zzc2.zzh()) {
                                        this.zzh.zzj().zzu().zza("No number filter for long param. event, param", this.zzh.zzi().zza(zzg), this.zzh.zzi().zzb(zze));
                                        break;
                                    }
                                    Boolean zza3 = zzz.zza(((Long) obj).longValue(), zzff_zzc2.zzc());
                                    if (zza3 == null) {
                                        break;
                                    }
                                    if (zza3.booleanValue() == z4) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj instanceof Double) {
                                    if (!zzff_zzc2.zzh()) {
                                        this.zzh.zzj().zzu().zza("No number filter for double param. event, param", this.zzh.zzi().zza(zzg), this.zzh.zzi().zzb(zze));
                                        break;
                                    }
                                    Boolean zza4 = zzz.zza(((Double) obj).doubleValue(), zzff_zzc2.zzc());
                                    if (zza4 == null) {
                                        break;
                                    }
                                    if (zza4.booleanValue() == z4) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj instanceof String) {
                                    if (zzff_zzc2.zzj()) {
                                        zza = zzz.zza((String) obj, zzff_zzc2.zzd(), this.zzh.zzj());
                                    } else if (zzff_zzc2.zzh()) {
                                        String str = (String) obj;
                                        if (zznl.zzb(str)) {
                                            zza = zzz.zza(str, zzff_zzc2.zzc());
                                        } else {
                                            this.zzh.zzj().zzu().zza("Invalid param value for number filter. event, param", this.zzh.zzi().zza(zzg), this.zzh.zzi().zzb(zze));
                                            break;
                                        }
                                    } else {
                                        this.zzh.zzj().zzu().zza("No filter for String param. event, param", this.zzh.zzi().zza(zzg), this.zzh.zzi().zzb(zze));
                                        break;
                                    }
                                    if (zza == null) {
                                        break;
                                    }
                                    if (zza.booleanValue() == z4) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj == null) {
                                    this.zzh.zzj().zzp().zza("Missing param for filter. event, param", this.zzh.zzi().zza(zzg), this.zzh.zzi().zzb(zze));
                                    bool = Boolean.FALSE;
                                } else {
                                    this.zzh.zzj().zzu().zza("Unknown param type. event, param", this.zzh.zzi().zza(zzg), this.zzh.zzi().zzb(zze));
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
        this.zzh.zzj().zzp().zza("Event filter result", bool != null ? "null" : bool);
        if (bool != null) {
        }
    }
}
