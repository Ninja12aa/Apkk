package io.flutter.embedding.engine.renderer;

import V4.C0631e;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.s;
import io.flutter.view.t;
import io.flutter.view.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f7794a;

    /* renamed from: c, reason: collision with root package name */
    public Surface f7796c;

    /* renamed from: h, reason: collision with root package name */
    public final C0631e f7801h;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f7795b = new AtomicLong(0);

    /* renamed from: d, reason: collision with root package name */
    public boolean f7797d = false;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f7798e = new Handler();

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f7799f = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f7800g = new ArrayList();

    public l(FlutterJNI flutterJNI) {
        C0631e c0631e = new C0631e(3, this);
        this.f7801h = c0631e;
        this.f7794a = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(c0631e);
    }

    public final void a(m mVar) {
        this.f7794a.addIsDisplayingFlutterUiListener(mVar);
        if (this.f7797d) {
            mVar.b();
        }
    }

    public final void b(s sVar) {
        HashSet hashSet = this.f7799f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((s) ((WeakReference) it.next()).get()) == null) {
                it.remove();
            }
        }
        hashSet.add(new WeakReference(sVar));
    }

    public final TextureRegistry$ImageTextureEntry c() {
        FlutterRenderer$ImageTextureRegistryEntry flutterRenderer$ImageTextureRegistryEntry = new FlutterRenderer$ImageTextureRegistryEntry(this, this.f7795b.getAndIncrement());
        flutterRenderer$ImageTextureRegistryEntry.id();
        this.f7794a.registerImageTexture(flutterRenderer$ImageTextureRegistryEntry.id(), flutterRenderer$ImageTextureRegistryEntry, false);
        return flutterRenderer$ImageTextureRegistryEntry;
    }

    public final TextureRegistry$SurfaceProducer d(t tVar) {
        boolean z3;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29 && (i6 > 29 || !"HUAWEI".equalsIgnoreCase(Build.MANUFACTURER))) {
            long andIncrement = this.f7795b.getAndIncrement();
            FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = new FlutterRenderer$ImageReaderSurfaceProducer(this, andIncrement);
            if (tVar == t.resetInBackground) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f7794a.registerImageTexture(andIncrement, flutterRenderer$ImageReaderSurfaceProducer, z3);
            if (z3) {
                b(flutterRenderer$ImageReaderSurfaceProducer);
            }
            this.f7800g.add(flutterRenderer$ImageReaderSurfaceProducer);
            return flutterRenderer$ImageReaderSurfaceProducer;
        }
        i e5 = e();
        return new p(e5.f7762a, this.f7798e, this.f7794a, e5);
    }

    public final i e() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        long andIncrement = this.f7795b.getAndIncrement();
        surfaceTexture.detachFromGLContext();
        i iVar = new i(this, andIncrement, surfaceTexture);
        this.f7794a.registerTexture(iVar.f7762a, iVar.f7763b);
        b(iVar);
        return iVar;
    }

    public final void f(int i6) {
        Iterator it = this.f7799f.iterator();
        while (it.hasNext()) {
            s sVar = (s) ((WeakReference) it.next()).get();
            if (sVar != null) {
                sVar.onTrimMemory(i6);
            } else {
                it.remove();
            }
        }
    }

    public final void g(m mVar) {
        this.f7794a.removeIsDisplayingFlutterUiListener(mVar);
    }

    public final void h(s sVar) {
        HashSet hashSet = this.f7799f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == sVar) {
                hashSet.remove(weakReference);
                return;
            }
        }
    }

    public final void i() {
        Iterator it = this.f7800g.iterator();
        while (it.hasNext()) {
            FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = (FlutterRenderer$ImageReaderSurfaceProducer) it.next();
            u uVar = flutterRenderer$ImageReaderSurfaceProducer.callback;
            if (uVar != null && flutterRenderer$ImageReaderSurfaceProducer.notifiedDestroy) {
                flutterRenderer$ImageReaderSurfaceProducer.notifiedDestroy = false;
                uVar.b();
            }
        }
    }

    public final void j() {
        if (this.f7796c != null) {
            this.f7794a.onSurfaceDestroyed();
            if (this.f7797d) {
                this.f7801h.a();
            }
            this.f7797d = false;
            this.f7796c = null;
        }
    }
}
