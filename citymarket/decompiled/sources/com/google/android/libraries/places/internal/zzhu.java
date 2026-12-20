package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class zzhu {
    Object[] zza = new Object[8];
    int zzb = 0;
    zzht zzc;

    public final zzhu zza(Object obj, Object obj2) {
        int i10 = this.zzb + 1;
        int i11 = i10 + i10;
        Object[] objArr = this.zza;
        int length = objArr.length;
        if (i11 > length) {
            int i12 = length + (length >> 1) + 1;
            if (i12 < i11) {
                int highestOneBit = Integer.highestOneBit(i11 - 1);
                i12 = highestOneBit + highestOneBit;
            }
            if (i12 < 0) {
                i12 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            }
            this.zza = Arrays.copyOf(objArr, i12);
        }
        zzhh.zza(obj, obj2);
        Object[] objArr2 = this.zza;
        int i13 = this.zzb;
        int i14 = i13 + i13;
        objArr2[i14] = obj;
        objArr2[i14 + 1] = obj2;
        this.zzb = i13 + 1;
        return this;
    }

    public final zzhv zzb() {
        zzht zzhtVar = this.zzc;
        if (zzhtVar != null) {
            throw zzhtVar.zza();
        }
        zzil zzf = zzil.zzf(this.zzb, this.zza, this);
        zzht zzhtVar2 = this.zzc;
        if (zzhtVar2 == null) {
            return zzf;
        }
        throw zzhtVar2.zza();
    }
}
