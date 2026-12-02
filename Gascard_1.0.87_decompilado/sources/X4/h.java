package X4;

import B.RunnableC0035x;
import O2.AbstractC0379w5;
import android.os.Build;
import android.os.Trace;
import g5.C1017k;
import g5.InterfaceC1010d;
import g5.InterfaceC1011e;
import g5.InterfaceC1012f;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import q2.C1567k;
import q5.AbstractC1625a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements InterfaceC1012f, i {

    /* renamed from: H, reason: collision with root package name */
    public final FlutterJNI f5196H;

    /* renamed from: L, reason: collision with root package name */
    public final HashMap f5197L;

    /* renamed from: M, reason: collision with root package name */
    public final HashMap f5198M;

    /* renamed from: Q, reason: collision with root package name */
    public final Object f5199Q;

    /* renamed from: X, reason: collision with root package name */
    public final AtomicBoolean f5200X;

    /* renamed from: Y, reason: collision with root package name */
    public final HashMap f5201Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f5202Z;

    /* renamed from: a0, reason: collision with root package name */
    public final j f5203a0;

    /* renamed from: b0, reason: collision with root package name */
    public final WeakHashMap f5204b0;

    /* renamed from: c0, reason: collision with root package name */
    public final A2.f f5205c0;

    public h(FlutterJNI flutterJNI) {
        A2.f fVar = new A2.f(19, false);
        fVar.f35L = (ExecutorService) C1567k.B().f12440Q;
        this.f5197L = new HashMap();
        this.f5198M = new HashMap();
        this.f5199Q = new Object();
        this.f5200X = new AtomicBoolean(false);
        this.f5201Y = new HashMap();
        this.f5202Z = 1;
        this.f5203a0 = new j();
        this.f5204b0 = new WeakHashMap();
        this.f5196H = flutterJNI;
        this.f5205c0 = fVar;
    }

    @Override // g5.InterfaceC1012f
    public final void a(String str, InterfaceC1010d interfaceC1010d) {
        h(str, interfaceC1010d, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X4.d] */
    public final void b(String str, e eVar, ByteBuffer byteBuffer, int i6, long j) {
        j jVar;
        if (eVar != null) {
            jVar = eVar.f5189b;
        } else {
            jVar = null;
        }
        String a6 = AbstractC1625a.a("PlatformChannel ScheduleHandler on " + str);
        if (Build.VERSION.SDK_INT >= 29) {
            P0.a.a(i6, AbstractC0379w5.d(a6));
        } else {
            String d6 = AbstractC0379w5.d(a6);
            try {
                if (AbstractC0379w5.f3121c == null) {
                    AbstractC0379w5.f3121c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                }
                AbstractC0379w5.f3121c.invoke(null, Long.valueOf(AbstractC0379w5.f3119a), d6, Integer.valueOf(i6));
            } catch (Exception e5) {
                AbstractC0379w5.a("asyncTraceBegin", e5);
            }
        }
        RunnableC0035x runnableC0035x = new RunnableC0035x(this, str, i6, eVar, byteBuffer, j);
        if (jVar == null) {
            jVar = this.f5203a0;
        }
        jVar.a(runnableC0035x);
    }

    @Override // g5.InterfaceC1012f
    public final F3.f d(C1017k c1017k) {
        A2.f fVar = this.f5205c0;
        fVar.getClass();
        g gVar = new g((ExecutorService) fVar.f35L);
        F3.f fVar2 = new F3.f(9);
        this.f5204b0.put(fVar2, gVar);
        return fVar2;
    }

    @Override // g5.InterfaceC1012f
    public final void f(String str, ByteBuffer byteBuffer) {
        j(str, byteBuffer, null);
    }

    @Override // g5.InterfaceC1012f
    public final void h(String str, InterfaceC1010d interfaceC1010d, F3.f fVar) {
        d dVar;
        if (interfaceC1010d == null) {
            synchronized (this.f5199Q) {
                this.f5197L.remove(str);
            }
            return;
        }
        if (fVar != null) {
            dVar = (d) this.f5204b0.get(fVar);
            if (dVar == null) {
                throw new IllegalArgumentException("Unrecognized TaskQueue, use BinaryMessenger to create your TaskQueue (ex makeBackgroundTaskQueue).");
            }
        } else {
            dVar = null;
        }
        synchronized (this.f5199Q) {
            try {
                this.f5197L.put(str, new e(interfaceC1010d, dVar));
                List<c> list = (List) this.f5198M.remove(str);
                if (list == null) {
                    return;
                }
                for (c cVar : list) {
                    b(str, (e) this.f5197L.get(str), cVar.f5185a, cVar.f5186b, cVar.f5187c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g5.InterfaceC1012f
    public final void j(String str, ByteBuffer byteBuffer, InterfaceC1011e interfaceC1011e) {
        AbstractC1625a.b("DartMessenger#send on " + str);
        try {
            int i6 = this.f5202Z;
            this.f5202Z = i6 + 1;
            if (interfaceC1011e != null) {
                this.f5201Y.put(Integer.valueOf(i6), interfaceC1011e);
            }
            FlutterJNI flutterJNI = this.f5196H;
            if (byteBuffer == null) {
                flutterJNI.dispatchEmptyPlatformMessage(str, i6);
            } else {
                flutterJNI.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i6);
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
}
