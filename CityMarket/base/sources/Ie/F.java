package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LIe/F;", "LEe/b;", "", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class F implements Ee.b<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final F f3254a = new F();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a0 f3255b = new a0("kotlin.Int", Ge.e.f.f2483a);

    private F() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f3255b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Integer.valueOf(decoder.o());
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.x(iIntValue);
    }
}
