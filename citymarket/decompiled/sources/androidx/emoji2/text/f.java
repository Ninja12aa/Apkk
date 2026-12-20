package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public class f {

    /* renamed from: n, reason: collision with root package name */
    private static final Object f3356n = new Object();

    /* renamed from: o, reason: collision with root package name */
    private static final Object f3357o = new Object();

    /* renamed from: p, reason: collision with root package name */
    private static volatile f f3358p;

    /* renamed from: b, reason: collision with root package name */
    private final Set f3360b;

    /* renamed from: e, reason: collision with root package name */
    private final b f3363e;

    /* renamed from: f, reason: collision with root package name */
    final g f3364f;

    /* renamed from: g, reason: collision with root package name */
    final boolean f3365g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f3366h;

    /* renamed from: i, reason: collision with root package name */
    final int[] f3367i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f3368j;

    /* renamed from: k, reason: collision with root package name */
    private final int f3369k;

    /* renamed from: l, reason: collision with root package name */
    private final int f3370l;

    /* renamed from: m, reason: collision with root package name */
    private final d f3371m;

    /* renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f3359a = new ReentrantReadWriteLock();

    /* renamed from: c, reason: collision with root package name */
    private volatile int f3361c = 3;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f3362d = new Handler(Looper.getMainLooper());

    private static final class a extends b {

        /* renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.i f3372b;

        /* renamed from: c, reason: collision with root package name */
        private volatile n f3373c;

        /* renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        class C0051a extends h {
            C0051a() {
            }

            @Override // androidx.emoji2.text.f.h
            public void a(Throwable th) {
                a.this.f3375a.m(th);
            }

            @Override // androidx.emoji2.text.f.h
            public void b(n nVar) {
                a.this.d(nVar);
            }
        }

        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.emoji2.text.f.b
        void a() {
            try {
                this.f3375a.f3364f.a(new C0051a());
            } catch (Throwable th) {
                this.f3375a.m(th);
            }
        }

        @Override // androidx.emoji2.text.f.b
        CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f3372b.h(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.f.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f3373c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f3375a.f3365g);
        }

        void d(n nVar) {
            if (nVar == null) {
                this.f3375a.m(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f3373c = nVar;
            n nVar2 = this.f3373c;
            i iVar = new i();
            d dVar = this.f3375a.f3371m;
            f fVar = this.f3375a;
            this.f3372b = new androidx.emoji2.text.i(nVar2, iVar, dVar, fVar.f3366h, fVar.f3367i);
            this.f3375a.n();
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final f f3375a;

        b(f fVar) {
            this.f3375a = fVar;
        }

        abstract void a();

        abstract CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10);

        abstract void c(EditorInfo editorInfo);
    }

    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final g f3376a;

        /* renamed from: b, reason: collision with root package name */
        boolean f3377b;

        /* renamed from: c, reason: collision with root package name */
        boolean f3378c;

        /* renamed from: d, reason: collision with root package name */
        int[] f3379d;

        /* renamed from: e, reason: collision with root package name */
        Set f3380e;

        /* renamed from: f, reason: collision with root package name */
        boolean f3381f;

        /* renamed from: g, reason: collision with root package name */
        int f3382g = -16711936;

        /* renamed from: h, reason: collision with root package name */
        int f3383h = 0;

        /* renamed from: i, reason: collision with root package name */
        d f3384i = new androidx.emoji2.text.e();

        protected c(g gVar) {
            androidx.core.util.h.h(gVar, "metadataLoader cannot be null.");
            this.f3376a = gVar;
        }

        protected final g a() {
            return this.f3376a;
        }

        public c b(int i10) {
            this.f3383h = i10;
            return this;
        }
    }

    public interface d {
        boolean a(CharSequence charSequence, int i10, int i11, int i12);
    }

    public static abstract class e {
        public void a(Throwable th) {
        }

        public void b() {
        }
    }

    /* renamed from: androidx.emoji2.text.f$f, reason: collision with other inner class name */
    private static class RunnableC0052f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final List f3385a;

        /* renamed from: b, reason: collision with root package name */
        private final Throwable f3386b;

        /* renamed from: c, reason: collision with root package name */
        private final int f3387c;

        RunnableC0052f(e eVar, int i10) {
            this(Arrays.asList((e) androidx.core.util.h.h(eVar, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f3385a.size();
            int i10 = 0;
            if (this.f3387c != 1) {
                while (i10 < size) {
                    ((e) this.f3385a.get(i10)).a(this.f3386b);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((e) this.f3385a.get(i10)).b();
                    i10++;
                }
            }
        }

        RunnableC0052f(Collection collection, int i10) {
            this(collection, i10, null);
        }

        RunnableC0052f(Collection collection, int i10, Throwable th) {
            androidx.core.util.h.h(collection, "initCallbacks cannot be null");
            this.f3385a = new ArrayList(collection);
            this.f3387c = i10;
            this.f3386b = th;
        }
    }

    public interface g {
        void a(h hVar);
    }

    public static abstract class h {
        public abstract void a(Throwable th);

        public abstract void b(n nVar);
    }

    static class i {
        i() {
        }

        j a(androidx.emoji2.text.h hVar) {
            return new p(hVar);
        }
    }

    private f(c cVar) {
        this.f3365g = cVar.f3377b;
        this.f3366h = cVar.f3378c;
        this.f3367i = cVar.f3379d;
        this.f3368j = cVar.f3381f;
        this.f3369k = cVar.f3382g;
        this.f3364f = cVar.f3376a;
        this.f3370l = cVar.f3383h;
        this.f3371m = cVar.f3384i;
        androidx.collection.b bVar = new androidx.collection.b();
        this.f3360b = bVar;
        Set set = cVar.f3380e;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f3380e);
        }
        this.f3363e = new a(this);
        l();
    }

    public static f b() {
        f fVar;
        synchronized (f3356n) {
            fVar = f3358p;
            androidx.core.util.h.i(fVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return fVar;
    }

    public static boolean e(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        return androidx.emoji2.text.i.c(inputConnection, editable, i10, i11, z10);
    }

    public static boolean f(Editable editable, int i10, KeyEvent keyEvent) {
        return androidx.emoji2.text.i.d(editable, i10, keyEvent);
    }

    public static f g(c cVar) {
        f fVar = f3358p;
        if (fVar == null) {
            synchronized (f3356n) {
                try {
                    fVar = f3358p;
                    if (fVar == null) {
                        fVar = new f(cVar);
                        f3358p = fVar;
                    }
                } finally {
                }
            }
        }
        return fVar;
    }

    public static boolean h() {
        return f3358p != null;
    }

    private boolean j() {
        return d() == 1;
    }

    private void l() {
        this.f3359a.writeLock().lock();
        try {
            if (this.f3370l == 0) {
                this.f3361c = 0;
            }
            this.f3359a.writeLock().unlock();
            if (d() == 0) {
                this.f3363e.a();
            }
        } catch (Throwable th) {
            this.f3359a.writeLock().unlock();
            throw th;
        }
    }

    public int c() {
        return this.f3369k;
    }

    public int d() {
        this.f3359a.readLock().lock();
        try {
            return this.f3361c;
        } finally {
            this.f3359a.readLock().unlock();
        }
    }

    public boolean i() {
        return this.f3368j;
    }

    public void k() {
        androidx.core.util.h.i(this.f3370l == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (j()) {
            return;
        }
        this.f3359a.writeLock().lock();
        try {
            if (this.f3361c == 0) {
                return;
            }
            this.f3361c = 0;
            this.f3359a.writeLock().unlock();
            this.f3363e.a();
        } finally {
            this.f3359a.writeLock().unlock();
        }
    }

    void m(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f3359a.writeLock().lock();
        try {
            this.f3361c = 2;
            arrayList.addAll(this.f3360b);
            this.f3360b.clear();
            this.f3359a.writeLock().unlock();
            this.f3362d.post(new RunnableC0052f(arrayList, this.f3361c, th));
        } catch (Throwable th2) {
            this.f3359a.writeLock().unlock();
            throw th2;
        }
    }

    void n() {
        ArrayList arrayList = new ArrayList();
        this.f3359a.writeLock().lock();
        try {
            this.f3361c = 1;
            arrayList.addAll(this.f3360b);
            this.f3360b.clear();
            this.f3359a.writeLock().unlock();
            this.f3362d.post(new RunnableC0052f(arrayList, this.f3361c));
        } catch (Throwable th) {
            this.f3359a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence o(CharSequence charSequence) {
        return p(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence p(CharSequence charSequence, int i10, int i11) {
        return q(charSequence, i10, i11, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    public CharSequence q(CharSequence charSequence, int i10, int i11, int i12) {
        return r(charSequence, i10, i11, i12, 0);
    }

    public CharSequence r(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        androidx.core.util.h.i(j(), "Not initialized yet");
        androidx.core.util.h.e(i10, "start cannot be negative");
        androidx.core.util.h.e(i11, "end cannot be negative");
        androidx.core.util.h.e(i12, "maxEmojiCount cannot be negative");
        androidx.core.util.h.b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        androidx.core.util.h.b(i10 <= charSequence.length(), "start should be < than charSequence length");
        androidx.core.util.h.b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        return this.f3363e.b(charSequence, i10, i11, i12, i13 != 1 ? i13 != 2 ? this.f3365g : false : true);
    }

    public void s(e eVar) {
        androidx.core.util.h.h(eVar, "initCallback cannot be null");
        this.f3359a.writeLock().lock();
        try {
            if (this.f3361c != 1 && this.f3361c != 2) {
                this.f3360b.add(eVar);
                this.f3359a.writeLock().unlock();
            }
            this.f3362d.post(new RunnableC0052f(eVar, this.f3361c));
            this.f3359a.writeLock().unlock();
        } catch (Throwable th) {
            this.f3359a.writeLock().unlock();
            throw th;
        }
    }

    public void t(e eVar) {
        androidx.core.util.h.h(eVar, "initCallback cannot be null");
        this.f3359a.writeLock().lock();
        try {
            this.f3360b.remove(eVar);
        } finally {
            this.f3359a.writeLock().unlock();
        }
    }

    public void u(EditorInfo editorInfo) {
        if (!j() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f3363e.c(editorInfo);
    }
}
