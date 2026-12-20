package Jd;

import Bd.AbstractC0555x;
import J5.w5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.IndexedValue;
import p174kotlin.collections.IndexingIterable;
import p174kotlin.collections.IndexingIterator;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: LazyJavaScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class W extends Zd.m {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f3938m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Id.k f3939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final W f3940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<Collection<InterfaceC3369g>> f3941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<InterfaceC0851c> f3942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.g<p174kotlin.reflect.jvm.internal.impl.name.f, Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g>> f3943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.h<p174kotlin.reflect.jvm.internal.impl.name.f, p394yd.M> f3944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.g<p174kotlin.reflect.jvm.internal.impl.name.f, Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g>> f3945h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f3946i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f3947j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f3948k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.g<p174kotlin.reflect.jvm.internal.impl.name.f, List<p394yd.M>> f3949l;

    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final p174kotlin.reflect.jvm.internal.impl.types.P f3950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final p174kotlin.reflect.jvm.internal.impl.types.P f3951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final List<p394yd.f0> f3952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final List<p394yd.Y> f3953d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f3954e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final List<String> f3955f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P returnType, @Nullable p174kotlin.reflect.jvm.internal.impl.types.P p10, @NotNull List<? extends p394yd.f0> valueParameters, @NotNull List<? extends p394yd.Y> typeParameters, boolean z10, @NotNull List<String> errors) {
            Intrinsics.checkNotNullParameter(returnType, "returnType");
            Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
            Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.f3950a = returnType;
            this.f3951b = p10;
            this.f3952c = valueParameters;
            this.f3953d = typeParameters;
            this.f3954e = z10;
            this.f3955f = errors;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f3950a, aVar.f3950a) && Intrinsics.a(this.f3951b, aVar.f3951b) && Intrinsics.a(this.f3952c, aVar.f3952c) && Intrinsics.a(this.f3953d, aVar.f3953d) && this.f3954e == aVar.f3954e && Intrinsics.a(this.f3955f, aVar.f3955f);
        }

        public final int hashCode() {
            int iHashCode = this.f3950a.hashCode() * 31;
            p174kotlin.reflect.jvm.internal.impl.types.P p10 = this.f3951b;
            return this.f3955f.hashCode() + p183l7.h.f(Dc.a.h(Dc.a.h((iHashCode + (p10 == null ? 0 : p10.hashCode())) * 31, 31, this.f3952c), 31, this.f3953d), 31, this.f3954e);
        }

        @NotNull
        public final String toString() {
            return "MethodSignatureData(returnType=" + this.f3950a + ", receiverType=" + this.f3951b + ", valueParameters=" + this.f3952c + ", typeParameters=" + this.f3953d + ", hasStableParameterNames=" + this.f3954e + ", errors=" + this.f3955f + ')';
        }
    }

    /* JADX INFO: compiled from: LazyJavaScope.kt */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final List<p394yd.f0> f3956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3957b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull List<? extends p394yd.f0> descriptors, boolean z10) {
            Intrinsics.checkNotNullParameter(descriptors, "descriptors");
            this.f3956a = descriptors;
            this.f3957b = z10;
        }
    }

    static {
        p174kotlin.jvm.internal.B b10 = new p174kotlin.jvm.internal.B(W.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0);
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        f3938m = new p174kotlin.reflect.j[]{k10.f(b10), android.support.v4.media.session.c.p(W.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0, k10), android.support.v4.media.session.c.p(W.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0, k10)};
    }

    public W(@NotNull Id.k c10, @Nullable W w10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        this.f3939b = c10;
        this.f3940c = w10;
        this.f3941d = c10.f3236a.f3202a.c(new J(this), EmptyList.f31207a);
        Id.d dVar = c10.f3236a;
        this.f3942e = dVar.f3202a.e(new M(this));
        this.f3943f = dVar.f3202a.h(new N(this));
        this.f3944g = dVar.f3202a.i(new O(this));
        this.f3945h = dVar.f3202a.h(new P(this));
        this.f3946i = dVar.f3202a.e(new Q(this));
        this.f3947j = dVar.f3202a.e(new S(this));
        this.f3948k = dVar.f3202a.e(new T(this));
        this.f3949l = dVar.f3202a.h(new U(this));
    }

    public /* synthetic */ W(Id.k kVar, W w10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, (i10 & 2) != 0 ? null : w10);
    }

    @NotNull
    public static p174kotlin.reflect.jvm.internal.impl.types.P l(@NotNull Md.q method, @NotNull Id.k c10) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(c10, "c");
        Kd.a aVarG = w5.g(TypeUsage.COMMON, method.g().f1793a.isAnnotation(), false, null, 6);
        return c10.f3239d.d(method.c(), aVarG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static b u(@NotNull Id.k kVar, @NotNull AbstractC0555x function, @NotNull List jValueParameters) {
        Pair pair;
        p174kotlin.reflect.jvm.internal.impl.name.f name;
        Id.k c10 = kVar;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(jValueParameters, "jValueParameters");
        IndexingIterable indexingIterableM0 = CollectionsKt.m0(jValueParameters);
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(indexingIterableM0, 10));
        Iterator it = indexingIterableM0.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            IndexingIterator indexingIterator = (IndexingIterator) it;
            if (!indexingIterator.f31180a.hasNext()) {
                return new b(CollectionsKt.i0(arrayList), z11);
            }
            IndexedValue indexedValue = (IndexedValue) indexingIterator.next();
            int i10 = indexedValue.f31182a;
            Md.z zVar = (Md.z) indexedValue.f31183b;
            Id.g gVarA = Id.h.a(c10, zVar);
            Kd.a aVarG = w5.g(TypeUsage.COMMON, z10, z10, null, 7);
            boolean zB = zVar.b();
            Kd.c cVar = c10.f3239d;
            Id.d dVar = c10.f3236a;
            if (zB) {
                Md.w type = zVar.getType();
                Md.f fVar = type instanceof Md.f ? (Md.f) type : null;
                if (fVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + zVar);
                }
                F0 f0C = cVar.c(fVar, aVarG, true);
                pair = new Pair(f0C, dVar.f3216o.p().f(f0C));
            } else {
                pair = new Pair(cVar.d(zVar.getType(), aVarG), null);
            }
            p174kotlin.reflect.jvm.internal.impl.types.P p10 = (p174kotlin.reflect.jvm.internal.impl.types.P) pair.f31174a;
            p174kotlin.reflect.jvm.internal.impl.types.P p11 = (p174kotlin.reflect.jvm.internal.impl.types.P) pair.f31175b;
            if (Intrinsics.a(function.getName().c(), "equals") && jValueParameters.size() == 1 && dVar.f3216o.p().p().equals(p10)) {
                name = p174kotlin.reflect.jvm.internal.impl.name.f.j("other");
            } else {
                name = zVar.getName();
                if (name == null) {
                    z11 = true;
                }
                if (name == null) {
                    name = p174kotlin.reflect.jvm.internal.impl.name.f.j("p" + i10);
                    Intrinsics.checkNotNullExpressionValue(name, "identifier(...)");
                }
            }
            boolean z12 = z11;
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new Bd.Y(function, null, i10, gVarA, name, p10, false, false, false, p11, dVar.f3211j.a(zVar)));
            arrayList = arrayList2;
            z10 = false;
            z11 = z12;
            c10 = kVar;
        }
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
        return (Set) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f3946i, f3938m[0]);
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return !c().contains(name) ? EmptyList.f31207a : (Collection) ((LockBasedStorageManager.k) this.f3949l).invoke(name);
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> c() {
        return (Set) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f3947j, f3938m[1]);
    }

    @Override // Zd.m, Zd.o
    @NotNull
    public Collection<InterfaceC3369g> d(@NotNull Zd.d kindFilter, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return this.f3941d.invoke();
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
        return (Set) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f3948k, f3938m[2]);
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> g(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return !a().contains(name) ? EmptyList.f31207a : (Collection) ((LockBasedStorageManager.k) this.f3945h).invoke(name);
    }

    @NotNull
    public abstract Set h(@NotNull Zd.d dVar, @Nullable Zd.k kVar);

    @NotNull
    public abstract Set i(@NotNull Zd.d dVar, @Nullable Zd.k kVar);

    public void j(@NotNull ArrayList result, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @NotNull
    public abstract InterfaceC0851c k();

    public abstract void m(@NotNull LinkedHashSet linkedHashSet, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar);

    public abstract void n(@NotNull ArrayList arrayList, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar);

    @NotNull
    public abstract Set o(@NotNull Zd.d dVar);

    @Nullable
    public abstract p394yd.P p();

    @NotNull
    public abstract InterfaceC3369g q();

    public boolean r(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics.checkNotNullParameter(javaMethodDescriptor, "<this>");
        return true;
    }

    @NotNull
    public abstract a s(@NotNull Md.q qVar, @NotNull ArrayList arrayList, @NotNull p174kotlin.reflect.jvm.internal.impl.types.P p10, @NotNull List list);

    @NotNull
    public final JavaMethodDescriptor t(@NotNull Md.q typeParameterOwner) {
        Bd.Q qH;
        Intrinsics.checkNotNullParameter(typeParameterOwner, "method");
        Id.k kVar = this.f3939b;
        JavaMethodDescriptor containingDeclaration = JavaMethodDescriptor.Y0(q(), Id.h.a(kVar, typeParameterOwner), typeParameterOwner.getName(), kVar.f3236a.f3211j.a(typeParameterOwner), this.f3942e.invoke().b(typeParameterOwner.getName()) != null && ((ArrayList) typeParameterOwner.h()).isEmpty());
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "createJavaMethod(...)");
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
        Id.k kVar2 = new Id.k(kVar.f3236a, new Id.m(kVar, containingDeclaration, typeParameterOwner, 0), kVar.f3238c);
        ArrayList typeParameters = typeParameterOwner.getTypeParameters();
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            p394yd.Y yA = kVar2.f3237b.a((Md.x) it.next());
            Intrinsics.c(yA);
            arrayList.add(yA);
        }
        b bVarU = u(kVar2, containingDeclaration, typeParameterOwner.h());
        p174kotlin.reflect.jvm.internal.impl.types.P pL = l(typeParameterOwner, kVar2);
        List<p394yd.f0> list = bVarU.f3956a;
        a aVarS = s(typeParameterOwner, arrayList, pL, list);
        p174kotlin.reflect.jvm.internal.impl.types.P p10 = aVarS.f3951b;
        if (p10 != null) {
            p409zd.g.f38359k3.getClass();
            qH = Td.h.h(containingDeclaration, p10, zd.g.a.f38361b);
        } else {
            qH = null;
        }
        p394yd.P p11 = p();
        EmptyList emptyList = EmptyList.f31207a;
        Modality.a aVar = Modality.Companion;
        boolean zIsAbstract = typeParameterOwner.isAbstract();
        boolean z10 = !typeParameterOwner.isFinal();
        aVar.getClass();
        containingDeclaration.X0(qH, p11, emptyList, aVarS.f3953d, aVarS.f3952c, aVarS.f3950a, Modality.a.a(false, zIsAbstract, z10), p174kotlin.reflect.jvm.internal.impl.load.java.O.a(typeParameterOwner.getVisibility()), p10 != null ? p174kotlin.collections.H.d(new Pair(JavaMethodDescriptor.f31657G, CollectionsKt.I(list))) : p174kotlin.collections.I.f());
        containingDeclaration.Z0(aVarS.f3954e, bVarU.f3957b);
        List<String> list2 = aVarS.f3955f;
        if (list2.isEmpty()) {
            return containingDeclaration;
        }
        ((Hd.p.a) kVar2.f3236a.f3206e).getClass();
        if (list2 != null) {
            throw new UnsupportedOperationException("Should not be called");
        }
        Hd.p.a.a(6);
        throw null;
    }

    @NotNull
    public String toString() {
        return "Lazy scope for " + q();
    }
}
