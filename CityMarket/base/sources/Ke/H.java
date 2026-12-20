package Ke;

import Ie.l0;
import Ie.o0;
import Ie.r0;
import Ie.u0;
import java.util.Set;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingJsonEncoder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Set<Ge.f> f4458a;

    static {
        Intrinsics.checkNotNullParameter(UInt.f10368b, "<this>");
        o0.f3335a.getClass();
        Intrinsics.checkNotNullParameter(ULong.f10373b, "<this>");
        r0.f3343a.getClass();
        Intrinsics.checkNotNullParameter(UByte.f10363b, "<this>");
        l0.f3325a.getClass();
        Intrinsics.checkNotNullParameter(UShort.f10328b, "<this>");
        u0.f3353a.getClass();
        Ge.f[] elements = {o0.f3336b, r0.f3344b, l0.f3326b, u0.f3354b};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f4458a = C2978n.I(elements);
    }

    public static final boolean a(@NotNull Ge.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return fVar.getF3248l() && f4458a.contains(fVar);
    }
}
