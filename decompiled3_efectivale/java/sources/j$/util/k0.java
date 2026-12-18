package j$.util;

import j$.util.stream.k5;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements IntConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12492a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f12493b;

    public /* synthetic */ k0(Consumer consumer, int i6) {
        this.f12492a = i6;
        this.f12493b = consumer;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        switch (this.f12492a) {
            case 0:
                this.f12493b.n(Integer.valueOf(i6));
                return;
            default:
                ((k5) this.f12493b).accept(i6);
                return;
        }
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        switch (this.f12492a) {
            case 0:
                return j$.com.android.tools.r8.a.g(this, intConsumer);
            default:
                return j$.com.android.tools.r8.a.g(this, intConsumer);
        }
    }
}
