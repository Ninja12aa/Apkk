package j$.util.stream;

import java.util.function.DoublePredicate;

/* loaded from: classes2.dex */
public final class G0 extends H0 implements A2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I0 f10944c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DoublePredicate f10945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(I0 i02, DoublePredicate doublePredicate) {
        super(i02);
        this.f10944c = i02;
        this.f10945d = doublePredicate;
    }

    @Override // j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        if (this.f10950a) {
            return;
        }
        boolean test = this.f10945d.test(d6);
        I0 i02 = this.f10944c;
        if (test == i02.f10959a) {
            this.f10950a = true;
            this.f10951b = i02.f10960b;
        }
    }
}
