package com.google.android.play.core.install;

/* loaded from: classes.dex */
public final class zza {

    /* renamed from: a, reason: collision with root package name */
    public final int f10611a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10612b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10613c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10614d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10615e;

    public zza(int i9, long j9, long j10, int i10, String str) {
        this.f10611a = i9;
        this.f10612b = j9;
        this.f10613c = j10;
        this.f10614d = i10;
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.f10615e = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zza) {
            zza zzaVar = (zza) obj;
            if (this.f10611a == zzaVar.f10611a && this.f10612b == zzaVar.f10612b && this.f10613c == zzaVar.f10613c && this.f10614d == zzaVar.f10614d && this.f10615e.equals(zzaVar.f10615e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = this.f10611a ^ 1000003;
        long j9 = this.f10612b;
        long j10 = this.f10613c;
        return (((((((i9 * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003) ^ this.f10614d) * 1000003) ^ this.f10615e.hashCode();
    }

    public final String toString() {
        return "InstallState{installStatus=" + this.f10611a + ", bytesDownloaded=" + this.f10612b + ", totalBytesToDownload=" + this.f10613c + ", installErrorCode=" + this.f10614d + ", packageName=" + this.f10615e + "}";
    }
}
