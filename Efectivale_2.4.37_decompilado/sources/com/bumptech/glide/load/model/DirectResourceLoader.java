package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class DirectResourceLoader implements ModelLoader {

    /* renamed from: a, reason: collision with root package name */
    private final Context f6388a;

    /* renamed from: b, reason: collision with root package name */
    private final ResourceOpener f6389b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface ResourceOpener<DataT> {
        Class a();

        void b(Object obj);

        Object c(Resources.Theme theme, Resources resources, int i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements ModelLoaderFactory, ResourceOpener {

        /* renamed from: a, reason: collision with root package name */
        private final Context f6390a;

        a(Context context) {
            this.f6390a = context;
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.ResourceOpener
        public Class a() {
            return AssetFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new DirectResourceLoader(this.f6390a, this);
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.ResourceOpener
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(AssetFileDescriptor assetFileDescriptor) {
            assetFileDescriptor.close();
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.ResourceOpener
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor c(Resources.Theme theme, Resources resources, int i6) {
            return resources.openRawResourceFd(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c implements ModelLoaderFactory, ResourceOpener {

        /* renamed from: a, reason: collision with root package name */
        private final Context f6392a;

        c(Context context) {
            this.f6392a = context;
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.ResourceOpener
        public Class a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new DirectResourceLoader(this.f6392a, this);
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.ResourceOpener
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(InputStream inputStream) {
            inputStream.close();
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.ResourceOpener
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public InputStream c(Resources.Theme theme, Resources resources, int i6) {
            return resources.openRawResource(i6);
        }
    }

    DirectResourceLoader(Context context, ResourceOpener resourceOpener) {
        this.f6388a = context.getApplicationContext();
        this.f6389b = resourceOpener;
    }

    public static ModelLoaderFactory c(Context context) {
        return new a(context);
    }

    public static ModelLoaderFactory e(Context context) {
        return new b(context);
    }

    public static ModelLoaderFactory g(Context context) {
        return new c(context);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ModelLoader.a b(Integer num, int i6, int i7, com.bumptech.glide.load.e eVar) {
        Resources resources;
        Resources.Theme theme = (Resources.Theme) eVar.c(t0.g.f14650b);
        if (theme != null) {
            resources = theme.getResources();
        } else {
            resources = this.f6388a.getResources();
        }
        return new ModelLoader.a(new z0.b(num), new d(theme, resources, this.f6389b, num.intValue()));
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(Integer num) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d implements DataFetcher {

        /* renamed from: b, reason: collision with root package name */
        private final Resources.Theme f6393b;

        /* renamed from: e, reason: collision with root package name */
        private final Resources f6394e;

        /* renamed from: f, reason: collision with root package name */
        private final ResourceOpener f6395f;

        /* renamed from: g, reason: collision with root package name */
        private final int f6396g;

        /* renamed from: h, reason: collision with root package name */
        private Object f6397h;

        d(Resources.Theme theme, Resources resources, ResourceOpener resourceOpener, int i6) {
            this.f6393b = theme;
            this.f6394e = resources;
            this.f6395f = resourceOpener;
            this.f6396g = i6;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class a() {
            return this.f6395f.a();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
            Object obj = this.f6397h;
            if (obj != null) {
                try {
                    this.f6395f.b(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public com.bumptech.glide.load.a d() {
            return com.bumptech.glide.load.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void e(com.bumptech.glide.e eVar, DataFetcher.DataCallback dataCallback) {
            try {
                Object c7 = this.f6395f.c(this.f6393b, this.f6394e, this.f6396g);
                this.f6397h = c7;
                dataCallback.f(c7);
            } catch (Resources.NotFoundException e6) {
                dataCallback.c(e6);
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b implements ModelLoaderFactory, ResourceOpener {

        /* renamed from: a, reason: collision with root package name */
        private final Context f6391a;

        b(Context context) {
            this.f6391a = context;
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.ResourceOpener
        public Class a() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new DirectResourceLoader(this.f6391a, this);
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.ResourceOpener
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Drawable c(Resources.Theme theme, Resources resources, int i6) {
            return t0.d.a(this.f6391a, i6, theme);
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.ResourceOpener
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(Drawable drawable) {
        }
    }
}
