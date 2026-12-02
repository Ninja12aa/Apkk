package O2;

import P5.AbstractC0603x;
import P5.C0594n;
import kotlin.jvm.functions.Function2;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class M5 {
    public static final Object a(U5.r rVar, U5.r rVar2, Function2 function2) {
        Object c0594n;
        Object I4;
        try {
            G5.t.b(2, function2);
            c0594n = function2.invoke(rVar2, rVar);
        } catch (P5.B e5) {
            Throwable th = e5.f3748H;
            rVar.G(new C0594n(th, false));
            throw th;
        } catch (Throwable th2) {
            c0594n = new C0594n(th2, false);
        }
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        if (c0594n != enumC1877a && (I4 = rVar.I(c0594n)) != AbstractC0603x.f3821d) {
            rVar.X();
            if (!(I4 instanceof C0594n)) {
                return AbstractC0603x.m(I4);
            }
            throw ((C0594n) I4).f3809a;
        }
        return enumC1877a;
    }
}
