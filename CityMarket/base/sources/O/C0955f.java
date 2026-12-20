package O;

/* JADX INFO: renamed from: O.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_EncoderProfilesProxy_AudioProfileProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0955f extends N.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5345f;

    public C0955f(int i10, String str, int i11, int i12, int i13, int i14) {
        this.f5340a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f5341b = str;
        this.f5342c = i11;
        this.f5343d = i12;
        this.f5344e = i13;
        this.f5345f = i14;
    }

    @Override // O.N.a
    public final int a() {
        return this.f5342c;
    }

    @Override // O.N.a
    public final int b() {
        return this.f5344e;
    }

    @Override // O.N.a
    public final int c() {
        return this.f5340a;
    }

    @Override // O.N.a
    public final String d() {
        return this.f5341b;
    }

    @Override // O.N.a
    public final int e() {
        return this.f5345f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof N.a)) {
            return false;
        }
        N.a aVar = (N.a) obj;
        return this.f5340a == aVar.c() && this.f5341b.equals(aVar.d()) && this.f5342c == aVar.a() && this.f5343d == aVar.f() && this.f5344e == aVar.b() && this.f5345f == aVar.e();
    }

    @Override // O.N.a
    public final int f() {
        return this.f5343d;
    }

    public final int hashCode() {
        return ((((((((((this.f5340a ^ 1000003) * 1000003) ^ this.f5341b.hashCode()) * 1000003) ^ this.f5342c) * 1000003) ^ this.f5343d) * 1000003) ^ this.f5344e) * 1000003) ^ this.f5345f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AudioProfileProxy{codec=");
        sb2.append(this.f5340a);
        sb2.append(", mediaType=");
        sb2.append(this.f5341b);
        sb2.append(", bitrate=");
        sb2.append(this.f5342c);
        sb2.append(", sampleRate=");
        sb2.append(this.f5343d);
        sb2.append(", channels=");
        sb2.append(this.f5344e);
        sb2.append(", profile=");
        return p183l7.h.g(sb2, this.f5345f, "}");
    }
}
