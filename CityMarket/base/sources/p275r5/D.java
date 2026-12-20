package p275r5;

import android.content.Intent;
import p259q5.InterfaceC3199j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f35475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3199j f35476b;

    public D(Intent intent, InterfaceC3199j interfaceC3199j, int i10) {
        this.f35475a = intent;
        this.f35476b = interfaceC3199j;
    }

    @Override // p275r5.E
    public final void a() {
        Intent intent = this.f35475a;
        if (intent != null) {
            this.f35476b.startActivityForResult(intent, 2);
        }
    }
}
