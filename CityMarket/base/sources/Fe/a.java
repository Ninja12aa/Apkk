package Fe;

import Ee.b;
import Ie.S;
import Ie.h0;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: BuiltinSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    @NotNull
    public static final <T> b<T> a(@NotNull b<T> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return bVar.a().h() ? bVar : new S(bVar);
    }

    @NotNull
    public static final h0 b(@NotNull StringCompanionObject stringCompanionObject) {
        Intrinsics.checkNotNullParameter(stringCompanionObject, "<this>");
        return h0.f3313a;
    }
}
