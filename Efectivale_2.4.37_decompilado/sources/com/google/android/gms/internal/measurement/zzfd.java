package com.google.android.gms.internal.measurement;

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzfd extends zzka implements zzlm {
    private zzfd() {
        super(zzfe.zzf());
    }

    public final int zza() {
        return ((zzfe) this.zza).zzb();
    }

    public final zzfc zzb(int i6) {
        return ((zzfe) this.zza).zzd(i6);
    }

    public final zzfd zzc() {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        zzfe.zzp((zzfe) this.zza);
        return this;
    }

    public final zzfd zzd(int i6, zzfb zzfbVar) {
        if (this.zzb) {
            zzaI();
            this.zzb = false;
        }
        zzfe.zzo((zzfe) this.zza, i6, (zzfc) zzfbVar.zzaE());
        return this;
    }

    public final String zze() {
        return ((zzfe) this.zza).zzi();
    }

    public final List zzf() {
        return DesugarCollections.unmodifiableList(((zzfe) this.zza).zzj());
    }

    public final List zzg() {
        return DesugarCollections.unmodifiableList(((zzfe) this.zza).zzk());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzfd(zzey zzeyVar) {
        super(zzfe.zzf());
    }
}
