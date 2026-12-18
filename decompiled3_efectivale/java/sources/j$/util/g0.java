package j$.util;

import j$.util.stream.k5;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class g0 implements DoubleConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12475a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f12476b;

    public /* synthetic */ g0(Consumer consumer, int i6) {
        this.f12475a = i6;
        this.f12476b = consumer;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        switch (this.f12475a) {
            case 0:
                this.f12476b.n(Double.valueOf(d6));
                return;
            default:
                ((k5) this.f12476b).accept(d6);
                return;
        }
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        switch (this.f12475a) {
            case 0:
                return j$.com.android.tools.r8.a.f(this, doubleConsumer);
            default:
                return j$.com.android.tools.r8.a.f(this, doubleConsumer);
        }
    }
}
