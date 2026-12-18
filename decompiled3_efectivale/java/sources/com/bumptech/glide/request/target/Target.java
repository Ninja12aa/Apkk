package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.transition.Transition;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface Target<R> extends LifecycleListener {
    void a(SizeReadyCallback sizeReadyCallback);

    void c(Object obj, Transition transition);

    void d(Request request);

    void e(Drawable drawable);

    void g(Drawable drawable);

    Request h();

    void i(Drawable drawable);

    void j(SizeReadyCallback sizeReadyCallback);
}
