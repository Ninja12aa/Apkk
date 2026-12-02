package q0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.i;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d implements ModelLoader {

    /* renamed from: a, reason: collision with root package name */
    private final Context f14348a;

    /* renamed from: b, reason: collision with root package name */
    private final ModelLoader f14349b;

    /* renamed from: c, reason: collision with root package name */
    private final ModelLoader f14350c;

    /* renamed from: d, reason: collision with root package name */
    private final Class f14351d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static abstract class a implements ModelLoaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final Context f14352a;

        /* renamed from: b, reason: collision with root package name */
        private final Class f14353b;

        a(Context context, Class cls) {
            this.f14352a = context;
            this.f14353b = cls;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public final ModelLoader d(i iVar) {
            return new d(this.f14352a, iVar.d(File.class, this.f14353b), iVar.d(Uri.class, this.f14353b), this.f14353b);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends a {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c extends a {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: q0.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0164d implements DataFetcher {

        /* renamed from: n, reason: collision with root package name */
        private static final String[] f14354n = {"_data"};

        /* renamed from: b, reason: collision with root package name */
        private final Context f14355b;

        /* renamed from: e, reason: collision with root package name */
        private final ModelLoader f14356e;

        /* renamed from: f, reason: collision with root package name */
        private final ModelLoader f14357f;

        /* renamed from: g, reason: collision with root package name */
        private final Uri f14358g;

        /* renamed from: h, reason: collision with root package name */
        private final int f14359h;

        /* renamed from: i, reason: collision with root package name */
        private final int f14360i;

        /* renamed from: j, reason: collision with root package name */
        private final com.bumptech.glide.load.e f14361j;

        /* renamed from: k, reason: collision with root package name */
        private final Class f14362k;

        /* renamed from: l, reason: collision with root package name */
        private volatile boolean f14363l;

        /* renamed from: m, reason: collision with root package name */
        private volatile DataFetcher f14364m;

        C0164d(Context context, ModelLoader modelLoader, ModelLoader modelLoader2, Uri uri, int i6, int i7, com.bumptech.glide.load.e eVar, Class cls) {
            this.f14355b = context.getApplicationContext();
            this.f14356e = modelLoader;
            this.f14357f = modelLoader2;
            this.f14358g = uri;
            this.f14359h = i6;
            this.f14360i = i7;
            this.f14361j = eVar;
            this.f14362k = cls;
        }

        private ModelLoader.a c() {
            Uri uri;
            if (Environment.isExternalStorageLegacy()) {
                return this.f14356e.b(h(this.f14358g), this.f14359h, this.f14360i, this.f14361j);
            }
            if (com.bumptech.glide.load.data.mediastore.b.a(this.f14358g)) {
                return this.f14357f.b(this.f14358g, this.f14359h, this.f14360i, this.f14361j);
            }
            if (g()) {
                uri = MediaStore.setRequireOriginal(this.f14358g);
            } else {
                uri = this.f14358g;
            }
            return this.f14357f.b(uri, this.f14359h, this.f14360i, this.f14361j);
        }

        private DataFetcher f() {
            ModelLoader.a c7 = c();
            if (c7 != null) {
                return c7.f6407c;
            }
            return null;
        }

        private boolean g() {
            if (this.f14355b.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                return true;
            }
            return false;
        }

        private File h(Uri uri) {
            try {
                Cursor query = this.f14355b.getContentResolver().query(uri, f14354n, null, null, null);
                if (query != null && query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndexOrThrow("_data"));
                    if (!TextUtils.isEmpty(string)) {
                        File file = new File(string);
                        query.close();
                        return file;
                    }
                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } finally {
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class a() {
            return this.f14362k;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
            DataFetcher dataFetcher = this.f14364m;
            if (dataFetcher != null) {
                dataFetcher.b();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
            this.f14363l = true;
            DataFetcher dataFetcher = this.f14364m;
            if (dataFetcher != null) {
                dataFetcher.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public com.bumptech.glide.load.a d() {
            return com.bumptech.glide.load.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void e(com.bumptech.glide.e eVar, DataFetcher.DataCallback dataCallback) {
            try {
                DataFetcher f6 = f();
                if (f6 == null) {
                    dataCallback.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f14358g));
                    return;
                }
                this.f14364m = f6;
                if (this.f14363l) {
                    cancel();
                } else {
                    f6.e(eVar, dataCallback);
                }
            } catch (FileNotFoundException e6) {
                dataCallback.c(e6);
            }
        }
    }

    d(Context context, ModelLoader modelLoader, ModelLoader modelLoader2, Class cls) {
        this.f14348a = context.getApplicationContext();
        this.f14349b = modelLoader;
        this.f14350c = modelLoader2;
        this.f14351d = cls;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ModelLoader.a b(Uri uri, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return new ModelLoader.a(new z0.b(uri), new C0164d(this.f14348a, this.f14349b, this.f14350c, uri, i6, i7, eVar, this.f14351d));
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        if (Build.VERSION.SDK_INT >= 29 && com.bumptech.glide.load.data.mediastore.b.d(uri)) {
            return true;
        }
        return false;
    }
}
