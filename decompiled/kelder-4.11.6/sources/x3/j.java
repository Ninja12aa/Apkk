package x3;

import android.content.Context;
import android.os.AsyncTask;
import c3.InterfaceC0742b;
import c3.k;
import c3.o;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import z3.InterfaceC1899a;
import z3.r;

/* loaded from: classes.dex */
public final class j implements InterfaceC0742b, k, c3.g {

    /* renamed from: S, reason: collision with root package name */
    public final A3.c f12598S;

    /* renamed from: T, reason: collision with root package name */
    public final A3.b f12599T;

    /* renamed from: U, reason: collision with root package name */
    public final A3.b f12600U;

    /* renamed from: V, reason: collision with root package name */
    public final y3.d f12601V;

    /* renamed from: W, reason: collision with root package name */
    public InterfaceC1899a f12602W;

    /* renamed from: X, reason: collision with root package name */
    public final o f12603X;

    /* renamed from: Y, reason: collision with root package name */
    public CameraPosition f12604Y;

    /* renamed from: Z, reason: collision with root package name */
    public c f12605Z;

    /* renamed from: a0, reason: collision with root package name */
    public final ReentrantReadWriteLock f12606a0 = new ReentrantReadWriteLock();

    /* renamed from: b0, reason: collision with root package name */
    public g f12607b0;

    /* renamed from: c0, reason: collision with root package name */
    public h f12608c0;

    /* renamed from: d0, reason: collision with root package name */
    public d f12609d0;

    public j(Context context, o oVar, A3.c cVar) {
        this.f12603X = oVar;
        this.f12598S = cVar;
        cVar.getClass();
        this.f12600U = new A3.b(cVar);
        this.f12599T = new A3.b(cVar);
        this.f12602W = new r(context, oVar, this);
        y3.c cVar2 = new y3.c(new y3.b());
        y3.d dVar = new y3.d(5);
        dVar.f12666T = cVar2;
        this.f12601V = dVar;
        this.f12605Z = new c(this);
        this.f12602W.onAdd();
    }

    public final void a() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f12606a0;
        reentrantReadWriteLock.writeLock().lock();
        try {
            this.f12605Z.cancel(true);
            c cVar = new c(this);
            this.f12605Z = cVar;
            cVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Float.valueOf(this.f12603X.c().f8010T));
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    @Override // c3.InterfaceC0742b
    public final void onCameraIdle() {
        InterfaceC1899a interfaceC1899a = this.f12602W;
        if (interfaceC1899a instanceof InterfaceC0742b) {
            ((InterfaceC0742b) interfaceC1899a).onCameraIdle();
        }
        o oVar = this.f12603X;
        oVar.c();
        y3.d dVar = this.f12601V;
        dVar.getClass();
        dVar.getClass();
        CameraPosition cameraPosition = this.f12604Y;
        if (cameraPosition == null || cameraPosition.f8010T != oVar.c().f8010T) {
            this.f12604Y = oVar.c();
            a();
        }
    }

    @Override // c3.g
    public final void onInfoWindowClick(e3.o oVar) {
        this.f12598S.onInfoWindowClick(oVar);
    }

    @Override // c3.k
    public final boolean onMarkerClick(e3.o oVar) {
        return this.f12598S.onMarkerClick(oVar);
    }
}
