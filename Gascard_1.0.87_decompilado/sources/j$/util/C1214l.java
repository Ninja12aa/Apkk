package j$.util;

import j$.util.stream.D2;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* renamed from: j$.util.l, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1214l implements IntConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10894a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10895b;

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        switch (this.f10894a) {
            case 0:
                ((Consumer) this.f10895b).accept(Integer.valueOf(i6));
                return;
            default:
                ((D2) this.f10895b).accept(i6);
                return;
        }
    }
}
