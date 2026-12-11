package s2;

import B.InterfaceC0017g0;
import B.InterfaceC0021i0;
import D.C0100p0;
import D.C0111v0;
import D.InterfaceC0110v;
import D.N;
import D.O;
import H.l;
import X2.K3;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.ImageWriter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import m2.j;
import t.C1737a;
import u.C1772l;
import u.D0;
import u.M;
import u2.InterfaceC1789b;
import y.C1887a;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements InterfaceC1789b, H.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11730S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f11731T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f11732U;

    public /* synthetic */ f(int i5, Object obj, Object obj2) {
        this.f11731T = obj;
        this.f11732U = obj2;
        this.f11730S = i5;
    }

    @Override // u2.InterfaceC1789b
    public Object a() {
        ((g) this.f11731T).f11736d.a((j) this.f11732U, this.f11730S + 1, false);
        return null;
    }

    @Override // H.a, t2.InterfaceC1746f
    public ListenableFuture apply(Object obj) {
        InterfaceC0021i0 interfaceC0021i0;
        M m6 = (M) this.f11731T;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) this.f11732U).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            C1772l c1772l = m6.f11891d;
            if (!hasNext) {
                c1772l.A(arrayList2);
                return l.b(arrayList);
            }
            O o6 = (O) it.next();
            N n4 = new N(o6);
            InterfaceC0110v interfaceC0110v = null;
            int i5 = o6.f954c;
            if (i5 == 5) {
                D0 d02 = c1772l.f12011l;
                if (!d02.f11866d && !d02.f11865c) {
                    try {
                        interfaceC0021i0 = (InterfaceC0021i0) d02.f11864b.a();
                    } catch (NoSuchElementException unused) {
                        B5.a.c("ZslControlImpl", "dequeueImageFromBuffer no such element");
                        interfaceC0021i0 = null;
                    }
                    if (interfaceC0021i0 != null) {
                        D0 d03 = c1772l.f12011l;
                        d03.getClass();
                        Image l6 = interfaceC0021i0.l();
                        ImageWriter imageWriter = d03.j;
                        if (imageWriter != null && l6 != null) {
                            try {
                                imageWriter.queueInputImage(l6);
                                InterfaceC0017g0 g2 = interfaceC0021i0.g();
                                if (g2 instanceof I.c) {
                                    interfaceC0110v = ((I.c) g2).f2064a;
                                }
                            } catch (IllegalStateException e6) {
                                B5.a.c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e6.getMessage());
                            }
                        }
                    }
                }
            }
            if (interfaceC0110v != null) {
                n4.f947h = interfaceC0110v;
            } else {
                int i6 = (m6.f11888a != 3 || m6.f11893f) ? (i5 == -1 || i5 == 5) ? 2 : -1 : 4;
                if (i6 != -1) {
                    n4.f942c = i6;
                }
            }
            C1887a c1887a = m6.f11892e;
            if (c1887a.f12634b && this.f11730S == 0 && c1887a.f12633a) {
                C0100p0 s6 = C0100p0.s();
                s6.x(C1737a.J(CaptureRequest.CONTROL_AE_MODE), 3);
                n4.c(new C1737a(2, C0111v0.q(s6)));
            }
            arrayList.add(K3.a(new k2.b(m6, n4)));
            arrayList2.add(n4.d());
        }
    }
}
