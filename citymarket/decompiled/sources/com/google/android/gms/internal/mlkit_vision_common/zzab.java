package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
final class zzab extends zzy {
    private final zzaa zza = new zzaa();

    zzab() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzy
    public final void zza(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.zza.zza(th, true).add(th2);
    }
}
