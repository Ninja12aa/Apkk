package com.google.android.gms.measurement.internal;

import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.zzny;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@21.1.1 */
/* loaded from: classes2.dex */
public final class zzx extends zzy {
    final /* synthetic */ zzaa zza;
    private final com.google.android.gms.internal.measurement.zzej zzh;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzx(zzaa zzaaVar, String str, int i, com.google.android.gms.internal.measurement.zzej zzejVar) {
        super(str, i);
        this.zza = zzaaVar;
        this.zzh = zzejVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzy
    public final int zza() {
        return this.zzh.zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzy
    public final boolean zzb() {
        return this.zzh.zzo();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzy
    public final boolean zzc() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0406 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzd(Long l, Long l2, com.google.android.gms.internal.measurement.zzfs zzfsVar, long j, zzas zzasVar, boolean z) {
        Boolean zzi;
        zzny.zzc();
        boolean zzs = this.zza.zzs.zzf().zzs(this.zzb, zzeb.zzW);
        long j2 = this.zzh.zzn() ? zzasVar.zze : j;
        r5 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        Boolean bool = null;
        if (Log.isLoggable(this.zza.zzs.zzay().zzq(), 2)) {
            this.zza.zzs.zzay().zzj().zzd("Evaluating filter. audience, filter, event", Integer.valueOf(this.zzc), this.zzh.zzp() ? Integer.valueOf(this.zzh.zzb()) : null, this.zza.zzs.zzj().zzd(this.zzh.zzg()));
            this.zza.zzs.zzay().zzj().zzb("Filter definition", this.zza.zzf.zzu().zzo(this.zzh));
        }
        if (!this.zzh.zzp() || this.zzh.zzb() > 256) {
            this.zza.zzs.zzay().zzk().zzc("Invalid event filter ID. appId, id", zzeo.zzn(this.zzb), String.valueOf(this.zzh.zzp() ? Integer.valueOf(this.zzh.zzb()) : null));
            return false;
        }
        boolean z2 = this.zzh.zzk() || this.zzh.zzm() || this.zzh.zzn();
        if (!z || z2) {
            com.google.android.gms.internal.measurement.zzej zzejVar = this.zzh;
            String zzh = zzfsVar.zzh();
            if (zzejVar.zzo()) {
                Boolean zzh2 = zzh(j2, zzejVar.zzf());
                if (zzh2 != null) {
                    if (!zzh2.booleanValue()) {
                        bool = false;
                    }
                }
                this.zza.zzs.zzay().zzj().zzb("Event filter result", bool != null ? "null" : bool);
                if (bool != null) {
                    return false;
                }
                this.zzd = true;
                if (!bool.booleanValue()) {
                    return true;
                }
                this.zze = true;
                if (z2 && zzfsVar.zzu()) {
                    Long valueOf = Long.valueOf(zzfsVar.zzd());
                    if (this.zzh.zzm()) {
                        if (zzs && this.zzh.zzo()) {
                            valueOf = l;
                        }
                        this.zzg = valueOf;
                    } else {
                        if (zzs && this.zzh.zzo()) {
                            valueOf = l2;
                        }
                        this.zzf = valueOf;
                    }
                }
                return true;
            }
            HashSet hashSet = new HashSet();
            Iterator it = zzejVar.zzh().iterator();
            while (true) {
                if (it.hasNext()) {
                    com.google.android.gms.internal.measurement.zzel zzelVar = (com.google.android.gms.internal.measurement.zzel) it.next();
                    if (!zzelVar.zze().isEmpty()) {
                        hashSet.add(zzelVar.zze());
                    } else {
                        this.zza.zzs.zzay().zzk().zzb("null or empty param name in filter. event", this.zza.zzs.zzj().zzd(zzh));
                        break;
                    }
                } else {
                    ArrayMap arrayMap = new ArrayMap();
                    Iterator it2 = zzfsVar.zzi().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            com.google.android.gms.internal.measurement.zzfw zzfwVar = (com.google.android.gms.internal.measurement.zzfw) it2.next();
                            if (hashSet.contains(zzfwVar.zzg())) {
                                if (zzfwVar.zzw()) {
                                    arrayMap.put(zzfwVar.zzg(), zzfwVar.zzw() ? Long.valueOf(zzfwVar.zzd()) : null);
                                } else if (zzfwVar.zzu()) {
                                    arrayMap.put(zzfwVar.zzg(), zzfwVar.zzu() ? Double.valueOf(zzfwVar.zza()) : null);
                                } else if (zzfwVar.zzy()) {
                                    arrayMap.put(zzfwVar.zzg(), zzfwVar.zzh());
                                } else {
                                    this.zza.zzs.zzay().zzk().zzc("Unknown value for param. event, param", this.zza.zzs.zzj().zzd(zzh), this.zza.zzs.zzj().zze(zzfwVar.zzg()));
                                    break;
                                }
                            }
                        } else {
                            Iterator it3 = zzejVar.zzh().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    com.google.android.gms.internal.measurement.zzel zzelVar2 = (com.google.android.gms.internal.measurement.zzel) it3.next();
                                    boolean z3 = zzelVar2.zzh() && zzelVar2.zzg();
                                    String zze = zzelVar2.zze();
                                    if (!zze.isEmpty()) {
                                        Object obj = arrayMap.get(zze);
                                        if (obj instanceof Long) {
                                            if (zzelVar2.zzi()) {
                                                Boolean zzh3 = zzh(((Long) obj).longValue(), zzelVar2.zzc());
                                                if (zzh3 == null) {
                                                    break;
                                                }
                                                if (zzh3.booleanValue() == z3) {
                                                    bool = false;
                                                    break;
                                                }
                                            } else {
                                                this.zza.zzs.zzay().zzk().zzc("No number filter for long param. event, param", this.zza.zzs.zzj().zzd(zzh), this.zza.zzs.zzj().zze(zze));
                                                break;
                                            }
                                        } else if (obj instanceof Double) {
                                            if (zzelVar2.zzi()) {
                                                Boolean zzg = zzg(((Double) obj).doubleValue(), zzelVar2.zzc());
                                                if (zzg == null) {
                                                    break;
                                                }
                                                if (zzg.booleanValue() == z3) {
                                                    bool = false;
                                                    break;
                                                }
                                            } else {
                                                this.zza.zzs.zzay().zzk().zzc("No number filter for double param. event, param", this.zza.zzs.zzj().zzd(zzh), this.zza.zzs.zzj().zze(zze));
                                                break;
                                            }
                                        } else if (obj instanceof String) {
                                            if (zzelVar2.zzk()) {
                                                zzi = zzf((String) obj, zzelVar2.zzd(), this.zza.zzs.zzay());
                                            } else if (zzelVar2.zzi()) {
                                                String str = (String) obj;
                                                if (zzlb.zzx(str)) {
                                                    zzi = zzi(str, zzelVar2.zzc());
                                                } else {
                                                    this.zza.zzs.zzay().zzk().zzc("Invalid param value for number filter. event, param", this.zza.zzs.zzj().zzd(zzh), this.zza.zzs.zzj().zze(zze));
                                                    break;
                                                }
                                            } else {
                                                this.zza.zzs.zzay().zzk().zzc("No filter for String param. event, param", this.zza.zzs.zzj().zzd(zzh), this.zza.zzs.zzj().zze(zze));
                                                break;
                                            }
                                            if (zzi == null) {
                                                break;
                                            }
                                            if (zzi.booleanValue() == z3) {
                                                bool = false;
                                                break;
                                            }
                                        } else if (obj == null) {
                                            this.zza.zzs.zzay().zzj().zzc("Missing param for filter. event, param", this.zza.zzs.zzj().zzd(zzh), this.zza.zzs.zzj().zze(zze));
                                            bool = false;
                                        } else {
                                            this.zza.zzs.zzay().zzk().zzc("Unknown param type. event, param", this.zza.zzs.zzj().zzd(zzh), this.zza.zzs.zzj().zze(zze));
                                        }
                                    } else {
                                        this.zza.zzs.zzay().zzk().zzb("Event has empty param name. event", this.zza.zzs.zzj().zzd(zzh));
                                        break;
                                    }
                                } else {
                                    bool = true;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            this.zza.zzs.zzay().zzj().zzb("Event filter result", bool != null ? "null" : bool);
            if (bool != null) {
            }
        } else {
            this.zza.zzs.zzay().zzj().zzc("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzc), this.zzh.zzp() ? Integer.valueOf(this.zzh.zzb()) : null);
            return true;
        }
    }
}
