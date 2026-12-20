package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.i;
import androidx.lifecycle.m;
import androidx.lifecycle.o;

/* loaded from: classes.dex */
class FragmentStateAdapter$5 implements m {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Handler f4960a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f4961b;

    @Override // androidx.lifecycle.m
    public void c(o oVar, i.a aVar) {
        if (aVar == i.a.ON_DESTROY) {
            this.f4960a.removeCallbacks(this.f4961b);
            oVar.getLifecycle().c(this);
        }
    }
}
