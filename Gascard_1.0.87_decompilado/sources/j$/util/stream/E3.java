package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class E3 implements A2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10935a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10936b;

    @Override // j$.util.stream.A2, j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        switch (this.f10935a) {
            case 0:
                ((DoubleConsumer) this.f10936b).accept(d6);
                return;
            default:
                ((C1260h3) this.f10936b).accept(d6);
                return;
        }
    }
}
