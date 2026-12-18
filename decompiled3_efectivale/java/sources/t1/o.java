package t1;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class o extends q {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Intent f14683b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f14684e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ int f14685f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Intent intent, Activity activity, int i6) {
        this.f14683b = intent;
        this.f14684e = activity;
        this.f14685f = i6;
    }

    @Override // t1.q
    public final void a() {
        Intent intent = this.f14683b;
        if (intent != null) {
            this.f14684e.startActivityForResult(intent, this.f14685f);
        }
    }
}
