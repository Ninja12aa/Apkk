package B;

import H.C0073f;
import O2.AbstractC0379w5;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import c0.AbstractC0747F;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.Executor;
import q5.AbstractC1625a;
import s.C1639b;
import u.C1753m;
import z.C1931a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0035x implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f332H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f333L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f334M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ long f335Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f336X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ Object f337Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ Object f338Z;

    public /* synthetic */ RunnableC0035x(A a6, Context context, Executor executor, int i6, a0.i iVar, long j) {
        this.f333L = a6;
        this.f337Y = context;
        this.f334M = executor;
        this.f336X = i6;
        this.f338Z = iVar;
        this.f335Q = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026a A[Catch: all -> 0x0190, TryCatch #9 {all -> 0x0190, blocks: (B:55:0x0125, B:57:0x012d, B:59:0x014a, B:62:0x0163, B:64:0x0167, B:66:0x0171, B:68:0x0187, B:69:0x019c, B:70:0x01c1, B:72:0x01c7, B:74:0x01d7, B:76:0x020c, B:78:0x0212, B:79:0x0218, B:80:0x021a, B:84:0x0220, B:90:0x022a, B:91:0x022b, B:92:0x0237, B:97:0x0259, B:99:0x026a, B:100:0x0271, B:104:0x027f, B:106:0x02b2, B:107:0x02b7, B:108:0x02c2, B:109:0x02c4, B:113:0x02ca, B:115:0x02ce, B:116:0x02d0, B:120:0x02d6, B:124:0x02dd, B:125:0x02de, B:127:0x02e2, B:128:0x030c, B:130:0x0310, B:131:0x0315, B:135:0x0322, B:139:0x023f, B:140:0x024b, B:141:0x024c, B:142:0x0258, B:111:0x02c5, B:112:0x02c9, B:118:0x02d1, B:119:0x02d5), top: B:54:0x0125, inners: #0, #14 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        u0 a6;
        switch (this.f332H) {
            case 0:
                A a7 = (A) this.f333L;
                Context context = (Context) this.f337Y;
                Executor executor = (Executor) this.f334M;
                int i6 = this.f336X;
                a0.i iVar = (a0.i) this.f338Z;
                long j = this.f335Q;
                Trace.beginSection(AbstractC0379w5.d("CX:initAndRetryRecursively"));
                Context a8 = O2.K0.a(context);
                try {
                    try {
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (C0023l0 e5) {
                    e = e5;
                } catch (H.P e6) {
                    e = e6;
                } catch (RuntimeException e7) {
                    e = e7;
                }
                if (a7.f64c.k() != null) {
                    C0073f c0073f = new C0073f(a7.f65d, a7.f66e);
                    C0032u c6 = a7.f64c.c();
                    long p6 = a7.f64c.p();
                    if (a7.f64c.r() != null) {
                        u.I i7 = new u.I(a8);
                        a7.f70i = i7;
                        io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(10, i7);
                        a7.j = bVar;
                        try {
                            a7.f68g = new C1753m(a8, c0073f, c6, p6, a7.f64c, bVar);
                        } catch (C0023l0 e8) {
                            e = e8;
                            a8 = a8;
                            H.H h6 = new H.H(j, e);
                            a6 = a7.f72l.a(h6);
                            if (AbstractC0379w5.b()) {
                                AbstractC0379w5.c(h6.f1170a, "CX:CameraProvider-RetryStatus");
                            }
                            a7.f74n.e();
                            if (!a6.f322b && i6 < Integer.MAX_VALUE) {
                                E1.x.n("CameraX", "Retry init. Start time " + j + " current time " + SystemClock.elapsedRealtime(), e);
                                Handler handler = a7.f66e;
                                RunnableC0035x runnableC0035x = new RunnableC0035x(a7, executor, j, i6, a8, iVar);
                                long j6 = a6.f321a;
                                if (Build.VERSION.SDK_INT >= 28) {
                                    AbstractC0747F.q(handler, runnableC0035x, j6);
                                } else {
                                    Message obtain = Message.obtain(handler, runnableC0035x);
                                    obtain.obj = "retry_token";
                                    handler.sendMessageDelayed(obtain, j6);
                                }
                            } else {
                                synchronized (a7.f63b) {
                                    a7.f75o = EnumC0037z.INITIALIZING_ERROR;
                                }
                                if (a6.f323c) {
                                    synchronized (a7.f63b) {
                                        a7.f75o = EnumC0037z.INITIALIZED;
                                    }
                                    iVar.a(null);
                                } else if (e instanceof H.P) {
                                    String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((H.P) e).f1202H;
                                    E1.x.d("CameraX", str, e);
                                    iVar.b(new Exception(new Exception(str)));
                                } else if (e instanceof C0023l0) {
                                    iVar.b(e);
                                } else {
                                    iVar.b(new Exception(e));
                                }
                            }
                            Trace.endSection();
                            return;
                        } catch (H.P e9) {
                            e = e9;
                            a8 = a8;
                            H.H h62 = new H.H(j, e);
                            a6 = a7.f72l.a(h62);
                            if (AbstractC0379w5.b()) {
                            }
                            a7.f74n.e();
                            if (!a6.f322b) {
                            }
                            synchronized (a7.f63b) {
                            }
                        } catch (RuntimeException e10) {
                            e = e10;
                            a8 = a8;
                            H.H h622 = new H.H(j, e);
                            a6 = a7.f72l.a(h622);
                            if (AbstractC0379w5.b()) {
                            }
                            a7.f74n.e();
                            if (!a6.f322b) {
                            }
                            synchronized (a7.f63b) {
                            }
                        }
                        if (a7.f64c.q() != null) {
                            C1753m c1753m = a7.f68g;
                            u.F a9 = C1639b.a(a8, c1753m.f13319e, c1753m.a());
                            a7.f69h = a9;
                            a7.j.f9934M = a9;
                            if (executor instanceof r) {
                                ((r) executor).a(a7.f68g);
                            }
                            a7.f62a.d(a7.f68g);
                            C1931a c1931a = a7.f68g.f13316b;
                            c1931a.getClass();
                            a7.f71k = new O3.y(a7.f62a, c1931a, a7.f70i, a7.j);
                            Iterator it = a7.f62a.c().iterator();
                            while (it.hasNext()) {
                                ((H.E) it.next()).m().q(a7.f71k);
                            }
                            a7.f74n.f(a7.f68g, a7.f62a);
                            H.G g6 = a7.f74n;
                            u.F f2 = a7.f69h;
                            g6.getClass();
                            G5.i.f("listener", f2);
                            g6.f1159i.add(f2);
                            H.G g7 = a7.f74n;
                            C1931a c1931a2 = a7.f68g.f13316b;
                            g7.getClass();
                            G5.i.f("listener", c1931a2);
                            g7.f1159i.add(c1931a2);
                            H.Q.a(a8, a7.f62a, c6);
                            if (i6 > 1 && AbstractC0379w5.b()) {
                                AbstractC0379w5.c(-1, "CX:CameraProvider-RetryStatus");
                            }
                            synchronized (a7.f63b) {
                                a7.f75o = EnumC0037z.INITIALIZED;
                            }
                            iVar.a(null);
                            Trace.endSection();
                            return;
                        }
                        throw new Exception(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                    }
                    throw new Exception(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                throw new Exception(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
            case 1:
                A a10 = (A) this.f333L;
                Executor executor2 = (Executor) this.f334M;
                executor2.execute(new RunnableC0035x(a10, (Context) this.f337Y, executor2, this.f336X + 1, (a0.i) this.f338Z, this.f335Q));
                return;
            default:
                X4.h hVar = (X4.h) this.f333L;
                String str2 = (String) this.f337Y;
                int i8 = this.f336X;
                X4.e eVar = (X4.e) this.f334M;
                ByteBuffer byteBuffer = (ByteBuffer) this.f338Z;
                long j7 = this.f335Q;
                FlutterJNI flutterJNI = hVar.f5196H;
                String a11 = AbstractC1625a.a("PlatformChannel ScheduleHandler on " + str2);
                if (Build.VERSION.SDK_INT >= 29) {
                    P0.a.b(i8, AbstractC0379w5.d(a11));
                } else {
                    String d6 = AbstractC0379w5.d(a11);
                    try {
                        if (AbstractC0379w5.f3122d == null) {
                            AbstractC0379w5.f3122d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                        }
                        AbstractC0379w5.f3122d.invoke(null, Long.valueOf(AbstractC0379w5.f3119a), d6, Integer.valueOf(i8));
                    } catch (Exception e11) {
                        AbstractC0379w5.a("asyncTraceEnd", e11);
                    }
                }
                try {
                    AbstractC1625a.b("DartMessenger#handleMessageFromDart on " + str2);
                    try {
                        if (eVar != null) {
                            try {
                                try {
                                    eVar.f5188a.t(byteBuffer, new X4.f(flutterJNI, i8));
                                } catch (Exception e12) {
                                    Log.e("DartMessenger", "Uncaught exception in binary message listener", e12);
                                    flutterJNI.invokePlatformMessageEmptyResponseCallback(i8);
                                }
                            } catch (Error e13) {
                                Thread currentThread = Thread.currentThread();
                                if (currentThread.getUncaughtExceptionHandler() != null) {
                                    currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, e13);
                                } else {
                                    throw e13;
                                }
                            }
                        } else {
                            flutterJNI.invokePlatformMessageEmptyResponseCallback(i8);
                        }
                        if (byteBuffer != null && byteBuffer.isDirect()) {
                            byteBuffer.limit(0);
                        }
                        Trace.endSection();
                        return;
                    } finally {
                    }
                } finally {
                    flutterJNI.cleanupMessageData(j7);
                }
        }
    }

    public /* synthetic */ RunnableC0035x(A a6, Executor executor, long j, int i6, Context context, a0.i iVar) {
        this.f333L = a6;
        this.f334M = executor;
        this.f335Q = j;
        this.f336X = i6;
        this.f337Y = context;
        this.f338Z = iVar;
    }

    public /* synthetic */ RunnableC0035x(X4.h hVar, String str, int i6, X4.e eVar, ByteBuffer byteBuffer, long j) {
        this.f333L = hVar;
        this.f337Y = str;
        this.f336X = i6;
        this.f334M = eVar;
        this.f338Z = byteBuffer;
        this.f335Q = j;
    }
}
