package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.InputStream;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k implements ModelLoader {

    /* renamed from: a, reason: collision with root package name */
    private final Context f6470a;

    /* renamed from: b, reason: collision with root package name */
    private final ModelLoader f6471b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class a implements ModelLoaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final Context f6472a;

        a(Context context) {
            this.f6472a = context;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new k(this.f6472a, iVar.d(Integer.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class b implements ModelLoaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final Context f6473a;

        b(Context context) {
            this.f6473a = context;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new k(this.f6473a, iVar.d(Integer.class, InputStream.class));
        }
    }

    k(Context context, ModelLoader modelLoader) {
        this.f6470a = context.getApplicationContext();
        this.f6471b = modelLoader;
    }

    public static ModelLoaderFactory e(Context context) {
        return new a(context);
    }

    public static ModelLoaderFactory f(Context context) {
        return new b(context);
    }

    private ModelLoader.a g(Uri uri, int i6, int i7, com.bumptech.glide.load.e eVar) {
        try {
            int parseInt = Integer.parseInt(uri.getPathSegments().get(0));
            if (parseInt == 0) {
                if (Log.isLoggable("ResourceUriLoader", 5)) {
                    Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
                }
                return null;
            }
            return this.f6471b.b(Integer.valueOf(parseInt), i6, i7, eVar);
        } catch (NumberFormatException e6) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e6);
            }
            return null;
        }
    }

    private ModelLoader.a h(Uri uri, int i6, int i7, com.bumptech.glide.load.e eVar) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.f6470a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.f6470a.getPackageName());
        if (identifier == 0) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
                return null;
            }
            return null;
        }
        return this.f6471b.b(Integer.valueOf(identifier), i6, i7, eVar);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ModelLoader.a b(Uri uri, int i6, int i7, com.bumptech.glide.load.e eVar) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return g(uri, i6, i7, eVar);
        }
        if (pathSegments.size() == 2) {
            return h(uri, i6, i7, eVar);
        }
        if (Log.isLoggable("ResourceUriLoader", 5)) {
            Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
            return null;
        }
        return null;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        if ("android.resource".equals(uri.getScheme()) && this.f6470a.getPackageName().equals(uri.getAuthority())) {
            return true;
        }
        return false;
    }
}
