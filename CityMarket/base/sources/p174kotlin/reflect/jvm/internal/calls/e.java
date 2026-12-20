package p174kotlin.reflect.jvm.internal.calls;

import Ed.C0610f;
import Td.j;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p141ie.d;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.IntIterator;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.collections.u;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.IntRange;
import p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import p174kotlin.reflect.jvm.internal.W0;
import p174kotlin.reflect.jvm.internal.f1;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.c;
import p174kotlin.reflect.jvm.internal.impl.types.B0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.text.StringsKt;
import p347vd.f;
import p347vd.g;
import p347vd.h;
import p347vd.i;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.K;
import p394yd.f0;

/* JADX INFO: compiled from: ValueClassAwareCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002 \u0001*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002\u000b\fB%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/e;", "Ljava/lang/reflect/Member;", "M", "Lkotlin/reflect/jvm/internal/calls/a;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "descriptor", "oldCaller", "", "isDefault", "<init>", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/a;Z)V", "a", "b", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e<M extends Member> implements p174kotlin.reflect.jvm.internal.calls.a<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.calls.a<M> f31430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f31431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final a f31432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final IntRange[] f31433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31434f;

    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/e$a;", "", "Lkotlin/ranges/IntRange;", "argumentRange", "", "", "Ljava/lang/reflect/Method;", "unboxParameters", "box", "<init>", "(Lkotlin/ranges/IntRange;[Ljava/util/List;Ljava/lang/reflect/Method;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final IntRange f31435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final List<Method>[] f31436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Method f31437c;

        public a(@NotNull IntRange argumentRange, @NotNull List<Method>[] unboxParameters, @Nullable Method method) {
            Intrinsics.checkNotNullParameter(argumentRange, "argumentRange");
            Intrinsics.checkNotNullParameter(unboxParameters, "unboxParameters");
            this.f31435a = argumentRange;
            this.f31436b = unboxParameters;
            this.f31437c = method;
        }
    }

    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/e$b;", "Lkotlin/reflect/jvm/internal/calls/a;", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/e;", "descriptor", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "", "constructorDesc", "", "Lyd/K;", "originalParameters", "<init>", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/util/List;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements p174kotlin.reflect.jvm.internal.calls.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Method f31438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Method f31439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final ArrayList f31440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final ArrayList f31441d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final ArrayList f31442e;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v17, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v19, types: [java.util.ArrayList] */
        public b(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.e descriptor, @NotNull KDeclarationContainerImpl container, @NotNull String constructorDesc, @NotNull List<? extends K> originalParameters) {
            ?? C10;
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(constructorDesc, "constructorDesc");
            Intrinsics.checkNotNullParameter(originalParameters, "originalParameters");
            Method methodU = container.u("constructor-impl", constructorDesc);
            Intrinsics.c(methodU);
            this.f31438a = methodU;
            Method methodU2 = container.u("box-impl", StringsKt.M(constructorDesc, "V") + C0610f.b(container.k()));
            Intrinsics.c(methodU2);
            this.f31439b = methodU2;
            List<? extends K> list = originalParameters;
            ArrayList arrayList = new ArrayList(q.m(list, 10));
            Iterator it = list.iterator();
            while (true) {
                List listC = null;
                if (!it.hasNext()) {
                    break;
                }
                P type = ((K) it.next()).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                Y yA = B0.a(type);
                ArrayList arrayListE = i.e(yA);
                if (arrayListE == null) {
                    Class<?> clsG = i.g(yA);
                    if (clsG != null) {
                        listC = C2979o.c(i.d(clsG, descriptor));
                    }
                } else {
                    listC = arrayListE;
                }
                arrayList.add(listC);
            }
            this.f31440c = arrayList;
            ArrayList arrayList2 = new ArrayList(q.m(list, 10));
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    p.l();
                    throw null;
                }
                InterfaceC3366d interfaceC3366dQ = ((K) obj).getType().M0().q();
                Intrinsics.d(interfaceC3366dQ, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                InterfaceC3364b interfaceC3364b = (InterfaceC3364b) interfaceC3366dQ;
                List list2 = (List) this.f31440c.get(i10);
                if (list2 != null) {
                    List list3 = list2;
                    C10 = new ArrayList(q.m(list3, 10));
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        C10.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class<?> clsK = f1.k(interfaceC3364b);
                    Intrinsics.c(clsK);
                    C10 = C2979o.c(clsK);
                }
                arrayList2.add(C10);
                i10 = i11;
            }
            this.f31441d = arrayList2;
            this.f31442e = q.n(arrayList2);
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        @NotNull
        public final List<Type> a() {
            return this.f31442e;
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        public final /* bridge */ /* synthetic */ Member b() {
            return null;
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        public final boolean c() {
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
        @Override // p174kotlin.reflect.jvm.internal.calls.a
        @Nullable
        public final Object call(@NotNull Object[] args) throws IllegalAccessException, InvocationTargetException {
            ?? C10;
            Intrinsics.checkNotNullParameter(args, "args");
            ArrayList other = this.f31440c;
            Intrinsics.checkNotNullParameter(args, "<this>");
            Intrinsics.checkNotNullParameter(other, "other");
            int length = args.length;
            ArrayList<Pair> arrayList = new ArrayList(Math.min(q.m(other, 10), length));
            int i10 = 0;
            for (Object obj : other) {
                if (i10 >= length) {
                    break;
                }
                arrayList.add(new Pair(args[i10], obj));
                i10++;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Pair pair : arrayList) {
                Object obj2 = pair.f31174a;
                List list = (List) pair.f31175b;
                if (list != null) {
                    List list2 = list;
                    C10 = new ArrayList(q.m(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        C10.add(((Method) it.next()).invoke(obj2, null));
                    }
                } else {
                    C10 = C2979o.c(obj2);
                }
                u.q((Iterable) C10, arrayList2);
            }
            Object[] array = arrayList2.toArray(new Object[0]);
            this.f31438a.invoke(null, Arrays.copyOf(array, array.length));
            return this.f31439b.invoke(null, Arrays.copyOf(array, array.length));
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        @NotNull
        /* JADX INFO: renamed from: getReturnType */
        public final Type getF31411b() {
            Class<?> returnType = this.f31439b.getReturnType();
            Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
            return returnType;
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:176:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0081 A[LOOP:1: B:25:0x007b->B:27:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0155  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f2  */
    public e(@NotNull CallableMemberDescriptor descriptor, @NotNull p174kotlin.reflect.jvm.internal.calls.a<? extends M> oldCaller, boolean z10) {
        Class<?> clsG;
        Method declaredMethod;
        boolean z11;
        a aVar;
        List listE;
        ArrayList arrayList;
        Iterator it;
        boolean z12 = true;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(oldCaller, "oldCaller");
        this.f31429a = z10;
        if (oldCaller instanceof kotlin.reflect.jvm.internal.calls.b.h.c) {
            p394yd.P pL0 = descriptor.l0();
            pL0 = pL0 == null ? descriptor.f0() : pL0;
            P type = pL0 != null ? pL0.getType() : null;
            if (type != null && j.h(type)) {
                if (z10) {
                    List<f0> listH = descriptor.h();
                    Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                    List<f0> list = listH;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((f0) it2.next()).u0()) {
                                    ArrayList arrayListE = i.e(B0.a(type));
                                    Intrinsics.c(arrayListE);
                                    arrayList = new ArrayList(q.m(arrayListE, 10));
                                    it = arrayListE.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((Method) it.next()).invoke(((kotlin.reflect.jvm.internal.calls.b.h.c) oldCaller).f31422h, null));
                                    }
                                    oldCaller = new kotlin.reflect.jvm.internal.calls.b.h.d((Method) ((kotlin.reflect.jvm.internal.calls.b.h) oldCaller).f31410a, arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    ArrayList arrayListE2 = i.e(B0.a(type));
                    Intrinsics.c(arrayListE2);
                    arrayList = new ArrayList(q.m(arrayListE2, 10));
                    it = arrayListE2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) it.next()).invoke(((kotlin.reflect.jvm.internal.calls.b.h.c) oldCaller).f31422h, null));
                    }
                    oldCaller = new kotlin.reflect.jvm.internal.calls.b.h.d((Method) ((kotlin.reflect.jvm.internal.calls.b.h) oldCaller).f31410a, arrayList.toArray(new Object[0]));
                }
            }
        }
        this.f31430b = (p174kotlin.reflect.jvm.internal.calls.a<M>) oldCaller;
        this.f31431c = (M) oldCaller.b();
        P returnType = descriptor.getReturnType();
        Intrinsics.c(returnType);
        boolean z13 = descriptor instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e;
        if (z13 && ((p174kotlin.reflect.jvm.internal.impl.descriptors.e) descriptor).isSuspend()) {
            int i10 = j.f8219a;
            Intrinsics.checkNotNullParameter(returnType, "<this>");
            Y yI = j.i(returnType);
            P pJ = yI != null ? TypeSubstitutor.d(returnType).j(Variance.INVARIANT, yI) : null;
            if (pJ == null || !p378xd.j.H(pJ)) {
                clsG = i.g(returnType);
                if (clsG != null) {
                    declaredMethod = clsG.getDeclaredMethod("box-impl", i.d(clsG, descriptor).getReturnType());
                    Intrinsics.c(declaredMethod);
                } else {
                    declaredMethod = null;
                }
            } else {
                declaredMethod = null;
            }
        } else {
            clsG = i.g(returnType);
            if (clsG != null) {
                try {
                    declaredMethod = clsG.getDeclaredMethod("box-impl", i.d(clsG, descriptor).getReturnType());
                    Intrinsics.c(declaredMethod);
                } catch (NoSuchMethodException unused) {
                    throw new W0("No box method found in inline class: " + clsG + " (calling " + descriptor + ')');
                }
            } else {
                declaredMethod = null;
            }
        }
        if (j.a(descriptor)) {
            IntRange.f31260e.getClass();
            aVar = new a(IntRange.f31261f, new List[0], declaredMethod);
        } else {
            int i11 = -1;
            if ((!(oldCaller instanceof kotlin.reflect.jvm.internal.calls.b.h.c) || oldCaller.f31421g) && !(oldCaller instanceof kotlin.reflect.jvm.internal.calls.b.h.d)) {
                if (descriptor instanceof c) {
                    if (!(oldCaller instanceof f)) {
                        i11 = 0;
                    }
                } else if (descriptor.f0() == null || (oldCaller instanceof f)) {
                    i11 = 0;
                } else {
                    InterfaceC3369g interfaceC3369gE = descriptor.e();
                    Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
                    if (j.f(interfaceC3369gE)) {
                        i11 = 0;
                    } else {
                        i11 = 1;
                    }
                }
            }
            int i12 = oldCaller instanceof kotlin.reflect.jvm.internal.calls.b.h.d ? -oldCaller.f31423g.length : i11;
            Member memberB = oldCaller.b();
            h hVar = h.f36714a;
            ArrayList arrayList2 = new ArrayList();
            p394yd.P pL1 = descriptor.l0();
            P type2 = pL1 != null ? pL1.getType() : null;
            if (type2 != null) {
                arrayList2.add(type2);
            } else if (descriptor instanceof c) {
                InterfaceC3364b interfaceC3364bC = ((c) descriptor).C();
                Intrinsics.checkNotNullExpressionValue(interfaceC3364bC, "getConstructedClass(...)");
                if (interfaceC3364bC.M()) {
                    InterfaceC3369g interfaceC3369gE2 = interfaceC3364bC.e();
                    Intrinsics.d(interfaceC3369gE2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    arrayList2.add(((InterfaceC3364b) interfaceC3369gE2).u());
                }
            } else {
                InterfaceC3369g interfaceC3369gE3 = descriptor.e();
                Intrinsics.checkNotNullExpressionValue(interfaceC3369gE3, "getContainingDeclaration(...)");
                if ((interfaceC3369gE3 instanceof InterfaceC3364b) && ((Boolean) hVar.invoke(interfaceC3369gE3)).booleanValue()) {
                    if (memberB == null) {
                        z11 = false;
                    } else {
                        Class<?> declaringClass = memberB.getDeclaringClass();
                        if (declaringClass == null ? false : !p188ld.a.e(declaringClass).n()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                    if (z11) {
                        Y yU = ((InterfaceC3364b) interfaceC3369gE3).u();
                        Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
                        arrayList2.add(d.j(yU));
                    } else {
                        arrayList2.add(((InterfaceC3364b) interfaceC3369gE3).u());
                    }
                }
            }
            List<f0> listH2 = descriptor.h();
            Intrinsics.checkNotNullExpressionValue(listH2, "getValueParameters(...)");
            Iterator<T> it3 = listH2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((f0) it3.next()).getType());
            }
            Iterator it4 = arrayList2.iterator();
            int size = 0;
            while (it4.hasNext()) {
                ArrayList arrayListE3 = i.e(B0.a((P) it4.next()));
                size += arrayListE3 != null ? arrayListE3.size() : 1;
            }
            int i13 = size + i12 + (this.f31429a ? ((size + 31) / 32) + 1 : 0) + ((z13 && ((p174kotlin.reflect.jvm.internal.impl.descriptors.e) descriptor).isSuspend()) ? 1 : 0);
            boolean z14 = this.f31429a;
            if (g.a(this) != i13) {
                throw new W0("Inconsistent number of parameters in the descriptor and Java reflection object: " + g.a(this) + " != " + i13 + "\nCalling: " + descriptor + "\nParameter types: " + this.f31430b.a() + ")\nDefault: " + z14);
            }
            IntRange intRangeF = p174kotlin.ranges.b.f(Math.max(i11, 0), arrayList2.size() + i11);
            List[] listArr = new List[i13];
            int i14 = 0;
            while (i14 < i13) {
                if (i14 <= intRangeF.f31264b && intRangeF.f31263a <= i14) {
                    Y yA = B0.a((P) arrayList2.get(i14 - i11));
                    listE = i.e(yA);
                    if (listE == null) {
                        Class<?> clsG2 = i.g(yA);
                        if (clsG2 != null) {
                            listE = C2979o.c(i.d(clsG2, descriptor));
                        } else {
                            listE = null;
                        }
                    }
                } else {
                    listE = null;
                }
                listArr[i14] = listE;
                i14++;
            }
            aVar = new a(intRangeF, listArr, declaredMethod);
        }
        this.f31432d = aVar;
        p013ad.b bVarB = C2979o.b();
        p174kotlin.reflect.jvm.internal.calls.a<M> aVar2 = this.f31430b;
        int length = aVar2 instanceof kotlin.reflect.jvm.internal.calls.b.h.d ? ((kotlin.reflect.jvm.internal.calls.b.h.d) aVar2).f31423g.length : aVar2 instanceof kotlin.reflect.jvm.internal.calls.b.h.c ? 1 : 0;
        if (length > 0) {
            bVarB.add(p174kotlin.ranges.b.f(0, length));
        }
        List<Method>[] listArr2 = aVar.f31436b;
        int length2 = listArr2.length;
        int i15 = 0;
        while (i15 < length2) {
            List<Method> list2 = listArr2[i15];
            int size2 = (list2 != null ? list2.size() : 1) + length;
            bVarB.add(p174kotlin.ranges.b.f(length, size2));
            i15++;
            length = size2;
        }
        this.f31433e = (IntRange[]) C2979o.a(bVarB).toArray(new IntRange[0]);
        Iterable iterable = this.f31432d.f31435a;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z12 = false;
        } else {
            Iterator<Integer> it5 = iterable.iterator();
            while (((p299sd.a) it5).f35960c) {
                List<Method> list3 = this.f31432d.f31436b[((IntIterator) it5).b()];
                if (list3 != null && list3.size() > 1) {
                }
            }
            z12 = false;
        }
        this.f31434f = z12;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @NotNull
    public final List<Type> a() {
        return this.f31430b.a();
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    public final M b() {
        return this.f31431c;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    public final boolean c() {
        return this.f31430b instanceof kotlin.reflect.jvm.internal.calls.b.h.a;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @Nullable
    public final Object call(@NotNull Object[] args) throws IllegalAccessException, InvocationTargetException {
        Method method;
        Object objInvoke;
        Object objE;
        Object objE2;
        Intrinsics.checkNotNullParameter(args, "args");
        a aVar = this.f31432d;
        IntRange intRange = aVar.f31435a;
        if (!intRange.isEmpty()) {
            List<Method>[] listArr = aVar.f31436b;
            boolean z10 = this.f31434f;
            int i10 = intRange.f31264b;
            int i11 = intRange.f31263a;
            if (z10) {
                p013ad.b bVar = new p013ad.b(args.length);
                for (int i12 = 0; i12 < i11; i12++) {
                    bVar.add(args[i12]);
                }
                if (i11 <= i10) {
                    while (true) {
                        List<Method> list = listArr[i11];
                        Object obj = args[i11];
                        if (list != null) {
                            for (Method method2 : list) {
                                if (obj != null) {
                                    objE2 = method2.invoke(obj, null);
                                } else {
                                    Class<?> returnType = method2.getReturnType();
                                    Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
                                    objE2 = f1.e(returnType);
                                }
                                bVar.add(objE2);
                            }
                        } else {
                            bVar.add(obj);
                        }
                        if (i11 == i10) {
                            break;
                        }
                        i11++;
                    }
                }
                int i13 = i10 + 1;
                Intrinsics.checkNotNullParameter(args, "<this>");
                int length = args.length - 1;
                if (i13 <= length) {
                    while (true) {
                        bVar.add(args[i13]);
                        if (i13 == length) {
                            break;
                        }
                        i13++;
                    }
                }
                args = C2979o.a(bVar).toArray(new Object[0]);
            } else {
                int length2 = args.length;
                Object[] objArr = new Object[length2];
                for (int i14 = 0; i14 < length2; i14++) {
                    if (i14 > i10 || i11 > i14) {
                        objE = args[i14];
                    } else {
                        List<Method> list2 = listArr[i14];
                        Method method3 = list2 != null ? (Method) CollectionsKt.Z(list2) : null;
                        objE = args[i14];
                        if (method3 != null) {
                            if (objE != null) {
                                objE = method3.invoke(objE, null);
                            } else {
                                Class<?> returnType2 = method3.getReturnType();
                                Intrinsics.checkNotNullExpressionValue(returnType2, "getReturnType(...)");
                                objE = f1.e(returnType2);
                            }
                        }
                    }
                    objArr[i14] = objE;
                }
                args = objArr;
            }
        }
        Object objCall = this.f31430b.call(args);
        return (objCall == CoroutineSingletons.COROUTINE_SUSPENDED || (method = aVar.f31437c) == null || (objInvoke = method.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    @NotNull
    public final IntRange d(int i10) {
        IntRange[] intRangeArr = this.f31433e;
        if (i10 >= 0 && i10 < intRangeArr.length) {
            return intRangeArr[i10];
        }
        if (intRangeArr.length == 0) {
            return new IntRange(i10, i10);
        }
        int length = ((IntRange) C2978n.C(intRangeArr)).f31264b + 1 + (i10 - intRangeArr.length);
        return new IntRange(length, length);
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @NotNull
    /* JADX INFO: renamed from: getReturnType */
    public final Type getF31411b() {
        return this.f31430b.getF31411b();
    }
}
