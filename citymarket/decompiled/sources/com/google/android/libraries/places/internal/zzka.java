package com.google.android.libraries.places.internal;

import java.util.logging.Level;

/* loaded from: classes2.dex */
public final class zzka implements zzju {
    private final String zza;
    private final Level zzb;

    public zzka() {
        this("", true, false, Level.ALL, false);
    }

    @Override // com.google.android.libraries.places.internal.zzju
    public final zzja zza(String str) {
        return new zzkd(this.zza, str, true, false, this.zzb, null);
    }

    public final zzka zzb(boolean z10) {
        return new zzka(this.zza, true, false, Level.OFF, false);
    }

    private zzka(String str, boolean z10, boolean z11, Level level, boolean z12) {
        this.zza = "";
        this.zzb = level;
    }
}
