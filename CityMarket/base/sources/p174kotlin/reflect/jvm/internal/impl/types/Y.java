package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p125he.g;
import p125he.h;
import p174kotlin.collections.CollectionsKt___CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.renderer.m;
import p409zd.c;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Y extends F0 implements g, h {
    public Y() {
        super(null);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    @NotNull
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public abstract Y Q0(boolean z10);

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    @NotNull
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public abstract Y S0(@NotNull o0 o0Var);

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<c> it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] value = {"[", m.f32546d.x(it.next(), null), "] "};
            Intrinsics.checkNotNullParameter(sb2, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            for (int i10 = 0; i10 < 3; i10++) {
                sb2.append(value[i10]);
            }
        }
        sb2.append(M0());
        if (!K0().isEmpty()) {
            CollectionsKt___CollectionsKt.x(K0(), sb2, ", ", (124 & 4) != 0 ? "" : "<", (124 & 8) != 0 ? "" : ">", -1, "...", (124 & 64) != 0 ? null : null);
        }
        if (N0()) {
            sb2.append("?");
        }
        return sb2.toString();
    }
}
