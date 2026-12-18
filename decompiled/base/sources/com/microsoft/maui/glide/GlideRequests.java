package com.microsoft.maui.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import java.io.File;
import java.net.URL;

/* loaded from: classes2.dex */
public class GlideRequests extends RequestManager {
    public GlideRequests(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, Context context) {
        super(glide, lifecycle, requestManagerTreeNode, context);
    }

    @Override // com.bumptech.glide.RequestManager
    public GlideRequest as(Class cls) {
        return new GlideRequest(this.glide, this, cls, this.context);
    }

    @Override // com.bumptech.glide.RequestManager
    public synchronized GlideRequests applyDefaultRequestOptions(RequestOptions requestOptions) {
        return (GlideRequests) super.applyDefaultRequestOptions(requestOptions);
    }

    @Override // com.bumptech.glide.RequestManager
    public synchronized GlideRequests setDefaultRequestOptions(RequestOptions requestOptions) {
        return (GlideRequests) super.setDefaultRequestOptions(requestOptions);
    }

    @Override // com.bumptech.glide.RequestManager
    public synchronized GlideRequests clearOnStop() {
        return (GlideRequests) super.clearOnStop();
    }

    @Override // com.bumptech.glide.RequestManager
    public GlideRequests addDefaultRequestListener(RequestListener requestListener) {
        return (GlideRequests) super.addDefaultRequestListener((RequestListener<Object>) requestListener);
    }

    @Override // com.bumptech.glide.RequestManager
    public GlideRequest asBitmap() {
        return (GlideRequest) super.asBitmap();
    }

    @Override // com.bumptech.glide.RequestManager
    public GlideRequest asGif() {
        return (GlideRequest) super.asGif();
    }

    @Override // com.bumptech.glide.RequestManager
    public GlideRequest asDrawable() {
        return (GlideRequest) super.asDrawable();
    }

    @Override // com.bumptech.glide.RequestManager
    /* renamed from: load */
    public GlideRequest mo150load(Bitmap bitmap) {
        return (GlideRequest) super.mo150load(bitmap);
    }

    @Override // com.bumptech.glide.RequestManager
    /* renamed from: load */
    public GlideRequest mo151load(Drawable drawable) {
        return (GlideRequest) super.mo151load(drawable);
    }

    @Override // com.bumptech.glide.RequestManager
    /* renamed from: load */
    public GlideRequest mo156load(String str) {
        return (GlideRequest) super.mo156load(str);
    }

    @Override // com.bumptech.glide.RequestManager
    /* renamed from: load */
    public GlideRequest mo152load(Uri uri) {
        return (GlideRequest) super.mo152load(uri);
    }

    @Override // com.bumptech.glide.RequestManager
    /* renamed from: load */
    public GlideRequest mo153load(File file) {
        return (GlideRequest) super.mo153load(file);
    }

    @Override // com.bumptech.glide.RequestManager
    /* renamed from: load */
    public GlideRequest mo154load(Integer num) {
        return (GlideRequest) super.mo154load(num);
    }

    @Override // com.bumptech.glide.RequestManager
    /* renamed from: load */
    public GlideRequest mo157load(URL url) {
        return (GlideRequest) super.mo157load(url);
    }

    @Override // com.bumptech.glide.RequestManager
    /* renamed from: load */
    public GlideRequest mo158load(byte[] bArr) {
        return (GlideRequest) super.mo158load(bArr);
    }

    @Override // com.bumptech.glide.RequestManager
    /* renamed from: load */
    public GlideRequest mo155load(Object obj) {
        return (GlideRequest) super.mo155load(obj);
    }

    @Override // com.bumptech.glide.RequestManager
    public GlideRequest downloadOnly() {
        return (GlideRequest) super.downloadOnly();
    }

    @Override // com.bumptech.glide.RequestManager
    public GlideRequest download(Object obj) {
        return (GlideRequest) super.download(obj);
    }

    @Override // com.bumptech.glide.RequestManager
    public GlideRequest asFile() {
        return (GlideRequest) super.asFile();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.RequestManager
    public void setRequestOptions(RequestOptions requestOptions) {
        if (requestOptions instanceof GlideOptions) {
            super.setRequestOptions(requestOptions);
        } else {
            super.setRequestOptions(new GlideOptions().apply((BaseRequestOptions) requestOptions));
        }
    }
}
