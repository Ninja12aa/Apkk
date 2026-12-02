package com.google.android.gms.common;

/* loaded from: classes.dex */
final class zzx {
    private String zza = null;
    private Boolean zzb = null;
    private Boolean zzc = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzx(byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzx zza(String str) {
        this.zza = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzx zzb(boolean z) {
        this.zzb = Boolean.valueOf(z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzx zzc(boolean z) {
        this.zzc = Boolean.valueOf(z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzy zzd() {
        Boolean bool = this.zzb;
        if (bool == null) {
            throw new IllegalStateException("allowTestKeys must be set");
        }
        if (this.zzc != null) {
            return new zzy(this.zza, bool.booleanValue(), false, false, this.zzc.booleanValue(), null, null);
        }
        throw new IllegalStateException("isGoogleOrPlatformOnly must be set");
    }
}
