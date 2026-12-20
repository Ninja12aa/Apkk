package Wd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: compiled from: DescriptorUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends p220ne.b.AbstractC0428b<CallableMemberDescriptor, CallableMemberDescriptor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I<CallableMemberDescriptor> f9184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1<CallableMemberDescriptor, Boolean> f9185b;

    /* JADX WARN: Multi-variable type inference failed */
    public f(I<CallableMemberDescriptor> i10, Function1<? super CallableMemberDescriptor, Boolean> function1) {
        this.f9184a = i10;
        this.f9185b = function1;
    }

    @Override // ne.b.d
    public final Object a() {
        return this.f9184a.f31220a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p220ne.b.AbstractC0428b, ne.b.d
    public final void b(Object obj) {
        ?? current = (CallableMemberDescriptor) obj;
        Intrinsics.checkNotNullParameter(current, "current");
        I<CallableMemberDescriptor> i10 = this.f9184a;
        if (i10.f31220a == null && ((Boolean) this.f9185b.invoke(current)).booleanValue()) {
            i10.f31220a = current;
        }
    }

    @Override // p220ne.b.AbstractC0428b, ne.b.d
    public final boolean c(Object obj) {
        CallableMemberDescriptor current = (CallableMemberDescriptor) obj;
        Intrinsics.checkNotNullParameter(current, "current");
        return this.f9184a.f31220a == null;
    }
}
