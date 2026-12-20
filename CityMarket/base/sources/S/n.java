package S;

import O.InterfaceC0969u;
import android.util.Rational;
import android.util.Size;

/* JADX INFO: compiled from: SupportedOutputSizesSorterLegacy.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rational f6713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6714d;

    public n(InterfaceC0969u interfaceC0969u, Rational rational) {
        this.f6711a = interfaceC0969u.d();
        this.f6712b = interfaceC0969u.s();
        this.f6713c = rational;
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        this.f6714d = z10;
    }

    public final Size a(androidx.camera.core.impl.o oVar) {
        int iS = oVar.S(0);
        Size sizeC = oVar.C();
        if (sizeC == null) {
            return sizeC;
        }
        int iA = Q.c.a(Q.c.b(iS), this.f6711a, 1 == this.f6712b);
        return (iA == 90 || iA == 270) ? new Size(sizeC.getHeight(), sizeC.getWidth()) : sizeC;
    }
}
