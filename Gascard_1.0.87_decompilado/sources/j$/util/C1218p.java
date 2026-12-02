package j$.util;

import j$.util.stream.D2;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.p, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1218p implements LongConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10898a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10899b;

    @Override // java.util.function.LongConsumer
    public final void accept(long j) {
        switch (this.f10898a) {
            case 0:
                ((Consumer) this.f10899b).accept(Long.valueOf(j));
                return;
            default:
                ((D2) this.f10899b).accept(j);
                return;
        }
    }
}
