package B;

import H1.C0144a;
import H1.C0151h;
import H1.C0153j;
import H1.EnumC0154k;
import X2.D2;
import android.graphics.Matrix;
import android.graphics.Rect;
import c5.AbstractC0767v;
import io.flutter.plugin.common.EventChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class S implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f138S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f139T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f140U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f141V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f142W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f143X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ Object f144Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ Object f145Z;

    public /* synthetic */ S(T t3, InterfaceC0021i0 interfaceC0021i0, Matrix matrix, InterfaceC0021i0 interfaceC0021i02, Rect rect, J j, androidx.concurrent.futures.k kVar) {
        this.f139T = t3;
        this.f140U = interfaceC0021i0;
        this.f142W = matrix;
        this.f141V = interfaceC0021i02;
        this.f143X = rect;
        this.f144Y = j;
        this.f145Z = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        boolean z2;
        AtomicBoolean atomicBoolean;
        boolean z6;
        final int i5 = 3;
        final int i6 = 2;
        switch (this.f138S) {
            case 0:
                T t3 = (T) this.f139T;
                InterfaceC0021i0 interfaceC0021i0 = (InterfaceC0021i0) this.f140U;
                Matrix matrix = (Matrix) this.f142W;
                InterfaceC0021i0 interfaceC0021i02 = (InterfaceC0021i0) this.f141V;
                Rect rect = (Rect) this.f143X;
                J j = (J) this.f144Y;
                androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) this.f145Z;
                if (!t3.f164k0) {
                    kVar.d(new F4.f("ImageAnalysis is detached"));
                    return;
                }
                v0 v0Var = new v0(interfaceC0021i02, null, new C0018h(interfaceC0021i0.g().b(), interfaceC0021i0.g().c(), t3.f150W ? 0 : t3.f147T, matrix));
                if (!rect.isEmpty()) {
                    v0Var.d(rect);
                }
                final x1.O o6 = (x1.O) ((k2.b) j.f118T).f10486T;
                if (o6.f12461e == null) {
                    obj = null;
                } else {
                    int ordinal = o6.f12457a.ordinal();
                    Executor executor = o6.f12460d;
                    if (ordinal == 0) {
                        byte[] d4 = D2.d(v0Var, new Rect(0, 0, v0Var.f292Y, v0Var.f293Z), 80, v0Var.f290W.d());
                        kotlin.jvm.internal.l.e(d4, "yuvImageToJpegByteArray(...)");
                        final LinkedHashMap d6 = o6.d(v0Var);
                        d6.put("jpegImage", d4);
                        d6.put("cropRect", x1.O.b(v0Var));
                        final int i7 = 0;
                        executor.execute(new Runnable() { // from class: x1.M
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i7) {
                                    case 0:
                                        EventChannel.EventSink eventSink = o6.f12461e;
                                        if (eventSink != null) {
                                            eventSink.success(d6);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        EventChannel.EventSink eventSink2 = o6.f12461e;
                                        if (eventSink2 != null) {
                                            eventSink2.success(d6);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        EventChannel.EventSink eventSink3 = o6.f12461e;
                                        if (eventSink3 != null) {
                                            eventSink3.success(d6);
                                            break;
                                        }
                                        break;
                                    default:
                                        EventChannel.EventSink eventSink4 = o6.f12461e;
                                        if (eventSink4 != null) {
                                            eventSink4.success(d6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else if (ordinal == 1) {
                        ArrayList c6 = x1.O.c(v0Var);
                        final LinkedHashMap d7 = o6.d(v0Var);
                        d7.put("planes", c6);
                        d7.put("cropRect", x1.O.b(v0Var));
                        final int i8 = 1;
                        executor.execute(new Runnable() { // from class: x1.M
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i8) {
                                    case 0:
                                        EventChannel.EventSink eventSink = o6.f12461e;
                                        if (eventSink != null) {
                                            eventSink.success(d7);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        EventChannel.EventSink eventSink2 = o6.f12461e;
                                        if (eventSink2 != null) {
                                            eventSink2.success(d7);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        EventChannel.EventSink eventSink3 = o6.f12461e;
                                        if (eventSink3 != null) {
                                            eventSink3.success(d7);
                                            break;
                                        }
                                        break;
                                    default:
                                        EventChannel.EventSink eventSink4 = o6.f12461e;
                                        if (eventSink4 != null) {
                                            eventSink4.success(d7);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else if (ordinal == 2) {
                        byte[] e6 = D2.e(v0Var);
                        ArrayList c7 = x1.O.c(v0Var);
                        final LinkedHashMap d8 = o6.d(v0Var);
                        d8.put("nv21Image", e6);
                        d8.put("planes", c7);
                        d8.put("cropRect", x1.O.b(v0Var));
                        executor.execute(new Runnable() { // from class: x1.M
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i6) {
                                    case 0:
                                        EventChannel.EventSink eventSink = o6.f12461e;
                                        if (eventSink != null) {
                                            eventSink.success(d8);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        EventChannel.EventSink eventSink2 = o6.f12461e;
                                        if (eventSink2 != null) {
                                            eventSink2.success(d8);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        EventChannel.EventSink eventSink3 = o6.f12461e;
                                        if (eventSink3 != null) {
                                            eventSink3.success(d8);
                                            break;
                                        }
                                        break;
                                    default:
                                        EventChannel.EventSink eventSink4 = o6.f12461e;
                                        if (eventSink4 != null) {
                                            eventSink4.success(d8);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        if (ordinal != 3) {
                            throw new F4.f();
                        }
                        ArrayList c8 = x1.O.c(v0Var);
                        final LinkedHashMap d9 = o6.d(v0Var);
                        d9.put("planes", c8);
                        executor.execute(new Runnable() { // from class: x1.M
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i5) {
                                    case 0:
                                        EventChannel.EventSink eventSink = o6.f12461e;
                                        if (eventSink != null) {
                                            eventSink.success(d9);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        EventChannel.EventSink eventSink2 = o6.f12461e;
                                        if (eventSink2 != null) {
                                            eventSink2.success(d9);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        EventChannel.EventSink eventSink3 = o6.f12461e;
                                        if (eventSink3 != null) {
                                            eventSink3.success(d9);
                                            break;
                                        }
                                        break;
                                    default:
                                        EventChannel.EventSink eventSink4 = o6.f12461e;
                                        if (eventSink4 != null) {
                                            eventSink4.success(d9);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    j5.e eVar = c5.E.f6563a;
                    obj = null;
                    AbstractC0767v.k(AbstractC0767v.a(j5.d.f10381U), new x1.N(o6, v0Var, null));
                    o6.f12463g = Long.valueOf(System.currentTimeMillis());
                }
                kVar.b(obj);
                return;
            default:
                C0144a c0144a = (C0144a) this.f140U;
                C0151h c0151h = (C0151h) this.f139T;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.f141V;
                Collection collection = (HashSet) this.f142W;
                Collection collection2 = (HashSet) this.f143X;
                Collection collection3 = (HashSet) this.f144Y;
                C0153j this$0 = (C0153j) this.f145Z;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                AtomicBoolean atomicBoolean3 = this$0.f1930d;
                String str = c0151h.f1920a;
                int i9 = c0151h.f1921b;
                Long l6 = c0151h.f1923d;
                String str2 = c0151h.f1924e;
                try {
                    E1.g gVar = C0153j.f1925f;
                    if (gVar.b().f1929c != null) {
                        try {
                            C0144a c0144a2 = gVar.b().f1929c;
                            if ((c0144a2 != null ? c0144a2.f1903a0 : null) == c0144a.f1903a0) {
                                if (!atomicBoolean2.get() && str == null && i9 == 0) {
                                    atomicBoolean3.set(false);
                                    return;
                                }
                                Date date = c0144a.f1895S;
                                if (c0151h.f1921b != 0) {
                                    atomicBoolean = atomicBoolean2;
                                    date = new Date(c0151h.f1921b * 1000);
                                } else {
                                    atomicBoolean = atomicBoolean2;
                                    if (c0151h.f1922c != 0) {
                                        date = new Date((c0151h.f1922c * 1000) + new Date().getTime());
                                    }
                                }
                                Date date2 = date;
                                if (str == null) {
                                    str = c0144a.f1899W;
                                }
                                String str3 = str;
                                String str4 = c0144a.f1902Z;
                                String str5 = c0144a.f1903a0;
                                if (!atomicBoolean.get()) {
                                    collection = c0144a.f1896T;
                                }
                                Collection collection4 = collection;
                                if (!atomicBoolean.get()) {
                                    collection2 = c0144a.f1897U;
                                }
                                Collection collection5 = collection2;
                                if (!atomicBoolean.get()) {
                                    collection3 = c0144a.f1898V;
                                }
                                Collection collection6 = collection3;
                                EnumC0154k enumC0154k = c0144a.f1900X;
                                Date date3 = new Date();
                                Date date4 = l6 != null ? new Date(l6.longValue() * 1000) : c0144a.f1904b0;
                                if (str2 == null) {
                                    str2 = c0144a.f1905c0;
                                }
                                gVar.b().c(new C0144a(str3, str4, str5, collection4, collection5, collection6, enumC0154k, date2, date3, date4, str2), true);
                                z6 = false;
                                atomicBoolean3.set(z6);
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z2 = false;
                            atomicBoolean3.set(z2);
                            throw th;
                        }
                    }
                    z6 = false;
                    atomicBoolean3.set(z6);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    z2 = false;
                }
        }
    }

    public /* synthetic */ S(C0151h c0151h, C0144a c0144a, AtomicBoolean atomicBoolean, HashSet hashSet, HashSet hashSet2, HashSet hashSet3, C0153j c0153j) {
        this.f139T = c0151h;
        this.f140U = c0144a;
        this.f141V = atomicBoolean;
        this.f142W = hashSet;
        this.f143X = hashSet2;
        this.f144Y = hashSet3;
        this.f145Z = c0153j;
    }
}
