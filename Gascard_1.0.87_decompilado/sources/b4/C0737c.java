package b4;

import B0.AbstractC0050m;
import U2.d;
import W2.n;
import android.content.Context;
import android.os.AsyncTask;
import c4.C0782b;
import c4.e;
import com.google.android.gms.maps.model.CameraPosition;
import d4.i;
import e4.C0925a;
import e4.C0926b;
import io.flutter.plugins.googlemaps.C1073f;
import io.flutter.plugins.googlemaps.C1081j;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: b4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0737c implements U2.a, d, U2.b {

    /* renamed from: H, reason: collision with root package name */
    public final C0926b f6251H;

    /* renamed from: L, reason: collision with root package name */
    public final C0925a f6252L;

    /* renamed from: M, reason: collision with root package name */
    public final C0925a f6253M;

    /* renamed from: Q, reason: collision with root package name */
    public final e f6254Q;

    /* renamed from: X, reason: collision with root package name */
    public i f6255X;

    /* renamed from: Y, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f6256Y;

    /* renamed from: Z, reason: collision with root package name */
    public CameraPosition f6257Z;

    /* renamed from: a0, reason: collision with root package name */
    public AsyncTaskC0736b f6258a0;

    /* renamed from: b0, reason: collision with root package name */
    public final ReentrantReadWriteLock f6259b0 = new ReentrantReadWriteLock();

    /* renamed from: c0, reason: collision with root package name */
    public C1081j f6260c0;

    /* renamed from: d0, reason: collision with root package name */
    public C1073f f6261d0;

    /* JADX WARN: Type inference failed for: r2v1, types: [B0.m, c4.e] */
    public C0737c(Context context, io.sentry.internal.debugmeta.b bVar, C0926b c0926b) {
        this.f6256Y = bVar;
        this.f6251H = c0926b;
        c0926b.getClass();
        this.f6253M = new C0925a(c0926b);
        this.f6252L = new C0925a(c0926b);
        this.f6255X = new i(context, bVar, this);
        c4.d dVar = new c4.d(new C0782b());
        ?? abstractC0050m = new AbstractC0050m(3);
        abstractC0050m.f6443b = dVar;
        this.f6254Q = abstractC0050m;
        this.f6258a0 = new AsyncTaskC0736b(this);
        this.f6255X.c();
    }

    public final void a() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f6259b0;
        reentrantReadWriteLock.writeLock().lock();
        try {
            this.f6258a0.cancel(true);
            AsyncTaskC0736b asyncTaskC0736b = new AsyncTaskC0736b(this);
            this.f6258a0 = asyncTaskC0736b;
            asyncTaskC0736b.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Float.valueOf(this.f6256Y.G().f6958L));
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    @Override // U2.b
    public final void m(n nVar) {
        this.f6251H.m(nVar);
    }

    @Override // U2.d
    public final boolean y(n nVar) {
        return this.f6251H.y(nVar);
    }

    @Override // U2.a
    public final void z() {
        Object obj = this.f6255X;
        if (obj instanceof U2.a) {
            ((U2.a) obj).z();
        }
        io.sentry.internal.debugmeta.b bVar = this.f6256Y;
        bVar.G();
        this.f6254Q.getClass();
        CameraPosition cameraPosition = this.f6257Z;
        if (cameraPosition != null && cameraPosition.f6958L == bVar.G().f6958L) {
            return;
        }
        this.f6257Z = bVar.G();
        a();
    }
}
