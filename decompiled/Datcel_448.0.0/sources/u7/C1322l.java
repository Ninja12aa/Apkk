package u7;

import android.webkit.ValueCallback;
import x7.C1498g;

/* renamed from: u7.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1322l implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16682a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I7.l f16683b;

    public /* synthetic */ C1322l(I7.l lVar, int i9) {
        this.f16682a = i9;
        this.f16683b = lVar;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        switch (this.f16682a) {
            case 0:
                C1335y c1335y = (C1335y) this.f16683b;
                kotlin.jvm.internal.v.b(1, c1335y);
                c1335y.invoke(new C1498g((Boolean) obj));
                break;
            default:
                C1335y c1335y2 = (C1335y) this.f16683b;
                kotlin.jvm.internal.v.b(1, c1335y2);
                c1335y2.invoke(new C1498g((String) obj));
                break;
        }
    }
}
