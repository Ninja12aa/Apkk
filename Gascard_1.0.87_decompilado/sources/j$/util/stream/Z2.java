package j$.util.stream;

import java.util.List;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class Z2 implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11097a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11098b;

    public /* synthetic */ Z2(Object obj, int i6) {
        this.f11097a = i6;
        this.f11098b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f11097a) {
            case 0:
                ((D2) this.f11098b).accept((D2) obj);
                return;
            default:
                ((List) this.f11098b).add(obj);
                return;
        }
    }
}
