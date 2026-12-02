package j$.util.stream;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class H3 implements B2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10955a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10956b;

    @Override // j$.util.stream.B2, j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        switch (this.f10955a) {
            case 0:
                ((IntConsumer) this.f10956b).accept(i6);
                return;
            default:
                ((C1270j3) this.f10956b).accept(i6);
                return;
        }
    }
}
