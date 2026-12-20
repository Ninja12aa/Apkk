package p183l7;

import android.support.v4.media.session.c;

/* JADX INFO: compiled from: AutoValue_StartupTime.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f33060c;

    public a(long j10, long j11, long j12) {
        this.f33058a = j10;
        this.f33059b = j11;
        this.f33060c = j12;
    }

    @Override // p183l7.l
    public final long a() {
        return this.f33059b;
    }

    @Override // p183l7.l
    public final long b() {
        return this.f33058a;
    }

    @Override // p183l7.l
    public final long c() {
        return this.f33060c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f33058a == lVar.b() && this.f33059b == lVar.a() && this.f33060c == lVar.c();
    }

    public final int hashCode() {
        long j10 = this.f33058a;
        long j11 = this.f33059b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f33060c;
        return i10 ^ ((int) ((j12 >>> 32) ^ j12));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartupTime{epochMillis=");
        sb2.append(this.f33058a);
        sb2.append(", elapsedRealtime=");
        sb2.append(this.f33059b);
        sb2.append(", uptimeMillis=");
        return c.l(sb2, this.f33060c, "}");
    }
}
