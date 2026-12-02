package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.util.Iterator;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzpz implements Iterator<String> {
    final Iterator<String> zza;
    final /* synthetic */ zzqa zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpz(zzqa zzqaVar) {
        zzof zzofVar;
        this.zzb = zzqaVar;
        zzofVar = zzqaVar.zza;
        this.zza = zzofVar.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ String next() {
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
