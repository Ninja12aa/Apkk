package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
final class zzaei implements zzaep {
    private final zzaep[] zza;

    zzaei(zzaep... zzaepVarArr) {
        this.zza = zzaepVarArr;
    }

    @Override // com.google.android.libraries.places.internal.zzaep
    public final zzaeo zzb(Class cls) {
        zzaep[] zzaepVarArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            zzaep zzaepVar = zzaepVarArr[i10];
            if (zzaepVar.zzc(cls)) {
                return zzaepVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }

    @Override // com.google.android.libraries.places.internal.zzaep
    public final boolean zzc(Class cls) {
        zzaep[] zzaepVarArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            if (zzaepVarArr[i10].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
