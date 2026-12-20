package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zziv implements zzja {
    final List<zzja> zza;

    public zziv(Context context, zziu zziuVar) {
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        if (zziuVar.zzc()) {
            arrayList.add(new zzjl(context, zziuVar));
        }
        if (zziuVar.zzb()) {
            arrayList.add(new zzjf(context));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzja
    public final void zza(zzis zzisVar) {
        Iterator<zzja> it = this.zza.iterator();
        while (it.hasNext()) {
            it.next().zza(zzisVar);
        }
    }
}
