package Ie;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Ge.f[] f3250a = new Ge.f[0];

    @NotNull
    public static final A a(@NotNull Ee.b primitiveSerializer, @NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        return new A(name, new B(primitiveSerializer));
    }

    @NotNull
    public static final Set b(@NotNull Ge.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (fVar instanceof InterfaceC0669l) {
            return ((InterfaceC0669l) fVar).a();
        }
        HashSet hashSet = new HashSet(fVar.getF3285c());
        int f2489c = fVar.getF3285c();
        for (int i10 = 0; i10 < f2489c; i10++) {
            hashSet.add(fVar.k(i10));
        }
        return hashSet;
    }

    @NotNull
    public static final Ge.f[] c(@Nullable List list) {
        Ge.f[] fVarArr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (fVarArr = (Ge.f[]) list.toArray(new Ge.f[0])) == null) ? f3250a : fVarArr;
    }

    public static final int d(@NotNull Ge.f fVar, @NotNull Ge.f[] typeParams) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        int iHashCode = (fVar.getF3294c().hashCode() * 31) + Arrays.hashCode(typeParams);
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Ge.i iVar = new Ge.i(fVar);
        Iterator<Ge.f> it = iVar.iterator();
        int iHashCode2 = 1;
        int i10 = 1;
        while (true) {
            Ge.h hVar = (Ge.h) it;
            int iHashCode3 = 0;
            if (!hVar.hasNext()) {
                break;
            }
            int i11 = i10 * 31;
            String f2487a = ((Ge.f) hVar.next()).getF3294c();
            if (f2487a != null) {
                iHashCode3 = f2487a.hashCode();
            }
            i10 = i11 + iHashCode3;
        }
        Iterator<Ge.f> it2 = iVar.iterator();
        while (true) {
            Ge.h hVar2 = (Ge.h) it2;
            if (!hVar2.hasNext()) {
                return (((iHashCode * 31) + i10) * 31) + iHashCode2;
            }
            int i12 = iHashCode2 * 31;
            Ge.k f2488b = ((Ge.f) hVar2.next()).getF2488b();
            iHashCode2 = i12 + (f2488b != null ? f2488b.hashCode() : 0);
        }
    }

    @NotNull
    public static final String e(@NotNull Ge.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return CollectionsKt.N(p174kotlin.ranges.b.f(0, fVar.getF3285c()), ", ", fVar.getF3294c() + '(', ")", 0, new D7.b(fVar, 4), 24);
    }
}
