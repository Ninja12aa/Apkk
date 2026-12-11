package V;

import B.E0;
import D.C0079f;
import D.W0;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import c0.C0708A;
import c0.C0715d;
import c0.C0735x;
import c0.C0736y;
import c0.InterfaceC0722k;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import k3.AbstractC1497j;
import k3.InterfaceC1489b;

/* loaded from: classes.dex */
public final /* synthetic */ class Q implements androidx.concurrent.futures.l, InterfaceC1489b {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ Object f3314S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f3315T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f3316U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f3317V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f3318W;

    public /* synthetic */ Q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f3314S = obj;
        this.f3315T = obj2;
        this.f3316U = obj3;
        this.f3317V = obj4;
        this.f3318W = obj5;
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        AbstractC1497j lambda$fetchIfCacheExpiredAndNotThrottled$2;
        lambda$fetchIfCacheExpiredAndNotThrottled$2 = ((ConfigFetchHandler) this.f3314S).lambda$fetchIfCacheExpiredAndNotThrottled$2((AbstractC1497j) this.f3315T, (AbstractC1497j) this.f3316U, (Date) this.f3317V, (Map) this.f3318W, abstractC1497j);
        return lambda$fetchIfCacheExpiredAndNotThrottled$2;
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        Surface surface;
        M.h hVar = (M.h) this.f3314S;
        E0 e02 = (E0) this.f3315T;
        W0 w02 = (W0) this.f3316U;
        X.a aVar = (X.a) this.f3317V;
        C0189e c0189e = (C0189e) this.f3318W;
        B.E e6 = e02.f82c;
        b0.b b2 = b0.c.b(c0189e, e6, aVar);
        C0196l c0196l = c0189e.f3338a;
        Size size = e02.f81b;
        Range range = e02.f83d;
        String str = b2.f6315a;
        C0079f c0079f = b2.f6317c;
        C0715d c0715d = (C0715d) (c0079f != null ? new n.E0(str, w02, c0196l, size, c0079f, e6, range, 2) : new b0.d(str, w02, c0196l, size, e6, range)).get();
        try {
            H1.u uVar = (H1.u) hVar.f2405f;
            Executor executor = (Executor) hVar.f2403d;
            uVar.getClass();
            C0736y c0736y = new C0736y(executor, c0715d);
            hVar.f2406g = c0736y;
            InterfaceC0722k interfaceC0722k = c0736y.f6500f;
            if (interfaceC0722k instanceof C0735x) {
                C0735x c0735x = (C0735x) interfaceC0722k;
                G.k kVar2 = (G.k) hVar.f2404e;
                D.Y y6 = new D.Y(hVar, kVar, e02, 2);
                synchronized (c0735x.f6484S) {
                    c0735x.f6487V = y6;
                    kVar2.getClass();
                    c0735x.f6488W = kVar2;
                    surface = c0735x.f6485T;
                }
                if (surface != null) {
                    try {
                        kVar2.execute(new J(18, y6, surface));
                    } catch (RejectedExecutionException e7) {
                        B5.a.d(c0735x.f6489X.f6495a, "Unable to post to the supplied executor.", e7);
                    }
                }
            } else {
                kVar.d(new AssertionError("The EncoderInput of video isn't a SurfaceInput."));
            }
        } catch (C0708A e8) {
            B5.a.d("VideoEncoderSession", "Unable to initialize video encoder.", e8);
            kVar.d(e8);
        }
        return "ConfigureVideoEncoderFuture " + hVar;
    }
}
