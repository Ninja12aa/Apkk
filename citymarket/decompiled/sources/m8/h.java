package m8;

import aa.q;
import aa.v;
import android.hardware.Camera;
import java.util.List;
import m8.j;
import o9.n;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: o, reason: collision with root package name */
    static final /* synthetic */ fa.g[] f31254o = {v.f(new q(v.b(h.class), "flashModes", "getFlashModes()Ljava/util/List;")), v.f(new q(v.b(h.class), "focusModes", "getFocusModes()Ljava/util/List;")), v.f(new q(v.b(h.class), "previewResolutions", "getPreviewResolutions()Ljava/util/List;")), v.f(new q(v.b(h.class), "pictureResolutions", "getPictureResolutions()Ljava/util/List;")), v.f(new q(v.b(h.class), "supportedPreviewFpsRanges", "getSupportedPreviewFpsRanges()Ljava/util/List;")), v.f(new q(v.b(h.class), "sensorSensitivities", "getSensorSensitivities()Ljava/util/List;")), v.f(new q(v.b(h.class), "supportedZoom", "getSupportedZoom()Lio/fotoapparat/parameter/Zoom;")), v.f(new q(v.b(h.class), "supportedSmoothZoom", "getSupportedSmoothZoom()Z")), v.f(new q(v.b(h.class), "supportedAutoBandingModes", "getSupportedAutoBandingModes()Ljava/util/List;")), v.f(new q(v.b(h.class), "jpegQualityRange", "getJpegQualityRange()Lkotlin/ranges/IntRange;")), v.f(new q(v.b(h.class), "exposureCompensationRange", "getExposureCompensationRange()Lkotlin/ranges/IntRange;")), v.f(new q(v.b(h.class), "maxNumFocusAreas", "getMaxNumFocusAreas()I")), v.f(new q(v.b(h.class), "maxNumMeteringAreas", "getMaxNumMeteringAreas()I"))};

    /* renamed from: a, reason: collision with root package name */
    private final n9.h f31255a;

    /* renamed from: b, reason: collision with root package name */
    private final n9.h f31256b;

    /* renamed from: c, reason: collision with root package name */
    private final n9.h f31257c;

    /* renamed from: d, reason: collision with root package name */
    private final n9.h f31258d;

    /* renamed from: e, reason: collision with root package name */
    private final n9.h f31259e;

    /* renamed from: f, reason: collision with root package name */
    private final n9.h f31260f;

    /* renamed from: g, reason: collision with root package name */
    private final n9.h f31261g;

    /* renamed from: h, reason: collision with root package name */
    private final n9.h f31262h;

    /* renamed from: i, reason: collision with root package name */
    private final n9.h f31263i;

    /* renamed from: j, reason: collision with root package name */
    private final n9.h f31264j;

    /* renamed from: k, reason: collision with root package name */
    private final n9.h f31265k;

    /* renamed from: l, reason: collision with root package name */
    private final n9.h f31266l;

    /* renamed from: m, reason: collision with root package name */
    private final n9.h f31267m;

    /* renamed from: n, reason: collision with root package name */
    private final Camera.Parameters f31268n;

    static final class a extends aa.l implements z9.a {
        a() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ea.d b() {
            return new ea.d(h.this.f31268n.getMinExposureCompensation(), h.this.f31268n.getMaxExposureCompensation());
        }
    }

    static final class b extends aa.l implements z9.a {
        b() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            List<String> supportedFlashModes = h.this.f31268n.getSupportedFlashModes();
            return supportedFlashModes != null ? supportedFlashModes : n.d("off");
        }
    }

    static final class c extends aa.l implements z9.a {
        c() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            return h.this.f31268n.getSupportedFocusModes();
        }
    }

    static final class d extends aa.l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        public static final d f31272b = new d();

        d() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ea.d b() {
            return new ea.d(0, 100);
        }
    }

    static final class e extends aa.l implements z9.a {
        e() {
            super(0);
        }

        public final int a() {
            return h.this.f31268n.getMaxNumFocusAreas();
        }

        @Override // z9.a
        public /* bridge */ /* synthetic */ Object b() {
            return Integer.valueOf(a());
        }
    }

    static final class f extends aa.l implements z9.a {
        f() {
            super(0);
        }

        public final int a() {
            return h.this.f31268n.getMaxNumMeteringAreas();
        }

        @Override // z9.a
        public /* bridge */ /* synthetic */ Object b() {
            return Integer.valueOf(a());
        }
    }

    static final class g extends aa.l implements z9.a {
        g() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            return h.this.f31268n.getSupportedPictureSizes();
        }
    }

    /* renamed from: m8.h$h, reason: collision with other inner class name */
    static final class C0261h extends aa.l implements z9.a {
        C0261h() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            return h.this.f31268n.getSupportedPreviewSizes();
        }
    }

    static final class i extends aa.l implements z9.a {
        i() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            List list;
            Camera.Parameters parameters = h.this.f31268n;
            list = m8.i.f31282a;
            return w8.b.a(r8.a.a(parameters, list));
        }
    }

    static final class j extends aa.l implements z9.a {
        j() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            List<String> supportedAntibanding = h.this.f31268n.getSupportedAntibanding();
            return supportedAntibanding != null ? supportedAntibanding : n.d("off");
        }
    }

    static final class k extends aa.l implements z9.a {
        k() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            return h.this.f31268n.getSupportedPreviewFpsRange();
        }
    }

    static final class l extends aa.l implements z9.a {
        l() {
            super(0);
        }

        public final boolean a() {
            return h.this.f31268n.isSmoothZoomSupported();
        }

        @Override // z9.a
        public /* bridge */ /* synthetic */ Object b() {
            return Boolean.valueOf(a());
        }
    }

    static final class m extends aa.l implements z9.a {
        m() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.j b() {
            if (!h.this.f31268n.isZoomSupported()) {
                return j.a.f31283a;
            }
            int maxZoom = h.this.f31268n.getMaxZoom();
            List<Integer> zoomRatios = h.this.f31268n.getZoomRatios();
            aa.k.b(zoomRatios, "cameraParameters.zoomRatios");
            return new j.b(maxZoom, zoomRatios);
        }
    }

    public h(Camera.Parameters parameters) {
        n9.h a10;
        n9.h a11;
        n9.h a12;
        n9.h a13;
        n9.h a14;
        n9.h a15;
        n9.h a16;
        n9.h a17;
        n9.h a18;
        n9.h a19;
        n9.h a20;
        n9.h a21;
        n9.h a22;
        aa.k.g(parameters, "cameraParameters");
        this.f31268n = parameters;
        a10 = n9.j.a(new b());
        this.f31255a = a10;
        a11 = n9.j.a(new c());
        this.f31256b = a11;
        a12 = n9.j.a(new C0261h());
        this.f31257c = a12;
        a13 = n9.j.a(new g());
        this.f31258d = a13;
        a14 = n9.j.a(new k());
        this.f31259e = a14;
        a15 = n9.j.a(new i());
        this.f31260f = a15;
        a16 = n9.j.a(new m());
        this.f31261g = a16;
        a17 = n9.j.a(new l());
        this.f31262h = a17;
        a18 = n9.j.a(new j());
        this.f31263i = a18;
        a19 = n9.j.a(d.f31272b);
        this.f31264j = a19;
        a20 = n9.j.a(new a());
        this.f31265k = a20;
        a21 = n9.j.a(new e());
        this.f31266l = a21;
        a22 = n9.j.a(new f());
        this.f31267m = a22;
    }

    public final ea.d b() {
        n9.h hVar = this.f31265k;
        fa.g gVar = f31254o[10];
        return (ea.d) hVar.getValue();
    }

    public final List c() {
        n9.h hVar = this.f31255a;
        fa.g gVar = f31254o[0];
        return (List) hVar.getValue();
    }

    public final List d() {
        n9.h hVar = this.f31256b;
        fa.g gVar = f31254o[1];
        return (List) hVar.getValue();
    }

    public final ea.d e() {
        n9.h hVar = this.f31264j;
        fa.g gVar = f31254o[9];
        return (ea.d) hVar.getValue();
    }

    public final int f() {
        n9.h hVar = this.f31266l;
        fa.g gVar = f31254o[11];
        return ((Number) hVar.getValue()).intValue();
    }

    public final int g() {
        n9.h hVar = this.f31267m;
        fa.g gVar = f31254o[12];
        return ((Number) hVar.getValue()).intValue();
    }

    public final List h() {
        n9.h hVar = this.f31258d;
        fa.g gVar = f31254o[3];
        return (List) hVar.getValue();
    }

    public final List i() {
        n9.h hVar = this.f31257c;
        fa.g gVar = f31254o[2];
        return (List) hVar.getValue();
    }

    public final List j() {
        n9.h hVar = this.f31260f;
        fa.g gVar = f31254o[5];
        return (List) hVar.getValue();
    }

    public final List k() {
        n9.h hVar = this.f31263i;
        fa.g gVar = f31254o[8];
        return (List) hVar.getValue();
    }

    public final List l() {
        n9.h hVar = this.f31259e;
        fa.g gVar = f31254o[4];
        return (List) hVar.getValue();
    }

    public final boolean m() {
        n9.h hVar = this.f31262h;
        fa.g gVar = f31254o[7];
        return ((Boolean) hVar.getValue()).booleanValue();
    }

    public final m8.j n() {
        n9.h hVar = this.f31261g;
        fa.g gVar = f31254o[6];
        return (m8.j) hVar.getValue();
    }
}
