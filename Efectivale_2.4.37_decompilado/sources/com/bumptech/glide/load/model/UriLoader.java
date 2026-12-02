package com.bumptech.glide.load.model;

import android.content.ContentResolver;
import android.net.Uri;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class UriLoader implements ModelLoader {

    /* renamed from: b, reason: collision with root package name */
    private static final Set f6408b = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* renamed from: a, reason: collision with root package name */
    private final LocalUriFetcherFactory f6409a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface LocalUriFetcherFactory<Data> {
        DataFetcher a(Uri uri);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements ModelLoaderFactory, LocalUriFetcherFactory {

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f6410a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f6411b;

        public a(ContentResolver contentResolver, boolean z6) {
            this.f6410a = contentResolver;
            this.f6411b = z6;
        }

        @Override // com.bumptech.glide.load.model.UriLoader.LocalUriFetcherFactory
        public DataFetcher a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f6410a, uri, this.f6411b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new UriLoader(this);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b implements ModelLoaderFactory, LocalUriFetcherFactory {

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f6412a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f6413b;

        public b(ContentResolver contentResolver, boolean z6) {
            this.f6412a = contentResolver;
            this.f6413b = z6;
        }

        @Override // com.bumptech.glide.load.model.UriLoader.LocalUriFetcherFactory
        public DataFetcher a(Uri uri) {
            return new com.bumptech.glide.load.data.g(this.f6412a, uri, this.f6413b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new UriLoader(this);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c implements ModelLoaderFactory, LocalUriFetcherFactory {

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f6414a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f6415b;

        public c(ContentResolver contentResolver, boolean z6) {
            this.f6414a = contentResolver;
            this.f6415b = z6;
        }

        @Override // com.bumptech.glide.load.model.UriLoader.LocalUriFetcherFactory
        public DataFetcher a(Uri uri) {
            return new com.bumptech.glide.load.data.k(this.f6414a, uri, this.f6415b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new UriLoader(this);
        }
    }

    public UriLoader(LocalUriFetcherFactory localUriFetcherFactory) {
        this.f6409a = localUriFetcherFactory;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ModelLoader.a b(Uri uri, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return new ModelLoader.a(new z0.b(uri), this.f6409a.a(uri));
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return f6408b.contains(uri.getScheme());
    }
}
