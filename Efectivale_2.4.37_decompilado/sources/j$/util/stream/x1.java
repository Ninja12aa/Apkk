package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class x1 implements DoubleConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12876a;

    public /* synthetic */ x1(int i6) {
        this.f12876a = i6;
    }

    private final void accept$j$$util$stream$Node$OfDouble$$ExternalSyntheticLambda0(double d6) {
    }

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfDouble$$ExternalSyntheticLambda0(double d6) {
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        int i6 = this.f12876a;
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        switch (this.f12876a) {
            case 0:
                return j$.com.android.tools.r8.a.f(this, doubleConsumer);
            default:
                return j$.com.android.tools.r8.a.f(this, doubleConsumer);
        }
    }
}
