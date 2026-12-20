package com.google.android.libraries.places.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.AbstractMap;

/* loaded from: classes2.dex */
final class zzih extends zzhs {
    final /* synthetic */ zzii zza;

    zzih(zzii zziiVar) {
        this.zza = zziiVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        int i11;
        Object[] objArr;
        Object[] objArr2;
        i11 = this.zza.zzc;
        zzha.zza(i10, i11, FirebaseAnalytics.Param.INDEX);
        zzii zziiVar = this.zza;
        int i12 = i10 + i10;
        objArr = zziiVar.zzb;
        Object obj = objArr[i12];
        obj.getClass();
        objArr2 = zziiVar.zzb;
        Object obj2 = objArr2[i12 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i10;
        i10 = this.zza.zzc;
        return i10;
    }

    @Override // com.google.android.libraries.places.internal.zzhp
    public final boolean zzf() {
        return true;
    }
}
