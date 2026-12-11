package H0;

import android.os.Handler;
import android.os.Looper;
import h0.C1435f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public final class i {
    public static final Object j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static volatile i f1776k;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f1777a;

    /* renamed from: b, reason: collision with root package name */
    public final C1435f f1778b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f1779c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f1780d;

    /* renamed from: e, reason: collision with root package name */
    public final f f1781e;

    /* renamed from: f, reason: collision with root package name */
    public final h f1782f;

    /* renamed from: g, reason: collision with root package name */
    public final I3.a f1783g;

    /* renamed from: h, reason: collision with root package name */
    public final int f1784h;

    /* renamed from: i, reason: collision with root package name */
    public final d f1785i;

    public i(r rVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1777a = reentrantReadWriteLock;
        this.f1779c = 3;
        h hVar = rVar.f1808a;
        this.f1782f = hVar;
        int i5 = rVar.f1809b;
        this.f1784h = i5;
        this.f1785i = rVar.f1810c;
        this.f1780d = new Handler(Looper.getMainLooper());
        this.f1778b = new C1435f(0);
        this.f1783g = new I3.a(4);
        f fVar = new f(this);
        this.f1781e = fVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i5 == 0) {
            try {
                this.f1779c = 0;
            } catch (Throwable th) {
                this.f1777a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                hVar.a(new e(fVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static i a() {
        i iVar;
        synchronized (j) {
            iVar = f1776k;
            v0.e.g(iVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return iVar;
    }

    public final int b() {
        this.f1777a.readLock().lock();
        try {
            return this.f1779c;
        } finally {
            this.f1777a.readLock().unlock();
        }
    }

    public final void c() {
        v0.e.g(this.f1784h == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (b() == 1) {
            return;
        }
        this.f1777a.writeLock().lock();
        try {
            if (this.f1779c == 0) {
                return;
            }
            this.f1779c = 0;
            this.f1777a.writeLock().unlock();
            f fVar = this.f1781e;
            i iVar = fVar.f1773a;
            try {
                iVar.f1782f.a(new e(fVar));
            } catch (Throwable th) {
                iVar.d(th);
            }
        } finally {
            this.f1777a.writeLock().unlock();
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f1777a.writeLock().lock();
        try {
            this.f1779c = 2;
            arrayList.addAll(this.f1778b);
            this.f1778b.clear();
            this.f1777a.writeLock().unlock();
            this.f1780d.post(new E2.m(arrayList, this.f1779c, th));
        } catch (Throwable th2) {
            this.f1777a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:28:0x005d, B:31:0x0062, B:33:0x0066, B:35:0x0073, B:37:0x0092, B:39:0x009c, B:41:0x009f, B:43:0x00a2, B:45:0x00b2, B:46:0x00b5), top: B:27:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence e(java.lang.CharSequence r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.i.e(java.lang.CharSequence, int, int):java.lang.CharSequence");
    }

    public final void f(g gVar) {
        v0.e.f(gVar, "initCallback cannot be null");
        this.f1777a.writeLock().lock();
        try {
            if (this.f1779c != 1 && this.f1779c != 2) {
                this.f1778b.add(gVar);
                this.f1777a.writeLock().unlock();
            }
            this.f1780d.post(new E2.m(Arrays.asList(gVar), this.f1779c, null));
            this.f1777a.writeLock().unlock();
        } catch (Throwable th) {
            this.f1777a.writeLock().unlock();
            throw th;
        }
    }
}
