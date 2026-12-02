package j$.util.stream;

import java.util.function.LongPredicate;

/* loaded from: classes2.dex */
public final class F0 extends H0 implements C2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I0 f10937c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LongPredicate f10938d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(I0 i02, LongPredicate longPredicate) {
        super(i02);
        this.f10937c = i02;
        this.f10938d = longPredicate;
    }

    @Override // j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        if (this.f10950a) {
            return;
        }
        boolean test = this.f10938d.test(j);
        I0 i02 = this.f10937c;
        if (test == i02.f10959a) {
            this.f10950a = true;
            this.f10951b = i02.f10960b;
        }
    }
}
