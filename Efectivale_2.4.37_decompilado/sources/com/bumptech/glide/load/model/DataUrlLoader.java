package com.bumptech.glide.load.model;

import android.util.Base64;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class DataUrlLoader implements ModelLoader {

    /* renamed from: a, reason: collision with root package name */
    private final DataDecoder f6382a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface DataDecoder<Data> {
        Class a();

        void b(Object obj);

        Object c(String str);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b implements ModelLoaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final DataDecoder f6386a = new a();

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements DataDecoder {
            a() {
            }

            @Override // com.bumptech.glide.load.model.DataUrlLoader.DataDecoder
            public Class a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.model.DataUrlLoader.DataDecoder
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.model.DataUrlLoader.DataDecoder
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream c(String str) {
                if (str.startsWith("data:image")) {
                    int indexOf = str.indexOf(44);
                    if (indexOf != -1) {
                        if (str.substring(0, indexOf).endsWith(";base64")) {
                            return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                        }
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                throw new IllegalArgumentException("Not a valid image data URL.");
            }
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new DataUrlLoader(this.f6386a);
        }
    }

    public DataUrlLoader(DataDecoder dataDecoder) {
        this.f6382a = dataDecoder;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public boolean a(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public ModelLoader.a b(Object obj, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return new ModelLoader.a(new z0.b(obj), new a(obj.toString(), this.f6382a));
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class a implements DataFetcher {

        /* renamed from: b, reason: collision with root package name */
        private final String f6383b;

        /* renamed from: e, reason: collision with root package name */
        private final DataDecoder f6384e;

        /* renamed from: f, reason: collision with root package name */
        private Object f6385f;

        a(String str, DataDecoder dataDecoder) {
            this.f6383b = str;
            this.f6384e = dataDecoder;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class a() {
            return this.f6384e.a();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
            try {
                this.f6384e.b(this.f6385f);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public com.bumptech.glide.load.a d() {
            return com.bumptech.glide.load.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void e(com.bumptech.glide.e eVar, DataFetcher.DataCallback dataCallback) {
            try {
                Object c7 = this.f6384e.c(this.f6383b);
                this.f6385f = c7;
                dataCallback.f(c7);
            } catch (IllegalArgumentException e6) {
                dataCallback.c(e6);
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
        }
    }
}
