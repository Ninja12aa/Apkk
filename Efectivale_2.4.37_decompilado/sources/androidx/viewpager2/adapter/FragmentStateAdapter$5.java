package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
