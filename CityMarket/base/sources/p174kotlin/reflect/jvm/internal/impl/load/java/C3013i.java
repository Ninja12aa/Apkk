package p174kotlin.reflect.jvm.internal.impl.load.java;

import B8.h;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.d;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p378xd.p;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3013i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3013i f31672a = new C3013i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Object f31673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f31674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Set<c> f31675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Set<f> f31676e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object, java.util.Map] */
    static {
        d dVar = p.a.f37503k;
        f fVarJ = f.j(Constants.NAME);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        Pair pair = new Pair(dVar.a(fVarJ).g(), p.f37448d);
        f fVarJ2 = f.j("ordinal");
        Intrinsics.checkNotNullExpressionValue(fVarJ2, "identifier(...)");
        Pair pair2 = new Pair(dVar.a(fVarJ2).g(), f.j("ordinal"));
        Pair pair3 = new Pair(h.j("size", p.a.f37465D), f.j("size"));
        c cVar = p.a.f37469H;
        Pair pair4 = new Pair(h.j("size", cVar), f.j("size"));
        d dVar2 = p.a.f37498f;
        f fVarJ3 = f.j("length");
        Intrinsics.checkNotNullExpressionValue(fVarJ3, "identifier(...)");
        Map mapH = I.h(pair, pair2, pair3, pair4, new Pair(dVar2.a(fVarJ3).g(), f.j("length")), new Pair(h.j("keys", cVar), f.j("keySet")), new Pair(h.j("values", cVar), f.j("values")), new Pair(h.j("entries", cVar), f.j("entrySet")));
        f31673b = mapH;
        Set<Map.Entry> setEntrySet = mapH.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(q.m(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((c) entry.getKey()).f32390a.f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair5 : arrayList) {
            f fVar = (f) pair5.f31175b;
            Object arrayList2 = linkedHashMap.get(fVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(fVar, arrayList2);
            }
            ((List) arrayList2).add((f) pair5.f31174a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(H.c(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), CollectionsKt.C((Iterable) entry2.getValue()));
        }
        f31674c = linkedHashMap2;
        ?? r10 = f31673b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r10.entrySet()) {
            p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c cVar2 = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31518a;
            c cVarB = ((c) entry3.getKey()).b();
            cVar2.getClass();
            b bVarE = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.e(cVarB.f32390a);
            Intrinsics.c(bVarE);
            linkedHashSet.add(bVarE.a().a((f) entry3.getValue()));
        }
        Set<c> setKeySet = f31673b.keySet();
        f31675d = setKeySet;
        ArrayList arrayList3 = new ArrayList(q.m(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((c) it.next()).f32390a.f());
        }
        f31676e = CollectionsKt.l0(arrayList3);
    }

    private C3013i() {
    }
}
