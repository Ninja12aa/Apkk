package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p409zd.g;

/* JADX INFO: compiled from: flexibleTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class J {
    public static final boolean a(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        return p10.P0() instanceof G;
    }

    @NotNull
    public static final Y b(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        F0 f0P0 = p10.P0();
        if (f0P0 instanceof G) {
            return ((G) f0P0).f32697b;
        }
        if (f0P0 instanceof Y) {
            return (Y) f0P0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    @NotNull
    public static final o0 c(@NotNull o0 o0Var, @NotNull g newAnnotations) {
        o0 o0VarA;
        Intrinsics.checkNotNullParameter(o0Var, "<this>");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        if (r.a(o0Var) == newAnnotations) {
            return o0Var;
        }
        Intrinsics.checkNotNullParameter(o0Var, "<this>");
        C3059q attribute = (C3059q) r.f32831b.a(o0Var, r.f32830a[0]);
        if (attribute != null) {
            Intrinsics.checkNotNullParameter(attribute, "attribute");
            if (o0Var.isEmpty()) {
                o0VarA = o0Var;
            } else {
                Iterable iterable = o0Var.f31111a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (!Intrinsics.a((m0) obj, attribute)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == o0Var.f31111a.b()) {
                    o0VarA = o0Var;
                } else {
                    o0.f32825b.getClass();
                    o0VarA = o0.a.a(arrayList);
                }
            }
            if (o0VarA != null) {
                o0Var = o0VarA;
            }
        }
        return (newAnnotations.iterator().hasNext() || !newAnnotations.isEmpty()) ? o0Var.e(new C3059q(newAnnotations)) : o0Var;
    }

    @NotNull
    public static final Y d(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        F0 f0P0 = p10.P0();
        if (f0P0 instanceof G) {
            return ((G) f0P0).f32698c;
        }
        if (f0P0 instanceof Y) {
            return (Y) f0P0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
