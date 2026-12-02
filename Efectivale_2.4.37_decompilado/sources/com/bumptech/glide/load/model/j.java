package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class j implements ModelLoader {

    /* renamed from: a, reason: collision with root package name */
    private final ModelLoader f6465a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources f6466b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements ModelLoaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final Resources f6467a;

        public a(Resources resources) {
            this.f6467a = resources;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new j(this.f6467a, iVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b implements ModelLoaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final Resources f6468a;

        public b(Resources resources) {
            this.f6468a = resources;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new j(this.f6468a, iVar.d(Uri.class, InputStream.class));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c implements ModelLoaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final Resources f6469a;

        public c(Resources resources) {
            this.f6469a = resources;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new j(this.f6469a, n.c());
        }
    }

    public j(Resources resources, ModelLoader modelLoader) {
        this.f6466b = resources;
        this.f6465a = modelLoader;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f6466b.getResourcePackageName(num.intValue()) + '/' + num);
        } catch (Resources.NotFoundException e6) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num, e6);
                return null;
            }
            return null;
        }
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ModelLoader.a b(Integer num, int i6, int i7, com.bumptech.glide.load.e eVar) {
        Uri d6 = d(num);
        if (d6 == null) {
            return null;
        }
        return this.f6465a.b(d6, i6, i7, eVar);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean a(Integer num) {
        return true;
    }
}
