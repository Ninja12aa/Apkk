package Ie;

import kotlin.UInt;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.IntCompanionObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValueClasses.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LIe/o0;", "LEe/b;", "LZc/x;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o0 implements Ee.b<UInt> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final o0 f3335a = new o0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final A f3336b;

    static {
        Intrinsics.checkNotNullParameter(IntCompanionObject.f31257a, "<this>");
        f3336b = C.a(F.f3254a, "kotlin.UInt");
    }

    private o0() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f3336b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return UInt.a(decoder.w(f3336b).o());
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        int i10 = ((UInt) obj).f10369a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.A(f3336b).x(i10);
    }
}
