package Je;

import Ke.AbstractC0882a;
import Ke.I;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Ie.A f4086a = Ie.C.a(Fe.a.b(StringCompanionObject.f31225a), "kotlinx.serialization.json.JsonUnquotedLiteral");

    @NotNull
    public static final D a(@NotNull h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        D d10 = hVar instanceof D ? (D) hVar : null;
        if (d10 != null) {
            return d10;
        }
        throw new IllegalArgumentException("Element " + J.f31221a.b(hVar.getClass()) + " is not a JsonPrimitive");
    }

    public static final long b(@NotNull D d10) {
        Intrinsics.checkNotNullParameter(d10, "<this>");
        I i10 = new I(d10.getF4095c());
        long jH = i10.h();
        if (i10.e() == 10) {
            return jH;
        }
        int i11 = i10.f4462a;
        int i12 = i11 - 1;
        String str = i10.f4459e;
        AbstractC0882a.n(i10, android.support.v4.media.session.c.k("Expected input to contain a single valid number, but got '", (i11 == str.length() || i12 < 0) ? "EOF" : String.valueOf(str.charAt(i12)), "' after it"), i12, null, 4);
        throw null;
    }
}
