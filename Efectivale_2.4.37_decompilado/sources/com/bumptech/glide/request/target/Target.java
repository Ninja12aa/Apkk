package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.transition.Transition;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
