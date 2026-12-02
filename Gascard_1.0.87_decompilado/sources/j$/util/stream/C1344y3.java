package j$.util.stream;

import java.util.function.IntConsumer;

/* renamed from: j$.util.stream.y3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1344y3 extends A3 implements IntConsumer {

    /* renamed from: c, reason: collision with root package name */
    public final int[] f11337c;

    public C1344y3(int i6) {
        this.f11337c = new int[i6];
    }

    @Override // j$.util.stream.A3
    public final void a(Object obj, long j) {
        IntConsumer intConsumer = (IntConsumer) obj;
        for (int i6 = 0; i6 < j; i6++) {
            intConsumer.accept(this.f11337c[i6]);
        }
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        int[] iArr = this.f11337c;
        int i7 = this.f10905b;
        this.f10905b = i7 + 1;
        iArr[i7] = i6;
    }
}
