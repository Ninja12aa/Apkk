package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.common.primitives.UnsignedBytes;
import java.util.Comparator;

/* loaded from: classes.dex */
final class zzni implements Comparator<zzns> {
    zzni() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzns zznsVar, zzns zznsVar2) {
        zzns zznsVar3 = zznsVar;
        zzns zznsVar4 = zznsVar2;
        zznh zznhVar = new zznh(zznsVar3);
        zznh zznhVar2 = new zznh(zznsVar4);
        while (zznhVar.hasNext() && zznhVar2.hasNext()) {
            int compare = Integer.compare(zznhVar.zza() & UnsignedBytes.MAX_VALUE, zznhVar2.zza() & UnsignedBytes.MAX_VALUE);
            if (compare != 0) {
                return compare;
            }
        }
        return Integer.compare(zznsVar3.zzc(), zznsVar4.zzc());
    }
}
