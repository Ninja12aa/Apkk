package com.google.android.gms.internal.p002firebaseauthapi;

import U4.e;
import com.google.android.gms.internal.p002firebaseauthapi.zzxc;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zzbs {
    private final List<zzbr> zza = new ArrayList();
    private zzoj zzb = zzoj.zza;
    private boolean zzc = false;

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb() {
        Iterator<zzbr> it = this.zza.iterator();
        while (it.hasNext()) {
            it.next().zza = false;
        }
    }

    public final zzbs zza(zzbr zzbrVar) {
        if (zzbrVar.zze != null) {
            throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
        }
        if (zzbrVar.zza) {
            zzb();
        }
        zzbrVar.zze = this;
        this.zza.add(zzbrVar);
        return this;
    }

    public final zzbq zza() {
        zzbu zzbuVar;
        int zza;
        zzxc.zza zzb;
        zzbu zzbuVar2;
        zzbu zzbuVar3;
        if (!this.zzc) {
            this.zzc = true;
            zzxc.zzb zzc = zzxc.zzc();
            ArrayList arrayList = new ArrayList(this.zza.size());
            List<zzbr> list = this.zza;
            for (int i9 = 0; i9 < list.size() - 1; i9++) {
                zzbu zzbuVar4 = list.get(i9).zzd;
                zzbuVar2 = zzbu.zza;
                if (zzbuVar4 == zzbuVar2) {
                    zzbu zzbuVar5 = list.get(i9 + 1).zzd;
                    zzbuVar3 = zzbu.zza;
                    if (zzbuVar5 != zzbuVar3) {
                        throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                    }
                }
            }
            HashSet hashSet = new HashSet();
            Integer num = null;
            for (zzbr zzbrVar : this.zza) {
                if (zzbrVar.zzb != null) {
                    if (zzbrVar.zzd != null) {
                        zzbu zzbuVar6 = zzbrVar.zzd;
                        zzbuVar = zzbu.zza;
                        if (zzbuVar6 == zzbuVar) {
                            zza = 0;
                            while (true) {
                                if (zza != 0 && !hashSet.contains(Integer.valueOf(zza))) {
                                    break;
                                }
                                zza = zzqq.zza();
                            }
                        } else {
                            zza = zzbu.zza(zzbrVar.zzd);
                        }
                        int i10 = zza;
                        if (!hashSet.contains(Integer.valueOf(i10))) {
                            hashSet.add(Integer.valueOf(i10));
                            zzbm zza2 = zzos.zza().zza(zzbrVar.zzc, zzbrVar.zzc.zza() ? Integer.valueOf(i10) : null);
                            zzbt zzbtVar = new zzbt(zza2, zzbrVar.zzb, i10, zzbrVar.zza);
                            zzb = zzbq.zzb(zza2, zzbrVar.zzb, i10);
                            zzc.zza(zzb);
                            if (zzbrVar.zza) {
                                if (num == null) {
                                    num = Integer.valueOf(i10);
                                    if (zzbrVar.zzb != zzbo.zza) {
                                        throw new GeneralSecurityException("Primary key is not enabled");
                                    }
                                } else {
                                    throw new GeneralSecurityException("Two primaries were set");
                                }
                            }
                            arrayList.add(zzbtVar);
                        } else {
                            throw new GeneralSecurityException(e.g("Id ", i10, " is used twice in the keyset"));
                        }
                    } else {
                        throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
                    }
                } else {
                    throw new GeneralSecurityException("Key Status not set.");
                }
            }
            if (num != null) {
                zzc.zza(num.intValue());
                zzxc zzxcVar = (zzxc) ((zzaky) zzc.zze());
                zzbq.zzd(zzxcVar);
                return new zzbq(zzxcVar, arrayList, this.zzb);
            }
            throw new GeneralSecurityException("No primary was set");
        }
        throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
    }
}
