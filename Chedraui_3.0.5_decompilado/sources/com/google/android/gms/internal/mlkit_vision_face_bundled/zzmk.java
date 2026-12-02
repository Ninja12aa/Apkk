package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.util.Comparator;
import kotlin.UByte;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzmk implements Comparator<zzmr> {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzmr zzmrVar, zzmr zzmrVar2) {
        zzmr zzmrVar3 = zzmrVar;
        zzmr zzmrVar4 = zzmrVar2;
        zzmi zzmiVar = new zzmi(zzmrVar3);
        zzmi zzmiVar2 = new zzmi(zzmrVar4);
        while (zzmiVar.hasNext() && zzmiVar2.hasNext()) {
            int zza = zzmj.zza(zzmiVar.zza() & UByte.MAX_VALUE, zzmiVar2.zza() & UByte.MAX_VALUE);
            if (zza != 0) {
                return zza;
            }
        }
        return zzmj.zza(zzmrVar3.zzd(), zzmrVar4.zzd());
    }
}
