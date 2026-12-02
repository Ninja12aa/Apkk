package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import com.bumptech.glide.load.data.DataFetcher;
import java.io.IOException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b implements DataFetcher {

    /* renamed from: b, reason: collision with root package name */
    private final String f6016b;

    /* renamed from: e, reason: collision with root package name */
    private final AssetManager f6017e;

    /* renamed from: f, reason: collision with root package name */
    private Object f6018f;

    public b(AssetManager assetManager, String str) {
        this.f6017e = assetManager;
        this.f6016b = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        Object obj = this.f6018f;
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
    public void e(com.bumptech.glide.e eVar, DataFetcher.DataCallback dataCallback) {
        try {
            Object f6 = f(this.f6017e, this.f6016b);
            this.f6018f = f6;
            dataCallback.f(f6);
        } catch (IOException e6) {
            dataCallback.c(e6);
        }
    }

    protected abstract Object f(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }
}
