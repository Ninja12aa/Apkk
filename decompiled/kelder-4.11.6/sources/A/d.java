package A;

import B.C0028p;
import H.l;
import V.C0207x;
import V.E;
import X2.K3;
import androidx.concurrent.futures.k;
import u.C1772l;
import u.C1785z;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ boolean f8T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f9U;

    public /* synthetic */ d(Object obj, boolean z2, int i5) {
        this.f7S = i5;
        this.f9U = obj;
        this.f8T = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7S) {
            case 0:
                e eVar = (e) this.f9U;
                boolean z2 = eVar.f10a;
                boolean z6 = this.f8T;
                if (z2 != z6) {
                    eVar.f10a = z6;
                    if (!z6) {
                        C0028p c0028p = new C0028p("The camera control has became inactive.", 0);
                        k kVar = eVar.f16g;
                        if (kVar != null) {
                            kVar.d(c0028p);
                            eVar.f16g = null;
                            break;
                        }
                    } else if (eVar.f11b) {
                        C1772l c1772l = eVar.f12c;
                        c1772l.getClass();
                        l.f(K3.a(new k2.b(5, c1772l))).addListener(new b(0, eVar), eVar.f13d);
                        eVar.f11b = false;
                        break;
                    }
                }
                break;
            case 1:
                E e6 = (E) ((U.g) this.f9U).f3122U;
                boolean z7 = e6.f3241U;
                boolean z8 = this.f8T;
                if (z7 == z8) {
                    B5.a.h("Recorder", "Audio source silenced transitions to the same state " + z8);
                    break;
                } else {
                    e6.f3241U = z8;
                    e6.J();
                    break;
                }
            case 2:
                Y.c cVar = ((C0207x) this.f9U).f3413S;
                cVar.f4070q = this.f8T;
                if (cVar.f4061g == 2) {
                    cVar.a();
                    break;
                }
                break;
            default:
                C1785z c1785z = (C1785z) this.f9U;
                boolean z9 = this.f8T;
                c1785z.f12189u0 = z9;
                if (z9 && c1785z.f12194z0 == 4) {
                    c1785z.I(false);
                    break;
                }
                break;
        }
    }
}
