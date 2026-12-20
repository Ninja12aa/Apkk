package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
final class zzer extends zzet {
    private final String zza;
    private final int zzb;
    private final int zzc;

    /* synthetic */ zzer(String str, int i10, int i11, zzeq zzeqVar) {
        this.zza = str;
        this.zzb = i10;
        this.zzc = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzet) {
            zzet zzetVar = (zzet) obj;
            if (this.zza.equals(zzetVar.zzb()) && this.zzb == zzetVar.zza() && this.zzc == zzetVar.zzc()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc;
    }

    public final String toString() {
        String str = this.zza;
        int i10 = this.zzb;
        String str2 = this.zzc != 1 ? "AUTOCOMPLETE_WIDGET" : "PROGRAMMATIC_API";
        StringBuilder sb2 = new StringBuilder(str.length() + 68 + str2.length());
        sb2.append("ClientProfile{packageName=");
        sb2.append(str);
        sb2.append(", versionCode=");
        sb2.append(i10);
        sb2.append(", requestSource=");
        sb2.append(str2);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzet
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzet
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzet
    public final int zzc() {
        return this.zzc;
    }
}
