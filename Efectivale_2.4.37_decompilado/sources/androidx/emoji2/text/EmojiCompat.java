package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class EmojiCompat {

    /* renamed from: n, reason: collision with root package name */
    private static final Object f3197n = new Object();

    /* renamed from: o, reason: collision with root package name */
    private static final Object f3198o = new Object();

    /* renamed from: p, reason: collision with root package name */
    private static volatile EmojiCompat f3199p;

    /* renamed from: b, reason: collision with root package name */
    private final Set f3201b;

    /* renamed from: e, reason: collision with root package name */
    private final b f3204e;

    /* renamed from: f, reason: collision with root package name */
    final MetadataRepoLoader f3205f;

    /* renamed from: g, reason: collision with root package name */
    final boolean f3206g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f3207h;

    /* renamed from: i, reason: collision with root package name */
    final int[] f3208i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f3209j;

    /* renamed from: k, reason: collision with root package name */
    private final int f3210k;

    /* renamed from: l, reason: collision with root package name */
    private final int f3211l;

    /* renamed from: m, reason: collision with root package name */
    private final GlyphChecker f3212m;

    /* renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f3200a = new ReentrantReadWriteLock();

    /* renamed from: c, reason: collision with root package name */
    private volatile int f3202c = 3;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f3203d = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface CodepointSequenceMatchResult {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface GlyphChecker {
        boolean a(CharSequence charSequence, int i6, int i7, int i8);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface LoadStrategy {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface MetadataRepoLoader {
        void a(f fVar);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ReplaceStrategy {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class a extends b {

        /* renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.f f3213b;

        /* renamed from: c, reason: collision with root package name */
        private volatile j f3214c;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: androidx.emoji2.text.EmojiCompat$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0035a extends f {
            C0035a() {
            }

            @Override // androidx.emoji2.text.EmojiCompat.f
            public void a(Throwable th) {
                a.this.f3216a.m(th);
            }

            @Override // androidx.emoji2.text.EmojiCompat.f
            public void b(j jVar) {
                a.this.d(jVar);
            }
        }

        a(EmojiCompat emojiCompat) {
            super(emojiCompat);
        }

        @Override // androidx.emoji2.text.EmojiCompat.b
        void a() {
            try {
                this.f3216a.f3205f.a(new C0035a());
            } catch (Throwable th) {
                this.f3216a.m(th);
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.b
        CharSequence b(CharSequence charSequence, int i6, int i7, int i8, boolean z6) {
            return this.f3213b.h(charSequence, i6, i7, i8, z6);
        }

        @Override // androidx.emoji2.text.EmojiCompat.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f3214c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f3216a.f3206g);
        }

        void d(j jVar) {
            if (jVar == null) {
                this.f3216a.m(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f3214c = jVar;
            j jVar2 = this.f3214c;
            g gVar = new g();
            GlyphChecker glyphChecker = this.f3216a.f3212m;
            EmojiCompat emojiCompat = this.f3216a;
            this.f3213b = new androidx.emoji2.text.f(jVar2, gVar, glyphChecker, emojiCompat.f3207h, emojiCompat.f3208i);
            this.f3216a.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        final EmojiCompat f3216a;

        b(EmojiCompat emojiCompat) {
            this.f3216a = emojiCompat;
        }

        abstract void a();

        abstract CharSequence b(CharSequence charSequence, int i6, int i7, int i8, boolean z6);

        abstract void c(EditorInfo editorInfo);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final MetadataRepoLoader f3217a;

        /* renamed from: b, reason: collision with root package name */
        boolean f3218b;

        /* renamed from: c, reason: collision with root package name */
        boolean f3219c;

        /* renamed from: d, reason: collision with root package name */
        int[] f3220d;

        /* renamed from: e, reason: collision with root package name */
        Set f3221e;

        /* renamed from: f, reason: collision with root package name */
        boolean f3222f;

        /* renamed from: g, reason: collision with root package name */
        int f3223g = -16711936;

        /* renamed from: h, reason: collision with root package name */
        int f3224h = 0;

        /* renamed from: i, reason: collision with root package name */
        GlyphChecker f3225i = new androidx.emoji2.text.d();

        /* JADX INFO: Access modifiers changed from: protected */
        public c(MetadataRepoLoader metadataRepoLoader) {
            androidx.core.util.f.g(metadataRepoLoader, "metadataLoader cannot be null.");
            this.f3217a = metadataRepoLoader;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final MetadataRepoLoader a() {
            return this.f3217a;
        }

        public c b(int i6) {
            this.f3224h = i6;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final List f3226b;

        /* renamed from: e, reason: collision with root package name */
        private final Throwable f3227e;

        /* renamed from: f, reason: collision with root package name */
        private final int f3228f;

        e(d dVar, int i6) {
            this(Arrays.asList((d) androidx.core.util.f.g(dVar, "initCallback cannot be null")), i6, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f3226b.size();
            int i6 = 0;
            if (this.f3228f != 1) {
                while (i6 < size) {
                    ((d) this.f3226b.get(i6)).a(this.f3227e);
                    i6++;
                }
            } else {
                while (i6 < size) {
                    ((d) this.f3226b.get(i6)).b();
                    i6++;
                }
            }
        }

        e(Collection collection, int i6) {
            this(collection, i6, null);
        }

        e(Collection collection, int i6, Throwable th) {
            androidx.core.util.f.g(collection, "initCallbacks cannot be null");
            this.f3226b = new ArrayList(collection);
            this.f3228f = i6;
            this.f3227e = th;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class f {
        public abstract void a(Throwable th);

        public abstract void b(j jVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class g {
        g() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public androidx.emoji2.text.g a(EmojiMetadata emojiMetadata) {
            return new l(emojiMetadata);
        }
    }

    private EmojiCompat(c cVar) {
        this.f3206g = cVar.f3218b;
        this.f3207h = cVar.f3219c;
        this.f3208i = cVar.f3220d;
        this.f3209j = cVar.f3222f;
        this.f3210k = cVar.f3223g;
        this.f3205f = cVar.f3217a;
        this.f3211l = cVar.f3224h;
        this.f3212m = cVar.f3225i;
        k.b bVar = new k.b();
        this.f3201b = bVar;
        Set set = cVar.f3221e;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f3221e);
        }
        this.f3204e = new a(this);
        l();
    }

    public static EmojiCompat b() {
        EmojiCompat emojiCompat;
        boolean z6;
        synchronized (f3197n) {
            emojiCompat = f3199p;
            if (emojiCompat != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            androidx.core.util.f.h(z6, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return emojiCompat;
    }

    public static boolean e(InputConnection inputConnection, Editable editable, int i6, int i7, boolean z6) {
        return androidx.emoji2.text.f.c(inputConnection, editable, i6, i7, z6);
    }

    public static boolean f(Editable editable, int i6, KeyEvent keyEvent) {
        return androidx.emoji2.text.f.d(editable, i6, keyEvent);
    }

    public static EmojiCompat g(c cVar) {
        EmojiCompat emojiCompat;
        EmojiCompat emojiCompat2 = f3199p;
        if (emojiCompat2 == null) {
            synchronized (f3197n) {
                try {
                    emojiCompat = f3199p;
                    if (emojiCompat == null) {
                        emojiCompat = new EmojiCompat(cVar);
                        f3199p = emojiCompat;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return emojiCompat;
        }
        return emojiCompat2;
    }

    public static boolean h() {
        if (f3199p != null) {
            return true;
        }
        return false;
    }

    private boolean j() {
        if (d() == 1) {
            return true;
        }
        return false;
    }

    private void l() {
        this.f3200a.writeLock().lock();
        try {
            if (this.f3211l == 0) {
                this.f3202c = 0;
            }
            this.f3200a.writeLock().unlock();
            if (d() == 0) {
                this.f3204e.a();
            }
        } catch (Throwable th) {
            this.f3200a.writeLock().unlock();
            throw th;
        }
    }

    public int c() {
        return this.f3210k;
    }

    public int d() {
        this.f3200a.readLock().lock();
        try {
            return this.f3202c;
        } finally {
            this.f3200a.readLock().unlock();
        }
    }

    public boolean i() {
        return this.f3209j;
    }

    public void k() {
        boolean z6 = true;
        if (this.f3211l != 1) {
            z6 = false;
        }
        androidx.core.util.f.h(z6, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (j()) {
            return;
        }
        this.f3200a.writeLock().lock();
        try {
            if (this.f3202c == 0) {
                return;
            }
            this.f3202c = 0;
            this.f3200a.writeLock().unlock();
            this.f3204e.a();
        } finally {
            this.f3200a.writeLock().unlock();
        }
    }

    void m(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f3200a.writeLock().lock();
        try {
            this.f3202c = 2;
            arrayList.addAll(this.f3201b);
            this.f3201b.clear();
            this.f3200a.writeLock().unlock();
            this.f3203d.post(new e(arrayList, this.f3202c, th));
        } catch (Throwable th2) {
            this.f3200a.writeLock().unlock();
            throw th2;
        }
    }

    void n() {
        ArrayList arrayList = new ArrayList();
        this.f3200a.writeLock().lock();
        try {
            this.f3202c = 1;
            arrayList.addAll(this.f3201b);
            this.f3201b.clear();
            this.f3200a.writeLock().unlock();
            this.f3203d.post(new e(arrayList, this.f3202c));
        } catch (Throwable th) {
            this.f3200a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence o(CharSequence charSequence) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        return p(charSequence, 0, length);
    }

    public CharSequence p(CharSequence charSequence, int i6, int i7) {
        return q(charSequence, i6, i7, Integer.MAX_VALUE);
    }

    public CharSequence q(CharSequence charSequence, int i6, int i7, int i8) {
        return r(charSequence, i6, i7, i8, 0);
    }

    public CharSequence r(CharSequence charSequence, int i6, int i7, int i8, int i9) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        androidx.core.util.f.h(j(), "Not initialized yet");
        androidx.core.util.f.d(i6, "start cannot be negative");
        androidx.core.util.f.d(i7, "end cannot be negative");
        androidx.core.util.f.d(i8, "maxEmojiCount cannot be negative");
        boolean z10 = false;
        if (i6 <= i7) {
            z6 = true;
        } else {
            z6 = false;
        }
        androidx.core.util.f.a(z6, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        if (i6 <= charSequence.length()) {
            z7 = true;
        } else {
            z7 = false;
        }
        androidx.core.util.f.a(z7, "start should be < than charSequence length");
        if (i7 <= charSequence.length()) {
            z8 = true;
        } else {
            z8 = false;
        }
        androidx.core.util.f.a(z8, "end should be < than charSequence length");
        if (charSequence.length() == 0 || i6 == i7) {
            return charSequence;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                z10 = this.f3206g;
            }
            z9 = z10;
        } else {
            z9 = true;
        }
        return this.f3204e.b(charSequence, i6, i7, i8, z9);
    }

    public void s(d dVar) {
        androidx.core.util.f.g(dVar, "initCallback cannot be null");
        this.f3200a.writeLock().lock();
        try {
            if (this.f3202c != 1 && this.f3202c != 2) {
                this.f3201b.add(dVar);
                this.f3200a.writeLock().unlock();
            }
            this.f3203d.post(new e(dVar, this.f3202c));
            this.f3200a.writeLock().unlock();
        } catch (Throwable th) {
            this.f3200a.writeLock().unlock();
            throw th;
        }
    }

    public void t(d dVar) {
        androidx.core.util.f.g(dVar, "initCallback cannot be null");
        this.f3200a.writeLock().lock();
        try {
            this.f3201b.remove(dVar);
        } finally {
            this.f3200a.writeLock().unlock();
        }
    }

    public void u(EditorInfo editorInfo) {
        if (j() && editorInfo != null) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            this.f3204e.c(editorInfo);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class d {
        public void b() {
        }

        public void a(Throwable th) {
        }
    }
}
