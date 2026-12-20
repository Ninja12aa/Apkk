package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LIe/h;", "LEe/b;", "", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0665h implements Ee.b<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0665h f3311a = new C0665h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a0 f3312b = new a0("kotlin.Boolean", Ge.e.a.f2478a);

    private C0665h() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f3312b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Boolean.valueOf(decoder.f());
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.j(zBooleanValue);
    }
}
