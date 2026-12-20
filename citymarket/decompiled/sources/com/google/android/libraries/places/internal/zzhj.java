package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
final class zzhj extends zzhn {
    private static final zzhj zzb = new zzhj();

    private zzhj() {
        super("");
    }

    @Override // com.google.android.libraries.places.internal.zzhn, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return zza((zzhn) obj);
    }

    @Override // com.google.android.libraries.places.internal.zzhn
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "+∞";
    }

    @Override // com.google.android.libraries.places.internal.zzhn
    public final int zza(zzhn zzhnVar) {
        return zzhnVar == this ? 0 : 1;
    }

    @Override // com.google.android.libraries.places.internal.zzhn
    final void zzc(StringBuilder sb2) {
        throw new AssertionError();
    }

    @Override // com.google.android.libraries.places.internal.zzhn
    final void zzd(StringBuilder sb2) {
        sb2.append("+∞)");
    }

    @Override // com.google.android.libraries.places.internal.zzhn
    final boolean zze(Comparable comparable) {
        return false;
    }
}
