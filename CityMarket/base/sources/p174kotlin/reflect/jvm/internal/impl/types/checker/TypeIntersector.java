package p174kotlin.reflect.jvm.internal.impl.types.checker;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import p174kotlin.reflect.jvm.internal.impl.types.C3040c0;
import p174kotlin.reflect.jvm.internal.impl.types.C3064w;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.J;
import p174kotlin.reflect.jvm.internal.impl.types.O;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.i0;
import p174kotlin.reflect.jvm.internal.impl.types.m0;
import p174kotlin.reflect.jvm.internal.impl.types.o0;

/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeIntersector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final TypeIntersector f32751a = new TypeIntersector();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: IntersectionType.kt */
    public static final class ResultNullability {
        private static final /* synthetic */ a $ENTRIES;
        private static final /* synthetic */ ResultNullability[] $VALUES;
        public static final ResultNullability START = new START("START", 0);
        public static final ResultNullability ACCEPT_NULL = new ACCEPT_NULL("ACCEPT_NULL", 1);
        public static final ResultNullability UNKNOWN = new UNKNOWN(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
        public static final ResultNullability NOT_NULL = new NOT_NULL("NOT_NULL", 3);

        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class ACCEPT_NULL extends ResultNullability {
            public ACCEPT_NULL(String str, int i10) {
                super(str, i10, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public ResultNullability combine(@NotNull F0 nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class NOT_NULL extends ResultNullability {
            public NOT_NULL(String str, int i10) {
                super(str, i10, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public NOT_NULL combine(@NotNull F0 nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return this;
            }
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class START extends ResultNullability {
            public START(String str, int i10) {
                super(str, i10, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public ResultNullability combine(@NotNull F0 nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class UNKNOWN extends ResultNullability {
            public UNKNOWN(String str, int i10) {
                super(str, i10, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            @NotNull
            public ResultNullability combine(@NotNull F0 nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                ResultNullability resultNullability = getResultNullability(nextType);
                return resultNullability == ResultNullability.ACCEPT_NULL ? this : resultNullability;
            }
        }

        private static final /* synthetic */ ResultNullability[] $values() {
            return new ResultNullability[]{START, ACCEPT_NULL, UNKNOWN, NOT_NULL};
        }

        static {
            ResultNullability[] resultNullabilityArr$values = $values();
            $VALUES = resultNullabilityArr$values;
            $ENTRIES = b.a(resultNullabilityArr$values);
        }

        private ResultNullability(String str, int i10) {
            super(str, i10);
        }

        public /* synthetic */ ResultNullability(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        public static ResultNullability valueOf(String str) {
            return (ResultNullability) Enum.valueOf(ResultNullability.class, str);
        }

        public static ResultNullability[] values() {
            return (ResultNullability[]) $VALUES.clone();
        }

        @NotNull
        public abstract ResultNullability combine(@NotNull F0 f10);

        @NotNull
        public final ResultNullability getResultNullability(@NotNull F0 f10) {
            Intrinsics.checkNotNullParameter(f10, "<this>");
            if (f10.N0()) {
                return ACCEPT_NULL;
            }
            if ((f10 instanceof C3064w) && (((C3064w) f10).f32850b instanceof i0)) {
                return NOT_NULL;
            }
            if (f10 instanceof i0) {
                return UNKNOWN;
            }
            r.f32780a.getClass();
            return r.a(f10) ? NOT_NULL : UNKNOWN;
        }
    }

    private TypeIntersector() {
    }

    public static ArrayList a(AbstractCollection abstractCollection, Function2 function2) {
        ArrayList<Y> arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Y y10 = (Y) it.next();
            if (!arrayList.isEmpty()) {
                for (Y y11 : arrayList) {
                    if (y11 != y10) {
                        Intrinsics.c(y11);
                        Intrinsics.c(y10);
                        if (((Boolean) function2.invoke(y11, y10)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [kotlin.reflect.jvm.internal.impl.types.o0] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, ke.a, ke.e, kotlin.reflect.jvm.internal.impl.types.o0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final Y b(@NotNull ArrayList types) {
        Y yB;
        Intrinsics.checkNotNullParameter(types, "types");
        types.size();
        ArrayList<Y> arrayList = new ArrayList();
        Iterator it = types.iterator();
        while (it.hasNext()) {
            Y y10 = (Y) it.next();
            if (y10.M0() instanceof O) {
                Collection<P> collectionN = y10.M0().n();
                Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
                Collection<P> collection = collectionN;
                ArrayList arrayList2 = new ArrayList(q.m(collection, 10));
                for (P p10 : collection) {
                    Intrinsics.c(p10);
                    Y yD = J.d(p10);
                    if (y10.N0()) {
                        yD = yD.Q0(true);
                    }
                    arrayList2.add(yD);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(y10);
            }
        }
        ResultNullability resultNullabilityCombine = ResultNullability.START;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            resultNullabilityCombine = resultNullabilityCombine.combine((F0) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Y yQ0 : arrayList) {
            if (resultNullabilityCombine == ResultNullability.NOT_NULL) {
                if (yQ0 instanceof i) {
                    i iVar = (i) yQ0;
                    Intrinsics.checkNotNullParameter(iVar, "<this>");
                    yQ0 = new i(iVar.f32758b, iVar.f32759c, iVar.f32760d, iVar.f32761e, iVar.f32762f, true);
                }
                Intrinsics.checkNotNullParameter(yQ0, "<this>");
                Y yA = C3064w.a.a(C3064w.f32849d, yQ0, false);
                yQ0 = (yA == null && (yA = C3040c0.b(yQ0)) == null) ? yQ0.Q0(false) : yA;
            }
            linkedHashSet.add(yQ0);
        }
        ArrayList arrayList3 = new ArrayList(q.m(types, 10));
        Iterator it3 = types.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Y) it3.next()).L0());
        }
        Iterator it4 = arrayList3.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        ?? next = it4.next();
        while (it4.hasNext()) {
            o0 other = (o0) it4.next();
            next = (o0) next;
            next.getClass();
            Intrinsics.checkNotNullParameter(other, "other");
            if (!next.isEmpty() || !other.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                Collection<Integer> collectionValues = o0.f32825b.f31172a.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<Integer> it5 = collectionValues.iterator();
                while (it5.hasNext()) {
                    int iIntValue = it5.next().intValue();
                    m0 m0Var = (m0) next.f31111a.get(iIntValue);
                    m0 m0Var2 = (m0) other.f31111a.get(iIntValue);
                    p220ne.a.a(arrayList4, m0Var == null ? m0Var2 != null ? m0Var2.c(m0Var) : null : m0Var.c(m0Var2));
                }
                next = o0.a.a(arrayList4);
            }
        }
        o0 o0Var = (o0) next;
        if (linkedHashSet.size() == 1) {
            yB = (Y) CollectionsKt.Y(linkedHashSet);
        } else {
            new x(linkedHashSet);
            ArrayList arrayListA = a(linkedHashSet, new y(this));
            arrayListA.isEmpty();
            IntegerLiteralTypeConstructor.f32632f.getClass();
            Y yA2 = IntegerLiteralTypeConstructor.Companion.a(arrayListA);
            if (yA2 != null) {
                yB = yA2;
            } else {
                o.f32774b.getClass();
                ArrayList arrayListA2 = a(arrayListA, new z(o.a.f32776b));
                arrayListA2.isEmpty();
                yB = arrayListA2.size() < 2 ? (Y) CollectionsKt.Y(arrayListA2) : new O(linkedHashSet).b();
            }
        }
        return yB.S0(o0Var);
    }
}
