package io.flutter.embedding.engine.renderer;

import C0.L;
import O6.C0201b;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.o;
import io.flutter.view.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import t7.C1272b;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f12694a;

    /* renamed from: c, reason: collision with root package name */
    public Surface f12696c;

    /* renamed from: h, reason: collision with root package name */
    public final C0201b f12701h;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f12695b = new AtomicLong(0);

    /* renamed from: d, reason: collision with root package name */
    public boolean f12697d = false;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f12698e = new Handler();

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f12699f = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f12700g = new ArrayList();

    public j(FlutterJNI flutterJNI) {
        C0201b c0201b = new C0201b(this, 3);
        this.f12701h = c0201b;
        this.f12694a = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(c0201b);
    }

    public final void a(k kVar) {
        this.f12694a.addIsDisplayingFlutterUiListener(kVar);
        if (this.f12697d) {
            kVar.b();
        }
    }

    public final void b(o oVar) {
        HashSet hashSet = this.f12699f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((o) ((WeakReference) it.next()).get()) == null) {
                it.remove();
            }
        }
        hashSet.add(new WeakReference(oVar));
    }

    public final TextureRegistry$ImageTextureEntry c() {
        FlutterRenderer$ImageTextureRegistryEntry flutterRenderer$ImageTextureRegistryEntry = new FlutterRenderer$ImageTextureRegistryEntry(this, this.f12695b.getAndIncrement());
        flutterRenderer$ImageTextureRegistryEntry.id();
        this.f12694a.registerImageTexture(flutterRenderer$ImageTextureRegistryEntry.id(), flutterRenderer$ImageTextureRegistryEntry, false);
        return flutterRenderer$ImageTextureRegistryEntry;
    }

    public final TextureRegistry$SurfaceProducer d(int i9) {
        if (Build.VERSION.SDK_INT < 29) {
            g e9 = e();
            return new n(e9.f12667a, this.f12698e, this.f12694a, e9);
        }
        long andIncrement = this.f12695b.getAndIncrement();
        FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = new FlutterRenderer$ImageReaderSurfaceProducer(this, andIncrement);
        boolean z8 = i9 == 2;
        this.f12694a.registerImageTexture(andIncrement, flutterRenderer$ImageReaderSurfaceProducer, z8);
        if (z8) {
            b(flutterRenderer$ImageReaderSurfaceProducer);
        }
        this.f12700g.add(flutterRenderer$ImageReaderSurfaceProducer);
        return flutterRenderer$ImageReaderSurfaceProducer;
    }

    public final g e() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        long andIncrement = this.f12695b.getAndIncrement();
        surfaceTexture.detachFromGLContext();
        g gVar = new g(this, andIncrement, surfaceTexture);
        this.f12694a.registerTexture(gVar.f12667a, gVar.f12668b);
        b(gVar);
        return gVar;
    }

    public final void f(int i9) {
        Iterator it = this.f12699f.iterator();
        while (it.hasNext()) {
            o oVar = (o) ((WeakReference) it.next()).get();
            if (oVar != null) {
                oVar.onTrimMemory(i9);
            } else {
                it.remove();
            }
        }
    }

    public final void g(k kVar) {
        this.f12694a.removeIsDisplayingFlutterUiListener(kVar);
    }

    public final void h(o oVar) {
        HashSet hashSet = this.f12699f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == oVar) {
                hashSet.remove(weakReference);
                return;
            }
        }
    }

    public final void i() {
        Iterator it = this.f12700g.iterator();
        while (it.hasNext()) {
            FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = (FlutterRenderer$ImageReaderSurfaceProducer) it.next();
            p pVar = flutterRenderer$ImageReaderSurfaceProducer.callback;
            if (pVar != null && flutterRenderer$ImageReaderSurfaceProducer.notifiedDestroy) {
                flutterRenderer$ImageReaderSurfaceProducer.notifiedDestroy = false;
                C1272b c1272b = (C1272b) pVar;
                if (c1272b.f16325g) {
                    ((L) c1272b.f15815e).R(c1272b.f15813c.getSurface());
                    c1272b.f16325g = false;
                }
            }
        }
    }

    public final void j() {
        if (this.f12696c != null) {
            this.f12694a.onSurfaceDestroyed();
            if (this.f12697d) {
                this.f12701h.a();
            }
            this.f12697d = false;
            this.f12696c = null;
        }
    }
}
