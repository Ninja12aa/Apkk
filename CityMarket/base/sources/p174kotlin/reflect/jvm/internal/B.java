package p174kotlin.reflect.jvm.internal;

import Bd.C0545m;
import Dd.f;
import kotlin.NoWhenBranchMatchedException;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p394yd.C3379q;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3385x;

/* JADX INFO: loaded from: classes3.dex */
public class B implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f31283a;

    public B(W w10) {
        this.f31283a = w10;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        C0545m c0545mG;
        KotlinClassHeader kotlinClassHeader;
        j<Object>[] jVarArr = W.a.f31375m;
        int i10 = W.f31372f;
        W w10 = this.f31283a;
        b bVarH = w10.H();
        W.a aVar = (W.a) w10.f31374e.getValue();
        aVar.getClass();
        j<Object> jVar = KDeclarationContainerImpl.b.f31326b[0];
        Object objInvoke = aVar.f31327a.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        Dd.j jVar2 = (Dd.j) objInvoke;
        InterfaceC3385x interfaceC3385x = jVar2.f1311a.f16803b;
        boolean z10 = bVarH.f32387c;
        Class<T> cls = w10.f31373d;
        InterfaceC3364b interfaceC3364bB = (z10 && cls.isAnnotationPresent(Metadata.class)) ? jVar2.f1311a.b(bVarH) : C3379q.a(interfaceC3385x, bVarH);
        if (interfaceC3364bB != null) {
            return interfaceC3364bB;
        }
        if (cls.isSynthetic()) {
            c0545mG = W.G(bVarH, jVar2);
        } else {
            f.f1303c.getClass();
            f fVarA = f.a.a(cls);
            KotlinClassHeader.Kind kind = (fVarA == null || (kotlinClassHeader = fVarA.f1305b) == null) ? null : kotlinClassHeader.f31749a;
            switch (kind == null ? -1 : W.b.f31386a[kind.ordinal()]) {
                case -1:
                case 6:
                    throw new W0("Unresolved class: " + cls + " (kind = " + kind + ')');
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                case 2:
                case 3:
                case 4:
                    c0545mG = W.G(bVarH, jVar2);
                    break;
                case 5:
                    throw new W0("Unknown class: " + cls + " (kind = " + kind + ')');
            }
        }
        return c0545mG;
    }
}
