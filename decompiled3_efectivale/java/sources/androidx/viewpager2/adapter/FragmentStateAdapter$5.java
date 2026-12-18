package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class FragmentStateAdapter$5 implements LifecycleEventObserver {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Handler f4836b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Runnable f4837e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
        if (aVar == e.a.ON_DESTROY) {
            this.f4836b.removeCallbacks(this.f4837e);
            lifecycleOwner.getLifecycle().c(this);
        }
    }
}
