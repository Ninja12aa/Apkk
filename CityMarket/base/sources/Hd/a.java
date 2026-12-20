package Hd;

import java.util.Collection;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p046ce.InterfaceC1522v;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;

/* JADX INFO: compiled from: DescriptorResolverUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Td.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1522v f2870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set f2871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f2872c;

    /* JADX INFO: renamed from: Hd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DescriptorResolverUtils.java */
    public class C0041a implements Function1<CallableMemberDescriptor, Unit> {
        public C0041a() {
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
            CallableMemberDescriptor callableMemberDescriptor2 = callableMemberDescriptor;
            if (callableMemberDescriptor2 == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'descriptor' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null");
            }
            a.this.f2870a.b(callableMemberDescriptor2);
            return Unit.f31176a;
        }
    }

    public a(InterfaceC1522v interfaceC1522v, Set set, boolean z10) {
        this.f2870a = interfaceC1522v;
        this.f2871b = set;
        this.f2872c = z10;
    }

    public static /* synthetic */ void e(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "fromSuper";
        } else if (i10 == 2) {
            objArr[0] = "fromCurrent";
        } else if (i10 == 3) {
            objArr[0] = "member";
        } else if (i10 != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i10 == 1 || i10 == 2) {
            objArr[2] = "conflict";
        } else if (i10 == 3 || i10 == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Td.m
    public final void a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            e(0);
            throw null;
        }
        OverridingUtil.t(callableMemberDescriptor, new C0041a());
        this.f2871b.add(callableMemberDescriptor);
    }

    @Override // Td.m
    public final void c(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (callableMemberDescriptor == null) {
            e(3);
            throw null;
        }
        if (!this.f2872c || callableMemberDescriptor.f() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            super.c(callableMemberDescriptor, collection);
        }
    }

    @Override // Td.l
    public final void d(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull CallableMemberDescriptor callableMemberDescriptor2) {
        if (callableMemberDescriptor == null) {
            e(1);
            throw null;
        }
        if (callableMemberDescriptor2 != null) {
            return;
        }
        e(2);
        throw null;
    }
}
