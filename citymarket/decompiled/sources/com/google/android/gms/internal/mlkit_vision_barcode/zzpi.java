package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
final class zzpi implements zzpp {
    private final zzpp[] zza;

    zzpi(zzpp... zzppVarArr) {
        this.zza = zzppVarArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpp
    public final boolean zzb(Class<?> cls) {
        zzpp[] zzppVarArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            if (zzppVarArr[i10].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpp
    public final zzpo zzc(Class<?> cls) {
        zzpp[] zzppVarArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            zzpp zzppVar = zzppVarArr[i10];
            if (zzppVar.zzb(cls)) {
                return zzppVar.zzc(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
