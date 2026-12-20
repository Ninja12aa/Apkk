package p174kotlin.reflect.jvm.internal.impl.builtins.functions;

import Bd.AbstractC0555x;
import Bd.S;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p173ke.t;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.IndexedValue;
import p174kotlin.collections.IndexingIterable;
import p174kotlin.collections.IndexingIterator;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p378xd.i;
import p394yd.C3376n;
import p394yd.InterfaceC3369g;
import p394yd.P;
import p394yd.T;
import p394yd.Y;
import p394yd.f0;
import p409zd.g;

/* JADX INFO: compiled from: FunctionInvokeDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends S {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    @NotNull
    public static final a f31485E = new a(null);

    /* JADX INFO: compiled from: FunctionInvokeDescriptor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static d a(@NotNull b functionClass, boolean z10) {
            String lowerCase;
            Intrinsics.checkNotNullParameter(functionClass, "functionClass");
            List<Y> list = functionClass.f31483l;
            d dVar = new d(functionClass, null, CallableMemberDescriptor.Kind.DECLARATION, z10, null);
            P pJ0 = functionClass.J0();
            EmptyList emptyList = EmptyList.f31207a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Y) obj).o() != Variance.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            IndexingIterable indexingIterableM0 = CollectionsKt.m0(arrayList);
            ArrayList arrayList2 = new ArrayList(q.m(indexingIterableM0, 10));
            Iterator it = indexingIterableM0.iterator();
            while (true) {
                IndexingIterator indexingIterator = (IndexingIterator) it;
                if (!indexingIterator.f31180a.hasNext()) {
                    d dVar2 = dVar;
                    dVar2.N0(null, pJ0, emptyList, emptyList, arrayList2, ((Y) CollectionsKt.P(list)).u(), Modality.ABSTRACT, C3376n.f38046e);
                    dVar2.f822x = true;
                    return dVar2;
                }
                IndexedValue indexedValue = (IndexedValue) indexingIterator.next();
                a aVar = d.f31485E;
                int i10 = indexedValue.f31182a;
                Y y10 = (Y) indexedValue.f31183b;
                aVar.getClass();
                String strC = y10.getName().c();
                Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
                if (Intrinsics.a(strC, "T")) {
                    lowerCase = "instance";
                } else if (Intrinsics.a(strC, "E")) {
                    lowerCase = "receiver";
                } else {
                    lowerCase = strC.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                g.f38359k3.getClass();
                g.a.C0515a c0515a = g.a.f38361b;
                f fVarJ = f.j(lowerCase);
                Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
                p174kotlin.reflect.jvm.internal.impl.types.Y yU = y10.u();
                Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
                T.a NO_SOURCE = T.f38018a;
                Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
                arrayList2.add(new Bd.Y(dVar, null, i10, c0515a, fVarJ, yU, false, false, false, null, NO_SOURCE));
                dVar = dVar;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private d(InterfaceC3369g interfaceC3369g, d dVar, CallableMemberDescriptor.Kind kind, boolean z10) {
        super(interfaceC3369g, dVar, g.a.f38361b, t.f31147g, kind, T.f38018a);
        g.f38359k3.getClass();
        this.f811m = true;
        this.f820v = z10;
        this.f821w = false;
    }

    public /* synthetic */ d(InterfaceC3369g interfaceC3369g, d dVar, CallableMemberDescriptor.Kind kind, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3369g, dVar, kind, z10);
    }

    @Override // Bd.S, Bd.AbstractC0555x
    @NotNull
    public final AbstractC0555x K0(@NotNull InterfaceC3369g newOwner, @Nullable e eVar, @NotNull g annotations, @Nullable f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull T source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        return new d(newOwner, (d) eVar, kind, this.f820v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Bd.AbstractC0555x
    @Nullable
    public final AbstractC0555x L0(@NotNull AbstractC0555x.a configuration) {
        f fVar;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        d dVar = (d) super.L0(configuration);
        if (dVar == null) {
            return null;
        }
        List<f0> listH = dVar.h();
        Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
        List<f0> list = listH;
        if ((list instanceof Collection) && list.isEmpty()) {
            return dVar;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            p174kotlin.reflect.jvm.internal.impl.types.P type = ((f0) it.next()).getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            if (i.c(type) != null) {
                List<f0> listH2 = dVar.h();
                Intrinsics.checkNotNullExpressionValue(listH2, "getValueParameters(...)");
                List<f0> list2 = listH2;
                ArrayList arrayList = new ArrayList(q.m(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    p174kotlin.reflect.jvm.internal.impl.types.P type2 = ((f0) it2.next()).getType();
                    Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                    arrayList.add(i.c(type2));
                }
                int size = dVar.h().size() - arrayList.size();
                boolean z10 = true;
                if (size == 0) {
                    List<f0> listH3 = dVar.h();
                    Intrinsics.checkNotNullExpressionValue(listH3, "getValueParameters(...)");
                    ArrayList<Pair> arrayListN0 = CollectionsKt.n0(arrayList, listH3);
                    if (arrayListN0.isEmpty()) {
                        return dVar;
                    }
                    for (Pair pair : arrayListN0) {
                        if (!Intrinsics.a((f) pair.f31174a, ((f0) pair.f31175b).getName())) {
                        }
                    }
                    return dVar;
                }
                List<f0> listH4 = dVar.h();
                Intrinsics.checkNotNullExpressionValue(listH4, "getValueParameters(...)");
                List<f0> list3 = listH4;
                ArrayList arrayList2 = new ArrayList(q.m(list3, 10));
                for (f0 f0Var : list3) {
                    f name = f0Var.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    int i10 = f0Var.i();
                    int i11 = i10 - size;
                    if (i11 >= 0 && (fVar = (f) arrayList.get(i11)) != null) {
                        name = fVar;
                    }
                    arrayList2.add(f0Var.U(dVar, name, i10));
                }
                AbstractC0555x.a aVarO0 = dVar.O0(TypeSubstitutor.f32732b);
                if (arrayList.isEmpty()) {
                    z10 = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((f) it3.next()) == null) {
                        }
                    }
                    z10 = false;
                }
                aVarO0.f846v = Boolean.valueOf(z10);
                aVarO0.f831g = arrayList2;
                aVarO0.f829e = dVar.G0();
                Intrinsics.checkNotNullExpressionValue(aVarO0, "setOriginal(...)");
                AbstractC0555x abstractC0555xL0 = super.L0(aVarO0);
                Intrinsics.c(abstractC0555xL0);
                return abstractC0555xL0;
            }
        }
        return dVar;
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean P() {
        return false;
    }

    @Override // Bd.AbstractC0555x, p394yd.InterfaceC3383v
    public final boolean isExternal() {
        return false;
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean isInline() {
        return false;
    }
}
