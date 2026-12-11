package U2;

import android.location.Location;
import java.util.Objects;
import k3.AbstractC1497j;
import k3.C1498k;
import k3.InterfaceC1489b;
import k3.InterfaceC1491d;
import k3.InterfaceC1494g;

/* renamed from: U2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0182b implements InterfaceC1489b, InterfaceC1491d, InterfaceC1494g {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ C1498k f3140S;

    public /* synthetic */ C0182b(C1498k c1498k, boolean z2) {
        this.f3140S = c1498k;
    }

    @Override // k3.InterfaceC1489b
    public /* synthetic */ Object g(AbstractC1497j abstractC1497j) {
        boolean k6 = abstractC1497j.k();
        C1498k c1498k = this.f3140S;
        if (k6) {
            c1498k.d((Location) abstractC1497j.i());
            return null;
        }
        Exception h6 = abstractC1497j.h();
        Objects.requireNonNull(h6);
        c1498k.c(h6);
        return null;
    }

    @Override // k3.InterfaceC1494g
    public void onCanceled() {
        this.f3140S.f10495a.r();
    }

    @Override // k3.InterfaceC1491d
    public /* synthetic */ void onComplete(AbstractC1497j abstractC1497j) {
        if (abstractC1497j.k()) {
            return;
        }
        Exception h6 = abstractC1497j.h();
        Objects.requireNonNull(h6);
        this.f3140S.c(h6);
    }

    public C0182b(C1498k c1498k) {
        Objects.requireNonNull(c1498k);
        this.f3140S = c1498k;
    }
}
