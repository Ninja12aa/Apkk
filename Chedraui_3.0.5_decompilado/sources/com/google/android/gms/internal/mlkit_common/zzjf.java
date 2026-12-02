package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public final class zzjf implements zzjk {
    final List<zzjk> zza;

    public zzjf(Context context, zzje zzjeVar) {
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        if (zzjeVar.zzc()) {
            arrayList.add(new zzjt(context, zzjeVar));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzjk
    public final void zza(zzjc zzjcVar) {
        Iterator<zzjk> it = this.zza.iterator();
        while (it.hasNext()) {
            it.next().zza(zzjcVar);
        }
    }
}
