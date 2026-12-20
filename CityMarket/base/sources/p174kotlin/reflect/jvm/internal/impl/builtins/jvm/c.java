package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.builtins.functions.e;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.d;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.name.h;
import p174kotlin.reflect.jvm.internal.impl.name.i;
import p174kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;
import p378xd.p;

/* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f31518a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f31519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String f31520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f31521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f31522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final b f31523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.c f31524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final b f31525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final HashMap<d, b> f31526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final HashMap<d, b> f31527j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final HashMap<d, p174kotlin.reflect.jvm.internal.impl.name.c> f31528k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final HashMap<d, p174kotlin.reflect.jvm.internal.impl.name.c> f31529l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final HashMap<b, b> f31530m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final HashMap<b, b> f31531n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final List<a> f31532o;

    /* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final b f31533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final b f31534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final b f31535c;

        public a(@NotNull b javaClass, @NotNull b kotlinReadOnly, @NotNull b kotlinMutable) {
            Intrinsics.checkNotNullParameter(javaClass, "javaClass");
            Intrinsics.checkNotNullParameter(kotlinReadOnly, "kotlinReadOnly");
            Intrinsics.checkNotNullParameter(kotlinMutable, "kotlinMutable");
            this.f31533a = javaClass;
            this.f31534b = kotlinReadOnly;
            this.f31535c = kotlinMutable;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f31533a, aVar.f31533a) && Intrinsics.a(this.f31534b, aVar.f31534b) && Intrinsics.a(this.f31535c, aVar.f31535c);
        }

        public final int hashCode() {
            return this.f31535c.hashCode() + ((this.f31534b.hashCode() + (this.f31533a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f31533a + ", kotlinReadOnly=" + this.f31534b + ", kotlinMutable=" + this.f31535c + ')';
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        e.a aVar = e.a.f31488c;
        sb2.append(aVar.f31486a);
        sb2.append('.');
        sb2.append(aVar.f31487b);
        f31519b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        e.b bVar = e.b.f31489c;
        sb3.append(bVar.f31486a);
        sb3.append('.');
        sb3.append(bVar.f31487b);
        f31520c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        e.d dVar = e.d.f31491c;
        sb4.append(dVar.f31486a);
        sb4.append('.');
        sb4.append(dVar.f31487b);
        f31521d = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        e.c cVar = e.c.f31490c;
        sb5.append(cVar.f31486a);
        sb5.append('.');
        sb5.append(cVar.f31487b);
        f31522e = sb5.toString();
        b.a aVar2 = b.f32384d;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar2 = new p174kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.functions.FunctionN");
        aVar2.getClass();
        b bVarB = b.a.b(cVar2);
        f31523f = bVarB;
        f31524g = bVarB.a();
        i.f32411a.getClass();
        f31525h = i.f32428r;
        c(Class.class);
        f31526i = new HashMap<>();
        f31527j = new HashMap<>();
        f31528k = new HashMap<>();
        f31529l = new HashMap<>();
        f31530m = new HashMap<>();
        f31531n = new HashMap<>();
        b bVarB2 = b.a.b(p.a.f37464C);
        p174kotlin.reflect.jvm.internal.impl.name.c cVar3 = p.a.f37472K;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar4 = bVarB2.f32385a;
        a aVar3 = new a(c(Iterable.class), bVarB2, new b(cVar4, p174kotlin.reflect.jvm.internal.impl.name.e.b(cVar3, cVar4), false));
        b bVarB3 = b.a.b(p.a.f37463B);
        p174kotlin.reflect.jvm.internal.impl.name.c cVar5 = p.a.f37471J;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar6 = bVarB3.f32385a;
        a aVar4 = new a(c(Iterator.class), bVarB3, new b(cVar6, p174kotlin.reflect.jvm.internal.impl.name.e.b(cVar5, cVar6), false));
        b bVarB4 = b.a.b(p.a.f37465D);
        p174kotlin.reflect.jvm.internal.impl.name.c cVar7 = p.a.f37473L;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar8 = bVarB4.f32385a;
        a aVar5 = new a(c(Collection.class), bVarB4, new b(cVar8, p174kotlin.reflect.jvm.internal.impl.name.e.b(cVar7, cVar8), false));
        b bVarB5 = b.a.b(p.a.f37466E);
        p174kotlin.reflect.jvm.internal.impl.name.c cVar9 = p.a.f37474M;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar10 = bVarB5.f32385a;
        a aVar6 = new a(c(List.class), bVarB5, new b(cVar10, p174kotlin.reflect.jvm.internal.impl.name.e.b(cVar9, cVar10), false));
        b bVarB6 = b.a.b(p.a.f37468G);
        p174kotlin.reflect.jvm.internal.impl.name.c cVar11 = p.a.f37476O;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar12 = bVarB6.f32385a;
        a aVar7 = new a(c(Set.class), bVarB6, new b(cVar12, p174kotlin.reflect.jvm.internal.impl.name.e.b(cVar11, cVar12), false));
        b bVarB7 = b.a.b(p.a.f37467F);
        p174kotlin.reflect.jvm.internal.impl.name.c cVar13 = p.a.f37475N;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar14 = bVarB7.f32385a;
        a aVar8 = new a(c(ListIterator.class), bVarB7, new b(cVar14, p174kotlin.reflect.jvm.internal.impl.name.e.b(cVar13, cVar14), false));
        p174kotlin.reflect.jvm.internal.impl.name.c cVar15 = p.a.f37469H;
        b bVarB8 = b.a.b(cVar15);
        p174kotlin.reflect.jvm.internal.impl.name.c cVar16 = p.a.f37477P;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar17 = bVarB8.f32385a;
        a aVar9 = new a(c(Map.class), bVarB8, new b(cVar17, p174kotlin.reflect.jvm.internal.impl.name.e.b(cVar16, cVar17), false));
        b bVarD = b.a.b(cVar15).d(p.a.f37470I.f32390a.f());
        p174kotlin.reflect.jvm.internal.impl.name.c cVar18 = p.a.f37478Q;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar19 = bVarD.f32385a;
        List<a> listG = p174kotlin.collections.p.g(aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, new a(c(Map.Entry.class), bVarD, new b(cVar19, p174kotlin.reflect.jvm.internal.impl.name.e.b(cVar18, cVar19), false)));
        f31532o = listG;
        b(Object.class, p.a.f37490b);
        b(String.class, p.a.f37499g);
        b(CharSequence.class, p.a.f37498f);
        p174kotlin.reflect.jvm.internal.impl.name.c cVar20 = p.a.f37504l;
        b bVarC = c(Throwable.class);
        aVar2.getClass();
        a(bVarC, b.a.b(cVar20));
        b(Cloneable.class, p.a.f37494d);
        b(Number.class, p.a.f37502j);
        p174kotlin.reflect.jvm.internal.impl.name.c cVar21 = p.a.f37505m;
        b bVarC2 = c(Comparable.class);
        aVar2.getClass();
        a(bVarC2, b.a.b(cVar21));
        b(Enum.class, p.a.f37503k);
        p174kotlin.reflect.jvm.internal.impl.name.c cVar22 = p.a.f37512t;
        b bVarC3 = c(Annotation.class);
        aVar2.getClass();
        a(bVarC3, b.a.b(cVar22));
        for (a aVar10 : listG) {
            f31518a.getClass();
            b bVar2 = aVar10.f31533a;
            b bVar3 = aVar10.f31534b;
            a(bVar2, bVar3);
            b bVar4 = aVar10.f31535c;
            f31527j.put(bVar4.a().f32390a, bVar2);
            f31530m.put(bVar4, bVar3);
            f31531n.put(bVar3, bVar4);
            p174kotlin.reflect.jvm.internal.impl.name.c cVarA = bVar3.a();
            p174kotlin.reflect.jvm.internal.impl.name.c cVarA2 = bVar4.a();
            f31528k.put(bVar4.a().f32390a, cVarA);
            f31529l.put(cVarA.f32390a, cVarA2);
        }
        for (JvmPrimitiveType jvmPrimitiveType : JvmPrimitiveType.values()) {
            c cVar23 = f31518a;
            b.a aVar11 = b.f32384d;
            p174kotlin.reflect.jvm.internal.impl.name.c wrapperFqName = jvmPrimitiveType.getWrapperFqName();
            Intrinsics.checkNotNullExpressionValue(wrapperFqName, "getWrapperFqName(...)");
            aVar11.getClass();
            b bVarB9 = b.a.b(wrapperFqName);
            PrimitiveType primitiveType = jvmPrimitiveType.getPrimitiveType();
            Intrinsics.checkNotNullExpressionValue(primitiveType, "getPrimitiveType(...)");
            Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
            b bVarB10 = b.a.b(p.f37456l.a(primitiveType.getTypeName()));
            cVar23.getClass();
            a(bVarB9, bVarB10);
        }
        p378xd.d.f37418a.getClass();
        for (b bVar5 : p378xd.d.f37419b) {
            c cVar24 = f31518a;
            b.a aVar12 = b.f32384d;
            p174kotlin.reflect.jvm.internal.impl.name.c cVar25 = new p174kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal." + bVar5.f().c() + "CompanionObject");
            aVar12.getClass();
            b bVarB11 = b.a.b(cVar25);
            b bVarD2 = bVar5.d(h.f32405c);
            cVar24.getClass();
            a(bVarB11, bVarD2);
        }
        for (int i10 = 0; i10 < 23; i10++) {
            c cVar26 = f31518a;
            b.a aVar13 = b.f32384d;
            p174kotlin.reflect.jvm.internal.impl.name.c cVar27 = new p174kotlin.reflect.jvm.internal.impl.name.c(Dc.a.k(i10, "kotlin.jvm.functions.Function"));
            aVar13.getClass();
            b bVarB12 = b.a.b(cVar27);
            f fVarJ = f.j("Function" + i10);
            Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
            b bVar6 = new b(p.f37456l, fVarJ);
            cVar26.getClass();
            a(bVarB12, bVar6);
            f31527j.put(new p174kotlin.reflect.jvm.internal.impl.name.c(p183l7.h.i(new StringBuilder(), f31520c, i10)).f32390a, f31525h);
        }
        for (int i11 = 0; i11 < 22; i11++) {
            e.c cVar28 = e.c.f31490c;
            String str = cVar28.f31486a + '.' + cVar28.f31487b;
            c cVar29 = f31518a;
            p174kotlin.reflect.jvm.internal.impl.name.c cVar30 = new p174kotlin.reflect.jvm.internal.impl.name.c(str + i11);
            b bVar7 = f31525h;
            cVar29.getClass();
            f31527j.put(cVar30.f32390a, bVar7);
        }
        c cVar31 = f31518a;
        p174kotlin.reflect.jvm.internal.impl.name.c cVarG = p.a.f37492c.g();
        cVar31.getClass();
        f31527j.put(cVarG.f32390a, c(Void.class));
    }

    private c() {
    }

    public static void a(b bVar, b bVar2) {
        f31526i.put(bVar.a().f32390a, bVar2);
        f31527j.put(bVar2.a().f32390a, bVar);
    }

    public static void b(Class cls, d dVar) {
        p174kotlin.reflect.jvm.internal.impl.name.c cVarG = dVar.g();
        b bVarC = c(cls);
        b.f32384d.getClass();
        a(bVarC, b.a.b(cVarG));
    }

    public static b c(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            b bVarC = c(declaringClass);
            f fVarJ = f.j(cls.getSimpleName());
            Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
            return bVarC.d(fVarJ);
        }
        b.a aVar = b.f32384d;
        String canonicalName = cls.getCanonicalName();
        Intrinsics.checkNotNullExpressionValue(canonicalName, "getCanonicalName(...)");
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = new p174kotlin.reflect.jvm.internal.impl.name.c(canonicalName);
        aVar.getClass();
        return b.a.b(cVar);
    }

    public static boolean d(d dVar, String str) {
        Integer intOrNull;
        String str2 = dVar.f32394a;
        if (!n.q(str2, str, false)) {
            return false;
        }
        String strSubstring = str2.substring(str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Intrinsics.checkNotNullParameter(strSubstring, "<this>");
        return (strSubstring.length() <= 0 || !p174kotlin.text.a.a(strSubstring.charAt(0), '0', false)) && (intOrNull = StringsKt.toIntOrNull(strSubstring)) != null && intOrNull.intValue() >= 23;
    }

    @Nullable
    public static b e(@NotNull d kotlinFqName) {
        Intrinsics.checkNotNullParameter(kotlinFqName, "kotlinFqName");
        boolean zD = d(kotlinFqName, f31519b);
        b bVar = f31523f;
        if (zD || d(kotlinFqName, f31521d)) {
            return bVar;
        }
        boolean zD2 = d(kotlinFqName, f31520c);
        b bVar2 = f31525h;
        return (zD2 || d(kotlinFqName, f31522e)) ? bVar2 : f31527j.get(kotlinFqName);
    }
}
