package p174kotlin.reflect.jvm.internal;

import Bd.C0552u;
import Rd.d;
import Rd.h;
import Td.i;
import kotlin.NoWhenBranchMatchedException;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.load.java.C3017m;
import p174kotlin.reflect.jvm.internal.impl.load.java.E;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p378xd.e;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.M;

/* JADX INFO: loaded from: classes3.dex */
public class G0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I0 f31300a;

    public G0(I0 i10) {
        this.f31300a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0037  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        C0552u c0552uQ0;
        boolean zM0;
        Class<?> enclosingClass;
        Object obj = I0.f31304m;
        d1 d1Var = d1.f31445a;
        I0 i10 = this.f31300a;
        M mW = i10.w();
        d1Var.getClass();
        AbstractC3078o abstractC3078oB = d1.b(mW);
        if (!(abstractC3078oB instanceof AbstractC3078o.c)) {
            if (abstractC3078oB instanceof AbstractC3078o.a) {
                return ((AbstractC3078o.a) abstractC3078oB).f32879a;
            }
            if ((abstractC3078oB instanceof AbstractC3078o.b) || (abstractC3078oB instanceof AbstractC3078o.d)) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        AbstractC3078o.c cVar = (AbstractC3078o.c) abstractC3078oB;
        h.f6633a.getClass();
        g gVar = cVar.f32883b;
        boolean z10 = true;
        d.a aVarB = h.b(gVar, cVar.f32885d, cVar.f32886e, true);
        if (aVarB == null) {
            return null;
        }
        M m10 = cVar.f32882a;
        if (m10 == null) {
            C3017m.a(0);
            throw null;
        }
        if (m10.f() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            InterfaceC3369g interfaceC3369gE = m10.e();
            if (interfaceC3369gE == null) {
                C3017m.a(1);
                throw null;
            }
            if (i.l(interfaceC3369gE)) {
                InterfaceC3369g interfaceC3369gE2 = interfaceC3369gE.e();
                if (i.n(interfaceC3369gE2, ClassKind.CLASS) || i.n(interfaceC3369gE2, ClassKind.ENUM_CLASS)) {
                    if (e.a(p378xd.d.f37418a, (InterfaceC3364b) interfaceC3369gE)) {
                        if (i.l(m10.e())) {
                            c0552uQ0 = m10.q0();
                            if (c0552uQ0 == null && c0552uQ0.getAnnotations().M0(E.f31590b)) {
                                zM0 = true;
                            } else {
                                zM0 = m10.getAnnotations().M0(E.f31590b);
                            }
                            if (!zM0) {
                                z10 = false;
                            }
                        } else {
                            z10 = false;
                        }
                    }
                } else if (i.l(m10.e())) {
                    z10 = false;
                } else {
                    c0552uQ0 = m10.q0();
                    if (c0552uQ0 == null) {
                        zM0 = m10.getAnnotations().M0(E.f31590b);
                    } else {
                        zM0 = m10.getAnnotations().M0(E.f31590b);
                    }
                    if (!zM0) {
                        z10 = false;
                    }
                }
            } else if (i.l(m10.e())) {
                z10 = false;
            } else {
                c0552uQ0 = m10.q0();
                if (c0552uQ0 == null) {
                    zM0 = m10.getAnnotations().M0(E.f31590b);
                } else {
                    zM0 = m10.getAnnotations().M0(E.f31590b);
                }
                if (!zM0) {
                    z10 = false;
                }
            }
        } else {
            z10 = false;
        }
        KDeclarationContainerImpl kDeclarationContainerImpl = i10.f31305g;
        if (z10 || h.d(gVar)) {
            enclosingClass = kDeclarationContainerImpl.k().getEnclosingClass();
        } else {
            InterfaceC3369g interfaceC3369gE3 = m10.e();
            enclosingClass = interfaceC3369gE3 instanceof InterfaceC3364b ? f1.k((InterfaceC3364b) interfaceC3369gE3) : kDeclarationContainerImpl.k();
        }
        if (enclosingClass == null) {
            return null;
        }
        try {
            return enclosingClass.getDeclaredField(aVarB.f6621a);
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }
}
