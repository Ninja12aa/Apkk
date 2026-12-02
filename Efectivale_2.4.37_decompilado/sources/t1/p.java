package t1;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class p extends q {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Intent f14688b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ LifecycleFragment f14689e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Intent intent, LifecycleFragment lifecycleFragment, int i6) {
        this.f14688b = intent;
        this.f14689e = lifecycleFragment;
    }

    @Override // t1.q
    public final void a() {
        Intent intent = this.f14688b;
        if (intent != null) {
            this.f14689e.startActivityForResult(intent, 2);
        }
    }
}
