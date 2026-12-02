package t1;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class o extends q {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Intent f14685b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f14686e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ int f14687f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Intent intent, Activity activity, int i6) {
        this.f14685b = intent;
        this.f14686e = activity;
        this.f14687f = i6;
    }

    @Override // t1.q
    public final void a() {
        Intent intent = this.f14685b;
        if (intent != null) {
            this.f14686e.startActivityForResult(intent, this.f14687f);
        }
    }
}
