package O;

/* JADX INFO: renamed from: O.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_EncoderProfilesProxy_VideoProfileProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0957h extends N.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5369j;

    public C0957h(int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f5360a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f5361b = str;
        this.f5362c = i11;
        this.f5363d = i12;
        this.f5364e = i13;
        this.f5365f = i14;
        this.f5366g = i15;
        this.f5367h = i16;
        this.f5368i = i17;
        this.f5369j = i18;
    }

    @Override // O.N.c
    public final int a() {
        return this.f5367h;
    }

    @Override // O.N.c
    public final int b() {
        return this.f5362c;
    }

    @Override // O.N.c
    public final int c() {
        return this.f5368i;
    }

    @Override // O.N.c
    public final int d() {
        return this.f5360a;
    }

    @Override // O.N.c
    public final int e() {
        return this.f5363d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof N.c)) {
            return false;
        }
        N.c cVar = (N.c) obj;
        return this.f5360a == cVar.d() && this.f5361b.equals(cVar.h()) && this.f5362c == cVar.b() && this.f5363d == cVar.e() && this.f5364e == cVar.j() && this.f5365f == cVar.g() && this.f5366g == cVar.i() && this.f5367h == cVar.a() && this.f5368i == cVar.c() && this.f5369j == cVar.f();
    }

    @Override // O.N.c
    public final int f() {
        return this.f5369j;
    }

    @Override // O.N.c
    public final int g() {
        return this.f5365f;
    }

    @Override // O.N.c
    public final String h() {
        return this.f5361b;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f5360a ^ 1000003) * 1000003) ^ this.f5361b.hashCode()) * 1000003) ^ this.f5362c) * 1000003) ^ this.f5363d) * 1000003) ^ this.f5364e) * 1000003) ^ this.f5365f) * 1000003) ^ this.f5366g) * 1000003) ^ this.f5367h) * 1000003) ^ this.f5368i) * 1000003) ^ this.f5369j;
    }

    @Override // O.N.c
    public final int i() {
        return this.f5366g;
    }

    @Override // O.N.c
    public final int j() {
        return this.f5364e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("VideoProfileProxy{codec=");
        sb2.append(this.f5360a);
        sb2.append(", mediaType=");
        sb2.append(this.f5361b);
        sb2.append(", bitrate=");
        sb2.append(this.f5362c);
        sb2.append(", frameRate=");
        sb2.append(this.f5363d);
        sb2.append(", width=");
        sb2.append(this.f5364e);
        sb2.append(", height=");
        sb2.append(this.f5365f);
        sb2.append(", profile=");
        sb2.append(this.f5366g);
        sb2.append(", bitDepth=");
        sb2.append(this.f5367h);
        sb2.append(", chromaSubsampling=");
        sb2.append(this.f5368i);
        sb2.append(", hdrFormat=");
        return p183l7.h.g(sb2, this.f5369j, "}");
    }
}
