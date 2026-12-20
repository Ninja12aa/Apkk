package p078ee;

import Bd.AbstractC0534b;
import Bd.Q;
import Wd.e;
import Zd.m;
import Zd.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.C1514m;
import p046ce.C1516o;
import p046ce.InterfaceC1522v;
import p046ce.K;
import p046ce.M;
import p046ce.N;
import p046ce.O;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.H;
import p174kotlin.collections.q;
import p174kotlin.collections.u;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import p174kotlin.reflect.jvm.internal.impl.metadata.l;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.h;
import p174kotlin.reflect.jvm.internal.impl.storage.i;
import p174kotlin.reflect.jvm.internal.impl.storage.j;
import p174kotlin.reflect.jvm.internal.impl.types.AbstractC3037b;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p394yd.AbstractC3374l;
import p394yd.AbstractC3377o;
import p394yd.B;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.S;
import p394yd.T;
import p394yd.W;
import p394yd.d0;
import p409zd.g;

/* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends AbstractC0534b implements InterfaceC3369g {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f27058z = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ProtoBuf$Class f27059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Qd.a f27060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final T f27061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.b f27062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Modality f27063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final AbstractC3374l f27064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final ClassKind f27065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final C1516o f27066m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final m f27067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final b f27068o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final S<a> f27069p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final c f27070q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final InterfaceC3369g f27071r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final j<p174kotlin.reflect.jvm.internal.impl.descriptors.b> f27072s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final i<Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b>> f27073t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final j<InterfaceC3364b> f27074u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final i<Collection<InterfaceC3364b>> f27075v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final j<d0<Y>> f27076w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final M.a f27077x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final g f27078y;

    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public final class a extends y {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final /* synthetic */ int f27079k = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final p174kotlin.reflect.jvm.internal.impl.types.checker.g f27080g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public final i<Collection<InterfaceC3369g>> f27081h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NotNull
        public final i<Collection<P>> f27082i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ n f27083j;

        public a(@NotNull n nVar, p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f27083j = nVar;
            C1516o c1516o = nVar.f27066m;
            ProtoBuf$Class protoBuf$Class = nVar.f27059f;
            List<p174kotlin.reflect.jvm.internal.impl.metadata.d> list = protoBuf$Class.f31912q;
            Intrinsics.checkNotNullExpressionValue(list, "getFunctionList(...)");
            List<p174kotlin.reflect.jvm.internal.impl.metadata.g> list2 = protoBuf$Class.f31913r;
            Intrinsics.checkNotNullExpressionValue(list2, "getPropertyList(...)");
            List<p174kotlin.reflect.jvm.internal.impl.metadata.i> list3 = protoBuf$Class.f31914s;
            Intrinsics.checkNotNullExpressionValue(list3, "getTypeAliasList(...)");
            List<Integer> list4 = protoBuf$Class.f31906k;
            Intrinsics.checkNotNullExpressionValue(list4, "getNestedClassNameList(...)");
            List<Integer> list5 = list4;
            Qd.c cVar = nVar.f27066m.f16824b;
            ArrayList arrayList = new ArrayList(q.m(list5, 10));
            Iterator<T> it = list5.iterator();
            while (it.hasNext()) {
                arrayList.add(K.b(cVar, ((Number) it.next()).intValue()));
            }
            super(c1516o, list, list2, list3, new C2698j(arrayList));
            this.f27080g = kotlinTypeRefiner;
            this.f27081h = this.f27099b.f16823a.f16802a.e(new C2699k(this));
            this.f27082i = this.f27099b.f16823a.f16802a.e(new l(this));
        }

        @Override // p078ee.y, Zd.m, Zd.l
        @NotNull
        public final Collection b(@NotNull f name, @NotNull NoLookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            s(name, location);
            return super.b(name, location);
        }

        @Override // Zd.m, Zd.o
        @NotNull
        public final Collection<InterfaceC3369g> d(@NotNull Zd.d kindFilter, @NotNull Function1<? super f, Boolean> nameFilter) {
            Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            return this.f27081h.invoke();
        }

        @Override // p078ee.y, Zd.m, Zd.o
        @Nullable
        public final InterfaceC3366d f(@NotNull f name, @NotNull Gd.b location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            s(name, location);
            c cVar = this.f27083j.f27070q;
            if (cVar != null) {
                Intrinsics.checkNotNullParameter(name, "name");
                InterfaceC3364b interfaceC3364bInvoke = cVar.f27087b.invoke(name);
                if (interfaceC3364bInvoke != null) {
                    return interfaceC3364bInvoke;
                }
            }
            return super.f(name, location);
        }

        @Override // p078ee.y, Zd.m, Zd.l
        @NotNull
        public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> g(@NotNull f name, @NotNull Gd.b location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            s(name, location);
            return super.g(name, location);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.collections.z] */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
        @Override // p078ee.y
        public final void h(@NotNull ArrayList result, @NotNull Function1 nameFilter) {
            ?? arrayList;
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            c cVar = this.f27083j.f27070q;
            if (cVar != null) {
                Set<f> setKeySet = cVar.f27086a.keySet();
                arrayList = new ArrayList();
                for (f name : setKeySet) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    InterfaceC3364b interfaceC3364bInvoke = cVar.f27087b.invoke(name);
                    if (interfaceC3364bInvoke != null) {
                        arrayList.add(interfaceC3364bInvoke);
                    }
                }
            } else {
                arrayList = 0;
            }
            if (arrayList == 0) {
                arrayList = EmptyList.f31207a;
            }
            result.addAll(arrayList);
        }

        @Override // p078ee.y
        public final void j(@NotNull ArrayList functions, @NotNull f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(functions, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator<P> it = this.f27082i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().s().g(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            C1516o c1516o = this.f27099b;
            functions.addAll(c1516o.f16823a.f16815n.a(name, this.f27083j));
            ArrayList arrayList2 = new ArrayList(functions);
            c1516o.f16823a.f16818q.a().j(name, arrayList, arrayList2, this.f27083j, new m(functions));
        }

        @Override // p078ee.y
        public final void k(@NotNull ArrayList descriptors, @NotNull f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(descriptors, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator<P> it = this.f27082i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().s().b(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            ArrayList arrayList2 = new ArrayList(descriptors);
            this.f27099b.f16823a.f16818q.a().j(name, arrayList, arrayList2, this.f27083j, new m(descriptors));
        }

        @Override // p078ee.y
        @NotNull
        public final p174kotlin.reflect.jvm.internal.impl.name.b l(@NotNull f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.f27083j.f27062i.d(name);
        }

        @Override // p078ee.y
        @Nullable
        public final Set<f> n() {
            List<P> listN = this.f27083j.f27068o.n();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listN.iterator();
            while (it.hasNext()) {
                Set<f> setE = ((P) it.next()).s().e();
                if (setE == null) {
                    return null;
                }
                u.q(setE, linkedHashSet);
            }
            return linkedHashSet;
        }

        @Override // p078ee.y
        @NotNull
        public final Set<f> o() {
            n nVar = this.f27083j;
            List<P> listN = nVar.f27068o.n();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listN.iterator();
            while (it.hasNext()) {
                u.q(((P) it.next()).s().a(), linkedHashSet);
            }
            linkedHashSet.addAll(this.f27099b.f16823a.f16815n.e(nVar));
            return linkedHashSet;
        }

        @Override // p078ee.y
        @NotNull
        public final Set<f> p() {
            List<P> listN = this.f27083j.f27068o.n();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listN.iterator();
            while (it.hasNext()) {
                u.q(((P) it.next()).s().c(), linkedHashSet);
            }
            return linkedHashSet;
        }

        @Override // p078ee.y
        public final boolean r(@NotNull G function) {
            Intrinsics.checkNotNullParameter(function, "function");
            return this.f27099b.f16823a.f16816o.c(this.f27083j, function);
        }

        public final void s(@NotNull f name, @NotNull Gd.b location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            Fd.a.a(this.f27099b.f16823a.f16810i, location, this.f27083j, name);
        }
    }

    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public final class b extends AbstractC3037b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final i<List<p394yd.Y>> f27084c;

        public b() {
            super(n.this.f27066m.f16823a.f16802a);
            this.f27084c = n.this.f27066m.f16823a.f16802a.e(new o(n.this));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v14, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r4v15 */
        /* JADX WARN: Type inference failed for: r4v16 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
        @NotNull
        public final Collection<P> c() {
            String strC;
            p174kotlin.reflect.jvm.internal.impl.name.c cVarA;
            n nVar = n.this;
            ProtoBuf$Class protoBuf$Class = nVar.f27059f;
            C1516o c1516o = nVar.f27066m;
            Qd.g typeTable = c1516o.f16826d;
            Intrinsics.checkNotNullParameter(protoBuf$Class, "<this>");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            List<ProtoBuf$Type> list = protoBuf$Class.f31903h;
            boolean zIsEmpty = list.isEmpty();
            ?? arrayList = list;
            if (zIsEmpty) {
                arrayList = 0;
            }
            if (arrayList == 0) {
                List<Integer> list2 = protoBuf$Class.f31904i;
                Intrinsics.checkNotNullExpressionValue(list2, "getSupertypeIdList(...)");
                List<Integer> list3 = list2;
                arrayList = new ArrayList(q.m(list3, 10));
                for (Integer num : list3) {
                    Intrinsics.c(num);
                    arrayList.add(typeTable.a(num.intValue()));
                }
            }
            Iterable iterable = (Iterable) arrayList;
            ArrayList arrayList2 = new ArrayList(q.m(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(c1516o.f16830h.g((ProtoBuf$Type) it.next()));
            }
            ArrayList arrayListV = CollectionsKt.V(c1516o.f16823a.f16815n.b(nVar), arrayList2);
            ArrayList<B.b> arrayList3 = new ArrayList();
            Iterator it2 = arrayListV.iterator();
            while (it2.hasNext()) {
                InterfaceC3366d interfaceC3366dQ = ((P) it2.next()).M0().q();
                B.b bVar = interfaceC3366dQ instanceof B.b ? (B.b) interfaceC3366dQ : null;
                if (bVar != null) {
                    arrayList3.add(bVar);
                }
            }
            if (!arrayList3.isEmpty()) {
                InterfaceC1522v interfaceC1522v = c1516o.f16823a.f16809h;
                ArrayList arrayList4 = new ArrayList(q.m(arrayList3, 10));
                for (B.b bVar2 : arrayList3) {
                    p174kotlin.reflect.jvm.internal.impl.name.b bVarF = e.f(bVar2);
                    if (bVarF == null || (cVarA = bVarF.a()) == null || (strC = cVarA.f32390a.f32394a) == null) {
                        strC = bVar2.getName().c();
                        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
                    }
                    arrayList4.add(strC);
                }
                interfaceC1522v.a(nVar, arrayList4);
            }
            return CollectionsKt.i0(arrayListV);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
        @NotNull
        public final W f() {
            return W.a.f38020a;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        @NotNull
        public final List<p394yd.Y> getParameters() {
            return this.f27084c.invoke();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3037b
        /* JADX INFO: renamed from: k */
        public final InterfaceC3364b q() {
            return n.this;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3037b, p174kotlin.reflect.jvm.internal.impl.types.p0
        public final InterfaceC3366d q() {
            return n.this;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        public final boolean r() {
            return true;
        }

        @NotNull
        public final String toString() {
            String str = n.this.getName().f32399a;
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }
    }

    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final LinkedHashMap f27086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final h<f, InterfaceC3364b> f27087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final i<Set<f>> f27088c;

        public c() {
            List<p174kotlin.reflect.jvm.internal.impl.metadata.c> list = n.this.f27059f.f31915t;
            Intrinsics.checkNotNullExpressionValue(list, "getEnumEntryList(...)");
            List<p174kotlin.reflect.jvm.internal.impl.metadata.c> list2 = list;
            int iC = H.c(q.m(list2, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
            for (Object obj : list2) {
                linkedHashMap.put(K.b(n.this.f27066m.f16824b, ((p174kotlin.reflect.jvm.internal.impl.metadata.c) obj).f32116d), obj);
            }
            this.f27086a = linkedHashMap;
            n nVar = n.this;
            this.f27087b = nVar.f27066m.f16823a.f16802a.i(new p(this, nVar));
            this.f27088c = n.this.f27066m.f16823a.f16802a.e(new q(this));
        }
    }

    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public /* synthetic */ class d extends C2986p implements Function1<p174kotlin.reflect.jvm.internal.impl.types.checker.g, a> {
        public d(Object obj) {
            super(1, obj, a.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final a invoke(p174kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
            p174kotlin.reflect.jvm.internal.impl.types.checker.g p10 = gVar;
            Intrinsics.checkNotNullParameter(p10, "p0");
            return new a((n) this.receiver, p10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull C1516o outerContext, @NotNull ProtoBuf$Class classProto, @NotNull Qd.c nameResolver, @NotNull Qd.a metadataVersion, @NotNull T sourceElement) {
        ClassKind classKind;
        m rVar;
        g k10;
        super(outerContext.f16823a.f16802a, K.a(nameResolver, classProto.f31900e).f());
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(classProto, "classProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        this.f27059f = classProto;
        this.f27060g = metadataVersion;
        this.f27061h = sourceElement;
        this.f27062i = K.a(nameResolver, classProto.f31900e);
        N n10 = N.f16753a;
        ProtoBuf$Modality protoBuf$Modality = (ProtoBuf$Modality) Qd.b.f6380e.c(classProto.f31899d);
        n10.getClass();
        this.f27063j = N.a(protoBuf$Modality);
        this.f27064k = O.a(n10, (ProtoBuf$Visibility) Qd.b.f6379d.c(classProto.f31899d));
        ProtoBuf$Class.Kind kind = (ProtoBuf$Class.Kind) Qd.b.f6381f.c(classProto.f31899d);
        switch (kind == null ? -1 : N.a.f16755b[kind.ordinal()]) {
            case 1:
                classKind = ClassKind.CLASS;
                break;
            case 2:
                classKind = ClassKind.INTERFACE;
                break;
            case 3:
                classKind = ClassKind.ENUM_CLASS;
                break;
            case 4:
                classKind = ClassKind.ENUM_ENTRY;
                break;
            case 5:
                classKind = ClassKind.ANNOTATION_CLASS;
                break;
            case 6:
            case 7:
                classKind = ClassKind.OBJECT;
                break;
            default:
                classKind = ClassKind.CLASS;
                break;
        }
        this.f27065l = classKind;
        List<ProtoBuf$TypeParameter> list = classProto.f31902g;
        Intrinsics.checkNotNullExpressionValue(list, "getTypeParameterList(...)");
        p174kotlin.reflect.jvm.internal.impl.metadata.j jVar = classProto.f31892E;
        Intrinsics.checkNotNullExpressionValue(jVar, "getTypeTable(...)");
        Qd.g gVar = new Qd.g(jVar);
        Qd.h.a aVar = Qd.h.f6409b;
        l lVar = classProto.f31894G;
        Intrinsics.checkNotNullExpressionValue(lVar, "getVersionRequirementTable(...)");
        aVar.getClass();
        C1516o c1516oA = outerContext.a(this, list, nameResolver, gVar, Qd.h.a.a(lVar), metadataVersion);
        this.f27066m = c1516oA;
        boolean zS = androidx.camera.camera2.pipe.internal.j.s(Qd.b.f6388m, classProto.f31899d, "get(...)");
        ClassKind classKind2 = ClassKind.ENUM_CLASS;
        C1514m c1514m = c1516oA.f16823a;
        if (classKind == classKind2) {
            rVar = new r(c1514m.f16802a, this, zS || Intrinsics.a(c1514m.f16820s.a(), Boolean.TRUE));
        } else {
            rVar = Zd.l.b.f10414b;
        }
        this.f27067n = rVar;
        this.f27068o = new b();
        S.a aVar2 = S.f38012e;
        p174kotlin.reflect.jvm.internal.impl.storage.n storageManager = c1514m.f16802a;
        p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefinerForOwnerModule = c1514m.f16818q.c();
        d scopeFactory = new d(this);
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(this, "classDescriptor");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
        Intrinsics.checkNotNullParameter(scopeFactory, "scopeFactory");
        this.f27069p = new S<>(this, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        this.f27070q = classKind == classKind2 ? new c() : null;
        InterfaceC3369g interfaceC3369g = outerContext.f16825c;
        this.f27071r = interfaceC3369g;
        C2692d c2692d = new C2692d(this);
        p174kotlin.reflect.jvm.internal.impl.storage.n nVar = c1514m.f16802a;
        this.f27072s = nVar.g(c2692d);
        this.f27073t = nVar.e(new C2693e(this));
        this.f27074u = nVar.g(new C2694f(this));
        this.f27075v = nVar.e(new C2695g(this));
        this.f27076w = nVar.g(new C2696h(this));
        n nVar2 = interfaceC3369g instanceof n ? (n) interfaceC3369g : null;
        this.f27077x = new M.a(classProto, c1516oA.f16824b, c1516oA.f16826d, sourceElement, nVar2 != null ? nVar2.f27077x : null);
        if (Qd.b.f6378c.c(classProto.f31899d).booleanValue()) {
            k10 = new K(nVar, new C2697i(this));
        } else {
            g.f38359k3.getClass();
            k10 = g.a.f38361b;
        }
        this.f27078y = k10;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean D() {
        return androidx.camera.camera2.pipe.internal.j.s(Qd.b.f6387l, this.f27059f.f31899d, "get(...)");
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean F0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // Bd.AbstractC0534b, p394yd.InterfaceC3364b
    @NotNull
    public final List<p394yd.P> H0() {
        C1516o c1516o = this.f27066m;
        Qd.g typeTable = c1516o.f16826d;
        ProtoBuf$Class protoBuf$Class = this.f27059f;
        Intrinsics.checkNotNullParameter(protoBuf$Class, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf$Type> list = protoBuf$Class.f31908m;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = protoBuf$Class.f31909n;
            Intrinsics.checkNotNullExpressionValue(list2, "getContextReceiverTypeIdList(...)");
            List<Integer> list3 = list2;
            arrayList = new ArrayList(q.m(list3, 10));
            for (Integer num : list3) {
                Intrinsics.c(num);
                arrayList.add(typeTable.a(num.intValue()));
            }
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList arrayList2 = new ArrayList(q.m(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            P pG = c1516o.f16830h.g((ProtoBuf$Type) it.next());
            p394yd.P pJ0 = J0();
            p014ae.b bVar = new p014ae.b(this, pG, null, null);
            g.f38359k3.getClass();
            arrayList2.add(new Q(pJ0, bVar, g.a.f38361b));
        }
        return arrayList2;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean I0() {
        return androidx.camera.camera2.pipe.internal.j.s(Qd.b.f6383h, this.f27059f.f31899d, "get(...)");
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Collection<InterfaceC3364b> J() {
        return this.f27075v.invoke();
    }

    @Override // Bd.E
    @NotNull
    public final Zd.l K(@NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f27069p.a(kotlinTypeRefiner);
    }

    public final a K0() {
        return (a) this.f27069p.a(this.f27066m.f16823a.f16818q.c());
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean L() {
        return androidx.camera.camera2.pipe.internal.j.s(Qd.b.f6385j, this.f27059f.f31899d, "get(...)");
    }

    public final Y L0(f fVar) {
        Iterator it = K0().b(fVar, NoLookupLocation.FROM_DESERIALIZATION).iterator();
        boolean z10 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((p394yd.M) next).l0() == null) {
                if (!z10) {
                    z10 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        p394yd.M m10 = (p394yd.M) obj;
        return (Y) (m10 != null ? m10.getType() : null);
    }

    @Override // p394yd.InterfaceC3367e
    public final boolean M() {
        return androidx.camera.camera2.pipe.internal.j.s(Qd.b.f6382g, this.f27059f.f31899d, "get(...)");
    }

    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.b R() {
        return this.f27072s.invoke();
    }

    @Override // p394yd.InterfaceC3364b
    public final Zd.l S() {
        return this.f27067n;
    }

    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final InterfaceC3364b V() {
        return this.f27074u.invoke();
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final InterfaceC3369g e() {
        return this.f27071r;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final ClassKind f() {
        return this.f27065l;
    }

    @Override // p409zd.a
    @NotNull
    public final g getAnnotations() {
        return this.f27078y;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v, p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        return this.f27064k;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean isExternal() {
        return androidx.camera.camera2.pipe.internal.j.s(Qd.b.f6384i, this.f27059f.f31899d, "get(...)");
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean isInline() {
        if (Qd.b.f6386k.c(this.f27059f.f31899d).booleanValue()) {
            Qd.a aVar = this.f27060g;
            int i10 = aVar.f6358b;
            if (i10 < 1) {
                return true;
            }
            if (i10 <= 1) {
                int i11 = aVar.f6359c;
                if (i11 < 4) {
                    return true;
                }
                if (i11 <= 4 && aVar.f6360d <= 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p394yd.InterfaceC3372j
    @NotNull
    public final T j() {
        return this.f27061h;
    }

    @Override // p394yd.InterfaceC3366d
    @NotNull
    public final p0 k() {
        return this.f27068o;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v
    @NotNull
    public final Modality l() {
        return this.f27063j;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> m() {
        return this.f27073t.invoke();
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean n() {
        return Qd.b.f6386k.c(this.f27059f.f31899d).booleanValue() && this.f27060g.a(1, 4, 2);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("deserialized ");
        sb2.append(L() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3367e
    @NotNull
    public final List<p394yd.Y> v() {
        return this.f27066m.f16830h.b();
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean z() {
        return Qd.b.f6381f.c(this.f27059f.f31899d) == ProtoBuf$Class.Kind.COMPANION_OBJECT;
    }

    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final d0<Y> z0() {
        return this.f27076w.invoke();
    }
}
