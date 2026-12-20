package com.google.android.libraries.places.api.model;

/* loaded from: classes2.dex */
abstract class zzg extends zzbb {
    private final int zza;
    private final int zzb;

    zzg(int i10, int i11) {
        this.zza = i10;
        this.zzb = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbb) {
            zzbb zzbbVar = (zzbb) obj;
            if (this.zza == zzbbVar.zzb() && this.zzb == zzbbVar.zza()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zza ^ 1000003) * 1000003) ^ this.zzb;
    }

    public final String toString() {
        int i10 = this.zza;
        int i11 = this.zzb;
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("SubstringMatch{offset=");
        sb2.append(i10);
        sb2.append(", length=");
        sb2.append(i11);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.api.model.zzbb
    final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.zzbb
    final int zzb() {
        return this.zza;
    }
}
