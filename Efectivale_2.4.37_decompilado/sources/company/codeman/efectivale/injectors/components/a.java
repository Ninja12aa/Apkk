package company.codeman.efectivale.injectors.components;

import android.app.Application;
import android.content.Context;
import company.codeman.efectivale.EfectivaleApplication;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final EfectivaleApplication f11162a;

    public a(EfectivaleApplication efectivaleApplication) {
        this.f11162a = efectivaleApplication;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Application a() {
        return this.f11162a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context b() {
        return this.f11162a.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5.f c(Context context) {
        return new b5.f(context);
    }
}
