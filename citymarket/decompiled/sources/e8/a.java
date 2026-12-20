package e8;

import aa.g;
import aa.k;
import com.google.android.gms.location.places.Place;
import v8.c;
import v8.d;
import v8.e;
import v8.f;
import v8.h;
import v8.i;
import v8.j;
import z9.l;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: k, reason: collision with root package name */
    public static final C0204a f27353k = new C0204a(null);

    /* renamed from: a, reason: collision with root package name */
    private final l f27354a;

    /* renamed from: b, reason: collision with root package name */
    private final l f27355b;

    /* renamed from: c, reason: collision with root package name */
    private final l f27356c;

    /* renamed from: d, reason: collision with root package name */
    private final l f27357d;

    /* renamed from: e, reason: collision with root package name */
    private final l f27358e;

    /* renamed from: f, reason: collision with root package name */
    private final l f27359f;

    /* renamed from: g, reason: collision with root package name */
    private final l f27360g;

    /* renamed from: h, reason: collision with root package name */
    private final l f27361h;

    /* renamed from: i, reason: collision with root package name */
    private final l f27362i;

    /* renamed from: j, reason: collision with root package name */
    private final l f27363j;

    /* renamed from: e8.a$a, reason: collision with other inner class name */
    public static final class C0204a {
        private C0204a() {
        }

        public /* synthetic */ C0204a(g gVar) {
            this();
        }

        public final a a() {
            return new a(null, null, null, null, null, null, null, null, null, null, Place.TYPE_SUBLOCALITY_LEVEL_1, null);
        }
    }

    public a(l lVar, l lVar2, l lVar3, l lVar4, l lVar5, l lVar6, l lVar7, l lVar8, l lVar9, l lVar10) {
        k.g(lVar, "flashMode");
        k.g(lVar2, "focusMode");
        k.g(lVar3, "jpegQuality");
        k.g(lVar4, "exposureCompensation");
        k.g(lVar6, "previewFpsRange");
        k.g(lVar7, "antiBandingMode");
        k.g(lVar9, "pictureResolution");
        k.g(lVar10, "previewResolution");
        this.f27354a = lVar;
        this.f27355b = lVar2;
        this.f27356c = lVar3;
        this.f27357d = lVar4;
        this.f27358e = lVar5;
        this.f27359f = lVar6;
        this.f27360g = lVar7;
        this.f27361h = lVar8;
        this.f27362i = lVar9;
        this.f27363j = lVar10;
    }

    public final a a(l lVar, l lVar2, l lVar3, l lVar4, l lVar5, l lVar6, l lVar7, l lVar8, l lVar9, l lVar10) {
        k.g(lVar, "flashMode");
        k.g(lVar2, "focusMode");
        k.g(lVar3, "jpegQuality");
        k.g(lVar4, "exposureCompensation");
        k.g(lVar6, "previewFpsRange");
        k.g(lVar7, "antiBandingMode");
        k.g(lVar9, "pictureResolution");
        k.g(lVar10, "previewResolution");
        return new a(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, lVar10);
    }

    public l c() {
        return this.f27360g;
    }

    public l d() {
        return this.f27357d;
    }

    public l e() {
        return this.f27354a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return k.a(e(), aVar.e()) && k.a(f(), aVar.f()) && k.a(h(), aVar.h()) && k.a(d(), aVar.d()) && k.a(g(), aVar.g()) && k.a(j(), aVar.j()) && k.a(c(), aVar.c()) && k.a(l(), aVar.l()) && k.a(i(), aVar.i()) && k.a(k(), aVar.k());
    }

    public l f() {
        return this.f27355b;
    }

    public l g() {
        return this.f27358e;
    }

    public l h() {
        return this.f27356c;
    }

    public int hashCode() {
        l e10 = e();
        int hashCode = (e10 != null ? e10.hashCode() : 0) * 31;
        l f10 = f();
        int hashCode2 = (hashCode + (f10 != null ? f10.hashCode() : 0)) * 31;
        l h10 = h();
        int hashCode3 = (hashCode2 + (h10 != null ? h10.hashCode() : 0)) * 31;
        l d10 = d();
        int hashCode4 = (hashCode3 + (d10 != null ? d10.hashCode() : 0)) * 31;
        l g10 = g();
        int hashCode5 = (hashCode4 + (g10 != null ? g10.hashCode() : 0)) * 31;
        l j10 = j();
        int hashCode6 = (hashCode5 + (j10 != null ? j10.hashCode() : 0)) * 31;
        l c10 = c();
        int hashCode7 = (hashCode6 + (c10 != null ? c10.hashCode() : 0)) * 31;
        l l10 = l();
        int hashCode8 = (hashCode7 + (l10 != null ? l10.hashCode() : 0)) * 31;
        l i10 = i();
        int hashCode9 = (hashCode8 + (i10 != null ? i10.hashCode() : 0)) * 31;
        l k10 = k();
        return hashCode9 + (k10 != null ? k10.hashCode() : 0);
    }

    public l i() {
        return this.f27362i;
    }

    public l j() {
        return this.f27359f;
    }

    public l k() {
        return this.f27363j;
    }

    public l l() {
        return this.f27361h;
    }

    public String toString() {
        return "CameraConfiguration(flashMode=" + e() + ", focusMode=" + f() + ", jpegQuality=" + h() + ", exposureCompensation=" + d() + ", frameProcessor=" + g() + ", previewFpsRange=" + j() + ", antiBandingMode=" + c() + ", sensorSensitivity=" + l() + ", pictureResolution=" + i() + ", previewResolution=" + k() + ")";
    }

    public /* synthetic */ a(l lVar, l lVar2, l lVar3, l lVar4, l lVar5, l lVar6, l lVar7, l lVar8, l lVar9, l lVar10, int i10, g gVar) {
        this((i10 & 1) != 0 ? d.a() : lVar, (i10 & 2) != 0 ? j.d(e.b(), e.a(), e.c(), e.d()) : lVar2, (i10 & 4) != 0 ? f.a(90) : lVar3, (i10 & 8) != 0 ? c.a(0) : lVar4, (i10 & 16) != 0 ? null : lVar5, (i10 & 32) != 0 ? h.b() : lVar6, (i10 & 64) != 0 ? j.d(v8.a.a(), v8.a.b(), v8.a.c(), v8.a.d()) : lVar7, (i10 & 128) == 0 ? lVar8 : null, (i10 & 256) != 0 ? i.a() : lVar9, (i10 & 512) != 0 ? i.a() : lVar10);
    }
}
