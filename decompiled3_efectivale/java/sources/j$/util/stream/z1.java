package j$.util.stream;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class z1 implements IntConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12896a;

    public /* synthetic */ z1(int i6) {
        this.f12896a = i6;
    }

    private final void accept$j$$util$stream$Node$OfInt$$ExternalSyntheticLambda0(int i6) {
    }

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfInt$$ExternalSyntheticLambda0(int i6) {
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        int i7 = this.f12896a;
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        switch (this.f12896a) {
            case 0:
                return j$.com.android.tools.r8.a.g(this, intConsumer);
            default:
                return j$.com.android.tools.r8.a.g(this, intConsumer);
        }
    }
}
