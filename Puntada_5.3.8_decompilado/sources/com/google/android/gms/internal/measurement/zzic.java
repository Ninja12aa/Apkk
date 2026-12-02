package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* loaded from: classes.dex */
final class zzic implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzia zziaVar = (zzia) obj;
        zzia zziaVar2 = (zzia) obj2;
        zzig zzigVar = (zzig) zziaVar.iterator();
        zzig zzigVar2 = (zzig) zziaVar2.iterator();
        while (zzigVar.hasNext() && zzigVar2.hasNext()) {
            int compareTo = Integer.valueOf(zzia.zza(zzigVar.zza())).compareTo(Integer.valueOf(zzia.zza(zzigVar2.zza())));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return Integer.valueOf(zziaVar.zzb()).compareTo(Integer.valueOf(zziaVar2.zzb()));
    }
}
