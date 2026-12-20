package p174kotlin.reflect.jvm.internal.impl.types.checker;

import Ud.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p125he.e;
import p141ie.d;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.r;
import p174kotlin.reflect.jvm.internal.impl.types.A;
import p174kotlin.reflect.jvm.internal.impl.types.AbstractC3057o;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.G;
import p174kotlin.reflect.jvm.internal.impl.types.O;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;

/* JADX INFO: compiled from: KotlinTypePreparator.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends AbstractC3057o {

    /* JADX INFO: compiled from: KotlinTypePreparator.kt */
    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f32755a = new a();

        private a() {
        }
    }

    /* JADX INFO: compiled from: KotlinTypePreparator.kt */
    public /* synthetic */ class b extends C2986p implements Function1<e, F0> {
        public b(Object obj) {
            super(1, obj, f.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final F0 invoke(e eVar) {
            e p10 = eVar;
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((f) this.receiver).a(p10);
        }
    }

    public static Y c(Y y10) {
        P type;
        p0 p0VarM0 = y10.M0();
        O oD = null;
        f0P0 = null;
        F0 f0P0 = null;
        if (p0VarM0 instanceof c) {
            c cVar = (c) p0VarM0;
            w0 w0Var = cVar.f8402a;
            if (w0Var.a() != Variance.IN_VARIANCE) {
                w0Var = null;
            }
            if (w0Var != null && (type = w0Var.getType()) != null) {
                f0P0 = type.P0();
            }
            F0 f10 = f0P0;
            if (cVar.f8403b == null) {
                Collection<P> collectionN = cVar.n();
                ArrayList arrayList = new ArrayList(q.m(collectionN, 10));
                Iterator<T> it = collectionN.iterator();
                while (it.hasNext()) {
                    arrayList.add(((P) it.next()).P0());
                }
                cVar.f8403b = new n(cVar.f8402a, arrayList, null, 4, null);
            }
            CaptureStatus captureStatus = CaptureStatus.FOR_SUBTYPING;
            n nVar = cVar.f8403b;
            Intrinsics.c(nVar);
            return new i(captureStatus, nVar, f10, y10.L0(), y10.N0(), false, 32, null);
        }
        if (p0VarM0 instanceof r) {
            ((r) p0VarM0).getClass();
            q.m(null, 10);
            throw null;
        }
        if (!(p0VarM0 instanceof O) || !y10.N0()) {
            return y10;
        }
        O o10 = (O) p0VarM0;
        LinkedHashSet<P> linkedHashSet = o10.f32708b;
        ArrayList arrayList2 = new ArrayList(q.m(linkedHashSet, 10));
        Iterator<T> it2 = linkedHashSet.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            arrayList2.add(d.j((P) it2.next()));
            z10 = true;
        }
        if (z10) {
            P p10 = o10.f32707a;
            oD = new O(arrayList2).d(p10 != null ? d.j(p10) : null);
        }
        if (oD != null) {
            o10 = oD;
        }
        return o10.b();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3057o
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final F0 a(@NotNull e type) {
        F0 f0B;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!(type instanceof P)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        F0 origin = ((P) type).P0();
        if (origin instanceof Y) {
            f0B = c((Y) origin);
        } else {
            if (!(origin instanceof G)) {
                throw new NoWhenBranchMatchedException();
            }
            G g10 = (G) origin;
            Y y10 = g10.f32697b;
            Y yC = c(y10);
            Y y11 = g10.f32698c;
            Y yC2 = c(y11);
            f0B = (yC == y10 && yC2 == y11) ? origin : T.b(yC, yC2);
        }
        b transform = new b(this);
        Intrinsics.checkNotNullParameter(f0B, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(transform, "transform");
        P pB = A.b(origin);
        return A.g(f0B, pB != null ? (P) transform.invoke(pB) : null);
    }
}
