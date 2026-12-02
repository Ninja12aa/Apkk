package com.microsoft.maui.glide;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.request.target.CustomViewTarget;
import com.bumptech.glide.request.transition.Transition;
import com.microsoft.maui.ImageLoaderCallback;

/* loaded from: classes2.dex */
public class MauiCustomViewTarget extends CustomViewTarget {
    private final ImageLoaderCallback callback;
    private boolean completed;

    public void clear() {
    }

    public MauiCustomViewTarget(ImageView imageView, ImageLoaderCallback imageLoaderCallback) {
        super(imageView);
        this.completed = false;
        this.callback = imageLoaderCallback;
    }

    @Override // com.bumptech.glide.request.target.CustomViewTarget
    protected void onResourceCleared(Drawable drawable) {
        ((ImageView) this.view).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.CustomViewTarget, com.bumptech.glide.request.target.Target
    public void onLoadFailed(final Drawable drawable) {
        if (this.completed) {
            return;
        }
        this.completed = true;
        post(new Runnable() { // from class: com.microsoft.maui.glide.MauiCustomViewTarget$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MauiCustomViewTarget.this.lambda$onLoadFailed$0(drawable);
            }
        });
    }

    public /* synthetic */ void lambda$onLoadFailed$0(Drawable drawable) {
        this.callback.onComplete(Boolean.FALSE, drawable, new MauiCustomViewTarget$$ExternalSyntheticLambda2(this));
    }

    @Override // com.bumptech.glide.request.target.CustomViewTarget, com.bumptech.glide.request.target.Target
    public void onResourceReady(final Drawable drawable, Transition transition) {
        if (this.completed) {
            return;
        }
        this.completed = true;
        post(new Runnable() { // from class: com.microsoft.maui.glide.MauiCustomViewTarget$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MauiCustomViewTarget.this.lambda$onResourceReady$1(drawable);
            }
        });
    }

    public /* synthetic */ void lambda$onResourceReady$1(Drawable drawable) {
        ((ImageView) this.view).setImageDrawable(drawable);
        this.callback.onComplete(Boolean.TRUE, drawable, new MauiCustomViewTarget$$ExternalSyntheticLambda2(this));
    }

    private void post(Runnable runnable) {
        ((ImageView) this.view).post(runnable);
    }
}
