package p174kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p093fe.i;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.A;
import p174kotlin.reflect.jvm.internal.impl.types.D;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.G;
import p174kotlin.reflect.jvm.internal.impl.types.J;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    @NotNull
    public static final F0 a(@NotNull ArrayList types) {
        Y y10;
        Intrinsics.checkNotNullParameter(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (F0) CollectionsKt.Y(types);
        }
        ArrayList arrayList = new ArrayList(q.m(types, 10));
        Iterator it = types.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (it.hasNext()) {
            F0 f10 = (F0) it.next();
            z10 = z10 || A.d(f10);
            if (f10 instanceof Y) {
                y10 = (Y) f10;
            } else {
                if (!(f10 instanceof G)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (D.a(f10)) {
                    return f10;
                }
                y10 = ((G) f10).f32697b;
                z11 = true;
            }
            arrayList.add(y10);
        }
        if (z10) {
            return i.c(ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, types.toString());
        }
        if (!z11) {
            return TypeIntersector.f32751a.b(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(q.m(types, 10));
        Iterator it2 = types.iterator();
        while (it2.hasNext()) {
            arrayList2.add(J.d((F0) it2.next()));
        }
        TypeIntersector typeIntersector = TypeIntersector.f32751a;
        return T.b(typeIntersector.b(arrayList), typeIntersector.b(arrayList2));
    }
}
