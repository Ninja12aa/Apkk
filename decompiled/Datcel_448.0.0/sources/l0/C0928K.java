package l0;

import java.util.ArrayList;

/* renamed from: l0.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0928K implements InterfaceC0927J {

    /* renamed from: a, reason: collision with root package name */
    public final int f13752a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0930M f13753b;

    public C0928K(C0930M c0930m, int i9) {
        this.f13753b = c0930m;
        this.f13752a = i9;
    }

    @Override // l0.InterfaceC0927J
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        C0930M c0930m = this.f13753b;
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0930m.f13793z;
        int i9 = this.f13752a;
        if (abstractComponentCallbacksC0965x == null || i9 >= 0 || !abstractComponentCallbacksC0965x.p().S(-1, 0)) {
            return c0930m.T(arrayList, arrayList2, i9, 1);
        }
        return false;
    }
}
