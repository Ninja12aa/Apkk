package s8;

import aa.k;
import android.hardware.Camera;
import i8.e;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k8.a;
import m8.f;
import n9.u;
import z9.l;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashSet f33963a;

    /* renamed from: b, reason: collision with root package name */
    private f f33964b;

    /* renamed from: c, reason: collision with root package name */
    private k8.a f33965c;

    /* renamed from: d, reason: collision with root package name */
    private final Camera f33966d;

    static final class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f33968b;

        a(byte[] bArr) {
            this.f33968b = bArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (b.this.f33963a) {
                b.this.h(this.f33968b);
                u uVar = u.f31761a;
            }
        }
    }

    /* renamed from: s8.b$b, reason: collision with other inner class name */
    static final class C0288b implements Camera.PreviewCallback {
        C0288b() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public final void onPreviewFrame(byte[] bArr, Camera camera) {
            b bVar = b.this;
            k.b(bArr, "data");
            bVar.i(bArr);
        }
    }

    public b(Camera camera) {
        k.g(camera, "camera");
        this.f33966d = camera;
        this.f33963a = new LinkedHashSet();
        this.f33965c = a.b.C0244a.f30179b;
    }

    private final void d(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        k.b(parameters, "parameters");
        camera.addCallbackBuffer(f(parameters));
    }

    private final void e(l lVar) {
        synchronized (this.f33963a) {
            this.f33963a.add(lVar);
        }
    }

    private final byte[] f(Camera.Parameters parameters) {
        int c10;
        c.d(parameters);
        this.f33964b = new f(parameters.getPreviewSize().width, parameters.getPreviewSize().height);
        Camera.Size previewSize = parameters.getPreviewSize();
        k.b(previewSize, "previewSize");
        c10 = c.c(previewSize);
        return new byte[c10];
    }

    private final void g() {
        synchronized (this.f33963a) {
            this.f33963a.clear();
            u uVar = u.f31761a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(byte[] bArr) {
        s8.a aVar = new s8.a(j(), bArr, this.f33965c.a());
        Iterator it = this.f33963a.iterator();
        while (it.hasNext()) {
            ((l) it.next()).j(aVar);
        }
        k(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(byte[] bArr) {
        e.b().execute(new a(bArr));
    }

    private final f j() {
        f fVar = this.f33964b;
        if (fVar != null) {
            return fVar;
        }
        throw new IllegalStateException("previewSize is null. Frame was not added?");
    }

    private final void k(s8.a aVar) {
        this.f33966d.addCallbackBuffer(aVar.a());
    }

    private final void m() {
        d(this.f33966d);
        this.f33966d.setPreviewCallbackWithBuffer(new C0288b());
    }

    private final void n() {
        this.f33966d.setPreviewCallbackWithBuffer(null);
    }

    public final void l(k8.a aVar) {
        k.g(aVar, "<set-?>");
        this.f33965c = aVar;
    }

    public final void o(l lVar) {
        g();
        if (lVar == null) {
            n();
        } else {
            e(lVar);
            m();
        }
    }
}
