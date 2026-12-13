package com.google.android.gms.internal.p002firebaseauthapi;

import B2.v;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzoe extends zzbm {
    private final zzqe zza;
    private final zzaae zzb;

    public static class zza extends zzce {
        private final String zza;
        private final zzxu zzb;

        public final String toString() {
            String str = this.zza;
            int i9 = zzog.zza[this.zzb.ordinal()];
            return v.l("(typeUrl=", str, ", outputPrefixType=", i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK", ")");
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzce
        public final boolean zza() {
            return this.zzb != zzxu.RAW;
        }

        private zza(String str, zzxu zzxuVar) {
            this.zza = str;
            this.zzb = zzxuVar;
        }
    }

    public zzoe(zzqe zzqeVar, zzck zzckVar) {
        zzaae zza2;
        zza(zzqeVar, zzckVar);
        this.zza = zzqeVar;
        if (zzqeVar.zzc().equals(zzxu.RAW)) {
            zza2 = zzaae.zza(new byte[0]);
        } else if (zzqeVar.zzc().equals(zzxu.TINK)) {
            zza2 = zzpd.zzb(zzqeVar.zze().intValue());
        } else {
            if (!zzqeVar.zzc().equals(zzxu.LEGACY) && !zzqeVar.zzc().equals(zzxu.CRUNCHY)) {
                throw new GeneralSecurityException("Unknown output prefix type");
            }
            zza2 = zzpd.zza(zzqeVar.zze().intValue());
        }
        this.zzb = zza2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbm
    public final zzce zza() {
        return new zza(this.zza.zzf(), this.zza.zzc());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbm
    public final Integer zzb() {
        return this.zza.zze();
    }

    public final zzaae zzc() {
        return this.zzb;
    }

    public final zzqe zza(zzck zzckVar) {
        zza(this.zza, zzckVar);
        return this.zza;
    }

    private static void zza(zzqe zzqeVar, zzck zzckVar) {
        int i9 = zzog.zzb[zzqeVar.zza().ordinal()];
        if (i9 == 1 || i9 == 2) {
            zzck.zza(zzckVar);
        }
    }
}
