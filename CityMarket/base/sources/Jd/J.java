package Jd;

import java.util.LinkedHashSet;
import java.util.List;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;

/* JADX INFO: loaded from: classes3.dex */
public class J implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f3922a;

    public J(W w10) {
        this.f3922a = w10;
    }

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
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        p174kotlin.reflect.j<Object>[] jVarArr = W.f3938m;
        Zd.d kindFilter = Zd.d.f10390l;
        Zd.l.f10411a.getClass();
        Zd.k nameFilter = Zd.l.a.f10413b;
        W w10 = this.f3922a;
        w10.getClass();
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        NoLookupLocation noLookupLocation = NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Zd.d.f10381c.getClass();
        if (kindFilter.a(Zd.d.f10389k)) {
            for (p174kotlin.reflect.jvm.internal.impl.name.f fVar : w10.h(kindFilter, nameFilter)) {
                nameFilter.invoke(fVar);
                p220ne.a.a(linkedHashSet, w10.f(fVar, noLookupLocation));
            }
        }
        Zd.d.f10381c.getClass();
        boolean zA = kindFilter.a(Zd.d.f10386h);
        List<Zd.c> list = kindFilter.f10397a;
        if (zA && !list.contains(Zd.c.a.f10378a)) {
            for (p174kotlin.reflect.jvm.internal.impl.name.f fVar2 : w10.i(kindFilter, nameFilter)) {
                nameFilter.invoke(fVar2);
                linkedHashSet.addAll(w10.g(fVar2, noLookupLocation));
            }
        }
        Zd.d.f10381c.getClass();
        if (kindFilter.a(Zd.d.f10387i) && !list.contains(Zd.c.a.f10378a)) {
            for (p174kotlin.reflect.jvm.internal.impl.name.f fVar3 : w10.o(kindFilter)) {
                nameFilter.invoke(fVar3);
                linkedHashSet.addAll(w10.b(fVar3, noLookupLocation));
            }
        }
        return CollectionsKt.i0(linkedHashSet);
    }
}
