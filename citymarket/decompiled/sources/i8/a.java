package i8;

import aa.k;
import android.hardware.Camera;
import android.view.Surface;
import ia.t;
import ia.v;
import m8.f;
import n9.n;
import n9.u;
import z9.l;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final t f29334a;

    /* renamed from: b, reason: collision with root package name */
    private final f8.a f29335b;

    /* renamed from: c, reason: collision with root package name */
    private s8.b f29336c;

    /* renamed from: d, reason: collision with root package name */
    private Surface f29337d;

    /* renamed from: e, reason: collision with root package name */
    private Camera f29338e;

    /* renamed from: f, reason: collision with root package name */
    private Camera.Parameters f29339f;

    /* renamed from: g, reason: collision with root package name */
    private k8.a f29340g;

    /* renamed from: h, reason: collision with root package name */
    private k8.a f29341h;

    /* renamed from: i, reason: collision with root package name */
    private k8.a f29342i;

    /* renamed from: j, reason: collision with root package name */
    private final l8.b f29343j;

    /* renamed from: k, reason: collision with root package name */
    private final c8.b f29344k;

    /* renamed from: i8.a$a, reason: collision with other inner class name */
    static final class C0232a extends t9.d {

        /* renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f29345d;

        /* renamed from: e, reason: collision with root package name */
        int f29346e;

        /* renamed from: g, reason: collision with root package name */
        Object f29348g;

        /* renamed from: h, reason: collision with root package name */
        Object f29349h;

        C0232a(r9.d dVar) {
            super(dVar);
        }

        @Override // t9.a
        public final Object f(Object obj) {
            this.f29345d = obj;
            this.f29346e |= Integer.MIN_VALUE;
            return a.o(a.this, null, this);
        }
    }

    public a(l8.b bVar, c8.b bVar2) {
        k.g(bVar, "logger");
        k.g(bVar2, "characteristics");
        this.f29343j = bVar;
        this.f29344k = bVar2;
        this.f29334a = v.b(null, 1, null);
        this.f29335b = new f8.a(null, null, 3, null);
    }

    private final Camera.Parameters a(Camera.Parameters parameters) {
        this.f29339f = parameters;
        return parameters;
    }

    static /* synthetic */ Object d(a aVar, r9.d dVar) {
        aVar.f29343j.a();
        return aVar.f29334a.N(dVar);
    }

    private final Camera.Parameters j(Camera.Parameters parameters) {
        Camera camera = this.f29338e;
        if (camera == null) {
            k.s("camera");
        }
        camera.setParameters(parameters);
        return parameters;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object o(a aVar, n8.a aVar2, r9.d dVar) {
        C0232a c0232a;
        Object c10;
        int i10;
        Camera.Parameters parameters;
        if (dVar instanceof C0232a) {
            c0232a = (C0232a) dVar;
            int i11 = c0232a.f29346e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0232a.f29346e = i11 - Integer.MIN_VALUE;
                Object obj = c0232a.f29345d;
                c10 = s9.d.c();
                i10 = c0232a.f29346e;
                if (i10 == 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (n8.a) c0232a.f29349h;
                    aVar = (a) c0232a.f29348g;
                    if (obj instanceof n.b) {
                        throw ((n.b) obj).f31756a;
                    }
                } else {
                    if (obj instanceof n.b) {
                        throw ((n.b) obj).f31756a;
                    }
                    aVar.f29343j.a();
                    f8.a aVar3 = aVar.f29335b;
                    c0232a.f29348g = aVar;
                    c0232a.f29349h = aVar2;
                    c0232a.f29346e = 1;
                    if (aVar3.g(aVar2, c0232a) == c10) {
                        return c10;
                    }
                }
                aVar.f29343j.h("New camera parameters are: " + aVar2);
                parameters = aVar.f29339f;
                if (parameters == null) {
                    Camera camera = aVar.f29338e;
                    if (camera == null) {
                        k.s("camera");
                    }
                    parameters = camera.getParameters();
                    k.b(parameters, "camera.parameters");
                }
                aVar.j(aVar.a(o8.a.b(aVar2, parameters)));
                return u.f31761a;
            }
        }
        c0232a = aVar.new C0232a(dVar);
        Object obj2 = c0232a.f29345d;
        c10 = s9.d.c();
        i10 = c0232a.f29346e;
        if (i10 == 0) {
        }
        aVar.f29343j.h("New camera parameters are: " + aVar2);
        parameters = aVar.f29339f;
        if (parameters == null) {
        }
        aVar.j(aVar.a(o8.a.b(aVar2, parameters)));
        return u.f31761a;
    }

    public void b() {
        this.f29343j.a();
        Surface surface = this.f29337d;
        if (surface == null) {
            k.s("surface");
        }
        surface.release();
        Camera camera = this.f29338e;
        if (camera == null) {
            k.s("camera");
        }
        camera.release();
    }

    public Object c(r9.d dVar) {
        return d(this, dVar);
    }

    public final c8.b e() {
        return this.f29344k;
    }

    public f f() {
        f c10;
        this.f29343j.a();
        Camera camera = this.f29338e;
        if (camera == null) {
            k.s("camera");
        }
        k8.a aVar = this.f29342i;
        if (aVar == null) {
            k.s("previewOrientation");
        }
        c10 = b.c(camera, aVar);
        this.f29343j.h("Preview resolution is: " + c10);
        return c10;
    }

    public void g() {
        this.f29343j.a();
        c8.c c10 = this.f29344k.c();
        int a10 = c8.d.a(c10);
        try {
            Camera open = Camera.open(a10);
            k.b(open, "Camera.open(cameraId)");
            this.f29338e = open;
            t tVar = this.f29334a;
            if (open == null) {
                k.s("camera");
            }
            tVar.F(b8.a.b(open));
            Camera camera = this.f29338e;
            if (camera == null) {
                k.s("camera");
            }
            this.f29336c = new s8.b(camera);
        } catch (RuntimeException e10) {
            throw new h8.a("Failed to open camera with lens position: " + c10 + " and id: " + a10, e10);
        }
    }

    public void h(k8.e eVar) {
        k.g(eVar, "orientationState");
        this.f29343j.a();
        this.f29341h = k8.c.b(eVar.a(), this.f29344k.b(), this.f29344k.d());
        this.f29340g = k8.c.a(eVar.b(), this.f29344k.b(), this.f29344k.d());
        this.f29342i = k8.c.c(eVar.b(), this.f29344k.b(), this.f29344k.d());
        l8.b bVar = this.f29343j;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Orientations: ");
        sb2.append(w8.c.a());
        sb2.append("Screen orientation (preview) is: ");
        sb2.append(eVar.b());
        sb2.append(". ");
        sb2.append(w8.c.a());
        sb2.append("Camera sensor orientation is always at: ");
        sb2.append(this.f29344k.b());
        sb2.append(". ");
        sb2.append(w8.c.a());
        sb2.append("Camera is ");
        sb2.append(this.f29344k.d() ? "mirrored." : "not mirrored.");
        bVar.h(sb2.toString());
        l8.b bVar2 = this.f29343j;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Orientation adjustments: ");
        sb3.append(w8.c.a());
        sb3.append("Image orientation will be adjusted by: ");
        k8.a aVar = this.f29341h;
        if (aVar == null) {
            k.s("imageOrientation");
        }
        sb3.append(aVar.a());
        sb3.append(" degrees. ");
        sb3.append(w8.c.a());
        sb3.append("Display orientation will be adjusted by: ");
        k8.a aVar2 = this.f29340g;
        if (aVar2 == null) {
            k.s("displayOrientation");
        }
        sb3.append(aVar2.a());
        sb3.append(" degrees. ");
        sb3.append(w8.c.a());
        sb3.append("Preview orientation will be adjusted by: ");
        k8.a aVar3 = this.f29342i;
        if (aVar3 == null) {
            k.s("previewOrientation");
        }
        sb3.append(aVar3.a());
        sb3.append(" degrees.");
        bVar2.h(sb3.toString());
        s8.b bVar3 = this.f29336c;
        if (bVar3 == null) {
            k.s("previewStream");
        }
        k8.a aVar4 = this.f29342i;
        if (aVar4 == null) {
            k.s("previewOrientation");
        }
        bVar3.l(aVar4);
        Camera camera = this.f29338e;
        if (camera == null) {
            k.s("camera");
        }
        k8.a aVar5 = this.f29340g;
        if (aVar5 == null) {
            k.s("displayOrientation");
        }
        camera.setDisplayOrientation(aVar5.a());
    }

    public void i(x8.e eVar) {
        Surface d10;
        k.g(eVar, "preview");
        this.f29343j.a();
        Camera camera = this.f29338e;
        if (camera == null) {
            k.s("camera");
        }
        d10 = b.d(camera, eVar);
        this.f29337d = d10;
    }

    public void k() {
        this.f29343j.a();
        try {
            Camera camera = this.f29338e;
            if (camera == null) {
                k.s("camera");
            }
            camera.startPreview();
        } catch (RuntimeException e10) {
            throw new h8.a("Failed to start preview for camera with lens position: " + this.f29344k.c() + " and id: " + this.f29344k.a(), e10);
        }
    }

    public void l() {
        this.f29343j.a();
        Camera camera = this.f29338e;
        if (camera == null) {
            k.s("camera");
        }
        camera.stopPreview();
    }

    public void m(l lVar) {
        this.f29343j.a();
        s8.b bVar = this.f29336c;
        if (bVar == null) {
            k.s("previewStream");
        }
        bVar.o(lVar);
    }

    public Object n(n8.a aVar, r9.d dVar) {
        return o(this, aVar, dVar);
    }
}
