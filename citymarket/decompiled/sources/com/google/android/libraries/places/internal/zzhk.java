package com.google.android.libraries.places.internal;

import com.medallia.digital.mobilesdk.o2;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes2.dex */
final class zzhk extends zzhn {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzhk(Comparable comparable) {
        super(comparable);
        comparable.getClass();
    }

    @Override // com.google.android.libraries.places.internal.zzhn
    public final int hashCode() {
        return ~this.zza.hashCode();
    }

    public final String toString() {
        String obj = this.zza.toString();
        StringBuilder sb2 = new StringBuilder(obj.length() + 2);
        sb2.append(o2.f23978c);
        sb2.append(obj);
        sb2.append("\\");
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzhn
    final void zzc(StringBuilder sb2) {
        sb2.append(PolyshapeWriter.KEY_ARG_START);
        sb2.append(this.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzhn
    final void zzd(StringBuilder sb2) {
        sb2.append(this.zza);
        sb2.append(']');
    }

    @Override // com.google.android.libraries.places.internal.zzhn
    final boolean zze(Comparable comparable) {
        return zzie.zza(this.zza, comparable) < 0;
    }
}
