package U7;

import J2.N;
import Q7.B;
import Q7.InterfaceC0226g0;
import java.util.List;
import x7.C1502k;
import z7.InterfaceC1575i;
import z7.InterfaceC1576j;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.l implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6877a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6878b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, int i9) {
        super(2);
        this.f6877a = i9;
        this.f6878b = obj;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6877a) {
            case 0:
                int intValue = ((Number) obj).intValue();
                InterfaceC1575i interfaceC1575i = (InterfaceC1575i) obj2;
                InterfaceC1576j key = interfaceC1575i.getKey();
                InterfaceC1575i interfaceC1575i2 = ((m) this.f6878b).f6871b.get(key);
                if (key != B.f5504b) {
                    return Integer.valueOf(interfaceC1575i != interfaceC1575i2 ? Integer.MIN_VALUE : intValue + 1);
                }
                InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) interfaceC1575i2;
                InterfaceC0226g0 interfaceC0226g02 = (InterfaceC0226g0) interfaceC1575i;
                while (true) {
                    if (interfaceC0226g02 == null) {
                        interfaceC0226g02 = null;
                    } else if (interfaceC0226g02 != interfaceC0226g0 && (interfaceC0226g02 instanceof V7.s)) {
                        interfaceC0226g02 = interfaceC0226g02.getParent();
                    }
                }
                if (interfaceC0226g02 == interfaceC0226g0) {
                    if (interfaceC0226g0 != null) {
                        intValue++;
                    }
                    return Integer.valueOf(intValue);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC0226g02 + ", expected child of " + interfaceC0226g0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
            default:
                N.L(new s2.d(1, (Integer) obj2, (List) this.f6878b));
                return C1502k.f17666a;
        }
    }
}
