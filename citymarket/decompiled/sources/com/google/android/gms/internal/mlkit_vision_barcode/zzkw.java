package com.google.android.gms.internal.mlkit_vision_barcode;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zzkw implements zzlc {
    final List<zzlc> zza;

    public zzkw(Context context, zzkv zzkvVar) {
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        if (zzkvVar.zzc()) {
            arrayList.add(new zzll(context, zzkvVar));
        }
        if (zzkvVar.zzb()) {
            arrayList.add(new zzlf(context));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzlc
    public final void zza(zzle zzleVar) {
        Iterator<zzlc> it = this.zza.iterator();
        while (it.hasNext()) {
            it.next().zza(zzleVar);
        }
    }
}
