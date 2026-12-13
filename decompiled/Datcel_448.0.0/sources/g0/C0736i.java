package g0;

import a1.C0355g;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import x.C1428f;

/* renamed from: g0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0736i {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f12052j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static volatile C0736i f12053k;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f12054a;

    /* renamed from: b, reason: collision with root package name */
    public final C1428f f12055b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f12056c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f12057d;

    /* renamed from: e, reason: collision with root package name */
    public final C0733f f12058e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC0735h f12059f;

    /* renamed from: g, reason: collision with root package name */
    public final C0355g f12060g;

    /* renamed from: h, reason: collision with root package name */
    public final int f12061h;

    /* renamed from: i, reason: collision with root package name */
    public final C0731d f12062i;

    public C0736i(C0744q c0744q) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f12054a = reentrantReadWriteLock;
        this.f12056c = 3;
        InterfaceC0735h interfaceC0735h = (InterfaceC0735h) c0744q.f4690b;
        this.f12059f = interfaceC0735h;
        int i9 = c0744q.f4689a;
        this.f12061h = i9;
        this.f12062i = (C0731d) c0744q.f4691c;
        this.f12057d = new Handler(Looper.getMainLooper());
        this.f12055b = new C1428f(0);
        this.f12060g = new C0355g(14);
        C0733f c0733f = new C0733f(this);
        this.f12058e = c0733f;
        reentrantReadWriteLock.writeLock().lock();
        if (i9 == 0) {
            try {
                this.f12056c = 0;
            } catch (Throwable th) {
                this.f12054a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                interfaceC0735h.a(new C0732e(c0733f));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static C0736i a() {
        C0736i c0736i;
        synchronized (f12052j) {
            try {
                c0736i = f12053k;
                if (!(c0736i != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return c0736i;
    }

    public final int b() {
        this.f12054a.readLock().lock();
        try {
            return this.f12056c;
        } finally {
            this.f12054a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.f12061h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f12054a.writeLock().lock();
        try {
            if (this.f12056c == 0) {
                return;
            }
            this.f12056c = 0;
            this.f12054a.writeLock().unlock();
            C0733f c0733f = this.f12058e;
            C0736i c0736i = c0733f.f12049a;
            try {
                c0736i.f12059f.a(new C0732e(c0733f));
            } catch (Throwable th) {
                c0736i.d(th);
            }
        } finally {
            this.f12054a.writeLock().unlock();
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f12054a.writeLock().lock();
        try {
            this.f12056c = 2;
            arrayList.addAll(this.f12055b);
            this.f12055b.clear();
            this.f12054a.writeLock().unlock();
            this.f12057d.post(new R.a(arrayList, this.f12056c, th));
        } catch (Throwable th2) {
            this.f12054a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009f A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:28:0x005a, B:31:0x005f, B:33:0x0063, B:35:0x0070, B:37:0x008f, B:39:0x0099, B:41:0x009c, B:43:0x009f, B:45:0x00af, B:46:0x00b2), top: B:27:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence e(CharSequence charSequence, int i9, int i10) {
        Throwable th;
        CharSequence charSequence2;
        int i11;
        int i12;
        v[] vVarArr;
        if (!(b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i9 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        B2.x.b("start should be <= than end", i9 <= i10);
        x xVar = null;
        if (charSequence == null) {
            return null;
        }
        B2.x.b("start should be < than charSequence length", i9 <= charSequence.length());
        B2.x.b("end should be < than charSequence length", i10 <= charSequence.length());
        if (charSequence.length() == 0 || i9 == i10) {
            return charSequence;
        }
        s3.k kVar = this.f12058e.f12050b;
        kVar.getClass();
        boolean z8 = charSequence instanceof C0747t;
        if (z8) {
            ((C0747t) charSequence).a();
        }
        try {
            if (!z8) {
                try {
                    if (!(charSequence instanceof Spannable)) {
                        if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i9 - 1, i10 + 1, v.class) <= i10) {
                            xVar = new x();
                            xVar.f12096a = false;
                            xVar.f12097b = new SpannableString(charSequence);
                        }
                        if (xVar != null && (vVarArr = (v[]) xVar.f12097b.getSpans(i9, i10, v.class)) != null && vVarArr.length > 0) {
                            for (v vVar : vVarArr) {
                                int spanStart = xVar.f12097b.getSpanStart(vVar);
                                int spanEnd = xVar.f12097b.getSpanEnd(vVar);
                                if (spanStart != i10) {
                                    xVar.removeSpan(vVar);
                                }
                                i9 = Math.min(spanStart, i9);
                                i10 = Math.max(spanEnd, i10);
                            }
                        }
                        i11 = i9;
                        i12 = i10;
                        if (i11 != i12 || i11 >= charSequence.length()) {
                            charSequence2 = charSequence;
                            if (!z8) {
                                return charSequence2;
                            }
                        } else {
                            try {
                                charSequence2 = charSequence;
                                try {
                                    x xVar2 = (x) kVar.P(charSequence2, i11, i12, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, false, new b5.m(14, xVar, (C0355g) kVar.f16021b));
                                    if (xVar2 != null) {
                                        Spannable spannable = xVar2.f12097b;
                                        if (z8) {
                                            ((C0747t) charSequence2).b();
                                        }
                                        return spannable;
                                    }
                                    if (!z8) {
                                        return charSequence2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    th = th;
                                    if (z8) {
                                    }
                                }
                            } catch (Throwable th3) {
                                charSequence2 = charSequence;
                                th = th3;
                                if (z8) {
                                }
                            }
                        }
                        ((C0747t) charSequence2).b();
                        return charSequence2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    charSequence2 = charSequence;
                    if (z8) {
                        throw th;
                    }
                    ((C0747t) charSequence2).b();
                    throw th;
                }
            }
            xVar = new x((Spannable) charSequence);
            if (xVar != null) {
                while (r1 < r5) {
                }
            }
            i11 = i9;
            i12 = i10;
            if (i11 != i12) {
            }
            charSequence2 = charSequence;
            if (!z8) {
            }
            ((C0747t) charSequence2).b();
            return charSequence2;
        } catch (Throwable th5) {
            th = th5;
            charSequence2 = charSequence;
            th = th;
            if (z8) {
            }
        }
    }

    public final void f(AbstractC0734g abstractC0734g) {
        B2.x.e(abstractC0734g, "initCallback cannot be null");
        this.f12054a.writeLock().lock();
        try {
            if (this.f12056c != 1 && this.f12056c != 2) {
                this.f12055b.add(abstractC0734g);
                this.f12054a.writeLock().unlock();
            }
            this.f12057d.post(new R.a(Arrays.asList(abstractC0734g), this.f12056c, (Throwable) null));
            this.f12054a.writeLock().unlock();
        } catch (Throwable th) {
            this.f12054a.writeLock().unlock();
            throw th;
        }
    }
}
