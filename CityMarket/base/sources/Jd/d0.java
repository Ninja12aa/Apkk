package Jd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 extends e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f3974p = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final Md.g f3975n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.c f3976o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(@NotNull Id.k c10, @NotNull Md.g jClass, @NotNull p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.c ownerDescriptor) {
        super(c10);
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        this.f3975n = jClass;
        this.f3976o = ownerDescriptor;
    }

    public static p394yd.M v(p394yd.M m10) {
        if (m10.f().isReal()) {
            return m10;
        }
        Collection<? extends CallableMemberDescriptor> collectionQ = m10.q();
        Intrinsics.checkNotNullExpressionValue(collectionQ, "getOverriddenDescriptors(...)");
        Collection<? extends CallableMemberDescriptor> collection = collectionQ;
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            p394yd.M m11 = (p394yd.M) it.next();
            Intrinsics.c(m11);
            arrayList.add(v(m11));
        }
        return (p394yd.M) CollectionsKt.Z(CollectionsKt.C(arrayList));
    }

    @Override // Zd.m, Zd.o
    @Nullable
    public final InterfaceC3366d f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }

    @Override // Jd.W
    @NotNull
    public final Set h(@NotNull Zd.d kindFilter, @Nullable Zd.k kVar) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return EmptySet.f31178a;
    }

    @Override // Jd.W
    @NotNull
    public final Set i(@NotNull Zd.d kindFilter, @Nullable Zd.k kVar) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        LinkedHashSet linkedHashSetK0 = CollectionsKt.k0(this.f3942e.invoke().a());
        p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.c cVar = this.f3976o;
        d0 d0VarB = p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.g.b(cVar);
        Set<p174kotlin.reflect.jvm.internal.impl.name.f> setA = d0VarB != null ? d0VarB.a() : null;
        if (setA == null) {
            setA = EmptySet.f31178a;
        }
        linkedHashSetK0.addAll(setA);
        if (this.f3975n.v()) {
            linkedHashSetK0.addAll(p174kotlin.collections.p.g(p378xd.p.f37447c, p378xd.p.f37445a));
        }
        Id.k kVar2 = this.f3939b;
        linkedHashSetK0.addAll(kVar2.f3236a.f3225x.e(cVar, kVar2));
        return linkedHashSetK0;
    }

    @Override // Jd.W
    public final void j(@NotNull ArrayList result, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        Id.k kVar = this.f3939b;
        kVar.f3236a.f3225x.b(this.f3976o, name, result, kVar);
    }

    @Override // Jd.W
    public final InterfaceC0851c k() {
        return new C0850b(this.f3975n, X.f3958a);
    }

    @Override // Jd.W
    public final void m(@NotNull LinkedHashSet result, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.c cVar = this.f3976o;
        d0 d0VarB = p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.g.b(cVar);
        Collection collectionL0 = d0VarB == null ? EmptySet.f31178a : CollectionsKt.l0(d0VarB.g(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
        Id.d dVar = this.f3939b.f3236a;
        LinkedHashSet linkedHashSetE = Hd.b.e(dVar.f3207f, result, collectionL0, name, dVar.f3222u.a(), this.f3976o);
        Intrinsics.checkNotNullExpressionValue(linkedHashSetE, "resolveOverridesForStaticMembers(...)");
        result.addAll(linkedHashSetE);
        if (this.f3975n.v()) {
            if (name.equals(p378xd.p.f37447c)) {
                Bd.S sF = Td.h.f(cVar);
                Intrinsics.checkNotNullExpressionValue(sF, "createEnumValueOfMethod(...)");
                result.add(sF);
            } else if (name.equals(p378xd.p.f37445a)) {
                Bd.S sG = Td.h.g(cVar);
                Intrinsics.checkNotNullExpressionValue(sG, "createEnumValuesMethod(...)");
                result.add(sG);
            }
        }
    }

    @Override // Jd.e0, Jd.W
    public final void n(@NotNull ArrayList result, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Z z10 = new Z(name);
        p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.c cVar = this.f3976o;
        p220ne.b.b(C2979o.c(cVar), a0.f3962a, new c0(cVar, linkedHashSet, z10));
        boolean zIsEmpty = result.isEmpty();
        Id.k kVar = this.f3939b;
        if (zIsEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                p394yd.M mV = v((p394yd.M) obj);
                Object arrayList = linkedHashMap.get(mV);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(mV, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                Id.d dVar = kVar.f3236a;
                LinkedHashSet linkedHashSetE = Hd.b.e(dVar.f3207f, result, collection, name, dVar.f3222u.a(), this.f3976o);
                Intrinsics.checkNotNullExpressionValue(linkedHashSetE, "resolveOverridesForStaticMembers(...)");
                p174kotlin.collections.u.q(linkedHashSetE, arrayList2);
            }
            result.addAll(arrayList2);
        } else {
            Id.d dVar2 = kVar.f3236a;
            LinkedHashSet linkedHashSetE2 = Hd.b.e(dVar2.f3207f, result, linkedHashSet, name, dVar2.f3222u.a(), this.f3976o);
            Intrinsics.checkNotNullExpressionValue(linkedHashSetE2, "resolveOverridesForStaticMembers(...)");
            result.addAll(linkedHashSetE2);
        }
        if (this.f3975n.v() && Intrinsics.a(name, p378xd.p.f37446b)) {
            p220ne.a.a(result, Td.h.e(cVar));
        }
    }

    @Override // Jd.W
    @NotNull
    public final Set o(@NotNull Zd.d kindFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        LinkedHashSet linkedHashSetK0 = CollectionsKt.k0(this.f3942e.invoke().e());
        Y y10 = Y.f3959a;
        p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.c cVar = this.f3976o;
        p220ne.b.b(C2979o.c(cVar), a0.f3962a, new c0(cVar, linkedHashSetK0, y10));
        if (this.f3975n.v()) {
            linkedHashSetK0.add(p378xd.p.f37446b);
        }
        return linkedHashSetK0;
    }

    @Override // Jd.W
    public final InterfaceC3369g q() {
        return this.f3976o;
    }
}
