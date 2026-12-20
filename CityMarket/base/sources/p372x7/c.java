package p372x7;

import p246p8.a;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_DeviceData.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f37393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f37396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f37397i;

    public c(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f37389a = i10;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f37390b = str;
        this.f37391c = i11;
        this.f37392d = j10;
        this.f37393e = j11;
        this.f37394f = z10;
        this.f37395g = i12;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f37396h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f37397i = str3;
    }

    @Override // x7.e.b
    public final int a() {
        return this.f37389a;
    }

    @Override // x7.e.b
    public final int b() {
        return this.f37391c;
    }

    @Override // x7.e.b
    public final long c() {
        return this.f37393e;
    }

    @Override // x7.e.b
    public final boolean d() {
        return this.f37394f;
    }

    @Override // x7.e.b
    public final String e() {
        return this.f37396h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e.b)) {
            return false;
        }
        e.b bVar = (e.b) obj;
        return this.f37389a == bVar.a() && this.f37390b.equals(bVar.f()) && this.f37391c == bVar.b() && this.f37392d == bVar.i() && this.f37393e == bVar.c() && this.f37394f == bVar.d() && this.f37395g == bVar.h() && this.f37396h.equals(bVar.e()) && this.f37397i.equals(bVar.g());
    }

    @Override // x7.e.b
    public final String f() {
        return this.f37390b;
    }

    @Override // x7.e.b
    public final String g() {
        return this.f37397i;
    }

    @Override // x7.e.b
    public final int h() {
        return this.f37395g;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f37389a ^ 1000003) * 1000003) ^ this.f37390b.hashCode()) * 1000003) ^ this.f37391c) * 1000003;
        long j10 = this.f37392d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f37393e;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f37394f ? 1231 : 1237)) * 1000003) ^ this.f37395g) * 1000003) ^ this.f37396h.hashCode()) * 1000003) ^ this.f37397i.hashCode();
    }

    @Override // x7.e.b
    public final long i() {
        return this.f37392d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceData{arch=");
        sb2.append(this.f37389a);
        sb2.append(", model=");
        sb2.append(this.f37390b);
        sb2.append(", availableProcessors=");
        sb2.append(this.f37391c);
        sb2.append(", totalRam=");
        sb2.append(this.f37392d);
        sb2.append(", diskSpace=");
        sb2.append(this.f37393e);
        sb2.append(", isEmulator=");
        sb2.append(this.f37394f);
        sb2.append(", state=");
        sb2.append(this.f37395g);
        sb2.append(", manufacturer=");
        sb2.append(this.f37396h);
        sb2.append(", modelClass=");
        return a.h(this.f37397i, "}", sb2);
    }
}
