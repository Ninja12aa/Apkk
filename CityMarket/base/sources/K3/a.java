package K3;

import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3311w0;
import p316te.InterfaceC3297p;
import p316te.InterfaceC3301r0;
import p379xe.s;
import p395ye.y;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4152b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f4151a = i10;
        this.f4152b = obj;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10;
        Object obj3 = this.f4152b;
        switch (this.f4151a) {
            case 0:
                String html = (String) obj;
                String campaignId = (String) obj2;
                int i11 = d.f4159l;
                Intrinsics.checkNotNullParameter(html, "html");
                Intrinsics.checkNotNullParameter(campaignId, "campaignId");
                d dVar = (d) obj3;
                dVar.f4166g.b(new b(0, dVar, html, campaignId));
                return Unit.f31176a;
            default:
                int iIntValue = ((Integer) obj).intValue();
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                CoroutineContext.a<?> key = element.getKey();
                CoroutineContext.Element elementJ = ((s) obj3).f37577b.j(key);
                if (key != InterfaceC3301r0.f36340i3) {
                    i10 = element != elementJ ? Integer.MIN_VALUE : iIntValue + 1;
                } else {
                    InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) elementJ;
                    InterfaceC3301r0 interfaceC3301r1 = (InterfaceC3301r0) element;
                    while (true) {
                        InterfaceC3301r0 parent = null;
                        if (interfaceC3301r1 == null) {
                            interfaceC3301r1 = null;
                        } else if (interfaceC3301r1 != interfaceC3301r0 && (interfaceC3301r1 instanceof y)) {
                            InterfaceC3297p interfaceC3297p = (InterfaceC3297p) C3311w0.f36353b.get((y) interfaceC3301r1);
                            if (interfaceC3297p != null) {
                                parent = interfaceC3297p.getParent();
                            }
                            interfaceC3301r1 = parent;
                        }
                    }
                    if (interfaceC3301r1 != interfaceC3301r0) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC3301r1 + ", expected child of " + interfaceC3301r0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (interfaceC3301r0 != null) {
                        iIntValue++;
                    }
                    i10 = iIntValue;
                }
                return Integer.valueOf(i10);
        }
    }
}
