package Ge;

import A.C0520e;
import Ie.C;
import Ie.InterfaceC0669l;
import Ie.V;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.collections.IndexedValue;
import p174kotlin.collections.IndexingIterable;
import p174kotlin.collections.IndexingIterator;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SerialDescriptors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LGe/g;", "LGe/f;", "LIe/l;", "", "serialName", "LGe/k;", "kind", "", "elementsCount", "", "typeParameters", "LGe/a;", "builder", "<init>", "(Ljava/lang/String;LGe/k;ILjava/util/List;LGe/a;)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g implements f, InterfaceC0669l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f2487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final k f2488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<Annotation> f2490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final HashSet f2491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String[] f2492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final f[] f2493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final List<Annotation>[] f2494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final boolean[] f2495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Map<String, Integer> f2496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final f[] f2497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f2498l;

    public g(@NotNull String serialName, @NotNull k kind, int i10, @NotNull List<? extends f> typeParameters, @NotNull a builder) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f2487a = serialName;
        this.f2488b = kind;
        this.f2489c = i10;
        this.f2490d = builder.f2468b;
        ArrayList arrayList = builder.f2469c;
        this.f2491e = CollectionsKt.g0(arrayList);
        int i11 = 0;
        this.f2492f = (String[]) arrayList.toArray(new String[0]);
        this.f2493g = C.c(builder.f2471e);
        this.f2494h = (List[]) builder.f2472f.toArray(new List[0]);
        ArrayList arrayList2 = builder.f2473g;
        Intrinsics.checkNotNullParameter(arrayList2, "<this>");
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            zArr[i11] = ((Boolean) it.next()).booleanValue();
            i11++;
        }
        this.f2495i = zArr;
        String[] strArr = this.f2492f;
        Intrinsics.checkNotNullParameter(strArr, "<this>");
        IndexingIterable indexingIterable = new IndexingIterable(new V(strArr, 10));
        ArrayList arrayList3 = new ArrayList(q.m(indexingIterable, 10));
        Iterator it2 = indexingIterable.iterator();
        while (true) {
            IndexingIterator indexingIterator = (IndexingIterator) it2;
            if (!indexingIterator.f31180a.hasNext()) {
                this.f2496j = I.n(arrayList3);
                this.f2497k = C.c(typeParameters);
                this.f2498l = m.b(new C0520e(this, 4));
                return;
            }
            IndexedValue indexedValue = (IndexedValue) indexingIterator.next();
            arrayList3.add(new Pair(indexedValue.f31183b, Integer.valueOf(indexedValue.f31182a)));
        }
    }

    @Override // Ie.InterfaceC0669l
    @NotNull
    public final Set<String> a() {
        return this.f2491e;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            f fVar = (f) obj;
            if (Intrinsics.a(this.f2487a, fVar.getF3294c()) && Arrays.equals(this.f2497k, ((g) obj).f2497k)) {
                int f2489c = fVar.getF3285c();
                int i10 = this.f2489c;
                if (i10 == f2489c) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        f[] fVarArr = this.f2493g;
                        if (Intrinsics.a(fVarArr[i11].getF3294c(), fVar.m(i11).getF3294c()) && Intrinsics.a(fVarArr[i11].getF2488b(), fVar.m(i11).getF2488b())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Ge.f
    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final k getF2488b() {
        return this.f2488b;
    }

    @Override // Ge.f
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF3294c() {
        return this.f2487a;
    }

    @Override // Ge.f
    @NotNull
    public final List<Annotation> getAnnotations() {
        return this.f2490d;
    }

    public final int hashCode() {
        return ((Number) this.f2498l.getValue()).intValue();
    }

    @Override // Ge.f
    public final int i(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = this.f2496j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getF3285c() {
        return this.f2489c;
    }

    @Override // Ge.f
    @NotNull
    public final String k(int i10) {
        return this.f2492f[i10];
    }

    @Override // Ge.f
    @NotNull
    public final List<Annotation> l(int i10) {
        return this.f2494h[i10];
    }

    @Override // Ge.f
    @NotNull
    public final f m(int i10) {
        return this.f2493g[i10];
    }

    @Override // Ge.f
    public final boolean n(int i10) {
        return this.f2495i[i10];
    }

    @NotNull
    public final String toString() {
        return C.e(this);
    }
}
