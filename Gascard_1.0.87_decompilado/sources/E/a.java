package E;

import B.E;
import B.L0;
import B.n0;
import E1.x;
import G5.i;
import H.C;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends C.c {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f767c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final E f768a = E.f108e;

    /* renamed from: b, reason: collision with root package name */
    public final b f769b = b.DYNAMIC_RANGE;

    @Override // C.c
    public final b a() {
        return this.f769b;
    }

    @Override // C.c
    public final boolean b(n0 n0Var, C c6) {
        Set a6 = c6.a();
        i.e("getSupportedDynamicRanges(...)", a6);
        x.a("DynamicRangeFeature", "isSupportedIndividually: cameraInfoSupportedDynamicRanges = " + a6 + ", this = " + this);
        E e5 = this.f768a;
        if (a6.contains(e5)) {
            for (L0 l02 : (List) n0Var.f275d) {
                Set j = l02.j(c6);
                x.a("DynamicRangeFeature", "isSupportedIndividually: useCaseSupportedDynamicRanges = " + j + ", this = " + this + ", useCases = " + l02);
                if (j != null && !j.contains(e5)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final String toString() {
        return "DynamicRangeFeature(dynamicRange=" + this.f768a + ')';
    }
}
