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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d implements ModelLoader {

    /* renamed from: a, reason: collision with root package name */
    private final Context f14345a;

    /* renamed from: b, reason: collision with root package name */
    private final ModelLoader f14346b;

    /* renamed from: c, reason: collision with root package name */
    private final ModelLoader f14347c;

    /* renamed from: d, reason: collision with root package name */
    private final Class f14348d;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static abstract class a implements ModelLoaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final Context f14349a;

        /* renamed from: b, reason: collision with root package name */
        private final Class f14350b;

        a(Context context, Class cls) {
            this.f14349a = context;
            this.f14350b = cls;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public final ModelLoader d(i iVar) {
            return new d(this.f14349a, iVar.d(File.class, this.f14350b), iVar.d(Uri.class, this.f14350b), this.f14350b);
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class b extends a {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class c extends a {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: q0.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0164d implements DataFetcher {

        /* renamed from: n, reason: collision with root package name */
        private static final String[] f14351n = {"_data"};

        /* renamed from: b, reason: collision with root package name */
        private final Context f14352b;

        /* renamed from: e, reason: collision with root package name */
        private final ModelLoader f14353e;

        /* renamed from: f, reason: collision with root package name */
        private final ModelLoader f14354f;

        /* renamed from: g, reason: collision with root package name */
        private final Uri f14355g;

        /* renamed from: h, reason: collision with root package name */
        private final int f14356h;

        /* renamed from: i, reason: collision with root package name */
        private final int f14357i;

        /* renamed from: j, reason: collision with root package name */
        private final com.bumptech.glide.load.e f14358j;

        /* renamed from: k, reason: collision with root package name */
        private final Class f14359k;

        /* renamed from: l, reason: collision with root package name */
        private volatile boolean f14360l;

        /* renamed from: m, reason: collision with root package name */
        private volatile DataFetcher f14361m;

        C0164d(Context context, ModelLoader modelLoader, ModelLoader modelLoader2, Uri uri, int i6, int i7, com.bumptech.glide.load.e eVar, Class cls) {
            this.f14352b = context.getApplicationContext();
            this.f14353e = modelLoader;
            this.f14354f = modelLoader2;
            this.f14355g = uri;
            this.f14356h = i6;
            this.f14357i = i7;
            this.f14358j = eVar;
            this.f14359k = cls;
        }

        private ModelLoader.a c() {
            Uri uri;
            if (Environment.isExternalStorageLegacy()) {
                return this.f14353e.b(h(this.f14355g), this.f14356h, this.f14357i, this.f14358j);
            }
            if (com.bumptech.glide.load.data.mediastore.b.a(this.f14355g)) {
                return this.f14354f.b(this.f14355g, this.f14356h, this.f14357i, this.f14358j);
            }
            if (g()) {
                uri = MediaStore.setRequireOriginal(this.f14355g);
            } else {
                uri = this.f14355g;
            }
            return this.f14354f.b(uri, this.f14356h, this.f14357i, this.f14358j);
        }

        private DataFetcher f() {
            ModelLoader.a c7 = c();
            if (c7 != null) {
                return c7.f6407c;
            }
            return null;
        }

        private boolean g() {
            if (this.f14352b.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                return true;
            }
            return false;
        }

        private File h(Uri uri) {
            try {
                Cursor query = this.f14352b.getContentResolver().query(uri, f14351n, null, null, null);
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
            return this.f14359k;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
            DataFetcher dataFetcher = this.f14361m;
            if (dataFetcher != null) {
                dataFetcher.b();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
            this.f14360l = true;
            DataFetcher dataFetcher = this.f14361m;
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
                    dataCallback.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f14355g));
                    return;
                }
                this.f14361m = f6;
                if (this.f14360l) {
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
        this.f14345a = context.getApplicationContext();
        this.f14346b = modelLoader;
        this.f14347c = modelLoader2;
        this.f14348d = cls;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ModelLoader.a b(Uri uri, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return new ModelLoader.a(new z0.b(uri), new C0164d(this.f14345a, this.f14346b, this.f14347c, uri, i6, i7, eVar, this.f14348d));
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
