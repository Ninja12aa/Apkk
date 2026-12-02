package io.flutter.plugins.googlemaps;

import android.util.Log;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import x0.C1882a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K0 implements C0 {

    /* renamed from: a, reason: collision with root package name */
    public int f8050a;

    /* renamed from: b, reason: collision with root package name */
    public int f8051b;

    /* renamed from: c, reason: collision with root package name */
    public int f8052c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f8053d;

    /* renamed from: e, reason: collision with root package name */
    public Object f8054e;

    /* renamed from: f, reason: collision with root package name */
    public Object f8055f;

    public K0(e3.m mVar, int i6, int i7, int i8) {
        this.f8055f = mVar;
        this.f8053d = new CountDownLatch(1);
        this.f8050a = i6;
        this.f8051b = i7;
        this.f8052c = i8;
    }

    @Override // io.flutter.plugins.googlemaps.C0
    public void a(Object obj) {
        this.f8054e = (x0) obj;
        ((CountDownLatch) this.f8053d).countDown();
    }

    @Override // io.flutter.plugins.googlemaps.C0
    public void b(C1097y c1097y) {
        Log.e("TileProviderController", "Can't get tile: errorCode = " + c1097y.f8308H + ", errorMessage = " + c1097y.getMessage() + ", date = " + c1097y.f8309L);
        this.f8054e = null;
        ((CountDownLatch) this.f8053d).countDown();
    }

    public void c() {
        this.f8050a = 1;
        this.f8054e = (w0.p) this.f8053d;
        this.f8052c = 0;
    }

    public boolean d() {
        C1882a b6 = ((w0.p) this.f8054e).f13907b.b();
        int a6 = b6.a(6);
        if ((a6 != 0 && ((ByteBuffer) b6.f12100Q).get(a6 + b6.f12097H) != 0) || this.f8051b == 65039) {
            return true;
        }
        return false;
    }

    public K0(w0.p pVar) {
        this.f8050a = 1;
        this.f8053d = pVar;
        this.f8054e = pVar;
    }
}
