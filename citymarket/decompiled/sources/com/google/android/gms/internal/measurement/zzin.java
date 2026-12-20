package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
final class zzin implements zziu {
    private final zziu[] zza;

    zzin(zziu... zziuVarArr) {
        this.zza = zziuVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.zziu
    public final boolean zzb(Class<?> cls) {
        zziu[] zziuVarArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            if (zziuVarArr[i10].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zziu
    public final zzit zzc(Class<?> cls) {
        zziu[] zziuVarArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            zziu zziuVar = zziuVarArr[i10];
            if (zziuVar.zzb(cls)) {
                return zziuVar.zzc(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
