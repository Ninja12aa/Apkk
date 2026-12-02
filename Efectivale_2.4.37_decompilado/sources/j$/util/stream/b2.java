package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class b2 implements LongConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12554a;

    public /* synthetic */ b2(int i6) {
        this.f12554a = i6;
    }

    private final void accept$j$$util$stream$Node$OfLong$$ExternalSyntheticLambda0(long j6) {
    }

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfLong$$ExternalSyntheticLambda0(long j6) {
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j6) {
        int i6 = this.f12554a;
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        switch (this.f12554a) {
            case 0:
                return j$.com.android.tools.r8.a.h(this, longConsumer);
            default:
                return j$.com.android.tools.r8.a.h(this, longConsumer);
        }
    }
}
