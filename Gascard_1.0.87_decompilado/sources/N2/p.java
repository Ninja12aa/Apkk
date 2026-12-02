package N2;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2237a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o4.i f2238b;

    public /* synthetic */ p(o4.i iVar, int i6) {
        this.f2237a = i6;
        this.f2238b = iVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f2237a) {
            case 0:
                return this.f2238b.a();
            case 1:
                return this.f2238b.a();
            default:
                return this.f2238b.a();
        }
    }
}
