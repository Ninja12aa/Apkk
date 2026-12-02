package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class Y3 implements D2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11083a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11084b;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f11083a) {
            case 0:
                ((C1295o3) this.f11084b).accept(obj);
                return;
            default:
                ((Consumer) this.f11084b).accept(obj);
                return;
        }
    }
}
