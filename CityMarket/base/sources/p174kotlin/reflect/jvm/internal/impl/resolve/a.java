package p174kotlin.reflect.jvm.internal.impl.resolve;

import Td.d;
import Td.e;
import Td.f;
import Td.i;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;
import p394yd.C;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3383v;
import p394yd.T;
import p394yd.Y;

/* JADX INFO: compiled from: DescriptorEquivalenceForOverrides.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f32631a = new a();

    private a() {
    }

    public static T d(p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar) {
        while (aVar instanceof CallableMemberDescriptor) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) aVar;
            if (callableMemberDescriptor.f() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                break;
            }
            Collection<? extends CallableMemberDescriptor> collectionQ = callableMemberDescriptor.q();
            Intrinsics.checkNotNullExpressionValue(collectionQ, "getOverriddenDescriptors(...)");
            aVar = (CallableMemberDescriptor) CollectionsKt.a0(collectionQ);
            if (aVar == null) {
                return null;
            }
        }
        return aVar.j();
    }

    public final boolean a(@Nullable InterfaceC3369g interfaceC3369g, @Nullable InterfaceC3369g interfaceC3369g2, boolean z10, boolean z11) {
        if ((interfaceC3369g instanceof InterfaceC3364b) && (interfaceC3369g2 instanceof InterfaceC3364b)) {
            return Intrinsics.a(((InterfaceC3364b) interfaceC3369g).k(), ((InterfaceC3364b) interfaceC3369g2).k());
        }
        if ((interfaceC3369g instanceof Y) && (interfaceC3369g2 instanceof Y)) {
            return b((Y) interfaceC3369g, (Y) interfaceC3369g2, z10, d.f8211a);
        }
        if (!(interfaceC3369g instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.a) || !(interfaceC3369g2 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.a)) {
            return ((interfaceC3369g instanceof C) && (interfaceC3369g2 instanceof C)) ? Intrinsics.a(((C) interfaceC3369g).d(), ((C) interfaceC3369g2).d()) : Intrinsics.a(interfaceC3369g, interfaceC3369g2);
        }
        p174kotlin.reflect.jvm.internal.impl.descriptors.a a10 = (p174kotlin.reflect.jvm.internal.impl.descriptors.a) interfaceC3369g;
        p174kotlin.reflect.jvm.internal.impl.descriptors.a b10 = (p174kotlin.reflect.jvm.internal.impl.descriptors.a) interfaceC3369g2;
        g.a kotlinTypeRefiner = g.a.f32756a;
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        boolean z12 = true;
        if (!Intrinsics.a(a10, b10)) {
            if (!Intrinsics.a(a10.getName(), b10.getName()) || ((z11 && (a10 instanceof InterfaceC3383v) && (b10 instanceof InterfaceC3383v) && ((InterfaceC3383v) a10).L() != ((InterfaceC3383v) b10).L()) || ((Intrinsics.a(a10.e(), b10.e()) && (!z10 || !Intrinsics.a(d(a10), d(b10)))) || i.o(a10) || i.o(b10) || !c(a10, b10, e.f8212a, z10)))) {
                return false;
            }
            OverridingUtil overridingUtilE = OverridingUtil.e(kotlinTypeRefiner, new f(z10, a10, b10));
            Intrinsics.checkNotNullExpressionValue(overridingUtilE, "create(...)");
            OverridingUtil.OverrideCompatibilityInfo.Result resultB = overridingUtilE.o(a10, b10, null, true).b();
            OverridingUtil.OverrideCompatibilityInfo.Result result = OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
            if (resultB != result || overridingUtilE.o(b10, a10, null, true).b() != result) {
                z12 = false;
            }
        }
        return z12;
    }

    public final boolean b(@NotNull Y a10, @NotNull Y b10, boolean z10, @NotNull Function2<? super InterfaceC3369g, ? super InterfaceC3369g, Boolean> equivalentCallables) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        Intrinsics.checkNotNullParameter(equivalentCallables, "equivalentCallables");
        if (Intrinsics.a(a10, b10)) {
            return true;
        }
        return !Intrinsics.a(a10.e(), b10.e()) && c(a10, b10, equivalentCallables, z10) && a10.i() == b10.i();
    }

    public final boolean c(InterfaceC3369g interfaceC3369g, InterfaceC3369g interfaceC3369g2, Function2<? super InterfaceC3369g, ? super InterfaceC3369g, Boolean> function2, boolean z10) {
        InterfaceC3369g interfaceC3369gE = interfaceC3369g.e();
        InterfaceC3369g interfaceC3369gE2 = interfaceC3369g2.e();
        return ((interfaceC3369gE instanceof CallableMemberDescriptor) || (interfaceC3369gE2 instanceof CallableMemberDescriptor)) ? function2.invoke(interfaceC3369gE, interfaceC3369gE2).booleanValue() : a(interfaceC3369gE, interfaceC3369gE2, z10, true);
    }
}
