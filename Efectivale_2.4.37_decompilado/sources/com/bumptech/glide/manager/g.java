package com.bumptech.glide.manager;

import a1.k;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.manager.RequestManagerRetriever;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    final Map f6679a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final RequestManagerRetriever.RequestManagerFactory f6680b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private final class b implements RequestManagerTreeNode {

        /* renamed from: a, reason: collision with root package name */
        private final FragmentManager f6683a;

        b(FragmentManager fragmentManager) {
            this.f6683a = fragmentManager;
        }

        private void b(FragmentManager fragmentManager, Set set) {
            List w02 = fragmentManager.w0();
            int size = w02.size();
            for (int i6 = 0; i6 < size; i6++) {
                Fragment fragment = (Fragment) w02.get(i6);
                b(fragment.getChildFragmentManager(), set);
                com.bumptech.glide.j a7 = g.this.a(fragment.getLifecycle());
                if (a7 != null) {
                    set.add(a7);
                }
            }
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        public Set a() {
            HashSet hashSet = new HashSet();
            b(this.f6683a, hashSet);
            return hashSet;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(RequestManagerRetriever.RequestManagerFactory requestManagerFactory) {
        this.f6680b = requestManagerFactory;
    }

    com.bumptech.glide.j a(androidx.lifecycle.e eVar) {
        k.a();
        return (com.bumptech.glide.j) this.f6679a.get(eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bumptech.glide.j b(Context context, Glide glide, androidx.lifecycle.e eVar, FragmentManager fragmentManager, boolean z6) {
        k.a();
        com.bumptech.glide.j a7 = a(eVar);
        if (a7 == null) {
            LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(eVar);
            com.bumptech.glide.j a8 = this.f6680b.a(glide, lifecycleLifecycle, new b(fragmentManager), context);
            this.f6679a.put(eVar, a8);
            lifecycleLifecycle.e(new a(eVar));
            if (z6) {
                a8.b();
            }
            return a8;
        }
        return a7;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements LifecycleListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.e f6681b;

        a(androidx.lifecycle.e eVar) {
            this.f6681b = eVar;
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public void onDestroy() {
            g.this.f6679a.remove(this.f6681b);
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public void b() {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public void f() {
        }
    }
}
