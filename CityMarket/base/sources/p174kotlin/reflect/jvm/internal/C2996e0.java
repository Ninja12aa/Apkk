package p174kotlin.reflect.jvm.internal;

import B.l;
import Td.j;
import Wd.e;
import java.util.ArrayList;
import java.util.List;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.c;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;
import p394yd.InterfaceC3367e;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2996e0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3002h0 f31448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31449b;

    public C2996e0(C3002h0 c3002h0, String str) {
        this.f31448a = c3002h0;
        this.f31449b = str;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00c6  */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        List listW;
        ArrayList arrayList;
        String f32873b;
        C3002h0 c3002h0 = this.f31448a;
        KDeclarationContainerImpl kDeclarationContainerImpl = c3002h0.f31464g;
        kDeclarationContainerImpl.getClass();
        String name = this.f31449b;
        Intrinsics.checkNotNullParameter(name, "name");
        String signature = c3002h0.f31465h;
        Intrinsics.checkNotNullParameter(signature, "signature");
        if (Intrinsics.a(name, "<init>")) {
            listW = CollectionsKt.i0(kDeclarationContainerImpl.v());
            arrayList = new ArrayList();
            for (Object obj : listW) {
                c cVar = (c) obj;
                if (cVar.B()) {
                    InterfaceC3367e interfaceC3367eE = cVar.e();
                    Intrinsics.checkNotNullExpressionValue(interfaceC3367eE, "getContainingDeclaration(...)");
                    if (j.d(interfaceC3367eE)) {
                        d1.f31445a.getClass();
                        String f32873b2 = d1.c(cVar).getF32873b();
                        if (!n.q(f32873b2, "constructor-impl", false) || !n.i(f32873b2, ")V", false)) {
                            throw new IllegalArgumentException(("Invalid signature of " + cVar + ": " + f32873b2).toString());
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(StringsKt.M(f32873b2, "V"));
                        InterfaceC3367e interfaceC3367eE2 = cVar.e();
                        Intrinsics.checkNotNullExpressionValue(interfaceC3367eE2, "getContainingDeclaration(...)");
                        Intrinsics.checkNotNullParameter(interfaceC3367eE2, "<this>");
                        b bVarF = e.f(interfaceC3367eE2);
                        Intrinsics.c(bVarF);
                        sb2.append(Rd.b.b(bVarF.b()));
                        f32873b = sb2.toString();
                    } else {
                        d1.f31445a.getClass();
                        f32873b = d1.c(cVar).getF32873b();
                    }
                } else {
                    d1.f31445a.getClass();
                    f32873b = d1.c(cVar).getF32873b();
                }
                if (Intrinsics.a(f32873b, signature)) {
                    arrayList.add(obj);
                }
            }
        } else {
            f fVarJ = f.j(name);
            Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
            listW = kDeclarationContainerImpl.w(fVarJ);
            arrayList = new ArrayList();
            for (Object obj2 : listW) {
                d1.f31445a.getClass();
                if (Intrinsics.a(d1.c((p174kotlin.reflect.jvm.internal.impl.descriptors.e) obj2).getF32873b(), signature)) {
                    arrayList.add(obj2);
                }
            }
        }
        if (arrayList.size() == 1) {
            return (p174kotlin.reflect.jvm.internal.impl.descriptors.e) CollectionsKt.Z(arrayList);
        }
        String strN = CollectionsKt.N(listW, "\n", null, null, 0, C2992c0.f31398a, 30);
        StringBuilder sbM = l.m("Function '", name, "' (JVM signature: ", signature, ") not resolved in ");
        sbM.append(kDeclarationContainerImpl);
        sbM.append(':');
        sbM.append(strN.length() == 0 ? " no members found" : "\n".concat(strN));
        throw new W0(sbM.toString());
    }
}
