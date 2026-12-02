package j$.util;

import j$.util.stream.k5;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class o0 implements LongConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12515a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f12516b;

    public /* synthetic */ o0(Consumer consumer, int i6) {
        this.f12515a = i6;
        this.f12516b = consumer;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j6) {
        switch (this.f12515a) {
            case 0:
                this.f12516b.n(Long.valueOf(j6));
                return;
            default:
                ((k5) this.f12516b).accept(j6);
                return;
        }
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        switch (this.f12515a) {
            case 0:
                return j$.com.android.tools.r8.a.h(this, longConsumer);
            default:
                return j$.com.android.tools.r8.a.h(this, longConsumer);
        }
    }
}
