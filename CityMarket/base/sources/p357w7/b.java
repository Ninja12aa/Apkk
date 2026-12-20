package p357w7;

import android.support.v4.media.session.c;

/* JADX INFO: compiled from: AutoValue_RolloutAssignment.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f36817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f36818f;

    public b(String str, String str2, String str3, String str4, long j10) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f36814b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f36815c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f36816d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f36817e = str4;
        this.f36818f = j10;
    }

    @Override // p357w7.l
    public final String b() {
        return this.f36815c;
    }

    @Override // p357w7.l
    public final String c() {
        return this.f36816d;
    }

    @Override // p357w7.l
    public final String d() {
        return this.f36814b;
    }

    @Override // p357w7.l
    public final long e() {
        return this.f36818f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f36814b.equals(lVar.d()) && this.f36815c.equals(lVar.b()) && this.f36816d.equals(lVar.c()) && this.f36817e.equals(lVar.f()) && this.f36818f == lVar.e();
    }

    @Override // p357w7.l
    public final String f() {
        return this.f36817e;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f36814b.hashCode() ^ 1000003) * 1000003) ^ this.f36815c.hashCode()) * 1000003) ^ this.f36816d.hashCode()) * 1000003) ^ this.f36817e.hashCode()) * 1000003;
        long j10 = this.f36818f;
        return iHashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f36814b);
        sb2.append(", parameterKey=");
        sb2.append(this.f36815c);
        sb2.append(", parameterValue=");
        sb2.append(this.f36816d);
        sb2.append(", variantId=");
        sb2.append(this.f36817e);
        sb2.append(", templateVersion=");
        return c.l(sb2, this.f36818f, "}");
    }
}
