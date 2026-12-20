package p046ce;

import Qd.c;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.f;

/* JADX INFO: compiled from: NameResolverUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class K {
    @NotNull
    public static final b a(@NotNull c cVar, int i10) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        b.a aVar = b.f32384d;
        String strA = cVar.a(i10);
        boolean zB = cVar.b(i10);
        aVar.getClass();
        return b.a.a(strA, zB);
    }

    @NotNull
    public static final f b(@NotNull c cVar, int i10) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        f fVarF = f.f(cVar.getString(i10));
        Intrinsics.checkNotNullExpressionValue(fVarF, "guessByFirstCharacter(...)");
        return fVarF;
    }
}
