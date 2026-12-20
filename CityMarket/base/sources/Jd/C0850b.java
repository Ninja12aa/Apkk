package Jd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Jd.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeclaredMemberIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
public class C0850b implements InterfaceC0851c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Md.g f3963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<Md.p, Boolean> f3964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C0849a f3965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3968f;

    /* JADX WARN: Multi-variable type inference failed */
    public C0850b(@NotNull Md.g jClass, @NotNull Function1<? super Md.p, Boolean> memberFilter) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(memberFilter, "memberFilter");
        this.f3963a = jClass;
        this.f3964b = memberFilter;
        C0849a c0849a = new C0849a(this);
        this.f3965c = c0849a;
        p252pe.e eVarH = p252pe.t.h(CollectionsKt.A(jClass.G()), c0849a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        pe.e.a aVar = new pe.e.a(eVarH);
        while (aVar.hasNext()) {
            Object next = aVar.next();
            p174kotlin.reflect.jvm.internal.impl.name.f name = ((Md.q) next).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.f3966d = linkedHashMap;
        p252pe.e eVarH2 = p252pe.t.h(CollectionsKt.A(this.f3963a.x()), this.f3964b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        pe.e.a aVar2 = new pe.e.a(eVarH2);
        while (aVar2.hasNext()) {
            Object next2 = aVar2.next();
            linkedHashMap2.put(((Md.n) next2).getName(), next2);
        }
        this.f3967e = linkedHashMap2;
        ArrayList arrayListO = this.f3963a.o();
        Function1<Md.p, Boolean> function1 = this.f3964b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListO) {
            if (function1.invoke((Md.p) obj).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iC = p174kotlin.collections.H.c(p174kotlin.collections.q.m(arrayList2, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iC < 16 ? 16 : iC);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((Md.v) obj2).getName(), obj2);
        }
        this.f3968f = linkedHashMap3;
    }

    @Override // Jd.InterfaceC0851c
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
        p252pe.e eVarH = p252pe.t.h(CollectionsKt.A(this.f3963a.G()), this.f3965c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        pe.e.a aVar = new pe.e.a(eVarH);
        while (aVar.hasNext()) {
            linkedHashSet.add(((Md.q) aVar.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // Jd.InterfaceC0851c
    @Nullable
    public final Md.v b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (Md.v) this.f3968f.get(name);
    }

    @Override // Jd.InterfaceC0851c
    @Nullable
    public final Md.n c(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (Md.n) this.f3967e.get(name);
    }

    @Override // Jd.InterfaceC0851c
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> d() {
        return this.f3968f.keySet();
    }

    @Override // Jd.InterfaceC0851c
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
        p252pe.e eVarH = p252pe.t.h(CollectionsKt.A(this.f3963a.x()), this.f3964b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        pe.e.a aVar = new pe.e.a(eVarH);
        while (aVar.hasNext()) {
            linkedHashSet.add(((Md.n) aVar.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // Jd.InterfaceC0851c
    @NotNull
    public final Collection<Md.q> f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List list = (List) this.f3966d.get(name);
        return list != null ? list : EmptyList.f31207a;
    }
}
