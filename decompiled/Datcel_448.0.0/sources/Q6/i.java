package Q6;

import D0.n;
import Z6.m;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.AbstractC1397a;
import z5.C1563d;

/* loaded from: classes.dex */
public final class i implements Z6.f, j {

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f5491a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f5492b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f5493c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f5494d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f5495e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f5496f;

    /* renamed from: t, reason: collision with root package name */
    public int f5497t;

    /* renamed from: u, reason: collision with root package name */
    public final k f5498u;

    /* renamed from: v, reason: collision with root package name */
    public final WeakHashMap f5499v;

    /* renamed from: w, reason: collision with root package name */
    public final n f5500w;

    public i(FlutterJNI flutterJNI) {
        n nVar = new n(15, false);
        nVar.f1314b = (ExecutorService) p2.b.v().f14914d;
        this.f5492b = new HashMap();
        this.f5493c = new HashMap();
        this.f5494d = new Object();
        this.f5495e = new AtomicBoolean(false);
        this.f5496f = new HashMap();
        this.f5497t = 1;
        this.f5498u = new k();
        this.f5499v = new WeakHashMap();
        this.f5491a = flutterJNI;
        this.f5500w = nVar;
    }

    @Override // Z6.f
    public final void a(String str, Z6.d dVar) {
        y(str, dVar, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [Q6.c] */
    public final void b(final String str, final f fVar, final ByteBuffer byteBuffer, final int i9, final long j9) {
        e eVar = fVar != null ? fVar.f5484b : null;
        String a2 = AbstractC1397a.a("PlatformChannel ScheduleHandler on " + str);
        if (Build.VERSION.SDK_INT >= 29) {
            R1.a.a(i9, android.support.v4.media.session.b.B(a2));
        } else {
            String B8 = android.support.v4.media.session.b.B(a2);
            try {
                if (android.support.v4.media.session.b.f8548c == null) {
                    android.support.v4.media.session.b.f8548c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                }
                android.support.v4.media.session.b.f8548c.invoke(null, Long.valueOf(android.support.v4.media.session.b.f8546a), B8, Integer.valueOf(i9));
            } catch (Exception e9) {
                android.support.v4.media.session.b.v("asyncTraceBegin", e9);
            }
        }
        ?? r02 = new Runnable() { // from class: Q6.c
            @Override // java.lang.Runnable
            public final void run() {
                long j10 = j9;
                FlutterJNI flutterJNI = i.this.f5491a;
                StringBuilder sb = new StringBuilder("PlatformChannel ScheduleHandler on ");
                String str2 = str;
                sb.append(str2);
                String a4 = AbstractC1397a.a(sb.toString());
                int i10 = Build.VERSION.SDK_INT;
                int i11 = i9;
                if (i10 >= 29) {
                    R1.a.b(i11, android.support.v4.media.session.b.B(a4));
                } else {
                    String B9 = android.support.v4.media.session.b.B(a4);
                    try {
                        if (android.support.v4.media.session.b.f8549d == null) {
                            android.support.v4.media.session.b.f8549d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                        }
                        android.support.v4.media.session.b.f8549d.invoke(null, Long.valueOf(android.support.v4.media.session.b.f8546a), B9, Integer.valueOf(i11));
                    } catch (Exception e10) {
                        android.support.v4.media.session.b.v("asyncTraceEnd", e10);
                    }
                }
                try {
                    AbstractC1397a.b("DartMessenger#handleMessageFromDart on " + str2);
                    f fVar2 = fVar;
                    ByteBuffer byteBuffer2 = byteBuffer;
                    try {
                        if (fVar2 != null) {
                            try {
                                try {
                                    fVar2.f5483a.k(byteBuffer2, new g(flutterJNI, i11));
                                } catch (Exception e11) {
                                    Log.e("DartMessenger", "Uncaught exception in binary message listener", e11);
                                    flutterJNI.invokePlatformMessageEmptyResponseCallback(i11);
                                }
                            } catch (Error e12) {
                                Thread currentThread = Thread.currentThread();
                                if (currentThread.getUncaughtExceptionHandler() == null) {
                                    throw e12;
                                }
                                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, e12);
                            }
                        } else {
                            flutterJNI.invokePlatformMessageEmptyResponseCallback(i11);
                        }
                        if (byteBuffer2 != null && byteBuffer2.isDirect()) {
                            byteBuffer2.limit(0);
                        }
                        Trace.endSection();
                    } finally {
                    }
                } finally {
                    flutterJNI.cleanupMessageData(j10);
                }
            }
        };
        e eVar2 = eVar;
        if (eVar == null) {
            eVar2 = this.f5498u;
        }
        eVar2.a(r02);
    }

    @Override // Z6.f
    public final void l(String str, ByteBuffer byteBuffer) {
        s(str, byteBuffer, null);
    }

    @Override // Z6.f
    public final C1563d p(m mVar) {
        n nVar = this.f5500w;
        nVar.getClass();
        h hVar = new h((ExecutorService) nVar.f1314b);
        C1563d c1563d = new C1563d(18);
        this.f5499v.put(c1563d, hVar);
        return c1563d;
    }

    @Override // Z6.f
    public final void s(String str, ByteBuffer byteBuffer, Z6.e eVar) {
        AbstractC1397a.b("DartMessenger#send on " + str);
        try {
            int i9 = this.f5497t;
            this.f5497t = i9 + 1;
            if (eVar != null) {
                this.f5496f.put(Integer.valueOf(i9), eVar);
            }
            FlutterJNI flutterJNI = this.f5491a;
            if (byteBuffer == null) {
                flutterJNI.dispatchEmptyPlatformMessage(str, i9);
            } else {
                flutterJNI.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i9);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // Z6.f
    public final void y(String str, Z6.d dVar, C1563d c1563d) {
        e eVar;
        if (dVar == null) {
            synchronized (this.f5494d) {
                this.f5492b.remove(str);
            }
            return;
        }
        if (c1563d != null) {
            eVar = (e) this.f5499v.get(c1563d);
            if (eVar == null) {
                throw new IllegalArgumentException("Unrecognized TaskQueue, use BinaryMessenger to create your TaskQueue (ex makeBackgroundTaskQueue).");
            }
        } else {
            eVar = null;
        }
        synchronized (this.f5494d) {
            try {
                this.f5492b.put(str, new f(dVar, eVar));
                List<d> list = (List) this.f5493c.remove(str);
                if (list == null) {
                    return;
                }
                for (d dVar2 : list) {
                    b(str, (f) this.f5492b.get(str), dVar2.f5480a, dVar2.f5481b, dVar2.f5482c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
