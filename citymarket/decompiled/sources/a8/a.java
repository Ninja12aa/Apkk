package a8;

import aa.k;
import ea.d;
import java.util.Set;
import m8.b;
import m8.c;
import m8.f;
import m8.j;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final j f503a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f504b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f505c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f506d;

    /* renamed from: e, reason: collision with root package name */
    private final int f507e;

    /* renamed from: f, reason: collision with root package name */
    private final int f508f;

    /* renamed from: g, reason: collision with root package name */
    private final d f509g;

    /* renamed from: h, reason: collision with root package name */
    private final d f510h;

    /* renamed from: i, reason: collision with root package name */
    private final Set f511i;

    /* renamed from: j, reason: collision with root package name */
    private final Set f512j;

    /* renamed from: k, reason: collision with root package name */
    private final Set f513k;

    /* renamed from: l, reason: collision with root package name */
    private final Set f514l;

    /* renamed from: m, reason: collision with root package name */
    private final Set f515m;

    public a(j jVar, Set set, Set set2, boolean z10, int i10, int i11, d dVar, d dVar2, Set set3, Set set4, Set set5, Set set6, Set set7) {
        k.g(jVar, "zoom");
        k.g(set, "flashModes");
        k.g(set2, "focusModes");
        k.g(dVar, "jpegQualityRange");
        k.g(dVar2, "exposureCompensationRange");
        k.g(set3, "previewFpsRanges");
        k.g(set4, "antiBandingModes");
        k.g(set5, "pictureResolutions");
        k.g(set6, "previewResolutions");
        k.g(set7, "sensorSensitivities");
        this.f503a = jVar;
        this.f504b = set;
        this.f505c = set2;
        this.f506d = z10;
        this.f507e = i10;
        this.f508f = i11;
        this.f509g = dVar;
        this.f510h = dVar2;
        this.f511i = set3;
        this.f512j = set4;
        this.f513k = set5;
        this.f514l = set6;
        this.f515m = set7;
        if (set.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + b.class.getSimpleName() + ">.");
        }
        if (set2.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + c.class.getSimpleName() + ">.");
        }
        if (set4.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + m8.a.class.getSimpleName() + ">.");
        }
        if (set3.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + m8.d.class.getSimpleName() + ">.");
        }
        if (set5.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + f.class.getSimpleName() + ">.");
        }
        if (set6.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + f.class.getSimpleName() + ">.");
        }
    }

    public final Set a() {
        return this.f512j;
    }

    public final d b() {
        return this.f510h;
    }

    public final Set c() {
        return this.f504b;
    }

    public final Set d() {
        return this.f505c;
    }

    public final d e() {
        return this.f509g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return k.a(this.f503a, aVar.f503a) && k.a(this.f504b, aVar.f504b) && k.a(this.f505c, aVar.f505c) && this.f506d == aVar.f506d && this.f507e == aVar.f507e && this.f508f == aVar.f508f && k.a(this.f509g, aVar.f509g) && k.a(this.f510h, aVar.f510h) && k.a(this.f511i, aVar.f511i) && k.a(this.f512j, aVar.f512j) && k.a(this.f513k, aVar.f513k) && k.a(this.f514l, aVar.f514l) && k.a(this.f515m, aVar.f515m);
    }

    public final Set f() {
        return this.f513k;
    }

    public final Set g() {
        return this.f511i;
    }

    public final Set h() {
        return this.f514l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        j jVar = this.f503a;
        int hashCode = (jVar != null ? jVar.hashCode() : 0) * 31;
        Set set = this.f504b;
        int hashCode2 = (hashCode + (set != null ? set.hashCode() : 0)) * 31;
        Set set2 = this.f505c;
        int hashCode3 = (hashCode2 + (set2 != null ? set2.hashCode() : 0)) * 31;
        boolean z10 = this.f506d;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        int i11 = (((((hashCode3 + i10) * 31) + this.f507e) * 31) + this.f508f) * 31;
        d dVar = this.f509g;
        int hashCode4 = (i11 + (dVar != null ? dVar.hashCode() : 0)) * 31;
        d dVar2 = this.f510h;
        int hashCode5 = (hashCode4 + (dVar2 != null ? dVar2.hashCode() : 0)) * 31;
        Set set3 = this.f511i;
        int hashCode6 = (hashCode5 + (set3 != null ? set3.hashCode() : 0)) * 31;
        Set set4 = this.f512j;
        int hashCode7 = (hashCode6 + (set4 != null ? set4.hashCode() : 0)) * 31;
        Set set5 = this.f513k;
        int hashCode8 = (hashCode7 + (set5 != null ? set5.hashCode() : 0)) * 31;
        Set set6 = this.f514l;
        int hashCode9 = (hashCode8 + (set6 != null ? set6.hashCode() : 0)) * 31;
        Set set7 = this.f515m;
        return hashCode9 + (set7 != null ? set7.hashCode() : 0);
    }

    public final Set i() {
        return this.f515m;
    }

    public String toString() {
        return "Capabilities" + w8.c.a() + "zoom:" + w8.c.b(this.f503a) + "flashModes:" + w8.c.c(this.f504b) + "focusModes:" + w8.c.c(this.f505c) + "canSmoothZoom:" + w8.c.b(Boolean.valueOf(this.f506d)) + "maxFocusAreas:" + w8.c.b(Integer.valueOf(this.f507e)) + "maxMeteringAreas:" + w8.c.b(Integer.valueOf(this.f508f)) + "jpegQualityRange:" + w8.c.b(this.f509g) + "exposureCompensationRange:" + w8.c.b(this.f510h) + "antiBandingModes:" + w8.c.c(this.f512j) + "previewFpsRanges:" + w8.c.c(this.f511i) + "pictureResolutions:" + w8.c.c(this.f513k) + "previewResolutions:" + w8.c.c(this.f514l) + "sensorSensitivities:" + w8.c.c(this.f515m);
    }
}
