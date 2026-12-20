package p259q5;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3197i f35068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f35069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f35070c;

    public b1(c1 c1Var, C3197i c3197i, String str) {
        this.f35068a = c3197i;
        this.f35069b = str;
        Objects.requireNonNull(c1Var);
        this.f35070c = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c1 c1Var = this.f35070c;
        int i10 = c1Var.f35078b;
        C3197i c3197i = this.f35068a;
        if (i10 > 0) {
            Bundle bundle = c1Var.f35079c;
            c3197i.e(bundle != null ? bundle.getBundle(this.f35069b) : null);
        }
        if (c1Var.f35078b >= 2) {
            c3197i.h();
        }
        if (c1Var.f35078b >= 3) {
            c3197i.f();
        }
        if (c1Var.f35078b >= 4) {
            c3197i.i();
        }
        if (c1Var.f35078b >= 5) {
            c3197i.getClass();
        }
    }
}
