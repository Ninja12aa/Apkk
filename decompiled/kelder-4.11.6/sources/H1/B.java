package H1;

import com.facebook.appevents.cloudbridge.AppEventsCAPIManager;
import com.facebook.appevents.codeless.ViewIndexer;

/* loaded from: classes.dex */
public final /* synthetic */ class B implements A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1828a;

    public /* synthetic */ B(int i5) {
        this.f1828a = i5;
    }

    private final void b(I i5) {
    }

    @Override // H1.A
    public final void a(I i5) {
        switch (this.f1828a) {
            case 0:
                break;
            case 1:
                AppEventsCAPIManager.enable$lambda$0(i5);
                break;
            default:
                ViewIndexer.Companion.buildAppIndexingRequest$lambda$0(i5);
                break;
        }
    }
}
