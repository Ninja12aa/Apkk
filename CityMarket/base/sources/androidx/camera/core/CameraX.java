package androidx.camera.core;

import O.InterfaceC0967s;
import O.InterfaceC0968t;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.util.SparseArray;
import androidx.camera.core.impl.UseCaseConfigFactory;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import kotlin.SynchronizedLazyImpl;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class CameraX {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Object f13435s = new Object();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final SparseArray<Integer> f13436t = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.D f13437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f13439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f13440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f13441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HandlerThread f13442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC0968t f13443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC0967s f13444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public UseCaseConfigFactory f13445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public S.l f13446j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C1437y f13447k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o0 f13448l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h0.b.d f13449m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final O.A f13450n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final SynchronizedLazyImpl f13451o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public InternalInitState f13452p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ListenableFuture<Void> f13453q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Integer f13454r;

    public enum InternalInitState {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public CameraX(Context context, B.b bVar) {
        this(context, bVar, new O.h0());
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x023f, code lost:
    
        r6 = r9;
        r9 = r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CameraX(android.content.Context r9, androidx.camera.core.B.b r10, p301t.a<android.content.Context, O.f0> r11) {
        /*
            Method dump skipped, instruction units count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.CameraX.<init>(android.content.Context, androidx.camera.core.B$b, t.a):void");
    }

    public static void a(Integer num) {
        synchronized (f13435s) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray<Integer> sparseArray = f13436t;
                int iIntValue = sparseArray.get(num.intValue()).intValue() - 1;
                if (iIntValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(iIntValue));
                }
                d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c(O.B b10) {
        if (p366x1.a.c()) {
            int i10 = b10 != null ? b10.f5266a : -1;
            Intrinsics.checkNotNullParameter("CX:CameraProvider-RetryStatus", "counterName");
            int i11 = Build.VERSION.SDK_INT;
            p366x1.a aVar = p366x1.a.f37315a;
            if (i11 >= 29) {
                p366x1.b bVar = p366x1.b.f37321a;
                aVar.getClass();
                String strD = p366x1.a.d("CX:CameraProvider-RetryStatus");
                bVar.getClass();
                p366x1.b.d(i10, strD);
                return;
            }
            aVar.getClass();
            String strD2 = p366x1.a.d("CX:CameraProvider-RetryStatus");
            try {
                if (p366x1.a.f37320f == null) {
                    p366x1.a.f37320f = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
                }
                Method method = p366x1.a.f37320f;
                if (method == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                method.invoke(null, Long.valueOf(p366x1.a.f37316b), strD2, Integer.valueOf(i10));
            } catch (Exception e10) {
                p366x1.a.b("traceCounter", e10);
            }
        }
    }

    public static void d() {
        SparseArray<Integer> sparseArray = f13436t;
        if (sparseArray.size() == 0) {
            h0.f13625a = 3;
            return;
        }
        if (sparseArray.get(3) != null) {
            h0.f13625a = 3;
            return;
        }
        if (sparseArray.get(4) != null) {
            h0.f13625a = 4;
        } else if (sparseArray.get(5) != null) {
            h0.f13625a = 5;
        } else if (sparseArray.get(6) != null) {
            h0.f13625a = 6;
        }
    }

    public final ListenableFuture<Void> b() {
        ListenableFuture<Void> listenableFuture;
        synchronized (this.f13438b) {
            try {
                this.f13441e.removeCallbacksAndMessages("retry_token");
                int iOrdinal = this.f13452p.ordinal();
                if (iOrdinal == 0) {
                    this.f13452p = InternalInitState.SHUTDOWN;
                    R.g.a aVar = R.g.f6424a;
                    listenableFuture = R.j.c.f6431b;
                } else {
                    if (iOrdinal == 1) {
                        throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                    }
                    if (iOrdinal == 2 || iOrdinal == 3) {
                        this.f13452p = InternalInitState.SHUTDOWN;
                        a(this.f13454r);
                        this.f13453q = p111h0.b.a(new B.r(this, 11));
                    }
                    listenableFuture = this.f13453q;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listenableFuture;
    }
}
