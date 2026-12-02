package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class J3 implements C2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10977a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10978b;

    @Override // j$.util.stream.C2, j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        switch (this.f10977a) {
            case 0:
                ((LongConsumer) this.f10978b).accept(j);
                return;
            default:
                ((C1280l3) this.f10978b).accept(j);
                return;
        }
    }
}
