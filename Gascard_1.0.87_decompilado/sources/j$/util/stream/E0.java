package j$.util.stream;

import java.util.function.IntPredicate;

/* loaded from: classes2.dex */
public final class E0 extends H0 implements B2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I0 f10930c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IntPredicate f10931d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(I0 i02, IntPredicate intPredicate) {
        super(i02);
        this.f10930c = i02;
        this.f10931d = intPredicate;
    }

    @Override // j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        if (this.f10950a) {
            return;
        }
        boolean test = this.f10931d.test(i6);
        I0 i02 = this.f10930c;
        if (test == i02.f10959a) {
            this.f10950a = true;
            this.f10951b = i02.f10960b;
        }
    }
}
