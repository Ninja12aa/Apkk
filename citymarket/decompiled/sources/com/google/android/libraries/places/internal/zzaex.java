package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
final class zzaex {
    private static final zzaew zza;
    private static final zzaew zzb;

    static {
        zzaew zzaewVar;
        try {
            zzaewVar = (zzaew) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzaewVar = null;
        }
        zza = zzaewVar;
        zzb = new zzaew();
    }

    static zzaew zza() {
        return zza;
    }

    static zzaew zzb() {
        return zzb;
    }
}
