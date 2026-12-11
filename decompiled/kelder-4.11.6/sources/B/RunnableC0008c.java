package B;

import B.E0;
import D.C0094m0;
import D.C0096n0;
import D.InterfaceC0086i0;
import D.InterfaceC0105s0;
import H1.C0150g;
import N1.AbstractC0166g;
import N1.C0162c;
import N1.C0178t;
import N1.InterfaceC0180v;
import U2.C0181a;
import U2.C0182b;
import V.C0193i;
import X2.AbstractC0294o;
import X2.AbstractC0328t4;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.WorkSource;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import b3.C0703a;
import c5.C0754h;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.AppEventsLoggerImpl;
import com.facebook.appevents.aam.MetadataViewObserver;
import com.facebook.appevents.internal.AppEventsLoggerUtility;
import g3.J1;
import io.flutter.Build;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import k3.AbstractC1499l;
import k3.C1498k;
import k3.C1504q;
import org.json.JSONException;
import org.json.JSONObject;
import x1.C1872t;
import x1.C1873u;

/* renamed from: B.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0008c implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f188S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f189T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f190U;

    public /* synthetic */ RunnableC0008c(int i5, Object obj, Object obj2) {
        this.f188S = i5;
        this.f189T = obj;
        this.f190U = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5;
        int i6 = 10;
        int i7 = 1;
        switch (this.f188S) {
            case 0:
                C0010d c0010d = (C0010d) this.f189T;
                c0010d.getClass();
                ((InterfaceC0086i0) this.f190U).b(c0010d);
                return;
            case 1:
                ((u0) this.f189T).a();
                u0 u0Var = (u0) this.f190U;
                if (u0Var != null) {
                    u0Var.a();
                    return;
                }
                return;
            case 2:
                n0 n0Var = (n0) this.f189T;
                n0Var.getClass();
                ((InterfaceC0086i0) this.f190U).b(n0Var);
                return;
            case 3:
                ((q0) this.f189T).b((E0) this.f190U);
                return;
            case 4:
                C.r rVar = ((C.p) this.f189T).f456g;
                AbstractC0294o.a();
                if (rVar.f468g) {
                    return;
                }
                v0.e.g(rVar.f464c.f5597T.isDone(), "onImageCaptured() must be called before onFinalResult()");
                rVar.a();
                C0015f0 c0015f0 = (C0015f0) this.f190U;
                AbstractC0294o.a();
                C.f fVar = rVar.f462a;
                fVar.f415b.execute(new RunnableC0008c(i6, fVar, c0015f0));
                return;
            case 5:
                C.r rVar2 = ((C.p) this.f189T).f456g;
                AbstractC0294o.a();
                boolean z2 = rVar2.f468g;
                InterfaceC0021i0 interfaceC0021i0 = (InterfaceC0021i0) this.f190U;
                if (z2) {
                    interfaceC0021i0.close();
                    return;
                }
                v0.e.g(rVar2.f464c.f5597T.isDone(), "onImageCaptured() must be called before onFinalResult()");
                rVar2.a();
                C.f fVar2 = rVar2.f462a;
                fVar2.f415b.execute(new C.u(fVar2, interfaceC0021i0, 0));
                return;
            case 6:
                C.r rVar3 = ((C.p) this.f189T).f456g;
                AbstractC0294o.a();
                if (rVar3.f468g) {
                    return;
                }
                v0.e.g(rVar3.f464c.f5597T.isDone(), "onImageCaptured() must be called before onFinalResult()");
                rVar3.a();
                C.f fVar3 = rVar3.f462a;
                fVar3.f415b.execute(new RunnableC0008c(9, fVar3, (C0011d0) this.f190U));
                return;
            case 7:
                C.r rVar4 = ((C.p) this.f189T).f456g;
                AbstractC0294o.a();
                if (rVar4.f468g) {
                    return;
                }
                C.f fVar4 = rVar4.f462a;
                fVar4.f415b.execute(new C.u(fVar4, (Bitmap) this.f190U, 1));
                return;
            case 8:
                ((C.t) this.f189T).f477W.remove((C.r) this.f190U);
                return;
            case 9:
                J1 j12 = ((C.f) this.f189T).f416c;
                Objects.requireNonNull(j12);
                C0011d0 c0011d0 = (C0011d0) this.f190U;
                Objects.requireNonNull(c0011d0);
                C1873u c1873u = (C1873u) j12.f9189T;
                List list = c1873u.f12585f0;
                if (list == null || kotlin.jvm.internal.l.a(c1873u.f12586g0, list)) {
                    i5 = 1;
                } else {
                    Uri uri = c0011d0.f197a;
                    kotlin.jvm.internal.l.c(uri);
                    String path = uri.getPath();
                    kotlin.jvm.internal.l.c(path);
                    K0.g gVar = new K0.g(path);
                    Bitmap decodeFile = BitmapFactory.decodeFile(uri.getPath());
                    Bitmap createBitmap = Bitmap.createBitmap(decodeFile.getWidth(), decodeFile.getHeight(), Bitmap.Config.ARGB_8888);
                    kotlin.jvm.internal.l.e(createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint();
                    List list2 = c1873u.f12585f0;
                    kotlin.jvm.internal.l.c(list2);
                    ArrayList arrayList = new ArrayList(G4.m.i(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Float.valueOf((float) ((Number) it.next()).doubleValue()));
                        i7 = i7;
                    }
                    i5 = i7;
                    float[] fArr = new float[arrayList.size()];
                    Iterator it2 = arrayList.iterator();
                    int i8 = 0;
                    while (it2.hasNext()) {
                        fArr[i8] = ((Number) it2.next()).floatValue();
                        i8++;
                    }
                    paint.setColorFilter(new ColorMatrixColorFilter(fArr));
                    canvas.drawBitmap(decodeFile, 0.0f, 0.0f, paint);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(uri.getPath());
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                            fileOutputStream.close();
                            gVar.D();
                        } finally {
                        }
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                boolean z6 = c1873u.f12581b0.f12450a;
                C0754h c0754h = (C0754h) j12.f9191V;
                if (!z6) {
                    c0754h.getClass();
                    if (C0754h.f6610Y.get(c0754h) instanceof c5.g0) {
                        c0754h.resumeWith(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                C1872t c1872t = new C1872t(c0011d0, (C0009c0) j12.f9190U, c0754h);
                if (z6) {
                    Activity activity = c1873u.f12574U;
                    kotlin.jvm.internal.l.c(activity);
                    if (AbstractC0328t4.a(activity, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        C0181a c0181a = c1873u.f12580a0;
                        if (c0181a == null) {
                            kotlin.jvm.internal.l.k("fusedLocationClient");
                            throw null;
                        }
                        i1.n nVar = c1873u.f12582c0.f10494a;
                        b3.m.a(100);
                        C0703a c0703a = new C0703a(10000L, 0, 100, Long.MAX_VALUE, false, 0, new WorkSource(null), null);
                        if (nVar != null) {
                            F2.C.b(!((C1504q) nVar.f9994T).j(), "cancellationToken may not be already canceled");
                        }
                        E2.j b2 = E2.j.b();
                        b2.f1353d = new U.g(i5, c0703a, nVar);
                        b2.f1352c = 2415;
                        boolean z7 = false;
                        C1504q d4 = c0181a.d(0, b2.a());
                        if (nVar != null) {
                            C1498k c1498k = new C1498k(nVar);
                            C0182b c0182b = new C0182b(c1498k, z7);
                            d4.getClass();
                            d4.f(AbstractC1499l.f10496a, c0182b);
                            d4 = c1498k.f10495a;
                        }
                        d4.c(new k2.b(16, c1872t));
                        return;
                    }
                }
                c1872t.invoke(null);
                return;
            case 10:
                J1 j13 = ((C.f) this.f189T).f416c;
                if (j13 == null) {
                    throw new IllegalStateException("One and only one callback is allowed.");
                }
                Log.e("Y2.D0", "Error capturing picture", (C0015f0) this.f190U);
                ((C0754h) j13.f9191V).resumeWith(Boolean.FALSE);
                return;
            case 11:
                InterfaceC0105s0 interfaceC0105s0 = (InterfaceC0105s0) this.f190U;
                D.T t3 = (D.T) this.f189T;
                t3.getClass();
                try {
                    interfaceC0105s0.a(t3.f987S.f1758T);
                    return;
                } catch (InterruptedException | ExecutionException e7) {
                    interfaceC0105s0.onError(e7);
                    return;
                }
            case 12:
                D.X x6 = (D.X) this.f189T;
                String str = (String) this.f190U;
                x6.getClass();
                try {
                    x6.f1019e.get();
                    x6.e(D.X.f1014n.decrementAndGet(), "Surface terminated", D.X.f1013m.get());
                    return;
                } catch (Exception e8) {
                    B5.a.c("DeferrableSurface", "Unexpected surface termination for " + x6 + "\nStack Trace:\n" + str);
                    synchronized (x6.f1015a) {
                        throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", x6, Boolean.valueOf(x6.f1017c), Integer.valueOf(x6.f1016b)), e8);
                    }
                }
            case 13:
                ((androidx.lifecycle.E) ((C0009c0) this.f189T).f192T).removeObserver((C0094m0) this.f190U);
                return;
            case 14:
                C0096n0 c0096n0 = (C0096n0) ((androidx.lifecycle.E) ((C0009c0) this.f189T).f192T).getValue();
                androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) this.f190U;
                if (c0096n0 == null) {
                    kVar.d(new IllegalStateException("Observable has not yet been initialized with a value."));
                    return;
                } else {
                    kVar.b(c0096n0.f1153a);
                    return;
                }
            case 15:
                C0094m0 c0094m0 = (C0094m0) this.f189T;
                if (c0094m0.f1143a.get()) {
                    C0096n0 c0096n02 = (C0096n0) this.f190U;
                    c0096n02.getClass();
                    c0094m0.f1144b.a(c0096n02.f1153a);
                    return;
                }
                return;
            case 16:
                ((androidx.concurrent.futures.k) this.f189T).b(null);
                ((androidx.concurrent.futures.n) this.f190U).cancel(true);
                return;
            case 17:
                Context context = (Context) this.f189T;
                String str2 = (String) this.f190U;
                H1.w wVar = H1.w.f1987a;
                if (S1.a.b(wVar)) {
                    return;
                }
                try {
                    C0162c b4 = AbstractC0166g.b(context);
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                    String concat = str2.concat("ping");
                    long j = sharedPreferences.getLong(concat, 0L);
                    try {
                        JSONObject jSONObjectForGraphAPICall = AppEventsLoggerUtility.getJSONObjectForGraphAPICall(AppEventsLoggerUtility.GraphAPIActivityType.MOBILE_INSTALL_EVENT, b4, AppEventsLogger.Companion.getAnonymousAppDeviceGUID(context), H1.w.f(context), context);
                        String installReferrer = AppEventsLoggerImpl.Companion.getInstallReferrer();
                        if (installReferrer != null) {
                            jSONObjectForGraphAPICall.put("install_referrer", installReferrer);
                        }
                        String format = String.format("%s/activities", Arrays.copyOf(new Object[]{str2}, 1));
                        H1.w.f2003r.getClass();
                        String str3 = H1.F.j;
                        H1.F q2 = W2.u.q(null, format, jSONObjectForGraphAPICall, null);
                        if (j == 0 && q2.c().f1856c == null) {
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            edit.putLong(concat, System.currentTimeMillis());
                            edit.apply();
                            L3.a aVar = N1.A.f2570c;
                            L3.a.q(H1.K.f1863U, "H1.w", "MOBILE_APP_INSTALL has been logged");
                            return;
                        }
                        return;
                    } catch (JSONException e9) {
                        throw new H1.q("An error occurred while publishing install.", e9);
                    }
                } catch (Exception unused) {
                    return;
                } catch (Throwable th) {
                    S1.a.a(wVar, th);
                    return;
                }
            case IWLAN_VALUE:
                ArrayList arrayList2 = (ArrayList) this.f189T;
                H1.H requests = (H1.H) this.f190U;
                kotlin.jvm.internal.l.f(requests, "$requests");
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    Pair pair = (Pair) it3.next();
                    H1.A a3 = (H1.A) pair.first;
                    Object obj = pair.second;
                    kotlin.jvm.internal.l.e(obj, "pair.second");
                    a3.a((H1.I) obj);
                }
                Iterator it4 = requests.f1852V.iterator();
                while (it4.hasNext()) {
                    ((C0150g) it4.next()).f1919a.run();
                }
                return;
            case LTE_CA_VALUE:
                MetadataViewObserver.process$lambda$0((View) this.f189T, (MetadataViewObserver) this.f190U);
                return;
            case 20:
                ((M.f) this.f189T).f2397c0.add((M.a) this.f190U);
                return;
            case Build.API_LEVELS.API_21 /* 21 */:
                M.f fVar5 = (M.f) this.f189T;
                G.e eVar = fVar5.f2389U;
                M.o oVar = (M.o) this.f190U;
                Surface c6 = oVar.c(eVar, new I.d(i7, fVar5, oVar));
                fVar5.f2387S.h(c6);
                fVar5.f2394Z.put(oVar, c6);
                return;
            case Build.API_LEVELS.API_22 /* 22 */:
                final M.f fVar6 = (M.f) this.f189T;
                fVar6.f2395a0++;
                M.h hVar = fVar6.f2387S;
                O.i.d((AtomicBoolean) hVar.f2403d, true);
                O.i.c((Thread) hVar.f2405f);
                final SurfaceTexture surfaceTexture = new SurfaceTexture(hVar.f2402c);
                final E0 e02 = (E0) this.f190U;
                Size size = e02.f81b;
                surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                A.f fVar7 = new A.f(7, fVar6, e02);
                G.e eVar2 = fVar6.f2389U;
                e02.c(eVar2, fVar7);
                e02.b(surface, eVar2, new v0.a() { // from class: M.d
                    @Override // v0.a
                    public final void accept(Object obj2) {
                        f fVar8 = f.this;
                        E0 e03 = e02;
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        Surface surface2 = surface;
                        fVar8.getClass();
                        synchronized (e03.f80a) {
                            e03.f92n = null;
                            e03.f93o = null;
                        }
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface2.release();
                        fVar8.f2395a0--;
                        fVar8.a();
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(fVar6, fVar6.f2390V);
                return;
            case Build.API_LEVELS.API_23 /* 23 */:
                M.o oVar2 = (M.o) this.f189T;
                oVar2.getClass();
                ((v0.a) ((AtomicReference) this.f190U).get()).accept(new C0024l(oVar2));
                return;
            case 24:
                final N.e eVar3 = (N.e) this.f189T;
                eVar3.f2496W++;
                E0 e03 = (E0) this.f190U;
                N.c cVar = eVar3.f2492S;
                O.i.d((AtomicBoolean) cVar.f2403d, true);
                O.i.c((Thread) cVar.f2405f);
                boolean z8 = e03.f85f;
                final SurfaceTexture surfaceTexture2 = new SurfaceTexture(z8 ? cVar.f2485o : cVar.f2486p);
                Size size2 = e03.f81b;
                surfaceTexture2.setDefaultBufferSize(size2.getWidth(), size2.getHeight());
                final Surface surface2 = new Surface(surfaceTexture2);
                e03.b(surface2, eVar3.f2494U, new v0.a() { // from class: N.d
                    @Override // v0.a
                    public final void accept(Object obj2) {
                        e eVar4 = e.this;
                        eVar4.getClass();
                        SurfaceTexture surfaceTexture3 = surfaceTexture2;
                        surfaceTexture3.setOnFrameAvailableListener(null);
                        surfaceTexture3.release();
                        surface2.release();
                        eVar4.f2496W--;
                        eVar4.a();
                    }
                });
                if (z8) {
                    eVar3.f2500a0 = surfaceTexture2;
                    return;
                } else {
                    eVar3.f2501b0 = surfaceTexture2;
                    surfaceTexture2.setOnFrameAvailableListener(eVar3, eVar3.f2495V);
                    return;
                }
            case 25:
                N.e eVar4 = (N.e) this.f189T;
                G.e eVar5 = eVar4.f2494U;
                M.o oVar3 = (M.o) this.f190U;
                Surface c7 = oVar3.c(eVar5, new I.d(2, eVar4, oVar3));
                eVar4.f2492S.h(c7);
                eVar4.f2499Z.put(oVar3, c7);
                return;
            case Build.API_LEVELS.API_26 /* 26 */:
                ((InterfaceC0180v) this.f189T).onSuccess((C0178t) this.f190U);
                return;
            case Build.API_LEVELS.API_27 /* 27 */:
                ((G.k) this.f189T).execute((Runnable) this.f190U);
                return;
            case Build.API_LEVELS.API_28 /* 28 */:
                ((C0193i) this.f189T).f3364b0.accept((V.Y) this.f190U);
                return;
            default:
                V.O o6 = (V.O) this.f189T;
                if (((M.m) this.f190U) == o6.f3300o) {
                    o6.H();
                    return;
                }
                return;
        }
    }
}
