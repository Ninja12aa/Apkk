package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zzhg implements zzhl {
    final List<zzhl> zza;

    public zzhg(Context context, zzhf zzhfVar) {
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        if (zzhfVar.zzc()) {
            arrayList.add(new zzhu(context, zzhfVar));
        }
        if (zzhfVar.zzb()) {
            arrayList.add(new zzho(context));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhl
    public final void zza(zzhn zzhnVar) {
        Iterator<zzhl> it = this.zza.iterator();
        while (it.hasNext()) {
            it.next().zza(zzhnVar);
        }
    }
}
