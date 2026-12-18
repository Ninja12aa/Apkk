package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
final class zzia implements Iterator {
    final /* synthetic */ zzid zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzia(zzid zzidVar, zzic zzicVar) {
        Objects.requireNonNull(zzidVar);
        this.zza = zzidVar;
        this.zzb = -1;
    }

    private final Iterator zza() {
        Map map;
        if (this.zzd == null) {
            map = this.zza.zzc;
            this.zzd = map.entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        Map map;
        int i2 = this.zzb + 1;
        zzid zzidVar = this.zza;
        i = zzidVar.zzb;
        if (i2 < i) {
            return true;
        }
        map = zzidVar.zzc;
        return !map.isEmpty() && zza().hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i;
        Object[] objArr;
        this.zzc = true;
        int i2 = this.zzb + 1;
        this.zzb = i2;
        zzid zzidVar = this.zza;
        i = zzidVar.zzb;
        if (i2 >= i) {
            return (Map.Entry) zza().next();
        }
        objArr = zzidVar.zza;
        return (zzhz) objArr[i2];
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i;
        if (!this.zzc) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzc = false;
        zzid zzidVar = this.zza;
        zzidVar.zzo();
        int i2 = this.zzb;
        i = zzidVar.zzb;
        if (i2 < i) {
            this.zzb = i2 - 1;
            zzidVar.zzm(i2);
        } else {
            zza().remove();
        }
    }
}
