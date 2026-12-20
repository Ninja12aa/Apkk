package Ie;

import kotlin.ULong;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: ValueClasses.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LIe/r0;", "LEe/b;", "LZc/z;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r0 implements Ee.b<ULong> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final r0 f3343a = new r0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final A f3344b;

    static {
        Intrinsics.checkNotNullParameter(LongCompanionObject.f31258a, "<this>");
        f3344b = C.a(L.f3262a, "kotlin.ULong");
    }

    private r0() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f3344b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return ULong.a(decoder.w(f3344b).u());
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        long j10 = ((ULong) obj).f10374a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.A(f3344b).z(j10);
    }
}
