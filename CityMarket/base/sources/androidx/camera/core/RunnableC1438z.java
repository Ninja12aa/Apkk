package androidx.camera.core;

import O.C0954e;
import O.InterfaceC0967s;
import O.InterfaceC0968t;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p174kotlin.jvm.internal.Intrinsics;
import p364x.C3349d;

/* JADX INFO: renamed from: androidx.camera.core.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1438z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CameraX f14000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f14001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Executor f14002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0.b.a f14004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f14005f;

    public /* synthetic */ RunnableC1438z(int i10, long j10, Context context, CameraX cameraX, h0.b.a aVar, Executor executor) {
        this.f14000a = cameraX;
        this.f14001b = context;
        this.f14002c = executor;
        this.f14003d = i10;
        this.f14004e = aVar;
        this.f14005f = j10;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x016c  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b9 A[Catch: all -> 0x008d, TryCatch #9 {all -> 0x008d, blocks: (B:3:0x0019, B:5:0x0021, B:7:0x0042, B:9:0x005b, B:11:0x0069, B:13:0x0084, B:22:0x0099, B:23:0x00c2, B:25:0x00c8, B:26:0x00d8, B:28:0x010f, B:29:0x0112, B:30:0x0114, B:33:0x011a, B:37:0x0124, B:38:0x0125, B:39:0x0131, B:50:0x0158, B:54:0x0171, B:56:0x01ab, B:80:0x0214, B:57:0x01af, B:58:0x01b9, B:59:0x01bc, B:62:0x01c2, B:64:0x01c6, B:65:0x01c8, B:68:0x01ce, B:72:0x01d5, B:73:0x01d6, B:75:0x01da, B:76:0x0204, B:78:0x0208, B:79:0x020c, B:85:0x021e, B:46:0x013a, B:47:0x0148, B:48:0x0149, B:49:0x0157, B:66:0x01c9, B:67:0x01cd, B:60:0x01bd, B:61:0x01c1), top: B:94:0x0019, inners: #4, #8 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c6 A[Catch: all -> 0x008d, TryCatch #9 {all -> 0x008d, blocks: (B:3:0x0019, B:5:0x0021, B:7:0x0042, B:9:0x005b, B:11:0x0069, B:13:0x0084, B:22:0x0099, B:23:0x00c2, B:25:0x00c8, B:26:0x00d8, B:28:0x010f, B:29:0x0112, B:30:0x0114, B:33:0x011a, B:37:0x0124, B:38:0x0125, B:39:0x0131, B:50:0x0158, B:54:0x0171, B:56:0x01ab, B:80:0x0214, B:57:0x01af, B:58:0x01b9, B:59:0x01bc, B:62:0x01c2, B:64:0x01c6, B:65:0x01c8, B:68:0x01ce, B:72:0x01d5, B:73:0x01d6, B:75:0x01da, B:76:0x0204, B:78:0x0208, B:79:0x020c, B:85:0x021e, B:46:0x013a, B:47:0x0148, B:48:0x0149, B:49:0x0157, B:66:0x01c9, B:67:0x01cd, B:60:0x01bd, B:61:0x01c1), top: B:94:0x0019, inners: #4, #8 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01d6 A[Catch: all -> 0x008d, TryCatch #9 {all -> 0x008d, blocks: (B:3:0x0019, B:5:0x0021, B:7:0x0042, B:9:0x005b, B:11:0x0069, B:13:0x0084, B:22:0x0099, B:23:0x00c2, B:25:0x00c8, B:26:0x00d8, B:28:0x010f, B:29:0x0112, B:30:0x0114, B:33:0x011a, B:37:0x0124, B:38:0x0125, B:39:0x0131, B:50:0x0158, B:54:0x0171, B:56:0x01ab, B:80:0x0214, B:57:0x01af, B:58:0x01b9, B:59:0x01bc, B:62:0x01c2, B:64:0x01c6, B:65:0x01c8, B:68:0x01ce, B:72:0x01d5, B:73:0x01d6, B:75:0x01da, B:76:0x0204, B:78:0x0208, B:79:0x020c, B:85:0x021e, B:46:0x013a, B:47:0x0148, B:48:0x0149, B:49:0x0157, B:66:0x01c9, B:67:0x01cd, B:60:0x01bd, B:61:0x01c1), top: B:94:0x0019, inners: #4, #8 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01da A[Catch: all -> 0x008d, TryCatch #9 {all -> 0x008d, blocks: (B:3:0x0019, B:5:0x0021, B:7:0x0042, B:9:0x005b, B:11:0x0069, B:13:0x0084, B:22:0x0099, B:23:0x00c2, B:25:0x00c8, B:26:0x00d8, B:28:0x010f, B:29:0x0112, B:30:0x0114, B:33:0x011a, B:37:0x0124, B:38:0x0125, B:39:0x0131, B:50:0x0158, B:54:0x0171, B:56:0x01ab, B:80:0x0214, B:57:0x01af, B:58:0x01b9, B:59:0x01bc, B:62:0x01c2, B:64:0x01c6, B:65:0x01c8, B:68:0x01ce, B:72:0x01d5, B:73:0x01d6, B:75:0x01da, B:76:0x0204, B:78:0x0208, B:79:0x020c, B:85:0x021e, B:46:0x013a, B:47:0x0148, B:48:0x0149, B:49:0x0157, B:66:0x01c9, B:67:0x01cd, B:60:0x01bd, B:61:0x01c1), top: B:94:0x0019, inners: #4, #8 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0204 A[Catch: all -> 0x008d, TryCatch #9 {all -> 0x008d, blocks: (B:3:0x0019, B:5:0x0021, B:7:0x0042, B:9:0x005b, B:11:0x0069, B:13:0x0084, B:22:0x0099, B:23:0x00c2, B:25:0x00c8, B:26:0x00d8, B:28:0x010f, B:29:0x0112, B:30:0x0114, B:33:0x011a, B:37:0x0124, B:38:0x0125, B:39:0x0131, B:50:0x0158, B:54:0x0171, B:56:0x01ab, B:80:0x0214, B:57:0x01af, B:58:0x01b9, B:59:0x01bc, B:62:0x01c2, B:64:0x01c6, B:65:0x01c8, B:68:0x01ce, B:72:0x01d5, B:73:0x01d6, B:75:0x01da, B:76:0x0204, B:78:0x0208, B:79:0x020c, B:85:0x021e, B:46:0x013a, B:47:0x0148, B:48:0x0149, B:49:0x0157, B:66:0x01c9, B:67:0x01cd, B:60:0x01bd, B:61:0x01c1), top: B:94:0x0019, inners: #4, #8 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0208 A[Catch: all -> 0x008d, TryCatch #9 {all -> 0x008d, blocks: (B:3:0x0019, B:5:0x0021, B:7:0x0042, B:9:0x005b, B:11:0x0069, B:13:0x0084, B:22:0x0099, B:23:0x00c2, B:25:0x00c8, B:26:0x00d8, B:28:0x010f, B:29:0x0112, B:30:0x0114, B:33:0x011a, B:37:0x0124, B:38:0x0125, B:39:0x0131, B:50:0x0158, B:54:0x0171, B:56:0x01ab, B:80:0x0214, B:57:0x01af, B:58:0x01b9, B:59:0x01bc, B:62:0x01c2, B:64:0x01c6, B:65:0x01c8, B:68:0x01ce, B:72:0x01d5, B:73:0x01d6, B:75:0x01da, B:76:0x0204, B:78:0x0208, B:79:0x020c, B:85:0x021e, B:46:0x013a, B:47:0x0148, B:48:0x0149, B:49:0x0157, B:66:0x01c9, B:67:0x01cd, B:60:0x01bd, B:61:0x01c1), top: B:94:0x0019, inners: #4, #8 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x020c A[Catch: all -> 0x008d, TryCatch #9 {all -> 0x008d, blocks: (B:3:0x0019, B:5:0x0021, B:7:0x0042, B:9:0x005b, B:11:0x0069, B:13:0x0084, B:22:0x0099, B:23:0x00c2, B:25:0x00c8, B:26:0x00d8, B:28:0x010f, B:29:0x0112, B:30:0x0114, B:33:0x011a, B:37:0x0124, B:38:0x0125, B:39:0x0131, B:50:0x0158, B:54:0x0171, B:56:0x01ab, B:80:0x0214, B:57:0x01af, B:58:0x01b9, B:59:0x01bc, B:62:0x01c2, B:64:0x01c6, B:65:0x01c8, B:68:0x01ce, B:72:0x01d5, B:73:0x01d6, B:75:0x01da, B:76:0x0204, B:78:0x0208, B:79:0x020c, B:85:0x021e, B:46:0x013a, B:47:0x0148, B:48:0x0149, B:49:0x0157, B:66:0x01c9, B:67:0x01cd, B:60:0x01bd, B:61:0x01c1), top: B:94:0x0019, inners: #4, #8 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01da, please report this as an issue */
    /* JADX WARN: Type inference failed for: r1v13, types: [androidx.camera.core.A, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        o0.c cVarB;
        final CameraX cameraX = this.f14000a;
        final Context context = this.f14001b;
        final Executor executor = this.f14002c;
        final int i10 = this.f14003d;
        final h0.b.a aVar = this.f14004e;
        final long j10 = this.f14005f;
        Object obj = CameraX.f13435s;
        cameraX.getClass();
        p366x1.a.a("CX:initAndRetryRecursively");
        try {
            try {
                InterfaceC0968t.b bVarW = cameraX.f13439c.W();
                try {
                    if (bVarW == null) {
                        throw new f0(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                    }
                    C0954e c0954e = new C0954e(cameraX.f13440d, cameraX.f13441e);
                    C1435w c1435wV = cameraX.f13439c.V();
                    O.H hA = O.G.a(context, c1435wV);
                    long jX = cameraX.f13439c.X();
                    UseCaseConfigFactory.b bVarZ = cameraX.f13439c.Z();
                    if (bVarZ == null) {
                        throw new f0(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                    }
                    cameraX.f13445i = bVarZ.a(context);
                    S.l lVar = new S.l(cameraX.f13445i, null);
                    cameraX.f13446j = lVar;
                    cameraX.f13443g = bVarW.a(context, c0954e, c1435wV, jX, cameraX.f13439c, lVar);
                    InterfaceC0967s.a aVarY = cameraX.f13439c.Y();
                    if (aVarY == null) {
                        throw new f0(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                    }
                    p364x.m mVarA = aVarY.a(context, cameraX.f13443g.f(), cameraX.f13443g.b());
                    cameraX.f13444h = mVarA;
                    cameraX.f13446j.b(mVarA);
                    if (executor instanceof r) {
                        ((r) executor).a(cameraX.f13443g);
                    }
                    cameraX.f13437a.i(cameraX.f13443g);
                    C3349d f37200e = cameraX.f13443g.getF37200e();
                    f37200e.g(cameraX.f13437a);
                    cameraX.f13447k = new C1437y(cameraX.f13437a, f37200e, cameraX.f13445i, cameraX.f13446j);
                    Iterator<CameraInternal> it = cameraX.f13437a.h().iterator();
                    while (it.hasNext()) {
                        it.next().p().x(cameraX.f13447k);
                    }
                    cameraX.f13450n.g(hA, cameraX.f13443g, cameraX.f13437a);
                    O.A a10 = cameraX.f13450n;
                    InterfaceC0967s listener = cameraX.f13444h;
                    a10.getClass();
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    a10.f5260m.add(listener);
                    O.A a11 = cameraX.f13450n;
                    C3349d listener2 = cameraX.f13443g.getF37200e();
                    a11.getClass();
                    Intrinsics.checkNotNullParameter(listener2, "listener");
                    a11.f5260m.add(listener2);
                    hA.d(cameraX.f13437a);
                    if (i10 > 1) {
                        CameraX.c(null);
                    }
                    synchronized (cameraX.f13438b) {
                        cameraX.f13452p = CameraX.InternalInitState.INITIALIZED;
                    }
                    aVar.a(null);
                    Trace.endSection();
                } catch (O.G.a e10) {
                    e = e10;
                    O.B b10 = new O.B(j10, i10, e);
                    cVarB = cameraX.f13448l.b(b10);
                    CameraX.c(b10);
                    if (cVarB.f13906b) {
                        synchronized (cameraX.f13438b) {
                            cameraX.f13452p = CameraX.InternalInitState.INITIALIZING_ERROR;
                            if (cVarB.f13907c) {
                                synchronized (cameraX.f13438b) {
                                    cameraX.f13452p = CameraX.InternalInitState.INITIALIZED;
                                    aVar.a(null);
                                }
                            } else {
                                if (e instanceof O.G.a) {
                                    String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((O.G.a) e).f5279a;
                                    h0.c("CameraX", str, e);
                                    aVar.c(new f0(new C1436x(3, str)));
                                } else if (e instanceof f0) {
                                    aVar.c(e);
                                } else {
                                    aVar.c(new f0(e));
                                }
                                cameraX.f13450n.f();
                            }
                        }
                    } else {
                        synchronized (cameraX.f13438b) {
                            cameraX.f13452p = CameraX.InternalInitState.INITIALIZING_ERROR;
                            if (cVarB.f13907c) {
                                synchronized (cameraX.f13438b) {
                                    cameraX.f13452p = CameraX.InternalInitState.INITIALIZED;
                                    aVar.a(null);
                                }
                            } else {
                                if (e instanceof O.G.a) {
                                    String str2 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((O.G.a) e).f5279a;
                                    h0.c("CameraX", str2, e);
                                    aVar.c(new f0(new C1436x(3, str2)));
                                } else if (e instanceof f0) {
                                    aVar.c(e);
                                } else {
                                    aVar.c(new f0(e));
                                }
                                cameraX.f13450n.f();
                            }
                        }
                    }
                } catch (f0 e11) {
                    e = e11;
                    O.B b11 = new O.B(j10, i10, e);
                    cVarB = cameraX.f13448l.b(b11);
                    CameraX.c(b11);
                    if (cVarB.f13906b) {
                        synchronized (cameraX.f13438b) {
                            cameraX.f13452p = CameraX.InternalInitState.INITIALIZING_ERROR;
                            if (cVarB.f13907c) {
                                synchronized (cameraX.f13438b) {
                                    cameraX.f13452p = CameraX.InternalInitState.INITIALIZED;
                                    aVar.a(null);
                                }
                            } else {
                                if (e instanceof O.G.a) {
                                    String str3 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((O.G.a) e).f5279a;
                                    h0.c("CameraX", str3, e);
                                    aVar.c(new f0(new C1436x(3, str3)));
                                } else if (e instanceof f0) {
                                    aVar.c(e);
                                } else {
                                    aVar.c(new f0(e));
                                }
                                cameraX.f13450n.f();
                            }
                        }
                    } else {
                        synchronized (cameraX.f13438b) {
                            cameraX.f13452p = CameraX.InternalInitState.INITIALIZING_ERROR;
                            if (cVarB.f13907c) {
                                synchronized (cameraX.f13438b) {
                                    cameraX.f13452p = CameraX.InternalInitState.INITIALIZED;
                                    aVar.a(null);
                                }
                            } else {
                                if (e instanceof O.G.a) {
                                    String str4 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((O.G.a) e).f5279a;
                                    h0.c("CameraX", str4, e);
                                    aVar.c(new f0(new C1436x(3, str4)));
                                } else if (e instanceof f0) {
                                    aVar.c(e);
                                } else {
                                    aVar.c(new f0(e));
                                }
                                cameraX.f13450n.f();
                            }
                        }
                    }
                } catch (RuntimeException e12) {
                    e = e12;
                    O.B b12 = new O.B(j10, i10, e);
                    cVarB = cameraX.f13448l.b(b12);
                    CameraX.c(b12);
                    if (cVarB.f13906b) {
                        synchronized (cameraX.f13438b) {
                            cameraX.f13452p = CameraX.InternalInitState.INITIALIZING_ERROR;
                            if (cVarB.f13907c) {
                                synchronized (cameraX.f13438b) {
                                    cameraX.f13452p = CameraX.InternalInitState.INITIALIZED;
                                    aVar.a(null);
                                }
                            } else {
                                if (e instanceof O.G.a) {
                                    String str5 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((O.G.a) e).f5279a;
                                    h0.c("CameraX", str5, e);
                                    aVar.c(new f0(new C1436x(3, str5)));
                                } else if (e instanceof f0) {
                                    aVar.c(e);
                                } else {
                                    aVar.c(new f0(e));
                                }
                                cameraX.f13450n.f();
                            }
                        }
                    } else {
                        synchronized (cameraX.f13438b) {
                            cameraX.f13452p = CameraX.InternalInitState.INITIALIZING_ERROR;
                            if (cVarB.f13907c) {
                                synchronized (cameraX.f13438b) {
                                    cameraX.f13452p = CameraX.InternalInitState.INITIALIZED;
                                    aVar.a(null);
                                }
                            } else {
                                if (e instanceof O.G.a) {
                                    String str6 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((O.G.a) e).f5279a;
                                    h0.c("CameraX", str6, e);
                                    aVar.c(new f0(new C1436x(3, str6)));
                                } else if (e instanceof f0) {
                                    aVar.c(e);
                                } else {
                                    aVar.c(new f0(e));
                                }
                                cameraX.f13450n.f();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (O.G.a e13) {
            e = e13;
        } catch (f0 e14) {
            e = e14;
        } catch (RuntimeException e15) {
            e = e15;
        }
        O.B b13 = new O.B(j10, i10, e);
        cVarB = cameraX.f13448l.b(b13);
        CameraX.c(b13);
        if (cVarB.f13906b || i10 >= Integer.MAX_VALUE) {
            synchronized (cameraX.f13438b) {
                cameraX.f13452p = CameraX.InternalInitState.INITIALIZING_ERROR;
            }
            if (cVarB.f13907c) {
                synchronized (cameraX.f13438b) {
                    cameraX.f13452p = CameraX.InternalInitState.INITIALIZED;
                }
                aVar.a(null);
            } else if (e instanceof O.G.a) {
                String str7 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((O.G.a) e).f5279a;
                h0.c("CameraX", str7, e);
                aVar.c(new f0(new C1436x(3, str7)));
            } else if (e instanceof f0) {
                aVar.c(e);
            } else {
                aVar.c(new f0(e));
            }
            Trace.endSection();
        }
        h0.g("CameraX", "Retry init. Start time " + j10 + " current time " + SystemClock.elapsedRealtime(), e);
        Handler handler = cameraX.f13441e;
        ?? r10 = new Runnable() { // from class: androidx.camera.core.A
            @Override // java.lang.Runnable
            public final void run() {
                Object obj2 = CameraX.f13435s;
                int i11 = i10 + 1;
                h0.b.a aVar2 = aVar;
                CameraX cameraX2 = cameraX;
                cameraX2.getClass();
                Context context2 = context;
                Executor executor2 = executor;
                executor2.execute(new RunnableC1438z(i11, j10, context2, cameraX2, aVar2, executor2));
            }
        };
        long j11 = cVarB.f13905a;
        if (Build.VERSION.SDK_INT >= 28) {
            A0.g.a.b(handler, r10, j11);
        } else {
            Message messageObtain = Message.obtain(handler, (Runnable) r10);
            messageObtain.obj = "retry_token";
            handler.sendMessageDelayed(messageObtain, j11);
        }
        cameraX.f13450n.f();
        Trace.endSection();
    }
}
