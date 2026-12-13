package A6;

import C0.C0031y;
import C0.L;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f123a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f124b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f125c;

    public /* synthetic */ b(Object obj, boolean z8, int i9) {
        this.f123a = i9;
        this.f125c = obj;
        this.f124b = z8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z8 = this.f124b;
        Object obj = this.f125c;
        switch (this.f123a) {
            case 0:
                Z6.h hVar = ((c) obj).f135u;
                if (hVar != null) {
                    hVar.b(Boolean.valueOf(z8));
                    break;
                }
                break;
            default:
                E0.h hVar2 = (E0.h) obj;
                hVar2.getClass();
                String str = AbstractC1527v.f17731a;
                L l = hVar2.f1924b.f636a;
                if (l.f663X != z8) {
                    l.f663X = z8;
                    l.m.e(23, new C0031y(2, z8));
                    break;
                }
                break;
        }
    }
}
