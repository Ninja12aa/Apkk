package androidx.emoji2.text;

import B0.k;
import B0.l;
import F.E;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import androidx.annotation.NonNull;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p183l7.i;

/* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends d.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f14881d = new a();

    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    public static class a {
    }

    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    public static class b implements d.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Context f14882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final B0.e f14883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final a f14884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        public final Object f14885d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Handler f14886e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ThreadPoolExecutor f14887f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ThreadPoolExecutor f14888g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public d.i f14889h;

        public b(@NonNull Context context, @NonNull B0.e eVar, @NonNull a aVar) {
            D0.f.f(context, "Context cannot be null");
            D0.f.f(eVar, "FontRequest cannot be null");
            this.f14882a = context.getApplicationContext();
            this.f14883b = eVar;
            this.f14884c = aVar;
        }

        @Override // androidx.emoji2.text.d.h
        public final void a(@NonNull d.i iVar) {
            synchronized (this.f14885d) {
                this.f14889h = iVar;
            }
            synchronized (this.f14885d) {
                try {
                    if (this.f14889h == null) {
                        return;
                    }
                    if (this.f14887f == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new U0.a("emojiCompat"));
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        this.f14888g = threadPoolExecutor;
                        this.f14887f = threadPoolExecutor;
                    }
                    this.f14887f.execute(new E(this, 6));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b() {
            synchronized (this.f14885d) {
                try {
                    this.f14889h = null;
                    Handler handler = this.f14886e;
                    if (handler != null) {
                        handler.removeCallbacks(null);
                    }
                    this.f14886e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f14888g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f14887f = null;
                    this.f14888g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final l c() {
            try {
                a aVar = this.f14884c;
                Context context = this.f14882a;
                B0.e eVar = this.f14883b;
                aVar.getClass();
                k kVarA = B0.d.a(context, eVar);
                int i10 = kVarA.f342a;
                if (i10 != 0) {
                    throw new RuntimeException(i.h("fetchFonts failed (", i10, ")"));
                }
                l[] lVarArr = kVarA.f343b;
                if (lVarArr == null || lVarArr.length == 0) {
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                return lVarArr[0];
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }
    }

    public g(@NonNull Context context, @NonNull B0.e eVar) {
        super(new b(context, eVar, f14881d));
    }

    public g(@NonNull Context context, @NonNull B0.e eVar, @NonNull a aVar) {
        super(new b(context, eVar, aVar));
    }
}
