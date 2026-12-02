package B0;

import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class W implements V {

    /* renamed from: a, reason: collision with root package name */
    public final int f437a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y f438b;

    public W(Y y2, int i6) {
        this.f438b = y2;
        this.f437a = i6;
    }

    @Override // B0.V
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        Y y2 = this.f438b;
        C c6 = y2.f478y;
        int i6 = this.f437a;
        if (c6 != null && i6 < 0 && c6.m().R()) {
            return false;
        }
        return y2.S(arrayList, arrayList2, i6, 1);
    }
}
