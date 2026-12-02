package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Comparator;
import kotlin.UByte;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzyn implements Comparator<zzyu> {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzyu zzyuVar, zzyu zzyuVar2) {
        zzyu zzyuVar3 = zzyuVar;
        zzyu zzyuVar4 = zzyuVar2;
        zzyl zzylVar = new zzyl(zzyuVar3);
        zzyl zzylVar2 = new zzyl(zzyuVar4);
        while (zzylVar.hasNext() && zzylVar2.hasNext()) {
            int zza = zzym.zza(zzylVar.zza() & UByte.MAX_VALUE, zzylVar2.zza() & UByte.MAX_VALUE);
            if (zza != 0) {
                return zza;
            }
        }
        return zzym.zza(zzyuVar3.zzd(), zzyuVar4.zzd());
    }
}
