package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Collections;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzio extends zzzs<zzir, zzio> implements zzaba {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private zzio() {
        super(r0);
        zzir zzirVar;
        zzirVar = zzir.zzb;
    }

    public final int zza() {
        return ((zzir) this.zza).zza();
    }

    public final zzio zzb(zziq zziqVar) {
        if (this.zzb) {
            zzo();
            this.zzb = false;
        }
        zzir.zzi((zzir) this.zza, zziqVar);
        return this;
    }

    public final zzio zzc(int i) {
        if (this.zzb) {
            zzo();
            this.zzb = false;
        }
        ((zzir) this.zza).zze = i;
        return this;
    }

    public final zziq zzd(int i) {
        return ((zzir) this.zza).zzd(i);
    }

    public final List<zziq> zze() {
        return Collections.unmodifiableList(((zzir) this.zza).zzg());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ zzio(zzin zzinVar) {
        super(r1);
        zzir zzirVar;
        zzirVar = zzir.zzb;
    }
}
