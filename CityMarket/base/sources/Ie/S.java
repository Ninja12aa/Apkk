package Ie;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NullableSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LIe/S;", "", "T", "LEe/b;", "serializer", "<init>", "(LEe/b;)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class S<T> implements Ee.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ee.b<T> f3275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c0 f3276b;

    public S(@NotNull Ee.b<T> serializer) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f3275a = serializer;
        this.f3276b = new c0(serializer.a());
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return this.f3276b;
    }

    @Override // Ee.a
    @Nullable
    public final T b(@NotNull He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (decoder.v()) {
            return (T) decoder.p(this.f3275a);
        }
        return null;
    }

    @Override // Ee.h
    public final void d(@NotNull He.f encoder, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (t10 == null) {
            encoder.d();
        } else {
            encoder.getClass();
            encoder.k(this.f3275a, t10);
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && S.class == obj.getClass() && Intrinsics.a(this.f3275a, ((S) obj).f3275a);
    }

    public final int hashCode() {
        return this.f3275a.hashCode();
    }
}
