package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.provider.FontsContractCompat;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.h;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class h extends EmojiCompat.c {

    /* renamed from: j, reason: collision with root package name */
    private static final a f3273j = new a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {
        public Typeface a(Context context, FontsContractCompat.b bVar) {
            return FontsContractCompat.a(context, null, new FontsContractCompat.b[]{bVar});
        }

        public FontsContractCompat.a b(Context context, androidx.core.provider.e eVar) {
            return FontsContractCompat.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b implements EmojiCompat.MetadataRepoLoader {

        /* renamed from: a, reason: collision with root package name */
        private final Context f3274a;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.core.provider.e f3275b;

        /* renamed from: c, reason: collision with root package name */
        private final a f3276c;

        /* renamed from: d, reason: collision with root package name */
        private final Object f3277d = new Object();

        /* renamed from: e, reason: collision with root package name */
        private Handler f3278e;

        /* renamed from: f, reason: collision with root package name */
        private Executor f3279f;

        /* renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f3280g;

        /* renamed from: h, reason: collision with root package name */
        EmojiCompat.f f3281h;

        /* renamed from: i, reason: collision with root package name */
        private ContentObserver f3282i;

        /* renamed from: j, reason: collision with root package name */
        private Runnable f3283j;

        b(Context context, androidx.core.provider.e eVar, a aVar) {
            androidx.core.util.f.g(context, "Context cannot be null");
            androidx.core.util.f.g(eVar, "FontRequest cannot be null");
            this.f3274a = context.getApplicationContext();
            this.f3275b = eVar;
            this.f3276c = aVar;
        }

        private void b() {
            synchronized (this.f3277d) {
                try {
                    this.f3281h = null;
                    ContentObserver contentObserver = this.f3282i;
                    if (contentObserver != null) {
                        this.f3276c.c(this.f3274a, contentObserver);
                        this.f3282i = null;
                    }
                    Handler handler = this.f3278e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f3283j);
                    }
                    this.f3278e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f3280g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f3279f = null;
                    this.f3280g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private FontsContractCompat.b e() {
            try {
                FontsContractCompat.a b7 = this.f3276c.b(this.f3274a, this.f3275b);
                if (b7.c() == 0) {
                    FontsContractCompat.b[] b8 = b7.b();
                    if (b8 != null && b8.length != 0) {
                        return b8[0];
                    }
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                throw new RuntimeException("fetchFonts failed (" + b7.c() + ")");
            } catch (PackageManager.NameNotFoundException e6) {
                throw new RuntimeException("provider not found", e6);
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
        public void a(EmojiCompat.f fVar) {
            androidx.core.util.f.g(fVar, "LoaderCallback cannot be null");
            synchronized (this.f3277d) {
                this.f3281h = fVar;
            }
            d();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void c() {
            synchronized (this.f3277d) {
                try {
                    if (this.f3281h == null) {
                        return;
                    }
                    try {
                        FontsContractCompat.b e6 = e();
                        int b7 = e6.b();
                        if (b7 == 2) {
                            synchronized (this.f3277d) {
                            }
                        }
                        if (b7 == 0) {
                            try {
                                androidx.core.os.k.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Typeface a7 = this.f3276c.a(this.f3274a, e6);
                                ByteBuffer f6 = androidx.core.graphics.o.f(this.f3274a, null, e6.d());
                                if (f6 != null && a7 != null) {
                                    j b8 = j.b(a7, f6);
                                    androidx.core.os.k.b();
                                    synchronized (this.f3277d) {
                                        try {
                                            EmojiCompat.f fVar = this.f3281h;
                                            if (fVar != null) {
                                                fVar.b(b8);
                                            }
                                        } finally {
                                        }
                                    }
                                    b();
                                    return;
                                }
                                throw new RuntimeException("Unable to open file.");
                            } catch (Throwable th) {
                                androidx.core.os.k.b();
                                throw th;
                            }
                        }
                        throw new RuntimeException("fetchFonts result is not OK. (" + b7 + ")");
                    } catch (Throwable th2) {
                        synchronized (this.f3277d) {
                            try {
                                EmojiCompat.f fVar2 = this.f3281h;
                                if (fVar2 != null) {
                                    fVar2.a(th2);
                                }
                                b();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        void d() {
            synchronized (this.f3277d) {
                try {
                    if (this.f3281h == null) {
                        return;
                    }
                    if (this.f3279f == null) {
                        ThreadPoolExecutor b7 = androidx.emoji2.text.b.b("emojiCompat");
                        this.f3280g = b7;
                        this.f3279f = b7;
                    }
                    this.f3279f.execute(new Runnable() { // from class: androidx.emoji2.text.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            h.b.this.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f3277d) {
                this.f3279f = executor;
            }
        }
    }

    public h(Context context, androidx.core.provider.e eVar) {
        super(new b(context, eVar, f3273j));
    }

    public h c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
