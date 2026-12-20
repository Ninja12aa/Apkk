package p078ee;

import Td.k;
import Zd.d;
import Zd.m;
import android.support.v4.media.session.c;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.C1514m;
import p046ce.C1516o;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.H;
import p174kotlin.collections.q;
import p174kotlin.collections.t;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.e;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.r;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.storage.g;
import p174kotlin.reflect.jvm.internal.impl.storage.h;
import p174kotlin.reflect.jvm.internal.impl.storage.i;
import p394yd.InterfaceC3366d;
import p394yd.M;
import p394yd.X;

/* JADX INFO: compiled from: DeserializedMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ j<Object>[] f27098f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C1516o f27099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f27100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final i f27101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.j f27102e;

    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public interface a {
        @NotNull
        Set<f> a();

        @NotNull
        Collection b(@NotNull f fVar, @NotNull NoLookupLocation noLookupLocation);

        @NotNull
        Set<f> c();

        void d(@NotNull ArrayList arrayList, @NotNull d dVar, @NotNull Function1 function1, @NotNull NoLookupLocation noLookupLocation);

        @NotNull
        Set<f> e();

        @NotNull
        Collection f(@NotNull f fVar, @NotNull NoLookupLocation noLookupLocation);

        @Nullable
        X g(@NotNull f fVar);
    }

    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public final class b implements a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ j<Object>[] f27103j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final LinkedHashMap f27104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final LinkedHashMap f27105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final Object f27106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final g<f, Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g>> f27107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final g<f, Collection<M>> f27108e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final h<f, X> f27109f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final i f27110g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public final i f27111h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ y f27112i;

        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class a implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ r f27113a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ByteArrayInputStream f27114b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ y f27115c;

            public a(r rVar, ByteArrayInputStream byteArrayInputStream, y yVar) {
                this.f27113a = rVar;
                this.f27114b = byteArrayInputStream;
                this.f27115c = yVar;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((p174kotlin.reflect.jvm.internal.impl.protobuf.b) this.f27113a).c(this.f27114b, this.f27115c.f27099b.f16823a.f16817p);
            }
        }

        static {
            B b10 = new B(b.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0);
            K k10 = J.f31221a;
            f27103j = new j[]{k10.f(b10), c.p(b.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0, k10)};
        }

        public b(@NotNull y yVar, @NotNull List<p174kotlin.reflect.jvm.internal.impl.metadata.d> functionList, @NotNull List<p174kotlin.reflect.jvm.internal.impl.metadata.g> propertyList, List<p174kotlin.reflect.jvm.internal.impl.metadata.i> typeAliasList) {
            Intrinsics.checkNotNullParameter(functionList, "functionList");
            Intrinsics.checkNotNullParameter(propertyList, "propertyList");
            Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
            this.f27112i = yVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                f fVarB = p046ce.K.b(yVar.f27099b.f16824b, ((p174kotlin.reflect.jvm.internal.impl.metadata.d) ((p) obj)).f32127f);
                Object arrayList = linkedHashMap.get(fVarB);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(fVarB, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f27104a = h(linkedHashMap);
            y yVar2 = this.f27112i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                f fVarB2 = p046ce.K.b(yVar2.f27099b.f16824b, ((p174kotlin.reflect.jvm.internal.impl.metadata.g) ((p) obj2)).f32195f);
                Object arrayList2 = linkedHashMap2.get(fVarB2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(fVarB2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f27105b = h(linkedHashMap2);
            this.f27112i.f27099b.f16823a.f16804c.getClass();
            y yVar3 = this.f27112i;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Object obj3 : typeAliasList) {
                f fVarB3 = p046ce.K.b(yVar3.f27099b.f16824b, ((p174kotlin.reflect.jvm.internal.impl.metadata.i) ((p) obj3)).f32238e);
                Object arrayList3 = linkedHashMap3.get(fVarB3);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap3.put(fVarB3, arrayList3);
                }
                ((List) arrayList3).add(obj3);
            }
            this.f27106c = h(linkedHashMap3);
            this.f27107d = this.f27112i.f27099b.f16823a.f16802a.h(new z(this));
            this.f27108e = this.f27112i.f27099b.f16823a.f16802a.h(new A(this));
            this.f27109f = this.f27112i.f27099b.f16823a.f16802a.i(new B(this));
            y yVar4 = this.f27112i;
            this.f27110g = yVar4.f27099b.f16823a.f16802a.e(new C(this, yVar4));
            y yVar5 = this.f27112i;
            this.f27111h = yVar5.f27099b.f16823a.f16802a.e(new D(this, yVar5));
        }

        public static LinkedHashMap h(LinkedHashMap linkedHashMap) throws IOException {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(H.c(linkedHashMap.size()));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable<p174kotlin.reflect.jvm.internal.impl.protobuf.a> iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(q.m(iterable, 10));
                for (p174kotlin.reflect.jvm.internal.impl.protobuf.a aVar : iterable) {
                    int iD = aVar.d();
                    int iF = e.f(iD) + iD;
                    if (iF > 4096) {
                        iF = 4096;
                    }
                    e eVarJ = e.j(byteArrayOutputStream, iF);
                    eVarJ.v(iD);
                    aVar.h(eVarJ);
                    eVarJ.i();
                    arrayList.add(Unit.f31176a);
                }
                linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap2;
        }

        @Override // ee.y.a
        @NotNull
        public final Set<f> a() {
            return (Set) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f27110g, f27103j[0]);
        }

        @Override // ee.y.a
        @NotNull
        public final Collection b(@NotNull f name, @NotNull NoLookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            return !c().contains(name) ? EmptyList.f31207a : (Collection) ((LockBasedStorageManager.k) this.f27108e).invoke(name);
        }

        @Override // ee.y.a
        @NotNull
        public final Set<f> c() {
            return (Set) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f27111h, f27103j[1]);
        }

        @Override // ee.y.a
        public final void d(@NotNull ArrayList result, @NotNull d kindFilter, @NotNull Function1 nameFilter, @NotNull NoLookupLocation location) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            Intrinsics.checkNotNullParameter(location, "location");
            d.f10381c.getClass();
            if (kindFilter.a(d.f10387i)) {
                Set<f> setC = c();
                ArrayList arrayList = new ArrayList();
                for (f fVar : setC) {
                    if (((Boolean) nameFilter.invoke(fVar)).booleanValue()) {
                        arrayList.addAll(b(fVar, location));
                    }
                }
                k INSTANCE = k.f8220a;
                Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
                t.p(arrayList, INSTANCE);
                result.addAll(arrayList);
            }
            d.f10381c.getClass();
            if (kindFilter.a(d.f10386h)) {
                Set<f> setA = a();
                ArrayList arrayList2 = new ArrayList();
                for (f fVar2 : setA) {
                    if (((Boolean) nameFilter.invoke(fVar2)).booleanValue()) {
                        arrayList2.addAll(f(fVar2, location));
                    }
                }
                k INSTANCE2 = k.f8220a;
                Intrinsics.checkNotNullExpressionValue(INSTANCE2, "INSTANCE");
                t.p(arrayList2, INSTANCE2);
                result.addAll(arrayList2);
            }
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
        @Override // ee.y.a
        @NotNull
        public final Set<f> e() {
            return this.f27106c.keySet();
        }

        @Override // ee.y.a
        @NotNull
        public final Collection f(@NotNull f name, @NotNull NoLookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            return !a().contains(name) ? EmptyList.f31207a : (Collection) ((LockBasedStorageManager.k) this.f27107d).invoke(name);
        }

        @Override // ee.y.a
        @Nullable
        public final X g(@NotNull f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.f27109f.invoke(name);
        }
    }

    static {
        B b10 = new B(y.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0);
        K k10 = J.f31221a;
        f27098f = new j[]{k10.f(b10), c.p(y.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0, k10)};
    }

    public y(@NotNull C1516o c10, @NotNull List<p174kotlin.reflect.jvm.internal.impl.metadata.d> functionList, @NotNull List<p174kotlin.reflect.jvm.internal.impl.metadata.g> propertyList, @NotNull List<p174kotlin.reflect.jvm.internal.impl.metadata.i> typeAliasList, @NotNull Function0<? extends Collection<f>> classNames) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(functionList, "functionList");
        Intrinsics.checkNotNullParameter(propertyList, "propertyList");
        Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
        Intrinsics.checkNotNullParameter(classNames, "classNames");
        this.f27099b = c10;
        c10.f16823a.f16804c.getClass();
        this.f27100c = new b(this, functionList, propertyList, typeAliasList);
        C1514m c1514m = c10.f16823a;
        this.f27101d = c1514m.f16802a.e(new w(classNames));
        this.f27102e = c1514m.f16802a.g(new x(this));
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public final Set<f> a() {
        return this.f27100c.a();
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public Collection b(@NotNull f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.f27100c.b(name, location);
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public final Set<f> c() {
        return this.f27100c.c();
    }

    @Override // Zd.m, Zd.l
    @Nullable
    public final Set<f> e() {
        j<Object> p10 = f27098f[1];
        p174kotlin.reflect.jvm.internal.impl.storage.j jVar = this.f27102e;
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        Intrinsics.checkNotNullParameter(p10, "p");
        return (Set) jVar.invoke();
    }

    @Override // Zd.m, Zd.o
    @Nullable
    public InterfaceC3366d f(@NotNull f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        if (q(name)) {
            return this.f27099b.f16823a.b(l(name));
        }
        a aVar = this.f27100c;
        if (aVar.e().contains(name)) {
            return aVar.g(name);
        }
        return null;
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> g(@NotNull f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.f27100c.f(name, (NoLookupLocation) location);
    }

    public abstract void h(@NotNull ArrayList arrayList, @NotNull Function1 function1);

    @NotNull
    public final Collection i(@NotNull d kindFilter, @NotNull Function1 nameFilter, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Intrinsics.checkNotNullParameter(location, "location");
        ArrayList arrayList = new ArrayList(0);
        d.f10381c.getClass();
        if (kindFilter.a(d.f10383e)) {
            h(arrayList, nameFilter);
        }
        a aVar = this.f27100c;
        aVar.d(arrayList, kindFilter, nameFilter, location);
        if (kindFilter.a(d.f10389k)) {
            for (f fVar : m()) {
                if (((Boolean) nameFilter.invoke(fVar)).booleanValue()) {
                    p220ne.a.a(arrayList, this.f27099b.f16823a.b(l(fVar)));
                }
            }
        }
        d.f10381c.getClass();
        if (kindFilter.a(d.f10384f)) {
            for (f fVar2 : aVar.e()) {
                if (((Boolean) nameFilter.invoke(fVar2)).booleanValue()) {
                    p220ne.a.a(arrayList, aVar.g(fVar2));
                }
            }
        }
        return p220ne.a.b(arrayList);
    }

    public void j(@NotNull ArrayList functions, @NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(functions, "functions");
    }

    public void k(@NotNull ArrayList descriptors, @NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
    }

    @NotNull
    public abstract p174kotlin.reflect.jvm.internal.impl.name.b l(@NotNull f fVar);

    @NotNull
    public final Set<f> m() {
        return (Set) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f27101d, f27098f[0]);
    }

    @Nullable
    public abstract Set<f> n();

    @NotNull
    public abstract Set<f> o();

    @NotNull
    public abstract Set<f> p();

    public boolean q(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m().contains(name);
    }

    public boolean r(@NotNull G function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return true;
    }
}
