package Nd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.C3007c;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: renamed from: Nd.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractSignatureParts.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0928d<TAnnotation> {

    /* JADX INFO: renamed from: Nd.d$a */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final p125he.e f5180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final p174kotlin.reflect.jvm.internal.impl.load.java.B f5181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final p125he.k f5182c;

        public a(@Nullable p125he.e eVar, @Nullable p174kotlin.reflect.jvm.internal.impl.load.java.B b10, @Nullable p125he.k kVar) {
            this.f5180a = eVar;
            this.f5181b = b10;
            this.f5182c = kVar;
        }
    }

    public static void a(Object obj, ArrayList arrayList, C0927c c0927c) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) c0927c.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next(), arrayList, c0927c);
            }
        }
    }

    public abstract boolean b(@NotNull TAnnotation tannotation, @Nullable p125he.e eVar);

    @NotNull
    public abstract C3007c c();

    @NotNull
    public abstract p409zd.g d(@NotNull p125he.e eVar);

    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:66:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:1: B:32:0x007f->B:67:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[LOOP:3: B:48:0x00c5->B:75:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    public final C0934j e(p125he.k receiver) {
        ?? arrayList;
        Iterable iterable;
        Iterator it;
        NullabilityQualifier nullabilityQualifier;
        boolean z10;
        Iterator it2;
        Iterator it3;
        p174kotlin.reflect.jvm.internal.impl.types.P pG;
        p174kotlin.reflect.jvm.internal.impl.types.checker.t tVarJ = j();
        C0934j c0934j = null;
        if (!k(receiver)) {
            return null;
        }
        tVarJ.getClass();
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (!(receiver instanceof p394yd.Y)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(p174kotlin.jvm.internal.J.f31221a, receiver.getClass(), sb2).toString());
        }
        List<p174kotlin.reflect.jvm.internal.impl.types.P> upperBounds = ((p394yd.Y) receiver).getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        List<p174kotlin.reflect.jvm.internal.impl.types.P> list = upperBounds;
        boolean z11 = list instanceof Collection;
        if (!z11 || !list.isEmpty()) {
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                if (!kotlin.reflect.jvm.internal.impl.types.checker.b.a.C((p125he.e) it4.next())) {
                    if (!z11 || !list.isEmpty()) {
                        Iterator it5 = list.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                if (z11 && list.isEmpty()) {
                                    break;
                                }
                                it2 = list.iterator();
                                while (it2.hasNext()) {
                                    if (g((p125he.e) it2.next()) != null) {
                                        arrayList = new ArrayList();
                                        it3 = list.iterator();
                                        while (it3.hasNext()) {
                                            pG = g((p125he.e) it3.next());
                                            if (pG != null) {
                                                arrayList.add(pG);
                                            }
                                        }
                                    }
                                }
                                break;
                            }
                            if (h((p125he.e) it5.next()) != null) {
                                arrayList = upperBounds;
                            }
                            iterable = (Iterable) arrayList;
                            if (!(iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                                nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                break;
                            }
                            it = iterable.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                    break;
                                }
                                if (!kotlin.reflect.jvm.internal.impl.types.checker.b.a.I((p125he.e) it.next())) {
                                    nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                    break;
                                }
                            }
                            if (arrayList != upperBounds) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            c0934j = new C0934j(nullabilityQualifier, z10);
                            break;
                        }
                    }
                    if (z11) {
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (g((p125he.e) it2.next()) != null) {
                                arrayList = new ArrayList();
                                it3 = list.iterator();
                                while (it3.hasNext()) {
                                    pG = g((p125he.e) it3.next());
                                    if (pG != null) {
                                        arrayList.add(pG);
                                    }
                                }
                                iterable = (Iterable) arrayList;
                                if (!(iterable instanceof Collection)) {
                                    it = iterable.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                            break;
                                        }
                                        if (!kotlin.reflect.jvm.internal.impl.types.checker.b.a.I((p125he.e) it.next())) {
                                            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                            break;
                                        }
                                    }
                                } else {
                                    it = iterable.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                            break;
                                        }
                                        if (!kotlin.reflect.jvm.internal.impl.types.checker.b.a.I((p125he.e) it.next())) {
                                            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                            break;
                                        }
                                    }
                                }
                                if (arrayList != upperBounds) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                c0934j = new C0934j(nullabilityQualifier, z10);
                                break;
                            }
                        }
                        break;
                        break;
                    }
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (g((p125he.e) it2.next()) != null) {
                            arrayList = new ArrayList();
                            it3 = list.iterator();
                            while (it3.hasNext()) {
                                pG = g((p125he.e) it3.next());
                                if (pG != null) {
                                    arrayList.add(pG);
                                }
                            }
                            iterable = (Iterable) arrayList;
                            if (!(iterable instanceof Collection)) {
                                it = iterable.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                        break;
                                    }
                                    if (!kotlin.reflect.jvm.internal.impl.types.checker.b.a.I((p125he.e) it.next())) {
                                        nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                        break;
                                    }
                                }
                            } else {
                                it = iterable.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                        break;
                                    }
                                    if (!kotlin.reflect.jvm.internal.impl.types.checker.b.a.I((p125he.e) it.next())) {
                                        nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                        break;
                                    }
                                }
                            }
                            if (arrayList != upperBounds) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            c0934j = new C0934j(nullabilityQualifier, z10);
                            break;
                        }
                    }
                    break;
                    break;
                }
            }
        }
        return c0934j;
    }

    @Nullable
    public abstract p174kotlin.reflect.jvm.internal.impl.load.java.B f();

    @Nullable
    public abstract p174kotlin.reflect.jvm.internal.impl.types.P g(@NotNull p125he.e eVar);

    public final NullabilityQualifier h(p125he.e eVar) {
        p174kotlin.reflect.jvm.internal.impl.types.checker.t tVarJ = j();
        if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.G(tVarJ.d0(eVar))) {
            return NullabilityQualifier.NULLABLE;
        }
        if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.G(tVarJ.T(eVar))) {
            return null;
        }
        return NullabilityQualifier.NOT_NULL;
    }

    public abstract boolean i();

    @NotNull
    public abstract p174kotlin.reflect.jvm.internal.impl.types.checker.t j();

    public abstract boolean k(@NotNull p125he.k kVar);

    public final ArrayList l(p125he.e eVar) {
        p174kotlin.reflect.jvm.internal.impl.types.checker.t tVarJ = j();
        a aVar = new a(eVar, c().b(f(), d(eVar)), null);
        C0927c c0927c = new C0927c(this, tVarJ);
        ArrayList arrayList = new ArrayList(1);
        a(aVar, arrayList, c0927c);
        return arrayList;
    }
}
