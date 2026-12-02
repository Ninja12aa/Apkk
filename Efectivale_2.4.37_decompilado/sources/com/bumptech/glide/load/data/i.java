package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.bumptech.glide.load.data.DataFetcher;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class i implements DataFetcher {

    /* renamed from: b, reason: collision with root package name */
    protected final boolean f6033b;

    /* renamed from: e, reason: collision with root package name */
    private final Uri f6034e;

    /* renamed from: f, reason: collision with root package name */
    private final ContentResolver f6035f;

    /* renamed from: g, reason: collision with root package name */
    private Object f6036g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(ContentResolver contentResolver, Uri uri, boolean z6) {
        this.f6035f = contentResolver;
        this.f6034e = uri;
        this.f6033b = z6;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        Object obj = this.f6036g;
        if (obj != null) {
            try {
                c(obj);
            } catch (IOException unused) {
            }
        }
    }

    protected abstract void c(Object obj);

    @Override // com.bumptech.glide.load.data.DataFetcher
    public com.bumptech.glide.load.a d() {
        return com.bumptech.glide.load.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public final void e(com.bumptech.glide.e eVar, DataFetcher.DataCallback dataCallback) {
        try {
            Object f6 = f(this.f6034e, this.f6035f);
            this.f6036g = f6;
            dataCallback.f(f6);
        } catch (FileNotFoundException e6) {
            dataCallback.c(e6);
        }
    }

    protected abstract Object f(Uri uri, ContentResolver contentResolver);

    /* JADX INFO: Access modifiers changed from: protected */
    public AssetFileDescriptor g(Uri uri) {
        if (this.f6033b && com.bumptech.glide.load.data.mediastore.b.d(uri) && com.bumptech.glide.load.data.mediastore.b.c()) {
            return com.bumptech.glide.load.data.mediastore.b.h(uri, this.f6035f);
        }
        return this.f6035f.openAssetFileDescriptor(uri, "r");
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }
}
