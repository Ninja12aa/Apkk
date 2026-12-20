package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
final class zzhq extends zzhg {
    private final zzhs zza;

    zzhq(zzhs zzhsVar, int i10) {
        super(zzhsVar.size(), i10);
        this.zza = zzhsVar;
    }

    @Override // com.google.android.libraries.places.internal.zzhg
    protected final Object zza(int i10) {
        return this.zza.get(i10);
    }
}
