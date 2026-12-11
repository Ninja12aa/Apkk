package e;

import B.AbstractC0020i;
import android.app.Activity;
import android.content.Context;

/* loaded from: classes.dex */
public final /* synthetic */ class t implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8502S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8503T;

    public /* synthetic */ t(int i5, Object obj) {
        this.f8502S = i5;
        this.f8503T = obj;
    }

    @Override // R4.a
    public final Object invoke() {
        switch (this.f8502S) {
            case 0:
                return new u((w) this.f8503T);
            default:
                C.l lVar = (C.l) this.f8503T;
                Context context = (Activity) lVar.f431U;
                if (context == null) {
                    context = (Context) lVar.f430T;
                }
                return AbstractC0020i.i(context.getPackageName(), ".flutter.share_provider");
        }
    }
}
