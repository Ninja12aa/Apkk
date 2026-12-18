package company.codeman.efectivale.injectors.components;

import android.app.Application;
import android.content.Context;
import company.codeman.efectivale.EfectivaleApplication;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final EfectivaleApplication f11163a;

    public a(EfectivaleApplication efectivaleApplication) {
        this.f11163a = efectivaleApplication;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Application a() {
        return this.f11163a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context b() {
        return this.f11163a.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5.h c(Context context) {
        return new b5.h(context);
    }
}
