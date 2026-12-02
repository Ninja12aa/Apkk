package com.microsoft.maui.glide;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.microsoft.maui.ImageLoaderCallback;

/* loaded from: classes2.dex */
public class MauiCustomTarget extends CustomTarget {
    private final ImageLoaderCallback callback;
    private boolean completed = false;
    private final Context context;

    @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
    public void onLoadCleared(Drawable drawable) {
    }

    public MauiCustomTarget(Context context, ImageLoaderCallback imageLoaderCallback) {
        this.context = context;
        this.callback = imageLoaderCallback;
    }

    @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
    public void onLoadFailed(final Drawable drawable) {
        if (this.completed) {
            return;
        }
        this.completed = true;
        post(new Runnable() { // from class: com.microsoft.maui.glide.MauiCustomTarget$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MauiCustomTarget.this.lambda$onLoadFailed$0(drawable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLoadFailed$0(Drawable drawable) {
        this.callback.onComplete(Boolean.FALSE, drawable, null);
    }

    @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
    public void onResourceReady(final Drawable drawable, Transition transition) {
        if (this.completed) {
            return;
        }
        this.completed = true;
        post(new Runnable() { // from class: com.microsoft.maui.glide.MauiCustomTarget$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MauiCustomTarget.this.lambda$onResourceReady$1(drawable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResourceReady$1(Drawable drawable) {
        this.callback.onComplete(Boolean.TRUE, drawable, new Runnable() { // from class: com.microsoft.maui.glide.MauiCustomTarget$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                MauiCustomTarget.this.clear();
            }
        });
    }

    private void post(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clear() {
        post(new Runnable() { // from class: com.microsoft.maui.glide.MauiCustomTarget$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                MauiCustomTarget.this.lambda$clear$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clear$2() {
        Glide.with(this.context).clear(this);
    }
}
