package Jd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: LazyJavaPackageScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class I extends e0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f3912r = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final Md.t f3913n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final F f3914o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.j<Set<String>> f3915p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.h<a, InterfaceC3364b> f3916q;

    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final p174kotlin.reflect.jvm.internal.impl.name.f f3917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Md.g f3918b;

        public a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @Nullable Md.g gVar) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f3917a = name;
            this.f3918b = gVar;
        }

        public final boolean equals(@Nullable Object obj) {
            if (obj instanceof a) {
                if (Intrinsics.a(this.f3917a, ((a) obj).f3917a)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f3917a.hashCode();
        }
    }

    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    public static abstract class b {

        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final InterfaceC3364b f3919a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull InterfaceC3364b descriptor) {
                super(null);
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                this.f3919a = descriptor;
            }
        }

        /* JADX INFO: renamed from: Jd.I$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class C0047b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final C0047b f3920a = new C0047b();

            private C0047b() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final c f3921a = new c();

            private c() {
                super(null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(@NotNull Id.k c10, @NotNull Md.t jPackage, @NotNull F ownerDescriptor) {
        super(c10);
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        this.f3913n = jPackage;
        this.f3914o = ownerDescriptor;
        this.f3915p = c10.f3236a.f3202a.g(new G(c10, this));
        this.f3916q = c10.f3236a.f3202a.i(new H(this, c10));
    }

    @Override // Jd.W, Zd.m, Zd.l
    @NotNull
    public final Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return EmptyList.f31207a;
    }

    @Override // Jd.W, Zd.m, Zd.o
    @NotNull
    public final Collection<InterfaceC3369g> d(@NotNull Zd.d kindFilter, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Zd.d.a aVar = Zd.d.f10381c;
        aVar.getClass();
        int i10 = Zd.d.f10389k;
        aVar.getClass();
        if (!kindFilter.a(Zd.d.f10382d | i10)) {
            return EmptyList.f31207a;
        }
        Collection<InterfaceC3369g> collectionInvoke = this.f3941d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionInvoke) {
            InterfaceC3369g interfaceC3369g = (InterfaceC3369g) obj;
            if (interfaceC3369g instanceof InterfaceC3364b) {
                p174kotlin.reflect.jvm.internal.impl.name.f name = ((InterfaceC3364b) interfaceC3369g).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (nameFilter.invoke(name).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // Zd.m, Zd.o
    public final InterfaceC3366d f(p174kotlin.reflect.jvm.internal.impl.name.f name, Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return v(name, null);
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
    @Override // Jd.W
    @NotNull
    public final Set h(@NotNull Zd.d kindFilter, @Nullable Zd.k kVar) {
        Function1 function1;
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Zd.d.f10381c.getClass();
        if (!kindFilter.a(Zd.d.f10382d)) {
            return EmptySet.f31178a;
        }
        Set<String> setInvoke = this.f3915p.invoke();
        if (setInvoke != null) {
            function1 = kVar;
            HashSet hashSet = new HashSet();
            Iterator<T> it = setInvoke.iterator();
            while (it.hasNext()) {
                hashSet.add(p174kotlin.reflect.jvm.internal.impl.name.f.j((String) it.next()));
            }
            return hashSet;
        }
        if (kVar == null) {
            function1 = p220ne.j.f33741a;
        }
        EmptyList<Md.g> emptyListI = this.f3913n.i(function1);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Md.g gVar : emptyListI) {
            gVar.getClass();
            p174kotlin.reflect.jvm.internal.impl.name.f name = LightClassOriginKind.SOURCE == null ? null : gVar.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Jd.W
    @NotNull
    public final Set i(@NotNull Zd.d kindFilter, @Nullable Zd.k kVar) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return EmptySet.f31178a;
    }

    @Override // Jd.W
    @NotNull
    public final InterfaceC0851c k() {
        return InterfaceC0851c.a.f3970a;
    }

    @Override // Jd.W
    public final void m(@NotNull LinkedHashSet result, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // Jd.W
    @NotNull
    public final Set o(@NotNull Zd.d kindFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return EmptySet.f31178a;
    }

    @Override // Jd.W
    public final InterfaceC3369g q() {
        return this.f3914o;
    }

    public final InterfaceC3364b v(p174kotlin.reflect.jvm.internal.impl.name.f name, Md.g gVar) {
        p174kotlin.reflect.jvm.internal.impl.name.h.f32403a.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        String strC = name.c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        if (strC.length() <= 0 || name.f32400b) {
            return null;
        }
        Set<String> setInvoke = this.f3915p.invoke();
        if (gVar == null && setInvoke != null && !setInvoke.contains(name.c())) {
            return null;
        }
        return this.f3916q.invoke(new a(name, gVar));
    }

    public final Rd.e w() {
        return p220ne.c.a(this.f3939b.f3236a.f3205d.c().f16804c);
    }
}
