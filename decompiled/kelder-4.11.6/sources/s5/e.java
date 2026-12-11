package s5;

import R4.p;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final /* synthetic */ class e extends kotlin.jvm.internal.j implements p {
    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        o5.d p0 = (o5.d) obj;
        int intValue = ((Number) obj2).intValue();
        l.f(p0, "p0");
        f fVar = (f) this.receiver;
        fVar.getClass();
        boolean z2 = !p0.j(intValue) && p0.i(intValue).g();
        fVar.f11758b = z2;
        return Boolean.valueOf(z2);
    }
}
