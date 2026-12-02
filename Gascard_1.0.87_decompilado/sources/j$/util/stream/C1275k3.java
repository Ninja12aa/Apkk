package j$.util.stream;

import j$.util.Spliterators;
import java.util.Objects;
import java.util.function.LongConsumer;

/* renamed from: j$.util.stream.k3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1275k3 extends AbstractC1285m3 implements j$.util.B {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1280l3 f11209g;

    @Override // j$.util.stream.AbstractC1285m3
    public final void a(int i6, Object obj, Object obj2) {
        ((LongConsumer) obj2).accept(((long[]) obj)[i6]);
    }

    @Override // j$.util.stream.AbstractC1285m3
    public final j$.util.E b(Object obj, int i6, int i7) {
        long[] jArr = (long[]) obj;
        int i8 = i7 + i6;
        Objects.requireNonNull(jArr);
        Spliterators.a(jArr.length, i6, i8);
        return new j$.util.T(jArr, i6, i8, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1275k3(C1280l3 c1280l3, int i6, int i7, int i8, int i9) {
        super(c1280l3, i6, i7, i8, i9);
        this.f11209g = c1280l3;
    }

    @Override // j$.util.stream.AbstractC1285m3
    public final j$.util.E c(int i6, int i7, int i8, int i9) {
        return new C1275k3(this.f11209g, i6, i7, i8, i9);
    }
}
