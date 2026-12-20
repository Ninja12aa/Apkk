package Ee;

import Ie.AbstractC0659b;
import Ie.C0660c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;

/* JADX INFO: compiled from: PolymorphicSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    @NotNull
    public static final <T> a<T> a(@NotNull AbstractC0659b<T> abstractC0659b, @NotNull He.c decoder, @Nullable String str) {
        Intrinsics.checkNotNullParameter(abstractC0659b, "<this>");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        a<T> aVarE = abstractC0659b.e(decoder, str);
        if (aVarE != null) {
            return aVarE;
        }
        C0660c.a(str, abstractC0659b.g());
        throw null;
    }

    @NotNull
    public static final <T> h<T> b(@NotNull AbstractC0659b<T> abstractC0659b, @NotNull He.f encoder, @NotNull T value) {
        Intrinsics.checkNotNullParameter(abstractC0659b, "<this>");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        h<T> hVarF = abstractC0659b.f(encoder, value);
        if (hVarF != null) {
            return hVarF;
        }
        p174kotlin.reflect.c subClass = J.f31221a.b(value.getClass());
        p174kotlin.reflect.c<T> baseClass = abstractC0659b.g();
        Intrinsics.checkNotNullParameter(subClass, "subClass");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        String strQ = subClass.q();
        if (strQ == null) {
            strQ = String.valueOf(subClass);
        }
        C0660c.a(strQ, baseClass);
        throw null;
    }
}
