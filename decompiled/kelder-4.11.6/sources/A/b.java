package A;

import B.A0;
import B.B0;
import B.InterfaceC0021i0;
import B.X;
import B.m0;
import B.r0;
import C.l;
import C.p;
import C.r;
import C0.C0058o;
import D.RunnableC0092l0;
import H0.q;
import H1.C0153j;
import M.h;
import M.o;
import N1.C0175p;
import N1.C0176q;
import N1.DialogC0172m;
import N1.InterfaceC0180v;
import V.C;
import V.C0207x;
import V.O;
import X2.AbstractC0239e4;
import X2.AbstractC0294o;
import X2.E;
import X2.G;
import Y2.AbstractC0375b0;
import Y2.AbstractC0384c0;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Process;
import android.os.Trace;
import androidx.concurrent.futures.k;
import androidx.concurrent.futures.n;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.K;
import c0.C0734w;
import com.facebook.appevents.suggestedevents.ViewObserver;
import io.flutter.Build;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import s0.AbstractC1731f;
import u.AbstractC1781v;
import u.C1778s;
import u.C1779t;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f4T;

    public /* synthetic */ b(int i5, Object obj) {
        this.f3S = i5;
        this.f4T = obj;
    }

    private final void a() {
        q qVar = (q) this.f4T;
        synchronized (qVar.f1802d) {
            try {
                if (qVar.f1806h == null) {
                    return;
                }
                try {
                    t0.g c6 = qVar.c();
                    int i5 = c6.f11807f;
                    if (i5 == 2) {
                        synchronized (qVar.f1802d) {
                        }
                    }
                    if (i5 != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i5 + ")");
                    }
                    try {
                        int i6 = AbstractC1731f.f11714a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        K3.b bVar = qVar.f1801c;
                        Context context = qVar.f1799a;
                        bVar.getClass();
                        t0.g[] gVarArr = {c6};
                        AbstractC0375b0 abstractC0375b0 = o0.c.f11400a;
                        Trace.beginSection(AbstractC0239e4.d("TypefaceCompat.createFromFontInfo"));
                        try {
                            Typeface b2 = o0.c.f11400a.b(context, gVarArr, 0);
                            Trace.endSection();
                            MappedByteBuffer d4 = AbstractC0384c0.d(qVar.f1799a, c6.f11802a);
                            if (d4 == null || b2 == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                C0058o c0058o = new C0058o(b2, G.a(d4));
                                Trace.endSection();
                                synchronized (qVar.f1802d) {
                                    try {
                                        E e6 = qVar.f1806h;
                                        if (e6 != null) {
                                            e6.b(c0058o);
                                        }
                                    } finally {
                                    }
                                }
                                qVar.b();
                            } finally {
                                int i7 = AbstractC1731f.f11714a;
                            }
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    synchronized (qVar.f1802d) {
                        try {
                            E e7 = qVar.f1806h;
                            if (e7 != null) {
                                e7.a(th2);
                            }
                            qVar.b();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3S) {
            case 0:
                e eVar = (e) this.f4T;
                k kVar = eVar.f16g;
                if (kVar != null) {
                    kVar.b(null);
                    eVar.f16g = null;
                    return;
                }
                return;
            case 1:
                X x6 = (X) this.f4T;
                synchronized (x6.m0) {
                    try {
                        x6.f171o0 = null;
                        InterfaceC0021i0 interfaceC0021i0 = x6.f170n0;
                        if (interfaceC0021i0 != null) {
                            x6.f170n0 = null;
                            x6.f(interfaceC0021i0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 2:
                ((r0) this.f4T).p();
                return;
            case 3:
                p pVar = (p) ((l) ((m0) this.f4T).f233b).f430T;
                if (pVar != null) {
                    r rVar = pVar.f456g;
                    AbstractC0294o.a();
                    if (rVar.f468g || rVar.f469h) {
                        return;
                    }
                    rVar.f469h = true;
                    return;
                }
                return;
            case 4:
                C1778s c1778s = (C1778s) this.f4T;
                if (c1778s.f12108c.f12194z0 == 4) {
                    c1778s.f12108c.J(false);
                    return;
                }
                return;
            case 5:
                C1779t c1779t = (C1779t) this.f4T;
                if (c1779t.f12109a.f12194z0 == 9) {
                    c1779t.f12109a.B();
                    return;
                }
                return;
            case 6:
                ((n) this.f4T).cancel(true);
                return;
            case 7:
                Process.setThreadPriority(-16);
                ((Runnable) this.f4T).run();
                return;
            case 8:
                a();
                return;
            case 9:
                ((C0153j) this.f4T).a();
                return;
            case 10:
                ViewObserver.process$lambda$0((ViewObserver) this.f4T);
                return;
            case 11:
                ((o) this.f4T).close();
                return;
            case 12:
                M.f fVar = (M.f) this.f4T;
                fVar.f2396b0 = true;
                fVar.a();
                return;
            case 13:
                ((A0) this.f4T).a();
                return;
            case 14:
                ((D.X) this.f4T).b();
                return;
            case 15:
                M.q qVar = (M.q) ((B0) this.f4T).f65V;
                if (qVar != null) {
                    Iterator it = qVar.values().iterator();
                    while (it.hasNext()) {
                        ((M.n) it.next()).c();
                    }
                    return;
                }
                return;
            case 16:
                N.e eVar2 = (N.e) this.f4T;
                eVar2.f2497X = true;
                eVar2.a();
                return;
            case 17:
                M.q qVar2 = (M.q) ((l) this.f4T).f429S;
                if (qVar2 != null) {
                    Iterator it2 = qVar2.values().iterator();
                    while (it2.hasNext()) {
                        ((M.n) it2.next()).c();
                    }
                    return;
                }
                return;
            case IWLAN_VALUE:
                DialogC0172m.g((DialogC0172m) this.f4T);
                return;
            case LTE_CA_VALUE:
                C0175p c0175p = (C0175p) this.f4T;
                c0175p.f2697a.c(C0176q.b(c0175p.f2698b));
                return;
            case 20:
                ((InterfaceC0180v) this.f4T).onError();
                return;
            case Build.API_LEVELS.API_21 /* 21 */:
                C c6 = (C) ((U.g) this.f4T).f3122U;
                if (c6.f3199d) {
                    return;
                }
                B5.a.b("Recorder", "Retry setupVideo #" + c6.f3200e);
                V.E e6 = c6.f3202g;
                e6.y().addListener(new RunnableC0092l0(c6, c6.f3196a, c6.f3197b, 8), e6.f3253d);
                return;
            case Build.API_LEVELS.API_22 /* 22 */:
                ((O) this.f4T).p();
                return;
            case Build.API_LEVELS.API_23 /* 23 */:
                ((k) ((h) this.f4T).f2410l).b(null);
                return;
            case 24:
                V1.h this$0 = (V1.h) this.f4T;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                this$0.p();
                return;
            case 25:
                Y.c cVar = (Y.c) this.f4T;
                int j = AbstractC1781v.j(cVar.f4061g);
                if (j == 1) {
                    cVar.d(1);
                    cVar.f();
                    return;
                } else {
                    if (j != 2) {
                        return;
                    }
                    B5.a.h("AudioSource", "AudioSource is released. Calling stop() is a no-op.");
                    return;
                }
            case Build.API_LEVELS.API_26 /* 26 */:
                ((U.g) this.f4T).getClass();
                return;
            case Build.API_LEVELS.API_27 /* 27 */:
                Y.c cVar2 = ((C0207x) this.f4T).f3413S;
                cVar2.f4070q = true;
                if (cVar2.f4061g == 2) {
                    cVar2.a();
                    return;
                }
                return;
            case Build.API_LEVELS.API_28 /* 28 */:
                K this$02 = (K) this.f4T;
                kotlin.jvm.internal.l.f(this$02, "this$0");
                int i5 = this$02.f6126T;
                C0697w c0697w = this$02.f6130X;
                if (i5 == 0) {
                    this$02.f6127U = true;
                    c0697w.e(EnumC0689n.ON_PAUSE);
                }
                if (this$02.f6125S == 0 && this$02.f6127U) {
                    c0697w.e(EnumC0689n.ON_STOP);
                    this$02.f6128V = true;
                    return;
                }
                return;
            default:
                ((C0734w) this.f4T).a();
                return;
        }
    }

    public /* synthetic */ b(U.g gVar, boolean z2) {
        this.f3S = 26;
        this.f4T = gVar;
    }
}
