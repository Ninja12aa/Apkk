package p174kotlin.reflect;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.r;
import p174kotlin.sequences.Sequence;
import p174kotlin.text.n;
import p252pe.t;

/* JADX INFO: compiled from: TypesJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: compiled from: TypesJVM.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32932a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32932a = iArr;
        }
    }

    public static final String a(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            String name = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }
        Sequence sequenceD = p252pe.p.d(type, q.f32933a);
        StringBuilder sb2 = new StringBuilder();
        Intrinsics.checkNotNullParameter(sequenceD, "<this>");
        Iterator it = sequenceD.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        sb2.append(((Class) next).getName());
        sb2.append(n.m(t.f(sequenceD), HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
        return sb2.toString();
    }

    public static final Type b(n nVar, boolean z10) {
        e eVarJ = nVar.j();
        if (eVarJ instanceof o) {
            return new TypeVariableImpl((o) eVarJ);
        }
        if (!(eVarJ instanceof c)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + nVar);
        }
        c cVar = (c) eVarJ;
        Class clsC = z10 ? p188ld.a.c(cVar) : p188ld.a.b(cVar);
        List<KTypeProjection> listE = nVar.e();
        if (listE.isEmpty()) {
            return clsC;
        }
        if (!clsC.isArray()) {
            return c(listE, clsC);
        }
        if (clsC.getComponentType().isPrimitive()) {
            return clsC;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) CollectionsKt.b0(listE);
        if (kTypeProjection == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + nVar);
        }
        KVariance kVariance = kTypeProjection.f31269a;
        int i10 = kVariance == null ? -1 : a.f32932a[kVariance.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return clsC;
        }
        if (i10 != 2 && i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        n nVar2 = kTypeProjection.f31270b;
        Intrinsics.c(nVar2);
        Type typeB = b(nVar2, false);
        return typeB instanceof Class ? clsC : new GenericArrayTypeImpl(typeB);
    }

    public static final Type c(List list, Class cls) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(q.m(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(e((KTypeProjection) it.next()));
            }
            return new ParameterizedTypeImpl(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List list3 = list;
            ArrayList arrayList2 = new ArrayList(q.m(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(e((KTypeProjection) it2.next()));
            }
            return new ParameterizedTypeImpl(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeC = c(list.subList(length, list.size()), declaringClass);
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(q.m(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(e((KTypeProjection) it3.next()));
        }
        return new ParameterizedTypeImpl(cls, typeC, arrayList3);
    }

    @NotNull
    public static final Type d(@NotNull n nVar) {
        Type typeH;
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        return (!(nVar instanceof r) || (typeH = ((r) nVar).h()) == null) ? b(nVar, false) : typeH;
    }

    public static final Type e(KTypeProjection kTypeProjection) {
        KVariance kVariance = kTypeProjection.f31269a;
        if (kVariance == null) {
            WildcardTypeImpl.f31277c.getClass();
            return WildcardTypeImpl.f31278d;
        }
        n nVar = kTypeProjection.f31270b;
        Intrinsics.c(nVar);
        int i10 = a.f32932a[kVariance.ordinal()];
        if (i10 == 1) {
            return new WildcardTypeImpl(null, b(nVar, true));
        }
        if (i10 == 2) {
            return b(nVar, true);
        }
        if (i10 == 3) {
            return new WildcardTypeImpl(b(nVar, true), null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
