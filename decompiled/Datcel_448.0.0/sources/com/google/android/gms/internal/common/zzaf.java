package com.google.android.gms.internal.common;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class zzaf extends zzac {
    public zzaf() {
        super(4);
    }

    public final zzaf zzb(Object obj) {
        zza(obj);
        return this;
    }

    public final zzaf zzc(Iterator it) {
        while (it.hasNext()) {
            zza(it.next());
        }
        return this;
    }

    public final zzaj zzd() {
        this.zzc = true;
        return zzaj.zzq(this.zza, this.zzb);
    }

    public zzaf(int i9) {
        super(4);
    }
}
