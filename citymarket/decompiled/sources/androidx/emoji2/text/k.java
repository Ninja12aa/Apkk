package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.provider.g;
import androidx.emoji2.text.f;
import androidx.emoji2.text.k;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public class k extends f.c {

    /* renamed from: j, reason: collision with root package name */
    private static final a f3413j = new a();

    public static class a {
        public Typeface a(Context context, g.b bVar) {
            return androidx.core.provider.g.a(context, null, new g.b[]{bVar});
        }

        public g.a b(Context context, androidx.core.provider.e eVar) {
            return androidx.core.provider.g.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements f.g {

        /* renamed from: a, reason: collision with root package name */
        private final Context f3414a;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.core.provider.e f3415b;

        /* renamed from: c, reason: collision with root package name */
        private final a f3416c;

        /* renamed from: d, reason: collision with root package name */
        private final Object f3417d = new Object();

        /* renamed from: e, reason: collision with root package name */
        private Handler f3418e;

        /* renamed from: f, reason: collision with root package name */
        private Executor f3419f;

        /* renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f3420g;

        /* renamed from: h, reason: collision with root package name */
        f.h f3421h;

        /* renamed from: i, reason: collision with root package name */
        private ContentObserver f3422i;

        /* renamed from: j, reason: collision with root package name */
        private Runnable f3423j;

        b(Context context, androidx.core.provider.e eVar, a aVar) {
            androidx.core.util.h.h(context, "Context cannot be null");
            androidx.core.util.h.h(eVar, "FontRequest cannot be null");
            this.f3414a = context.getApplicationContext();
            this.f3415b = eVar;
            this.f3416c = aVar;
        }

        private void b() {
            synchronized (this.f3417d) {
                try {
                    this.f3421h = null;
                    ContentObserver contentObserver = this.f3422i;
                    if (contentObserver != null) {
                        this.f3416c.c(this.f3414a, contentObserver);
                        this.f3422i = null;
                    }
                    Handler handler = this.f3418e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f3423j);
                    }
                    this.f3418e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f3420g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f3419f = null;
                    this.f3420g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private g.b e() {
            try {
                g.a b10 = this.f3416c.b(this.f3414a, this.f3415b);
                if (b10.c() == 0) {
                    g.b[] b11 = b10.b();
                    if (b11 == null || b11.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return b11[0];
                }
                throw new RuntimeException("fetchFonts failed (" + b10.c() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @Override // androidx.emoji2.text.f.g
        public void a(f.h hVar) {
            androidx.core.util.h.h(hVar, "LoaderCallback cannot be null");
            synchronized (this.f3417d) {
                this.f3421h = hVar;
            }
            d();
        }

        void c() {
            synchronized (this.f3417d) {
                try {
                    if (this.f3421h == null) {
                        return;
                    }
                    try {
                        g.b e10 = e();
                        int b10 = e10.b();
                        if (b10 == 2) {
                            synchronized (this.f3417d) {
                            }
                        }
                        if (b10 != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + b10 + ")");
                        }
                        try {
                            androidx.core.os.s.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface a10 = this.f3416c.a(this.f3414a, e10);
                            ByteBuffer f10 = androidx.core.graphics.o.f(this.f3414a, null, e10.d());
                            if (f10 == null || a10 == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            n b11 = n.b(a10, f10);
                            androidx.core.os.s.b();
                            synchronized (this.f3417d) {
                                try {
                                    f.h hVar = this.f3421h;
                                    if (hVar != null) {
                                        hVar.b(b11);
                                    }
                                } finally {
                                }
                            }
                            b();
                        } catch (Throwable th) {
                            androidx.core.os.s.b();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (this.f3417d) {
                            try {
                                f.h hVar2 = this.f3421h;
                                if (hVar2 != null) {
                                    hVar2.a(th2);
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
            synchronized (this.f3417d) {
                try {
                    if (this.f3421h == null) {
                        return;
                    }
                    if (this.f3419f == null) {
                        ThreadPoolExecutor b10 = c.b("emojiCompat");
                        this.f3420g = b10;
                        this.f3419f = b10;
                    }
                    this.f3419f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            k.b.this.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f3417d) {
                this.f3419f = executor;
            }
        }
    }

    public k(Context context, androidx.core.provider.e eVar) {
        super(new b(context, eVar, f3413j));
    }

    public k c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
