package j$.util.stream;

import j$.util.Spliterators;
import java.util.Objects;
import java.util.function.IntConsumer;

/* renamed from: j$.util.stream.i3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1265i3 extends AbstractC1285m3 implements j$.util.y {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1270j3 f11197g;

    @Override // j$.util.stream.AbstractC1285m3
    public final void a(int i6, Object obj, Object obj2) {
        ((IntConsumer) obj2).accept(((int[]) obj)[i6]);
    }

    @Override // j$.util.stream.AbstractC1285m3
    public final j$.util.E b(Object obj, int i6, int i7) {
        int[] iArr = (int[]) obj;
        int i8 = i7 + i6;
        Objects.requireNonNull(iArr);
        Spliterators.a(iArr.length, i6, i8);
        return new j$.util.Q(iArr, i6, i8, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1265i3(C1270j3 c1270j3, int i6, int i7, int i8, int i9) {
        super(c1270j3, i6, i7, i8, i9);
        this.f11197g = c1270j3;
    }

    @Override // j$.util.stream.AbstractC1285m3
    public final j$.util.E c(int i6, int i7, int i8, int i9) {
        return new C1265i3(this.f11197g, i6, i7, i8, i9);
    }
}
