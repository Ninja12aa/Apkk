package androidx.emoji2.text;

import U0.k;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.Spanned;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: EmojiCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f14844j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile d f14845k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ReentrantReadWriteLock f14846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final p080f0.b f14847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f14848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Handler f14849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final a f14850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final h f14851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final C0190d f14852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f14853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.emoji2.text.b f14854i;

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile androidx.emoji2.text.f f14855b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile androidx.emoji2.text.h f14856c;

        public a(d dVar) {
            super(dVar);
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f14857a;

        public b(d dVar) {
            this.f14857a = dVar;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final h f14858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14859b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final androidx.emoji2.text.b f14860c = new androidx.emoji2.text.b();

        public c(@NonNull h hVar) {
            D0.f.f(hVar, "metadataLoader cannot be null.");
            this.f14858a = hVar;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiCompat.java */
    public static class C0190d implements j {
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface e {
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class f {
        public void a() {
        }

        public void b() {
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f14861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14862b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public g(@NonNull f fVar, int i10) {
            this(Arrays.asList(fVar), i10, null);
            D0.f.f(fVar, "initCallback cannot be null");
        }

        public g(@NonNull Collection<f> collection, int i10) {
            this(collection, i10, null);
        }

        public g(@NonNull Collection<f> collection, int i10, Throwable th) {
            D0.f.f(collection, "initCallbacks cannot be null");
            this.f14861a = new ArrayList(collection);
            this.f14862b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f14861a;
            int size = arrayList.size();
            int i10 = 0;
            if (this.f14862b != 1) {
                while (i10 < size) {
                    ((f) arrayList.get(i10)).a();
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((f) arrayList.get(i10)).b();
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface h {
        void a(@NonNull i iVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class i {
        public abstract void a(Throwable th);

        public abstract void b(@NonNull androidx.emoji2.text.h hVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface j {
    }

    private d(@NonNull c cVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f14846a = reentrantReadWriteLock;
        this.f14848c = 3;
        cVar.getClass();
        this.f14851f = cVar.f14858a;
        int i10 = cVar.f14859b;
        this.f14853h = i10;
        this.f14854i = cVar.f14860c;
        this.f14849d = new Handler(Looper.getMainLooper());
        this.f14847b = new p080f0.b();
        this.f14852g = new C0190d();
        a aVar = new a(this);
        this.f14850e = aVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i10 == 0) {
            try {
                this.f14848c = 0;
            } catch (Throwable th) {
                this.f14846a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            d dVar = aVar.f14857a;
            try {
                dVar.f14851f.a(new androidx.emoji2.text.c(aVar));
            } catch (Throwable th2) {
                dVar.e(th2);
            }
        }
    }

    @NonNull
    public static d a() {
        d dVar;
        synchronized (f14844j) {
            dVar = f14845k;
            D0.f.g("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", dVar != null);
        }
        return dVar;
    }

    @NonNull
    public static void c(@NonNull EmojiCompatInitializer.a aVar) {
        if (f14845k == null) {
            synchronized (f14844j) {
                try {
                    if (f14845k == null) {
                        f14845k = new d(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final int b() {
        this.f14846a.readLock().lock();
        try {
            return this.f14848c;
        } finally {
            this.f14846a.readLock().unlock();
        }
    }

    public final void d() {
        D0.f.g("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.f14853h == 1);
        if (b() == 1) {
            return;
        }
        this.f14846a.writeLock().lock();
        try {
            if (this.f14848c == 0) {
                this.f14846a.writeLock().unlock();
                return;
            }
            this.f14848c = 0;
            this.f14846a.writeLock().unlock();
            a aVar = this.f14850e;
            d dVar = aVar.f14857a;
            try {
                dVar.f14851f.a(new androidx.emoji2.text.c(aVar));
            } catch (Throwable th) {
                dVar.e(th);
            }
        } catch (Throwable th2) {
            this.f14846a.writeLock().unlock();
            throw th2;
        }
    }

    public final void e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f14846a.writeLock().lock();
        try {
            this.f14848c = 2;
            arrayList.addAll(this.f14847b);
            this.f14847b.clear();
            this.f14846a.writeLock().unlock();
            this.f14849d.post(new g(arrayList, this.f14848c, th));
        } catch (Throwable th2) {
            this.f14846a.writeLock().unlock();
            throw th2;
        }
    }

    public final CharSequence f(CharSequence charSequence, int i10, int i11) {
        U0.f[] fVarArr;
        D0.f.g("Not initialized yet", b() == 1);
        if (i10 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        D0.f.a("start should be <= than end", i10 <= i11);
        k kVar = null;
        if (charSequence == null) {
            return null;
        }
        D0.f.a("start should be < than charSequence length", i10 <= charSequence.length());
        D0.f.a("end should be < than charSequence length", i11 <= charSequence.length());
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        androidx.emoji2.text.f fVar = this.f14850e.f14855b;
        fVar.getClass();
        boolean z10 = charSequence instanceof U0.h;
        if (z10) {
            ((U0.h) charSequence).a();
        }
        if (z10) {
            kVar = new k((Spannable) charSequence);
        } else {
            try {
                if (charSequence instanceof Spannable) {
                    kVar = new k((Spannable) charSequence);
                } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i10 - 1, i11 + 1, U0.f.class) <= i11) {
                    kVar = new k(charSequence);
                }
            } finally {
                if (z10) {
                    ((U0.h) charSequence).b();
                }
            }
        }
        if (kVar != null && (fVarArr = (U0.f[]) kVar.f8263b.getSpans(i10, i11, U0.f.class)) != null && fVarArr.length > 0) {
            for (U0.f fVar2 : fVarArr) {
                int spanStart = kVar.f8263b.getSpanStart(fVar2);
                int spanEnd = kVar.f8263b.getSpanEnd(fVar2);
                if (spanStart != i11) {
                    kVar.removeSpan(fVar2);
                }
                i10 = Math.min(spanStart, i10);
                i11 = Math.max(spanEnd, i11);
            }
        }
        int i12 = i10;
        int i13 = i11;
        if (i12 != i13 && i12 < charSequence.length()) {
            k kVar2 = (k) fVar.c(charSequence, i12, i13, Integer.MAX_VALUE, false, new androidx.emoji2.text.f.a(kVar, fVar.f14865a));
            if (kVar2 != null) {
                return kVar2.f8263b;
            }
            if (!z10) {
                return charSequence;
            }
        } else if (!z10) {
            return charSequence;
        }
        return charSequence;
    }

    public final void g(@NonNull f fVar) {
        D0.f.f(fVar, "initCallback cannot be null");
        this.f14846a.writeLock().lock();
        try {
            if (this.f14848c == 1 || this.f14848c == 2) {
                this.f14849d.post(new g(fVar, this.f14848c));
            } else {
                this.f14847b.add(fVar);
            }
        } finally {
            this.f14846a.writeLock().unlock();
        }
    }
}
