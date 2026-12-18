package t1;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class p extends q {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Intent f14686b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ LifecycleFragment f14687e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Intent intent, LifecycleFragment lifecycleFragment, int i6) {
        this.f14686b = intent;
        this.f14687e = lifecycleFragment;
    }

    @Override // t1.q
    public final void a() {
        Intent intent = this.f14686b;
        if (intent != null) {
            this.f14687e.startActivityForResult(intent, 2);
        }
    }
}
