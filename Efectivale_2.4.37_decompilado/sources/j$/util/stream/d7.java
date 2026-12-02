package j$.util.stream;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class d7 extends f7 implements IntConsumer {

    /* renamed from: c, reason: collision with root package name */
    public final int[] f12604c;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    public d7(int i6) {
        this.f12604c = new int[i6];
    }

    @Override // j$.util.stream.f7
    public final void a(Object obj, long j6) {
        IntConsumer intConsumer = (IntConsumer) obj;
        for (int i6 = 0; i6 < j6; i6++) {
            intConsumer.accept(this.f12604c[i6]);
        }
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        int i7 = this.f12625b;
        this.f12625b = i7 + 1;
        this.f12604c[i7] = i6;
    }
}
