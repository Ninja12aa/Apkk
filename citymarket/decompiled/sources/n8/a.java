package n8;

import aa.k;
import m8.b;
import m8.c;
import m8.d;
import m8.f;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final b f31737a;

    /* renamed from: b, reason: collision with root package name */
    private final c f31738b;

    /* renamed from: c, reason: collision with root package name */
    private final int f31739c;

    /* renamed from: d, reason: collision with root package name */
    private final int f31740d;

    /* renamed from: e, reason: collision with root package name */
    private final d f31741e;

    /* renamed from: f, reason: collision with root package name */
    private final m8.a f31742f;

    /* renamed from: g, reason: collision with root package name */
    private final Integer f31743g;

    /* renamed from: h, reason: collision with root package name */
    private final f f31744h;

    /* renamed from: i, reason: collision with root package name */
    private final f f31745i;

    public a(b bVar, c cVar, int i10, int i11, d dVar, m8.a aVar, Integer num, f fVar, f fVar2) {
        k.g(bVar, "flashMode");
        k.g(cVar, "focusMode");
        k.g(dVar, "previewFpsRange");
        k.g(aVar, "antiBandingMode");
        k.g(fVar, "pictureResolution");
        k.g(fVar2, "previewResolution");
        this.f31737a = bVar;
        this.f31738b = cVar;
        this.f31739c = i10;
        this.f31740d = i11;
        this.f31741e = dVar;
        this.f31742f = aVar;
        this.f31743g = num;
        this.f31744h = fVar;
        this.f31745i = fVar2;
    }

    public final m8.a a() {
        return this.f31742f;
    }

    public final int b() {
        return this.f31740d;
    }

    public final b c() {
        return this.f31737a;
    }

    public final c d() {
        return this.f31738b;
    }

    public final int e() {
        return this.f31739c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return k.a(this.f31737a, aVar.f31737a) && k.a(this.f31738b, aVar.f31738b) && this.f31739c == aVar.f31739c && this.f31740d == aVar.f31740d && k.a(this.f31741e, aVar.f31741e) && k.a(this.f31742f, aVar.f31742f) && k.a(this.f31743g, aVar.f31743g) && k.a(this.f31744h, aVar.f31744h) && k.a(this.f31745i, aVar.f31745i);
    }

    public final f f() {
        return this.f31744h;
    }

    public final d g() {
        return this.f31741e;
    }

    public final f h() {
        return this.f31745i;
    }

    public int hashCode() {
        b bVar = this.f31737a;
        int hashCode = (bVar != null ? bVar.hashCode() : 0) * 31;
        c cVar = this.f31738b;
        int hashCode2 = (((((hashCode + (cVar != null ? cVar.hashCode() : 0)) * 31) + this.f31739c) * 31) + this.f31740d) * 31;
        d dVar = this.f31741e;
        int hashCode3 = (hashCode2 + (dVar != null ? dVar.hashCode() : 0)) * 31;
        m8.a aVar = this.f31742f;
        int hashCode4 = (hashCode3 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        Integer num = this.f31743g;
        int hashCode5 = (hashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        f fVar = this.f31744h;
        int hashCode6 = (hashCode5 + (fVar != null ? fVar.hashCode() : 0)) * 31;
        f fVar2 = this.f31745i;
        return hashCode6 + (fVar2 != null ? fVar2.hashCode() : 0);
    }

    public final Integer i() {
        return this.f31743g;
    }

    public String toString() {
        return "CameraParameters" + w8.c.a() + "flashMode:" + w8.c.b(this.f31737a) + "focusMode:" + w8.c.b(this.f31738b) + "jpegQuality:" + w8.c.b(Integer.valueOf(this.f31739c)) + "exposureCompensation:" + w8.c.b(Integer.valueOf(this.f31740d)) + "previewFpsRange:" + w8.c.b(this.f31741e) + "antiBandingMode:" + w8.c.b(this.f31742f) + "sensorSensitivity:" + w8.c.b(this.f31743g) + "pictureResolution:" + w8.c.b(this.f31744h) + "previewResolution:" + w8.c.b(this.f31745i);
    }
}
