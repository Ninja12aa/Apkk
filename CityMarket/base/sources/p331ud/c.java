package p331ud;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.g;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.AbstractC3099z;
import p174kotlin.reflect.jvm.internal.I0;
import p174kotlin.reflect.jvm.internal.calls.a;
import p174kotlin.reflect.jvm.internal.f1;

/* JADX INFO: compiled from: ReflectJvmMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    /* JADX WARN: Type inference failed for: r1v3, types: [Zc.l, java.lang.Object] */
    @Nullable
    public static final Field a(@NotNull j<?> jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        I0<?> i0C = f1.c(jVar);
        if (i0C != null) {
            return (Field) i0C.f31309k.getValue();
        }
        return null;
    }

    @Nullable
    public static final Method b(@NotNull g<?> gVar) {
        a<?> aVarT;
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        AbstractC3099z abstractC3099zA = f1.a(gVar);
        Member memberB = (abstractC3099zA == null || (aVarT = abstractC3099zA.t()) == null) ? null : aVarT.b();
        if (memberB instanceof Method) {
            return (Method) memberB;
        }
        return null;
    }
}
