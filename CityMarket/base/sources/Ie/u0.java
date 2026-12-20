package Ie;

import kotlin.UShort;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: compiled from: ValueClasses.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LIe/u0;", "LEe/b;", "LZc/C;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u0 implements Ee.b<UShort> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final u0 f3353a = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final A f3354b;

    static {
        Intrinsics.checkNotNullParameter(ShortCompanionObject.f31223a, "<this>");
        f3354b = C.a(g0.f3309a, "kotlin.UShort");
    }

    private u0() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f3354b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return UShort.a(decoder.w(f3354b).A());
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        short s10 = ((UShort) obj).f10329a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.A(f3354b).h(s10);
    }
}
