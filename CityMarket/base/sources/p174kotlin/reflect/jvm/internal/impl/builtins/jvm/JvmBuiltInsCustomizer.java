package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import Ad.c;
import Bd.C0545m;
import Jd.C0862n;
import Zd.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p078ee.G;
import p092fd.b;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.M;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.C;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.F;
import p174kotlin.reflect.jvm.internal.impl.metadata.d;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.storage.g;
import p174kotlin.reflect.jvm.internal.impl.storage.i;
import p174kotlin.reflect.jvm.internal.impl.storage.m;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.V;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.p;
import p394yd.C3375m;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;
import p394yd.T;
import p394yd.f0;

/* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltInsCustomizer implements Ad.a, c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ j<Object>[] f31504i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC3385x f31505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final d f31506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final i f31507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Y f31508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final i f31509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.a<p174kotlin.reflect.jvm.internal.impl.name.c, InterfaceC3364b> f31510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final i f31511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final g<Pair<String, String>, p409zd.g> f31512h;

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public enum JDKMemberStatus {
        HIDDEN,
        VISIBLE,
        DEPRECATED_LIST_METHODS,
        NOT_CONSIDERED,
        DROP;

        private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());
    }

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31513a;

        static {
            int[] iArr = new int[JDKMemberStatus.values().length];
            try {
                iArr[JDKMemberStatus.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JDKMemberStatus.DEPRECATED_LIST_METHODS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JDKMemberStatus.NOT_CONSIDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[JDKMemberStatus.DROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[JDKMemberStatus.VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f31513a = iArr;
        }
    }

    static {
        B b10 = new B(JvmBuiltInsCustomizer.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0);
        K k10 = J.f31221a;
        f31504i = new j[]{k10.f(b10), android.support.v4.media.session.c.p(JvmBuiltInsCustomizer.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, k10), android.support.v4.media.session.c.p(JvmBuiltInsCustomizer.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0, k10)};
    }

    public JvmBuiltInsCustomizer(@NotNull InterfaceC3385x moduleDescriptor, @NotNull n storageManager, @NotNull Function0<JvmBuiltIns.a> settingsComputation) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(settingsComputation, "settingsComputation");
        this.f31505a = moduleDescriptor;
        this.f31506b = d.f31536a;
        this.f31507c = storageManager.e(settingsComputation);
        C0545m c0545m = new C0545m(new t(moduleDescriptor, new p174kotlin.reflect.jvm.internal.impl.name.c("java.io")), f.j("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, C2979o.c(new V(storageManager, new n(this))), T.f38018a, false, storageManager);
        c0545m.K0(l.b.f10414b, EmptySet.f31178a, null);
        Y yU = c0545m.u();
        Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
        this.f31508d = yU;
        this.f31509e = storageManager.e(new k(this, storageManager));
        this.f31510f = storageManager.d();
        this.f31511g = storageManager.e(new l(this));
        this.f31512h = storageManager.h(new m(this));
    }

    /* JADX WARN: Code duplicated, block: B:49:0x015b  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x026f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0271  */
    /* JADX WARN: Code duplicated, block: B:93:0x028d  */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x01f8, please report this as an issue */
    @Override // Ad.a
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> a(@NotNull f name, @NotNull InterfaceC3364b classDescriptor) throws Throwable {
        List listB;
        Object obj;
        Iterable<p174kotlin.reflect.jvm.internal.impl.descriptors.g> iterable;
        InterfaceC3369g interfaceC3369gE;
        String strA;
        boolean zBooleanValue;
        boolean z10;
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar;
        p409zd.g gVar2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        p174kotlin.reflect.jvm.internal.impl.builtins.jvm.a.f31514e.getClass();
        boolean zA = Intrinsics.a(name, p174kotlin.reflect.jvm.internal.impl.builtins.jvm.a.f31515f);
        j<Object>[] jVarArr = f31504i;
        if (zA && (classDescriptor instanceof p078ee.n)) {
            if (classDescriptor == null) {
                p378xd.j.a(89);
                throw null;
            }
            f fVar = p378xd.j.f37423e;
            if (p378xd.j.b(classDescriptor, p.a.f37500h) || p378xd.j.s(classDescriptor) != null) {
                p078ee.n nVar = (p078ee.n) classDescriptor;
                List<d> list = nVar.f27059f.f31912q;
                Intrinsics.checkNotNullExpressionValue(list, "getFunctionList(...)");
                List<d> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        f fVarB = p046ce.K.b(nVar.f27066m.f16824b, ((d) it.next()).f32127f);
                        p174kotlin.reflect.jvm.internal.impl.builtins.jvm.a.f31514e.getClass();
                        if (fVarB.equals(p174kotlin.reflect.jvm.internal.impl.builtins.jvm.a.f31515f)) {
                            return EmptyList.f31207a;
                        }
                    }
                }
                e.a<? extends e> aVarD0 = ((p174kotlin.reflect.jvm.internal.impl.descriptors.g) CollectionsKt.Y(((Y) m.a(this.f31509e, jVarArr[1])).s().g(name, NoLookupLocation.FROM_BUILTINS))).D0();
                aVarD0.e(nVar);
                aVarD0.k(C3376n.f38046e);
                aVarD0.i(nVar.u());
                aVarD0.j(nVar.J0());
                e eVarB = aVarD0.b();
                Intrinsics.c(eVarB);
                return C2979o.c((p174kotlin.reflect.jvm.internal.impl.descriptors.g) eVarB);
            }
        }
        if (!g().f31502b) {
            return EmptyList.f31207a;
        }
        o oVar = new o(name);
        C0862n c0862nF = f(classDescriptor);
        if (c0862nF == null) {
            iterable = EmptyList.f31207a;
        } else {
            p174kotlin.reflect.jvm.internal.impl.name.c fqName = Wd.e.g(c0862nF);
            b.f31516f.getClass();
            b builtIns = b.f31517g;
            d dVar = this.f31506b;
            dVar.getClass();
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(builtIns, "builtIns");
            InterfaceC3364b interfaceC3364bC = d.c(dVar, fqName, builtIns);
            if (interfaceC3364bC == null) {
                listB = EmptySet.f31178a;
            } else {
                c cVar = c.f31518a;
                p174kotlin.reflect.jvm.internal.impl.name.d dVarH = Wd.e.h(interfaceC3364bC);
                cVar.getClass();
                p174kotlin.reflect.jvm.internal.impl.name.c cVar2 = c.f31529l.get(dVarH);
                listB = cVar2 == null ? M.b(interfaceC3364bC) : p174kotlin.collections.p.g(interfaceC3364bC, builtIns.j(cVar2));
            }
            Iterable iterable2 = listB;
            Intrinsics.checkNotNullParameter(iterable2, "<this>");
            if (iterable2 instanceof List) {
                List list3 = (List) iterable2;
                if (list3.isEmpty()) {
                    obj = null;
                } else {
                    obj = list3.get(list3.size() - 1);
                }
            } else {
                Iterator it2 = iterable2.iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    while (it2.hasNext()) {
                        next = it2.next();
                    }
                    obj = next;
                } else {
                    obj = null;
                }
            }
            InterfaceC3364b interfaceC3364b = (InterfaceC3364b) obj;
            if (interfaceC3364b == null) {
                iterable = EmptyList.f31207a;
            } else {
                ne.l.b bVar = p220ne.l.f33750c;
                ArrayList set = new ArrayList(q.m(iterable2, 10));
                Iterator it3 = iterable2.iterator();
                while (it3.hasNext()) {
                    set.add(Wd.e.g((InterfaceC3364b) it3.next()));
                }
                bVar.getClass();
                Intrinsics.checkNotNullParameter(set, "set");
                p220ne.l lVar = new p220ne.l(null);
                lVar.addAll(set);
                boolean zB = d.b(classDescriptor);
                p174kotlin.reflect.jvm.internal.impl.name.c cVarG = Wd.e.g(c0862nF);
                p pVar = new p(c0862nF, interfaceC3364b);
                LockBasedStorageManager.b bVar2 = (LockBasedStorageManager.b) this.f31510f;
                bVar2.getClass();
                V vInvoke = bVar2.invoke(new LockBasedStorageManager.e(cVarG, pVar));
                if (vInvoke == 0) {
                    LockBasedStorageManager.b.b(3);
                    throw null;
                }
                l lVarE0 = ((InterfaceC3364b) vInvoke).E0();
                Intrinsics.checkNotNullExpressionValue(lVarE0, "getUnsubstitutedMemberScope(...)");
                Iterable iterable3 = (Iterable) oVar.invoke(lVarE0);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable3) {
                    p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar3 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) obj2;
                    if (gVar3.f() == CallableMemberDescriptor.Kind.DECLARATION && gVar3.getVisibility().a().f38040b && !p378xd.j.D(gVar3)) {
                        Collection<? extends CallableMemberDescriptor> collectionQ = gVar3.q();
                        Intrinsics.checkNotNullExpressionValue(collectionQ, "getOverriddenDescriptors(...)");
                        Collection<? extends CallableMemberDescriptor> collection = collectionQ;
                        if ((collection instanceof Collection) && collection.isEmpty()) {
                            interfaceC3369gE = gVar3.e();
                            Intrinsics.d(interfaceC3369gE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                            strA = C.a(gVar3, 3);
                            x.f31568a.getClass();
                            if (x.f31573f.contains(p174kotlin.reflect.jvm.internal.impl.load.kotlin.B.a(F.f31718a, (InterfaceC3364b) interfaceC3369gE, strA)) ^ zB) {
                                zBooleanValue = true;
                            } else {
                                Boolean boolD = p220ne.b.d(C2979o.c(gVar3), q.f31561a, new r(this));
                                Intrinsics.checkNotNullExpressionValue(boolD, "ifAny(...)");
                                zBooleanValue = boolD.booleanValue();
                            }
                            if (zBooleanValue) {
                            }
                        } else {
                            Iterator<T> it4 = collection.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    InterfaceC3369g interfaceC3369gE2 = ((e) it4.next()).e();
                                    Intrinsics.checkNotNullExpressionValue(interfaceC3369gE2, "getContainingDeclaration(...)");
                                    if (lVar.contains(Wd.e.g(interfaceC3369gE2))) {
                                    }
                                } else {
                                    interfaceC3369gE = gVar3.e();
                                    Intrinsics.d(interfaceC3369gE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                                    strA = C.a(gVar3, 3);
                                    x.f31568a.getClass();
                                    if (x.f31573f.contains(p174kotlin.reflect.jvm.internal.impl.load.kotlin.B.a(F.f31718a, (InterfaceC3364b) interfaceC3369gE, strA)) ^ zB) {
                                        zBooleanValue = true;
                                    } else {
                                        Boolean boolD2 = p220ne.b.d(C2979o.c(gVar3), q.f31561a, new r(this));
                                        Intrinsics.checkNotNullExpressionValue(boolD2, "ifAny(...)");
                                        zBooleanValue = boolD2.booleanValue();
                                    }
                                    z10 = zBooleanValue ? false : true;
                                }
                            }
                        }
                    }
                    if (z10) {
                        arrayList.add(obj2);
                    }
                }
                iterable = arrayList;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar4 : iterable) {
            InterfaceC3369g interfaceC3369gE3 = gVar4.e();
            Intrinsics.d(interfaceC3369gE3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            e eVarB2 = gVar4.b(y.a((InterfaceC3364b) interfaceC3369gE3, classDescriptor).c());
            Intrinsics.d(eVarB2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            e.a<? extends e> aVarD1 = ((p174kotlin.reflect.jvm.internal.impl.descriptors.g) eVarB2).D0();
            aVarD1.e(classDescriptor);
            aVarD1.j(classDescriptor.J0());
            aVarD1.h();
            InterfaceC3369g interfaceC3369gE4 = gVar4.e();
            Intrinsics.d(interfaceC3369gE4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Object objB = p220ne.b.b(C2979o.c((InterfaceC3364b) interfaceC3369gE4), new s(this), new u(C.a(gVar4, 3), new I()));
            Intrinsics.checkNotNullExpressionValue(objB, "dfs(...)");
            int i10 = a.f31513a[((JDKMemberStatus) objB).ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    f name2 = gVar4.getName();
                    boolean zA2 = Intrinsics.a(name2, v.f31566a);
                    g<Pair<String, String>, p409zd.g> gVar5 = this.f31512h;
                    if (zA2) {
                        gVar2 = (p409zd.g) ((LockBasedStorageManager.k) gVar5).invoke(new Pair(gVar4.getName().c(), "first"));
                    } else {
                        if (!Intrinsics.a(name2, v.f31567b)) {
                            throw new IllegalStateException(("Unexpected name: " + gVar4.getName()).toString());
                        }
                        gVar2 = (p409zd.g) ((LockBasedStorageManager.k) gVar5).invoke(new Pair(gVar4.getName().c(), "last"));
                    }
                    aVarD1.f(gVar2);
                } else if (i10 == 3) {
                    aVarD1.f((p409zd.g) m.a(this.f31511g, jVarArr[2]));
                } else if (i10 == 4) {
                    gVar = null;
                } else {
                    if (i10 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Unit unit = Unit.f31176a;
                }
                e eVarB3 = aVarD1.b();
                Intrinsics.c(eVarB3);
                gVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) eVarB3;
            } else {
                Intrinsics.checkNotNullParameter(classDescriptor, "<this>");
                if (classDescriptor.l() == Modality.FINAL && classDescriptor.f() != ClassKind.ENUM_CLASS) {
                    gVar = null;
                } else {
                    aVarD1.l();
                    e eVarB4 = aVarD1.b();
                    Intrinsics.c(eVarB4);
                    gVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) eVarB4;
                }
            }
            if (gVar != null) {
                arrayList2.add(gVar);
            }
        }
        return arrayList2;
    }

    @Override // Ad.a
    @NotNull
    public final Collection<P> b(@NotNull InterfaceC3364b classDescriptor) {
        boolean zIsAssignableFrom = false;
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        p174kotlin.reflect.jvm.internal.impl.name.d fqName = Wd.e.h(classDescriptor);
        x.f31568a.getClass();
        boolean zA = x.a(fqName);
        Y y10 = this.f31508d;
        if (zA) {
            return p174kotlin.collections.p.g((Y) m.a(this.f31509e, f31504i[1]), y10);
        }
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (x.a(fqName)) {
            zIsAssignableFrom = true;
        } else {
            c.f31518a.getClass();
            p174kotlin.reflect.jvm.internal.impl.name.b bVarE = c.e(fqName);
            if (bVarE != null) {
                try {
                    zIsAssignableFrom = Serializable.class.isAssignableFrom(Class.forName(bVarE.a().f32390a.f32394a));
                } catch (ClassNotFoundException unused) {
                }
            }
        }
        return zIsAssignableFrom ? C2979o.c(y10) : EmptyList.f31207a;
    }

    @Override // Ad.c
    public final boolean c(@NotNull InterfaceC3364b classDescriptor, @NotNull G functionDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        C0862n c0862nF = f(classDescriptor);
        if (c0862nF == null || !functionDescriptor.getAnnotations().M0(Ad.d.f185a)) {
            return true;
        }
        if (!g().f31502b) {
            return false;
        }
        String strA = C.a(functionDescriptor, 3);
        Jd.B bK0 = c0862nF.K0();
        f name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> collectionG = bK0.g(name, NoLookupLocation.FROM_BUILTINS);
        if (!(collectionG instanceof Collection) || !collectionG.isEmpty()) {
            Iterator<T> it = collectionG.iterator();
            while (it.hasNext()) {
                if (Intrinsics.a(C.a((p174kotlin.reflect.jvm.internal.impl.descriptors.g) it.next(), 3), strA)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Ad.a
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> d(@NotNull InterfaceC3364b classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (classDescriptor.f() != ClassKind.CLASS || !g().f31502b) {
            return EmptyList.f31207a;
        }
        C0862n c0862nF = f(classDescriptor);
        if (c0862nF == null) {
            return EmptyList.f31207a;
        }
        p174kotlin.reflect.jvm.internal.impl.name.c cVarG = Wd.e.g(c0862nF);
        b.f31516f.getClass();
        InterfaceC3364b interfaceC3364bC = d.c(this.f31506b, cVarG, b.f31517g);
        if (interfaceC3364bC == null) {
            return EmptyList.f31207a;
        }
        TypeSubstitutor typeSubstitutorC = y.a(interfaceC3364bC, c0862nF).c();
        List<p174kotlin.reflect.jvm.internal.impl.descriptors.b> listInvoke = c0862nF.f4011s.f3891q.invoke();
        ArrayList<p174kotlin.reflect.jvm.internal.impl.descriptors.b> arrayList = new ArrayList();
        for (Object obj : listInvoke) {
            p174kotlin.reflect.jvm.internal.impl.descriptors.b bVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.b) obj;
            if (bVar.getVisibility().a().f38040b) {
                Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> collectionM = interfaceC3364bC.m();
                Intrinsics.checkNotNullExpressionValue(collectionM, "getConstructors(...)");
                Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> collection = collectionM;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            p174kotlin.reflect.jvm.internal.impl.descriptors.b bVar2 = (p174kotlin.reflect.jvm.internal.impl.descriptors.b) it.next();
                            Intrinsics.c(bVar2);
                            if (OverridingUtil.l(bVar2, bVar.b(typeSubstitutorC)) == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                            }
                        }
                    }
                }
                if (bVar.h().size() == 1) {
                    List<f0> listH = bVar.h();
                    Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                    InterfaceC3366d interfaceC3366dQ = ((f0) CollectionsKt.Z(listH)).getType().M0().q();
                    if (Intrinsics.a(interfaceC3366dQ != null ? Wd.e.h(interfaceC3366dQ) : null, Wd.e.h(classDescriptor))) {
                    }
                }
                if (!p378xd.j.D(bVar)) {
                    x.f31568a.getClass();
                    if (!x.f31574g.contains(p174kotlin.reflect.jvm.internal.impl.load.kotlin.B.a(F.f31718a, c0862nF, C.a(bVar, 3)))) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
        for (p174kotlin.reflect.jvm.internal.impl.descriptors.b bVar3 : arrayList) {
            e.a<? extends e> aVarD0 = bVar3.D0();
            aVarD0.e(classDescriptor);
            aVarD0.i(classDescriptor.u());
            aVarD0.h();
            aVarD0.n(typeSubstitutorC.g());
            x.f31568a.getClass();
            if (!x.f31575h.contains(p174kotlin.reflect.jvm.internal.impl.load.kotlin.B.a(F.f31718a, c0862nF, C.a(bVar3, 3)))) {
                aVarD0.f((p409zd.g) m.a(this.f31511g, f31504i[2]));
            }
            e eVarB = aVarD0.b();
            Intrinsics.d(eVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((p174kotlin.reflect.jvm.internal.impl.descriptors.b) eVarB);
        }
        return arrayList2;
    }

    @Override // Ad.a
    public final Collection e(InterfaceC3364b classDescriptor) {
        Set<f> setA;
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (!g().f31502b) {
            return EmptySet.f31178a;
        }
        C0862n c0862nF = f(classDescriptor);
        return (c0862nF == null || (setA = c0862nF.K0().a()) == null) ? EmptySet.f31178a : setA;
    }

    public final C0862n f(InterfaceC3364b interfaceC3364b) {
        p174kotlin.reflect.jvm.internal.impl.name.c cVarA;
        if (interfaceC3364b == null) {
            p378xd.j.a(108);
            throw null;
        }
        f fVar = p378xd.j.f37423e;
        if (p378xd.j.b(interfaceC3364b, p.a.f37490b) || !p378xd.j.J(interfaceC3364b)) {
            return null;
        }
        p174kotlin.reflect.jvm.internal.impl.name.d dVarH = Wd.e.h(interfaceC3364b);
        if (!dVarH.d()) {
            return null;
        }
        c.f31518a.getClass();
        p174kotlin.reflect.jvm.internal.impl.name.b bVarE = c.e(dVarH);
        if (bVarE == null || (cVarA = bVarE.a()) == null) {
            return null;
        }
        InterfaceC3364b interfaceC3364bB = C3375m.b(g().f31501a, cVarA, NoLookupLocation.FROM_BUILTINS);
        if (interfaceC3364bB instanceof C0862n) {
            return (C0862n) interfaceC3364bB;
        }
        return null;
    }

    public final JvmBuiltIns.a g() {
        return (JvmBuiltIns.a) m.a(this.f31507c, f31504i[0]);
    }
}
