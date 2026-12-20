package Ie;

import kotlin.UByte;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.ByteCompanionObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValueClasses.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LIe/l0;", "LEe/b;", "LZc/v;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l0 implements Ee.b<UByte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l0 f3325a = new l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final A f3326b;

    static {
        Intrinsics.checkNotNullParameter(ByteCompanionObject.f31248a, "<this>");
        f3326b = C.a(C0668k.f3322a, "kotlin.UByte");
    }

    private l0() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f3326b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return UByte.a(decoder.w(f3326b).y());
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        byte b10 = ((UByte) obj).f10364a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.A(f3326b).i(b10);
    }
}
