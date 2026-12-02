package j$.util.stream;

import j$.util.InterfaceC1352v;
import j$.util.Spliterators;
import java.util.Objects;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.stream.g3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1255g3 extends AbstractC1285m3 implements InterfaceC1352v {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1260h3 f11185g;

    @Override // j$.util.stream.AbstractC1285m3
    public final void a(int i6, Object obj, Object obj2) {
        ((DoubleConsumer) obj2).accept(((double[]) obj)[i6]);
    }

    @Override // j$.util.stream.AbstractC1285m3
    public final j$.util.E b(Object obj, int i6, int i7) {
        double[] dArr = (double[]) obj;
        int i8 = i7 + i6;
        Objects.requireNonNull(dArr);
        Spliterators.a(dArr.length, i6, i8);
        return new j$.util.L(dArr, i6, i8, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1255g3(C1260h3 c1260h3, int i6, int i7, int i8, int i9) {
        super(c1260h3, i6, i7, i8, i9);
        this.f11185g = c1260h3;
    }

    @Override // j$.util.stream.AbstractC1285m3
    public final j$.util.E c(int i6, int i7, int i8, int i9) {
        return new C1255g3(this.f11185g, i6, i7, i8, i9);
    }
}
