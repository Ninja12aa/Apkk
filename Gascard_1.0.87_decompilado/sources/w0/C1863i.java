package w0;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import m0.AbstractC1394c;
import m4.C1402a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: w0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1863i {
    public static final Object j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static volatile C1863i f13881k;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f13882a;

    /* renamed from: b, reason: collision with root package name */
    public final Y.g f13883b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f13884c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f13885d;

    /* renamed from: e, reason: collision with root package name */
    public final u2.l f13886e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1862h f13887f;

    /* renamed from: g, reason: collision with root package name */
    public final C1402a f13888g;

    /* renamed from: h, reason: collision with root package name */
    public final int f13889h;

    /* renamed from: i, reason: collision with root package name */
    public final C1858d f13890i;

    /* JADX WARN: Type inference failed for: r6v4, types: [m4.a, java.lang.Object] */
    public C1863i(o oVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f13882a = reentrantReadWriteLock;
        this.f13884c = 3;
        InterfaceC1862h interfaceC1862h = oVar.f13903a;
        this.f13887f = interfaceC1862h;
        int i6 = oVar.f13904b;
        this.f13889h = i6;
        this.f13890i = oVar.f13905c;
        this.f13885d = new Handler(Looper.getMainLooper());
        this.f13883b = new Y.g(0);
        this.f13888g = new Object();
        u2.l lVar = new u2.l(this);
        this.f13886e = lVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i6 == 0) {
            try {
                this.f13884c = 0;
            } catch (Throwable th) {
                this.f13882a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                interfaceC1862h.b(new C1859e(lVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static C1863i a() {
        C1863i c1863i;
        boolean z3;
        synchronized (j) {
            c1863i = f13881k;
            if (c1863i != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC1394c.f("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", z3);
        }
        return c1863i;
    }

    public final int b() {
        this.f13882a.readLock().lock();
        try {
            return this.f13884c;
        } finally {
            this.f13882a.readLock().unlock();
        }
    }

    public final void c() {
        boolean z3;
        if (this.f13889h == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.f("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", z3);
        if (b() == 1) {
            return;
        }
        this.f13882a.writeLock().lock();
        try {
            if (this.f13884c == 0) {
                return;
            }
            this.f13884c = 0;
            this.f13882a.writeLock().unlock();
            u2.l lVar = this.f13886e;
            C1863i c1863i = (C1863i) lVar.f13536a;
            try {
                c1863i.f13887f.b(new C1859e(lVar));
            } catch (Throwable th) {
                c1863i.d(th);
            }
        } finally {
            this.f13882a.writeLock().unlock();
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f13882a.writeLock().lock();
        try {
            this.f13884c = 2;
            arrayList.addAll(this.f13883b);
            this.f13883b.clear();
            this.f13882a.writeLock().unlock();
            this.f13885d.post(new c4.c(arrayList, this.f13884c, th));
        } catch (Throwable th2) {
            this.f13882a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a5 A[Catch: all -> 0x0088, TryCatch #2 {all -> 0x0088, blocks: (B:28:0x0060, B:31:0x0065, B:33:0x0069, B:35:0x0076, B:37:0x0095, B:39:0x009f, B:41:0x00a2, B:43:0x00a5, B:45:0x00b5, B:46:0x00b8), top: B:27:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v13, types: [w0.v, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence e(CharSequence charSequence, int i6, int i7) {
        boolean z3;
        boolean z4;
        boolean z6;
        Throwable th;
        CharSequence charSequence2;
        int i8;
        int i9;
        t[] tVarArr;
        boolean z7 = true;
        if (b() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.f("Not initialized yet", z3);
        if (i6 >= 0) {
            if (i7 >= 0) {
                if (i6 <= i7) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                AbstractC1394c.a("start should be <= than end", z4);
                v vVar = null;
                vVar = null;
                if (charSequence == null) {
                    return null;
                }
                if (i6 <= charSequence.length()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                AbstractC1394c.a("start should be < than charSequence length", z6);
                if (i7 > charSequence.length()) {
                    z7 = false;
                }
                AbstractC1394c.a("end should be < than charSequence length", z7);
                if (charSequence.length() == 0 || i6 == i7) {
                    return charSequence;
                }
                v.u uVar = (v.u) this.f13886e.f13537b;
                uVar.getClass();
                boolean z8 = charSequence instanceof r;
                if (z8) {
                    ((r) charSequence).a();
                }
                try {
                    if (!z8) {
                        try {
                            if (!(charSequence instanceof Spannable)) {
                                if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i6 - 1, i7 + 1, t.class) <= i7) {
                                    ?? obj = new Object();
                                    obj.f13921H = false;
                                    obj.f13922L = new SpannableString(charSequence);
                                    vVar = obj;
                                }
                                if (vVar != null && (tVarArr = (t[]) vVar.f13922L.getSpans(i6, i7, t.class)) != null && tVarArr.length > 0) {
                                    for (t tVar : tVarArr) {
                                        int spanStart = vVar.f13922L.getSpanStart(tVar);
                                        int spanEnd = vVar.f13922L.getSpanEnd(tVar);
                                        if (spanStart != i7) {
                                            vVar.removeSpan(tVar);
                                        }
                                        i6 = Math.min(spanStart, i6);
                                        i7 = Math.max(spanEnd, i7);
                                    }
                                }
                                i8 = i6;
                                i9 = i7;
                                if (i8 != i9 || i8 >= charSequence.length()) {
                                    charSequence2 = charSequence;
                                    if (!z8) {
                                        return charSequence2;
                                    }
                                } else {
                                    try {
                                        charSequence2 = charSequence;
                                    } catch (Throwable th2) {
                                        charSequence2 = charSequence;
                                        th = th2;
                                        if (!z8) {
                                            ((r) charSequence2).b();
                                            throw th;
                                        }
                                        throw th;
                                    }
                                    try {
                                        v vVar2 = (v) uVar.d(charSequence2, i8, i9, Integer.MAX_VALUE, false, new io.sentry.util.q(vVar, 23, (C1402a) uVar.f13680a));
                                        if (vVar2 != null) {
                                            Spannable spannable = vVar2.f13922L;
                                            if (z8) {
                                                ((r) charSequence2).b();
                                            }
                                            return spannable;
                                        }
                                        if (!z8) {
                                            return charSequence2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        th = th;
                                        if (!z8) {
                                        }
                                    }
                                }
                                ((r) charSequence2).b();
                                return charSequence2;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            charSequence2 = charSequence;
                            if (!z8) {
                            }
                        }
                    }
                    vVar = new v((Spannable) charSequence);
                    if (vVar != null) {
                        while (r1 < r5) {
                        }
                    }
                    i8 = i6;
                    i9 = i7;
                    if (i8 != i9) {
                    }
                    charSequence2 = charSequence;
                    if (!z8) {
                    }
                    ((r) charSequence2).b();
                    return charSequence2;
                } catch (Throwable th5) {
                    th = th5;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z8) {
                    }
                }
            } else {
                throw new IllegalArgumentException("end cannot be negative");
            }
        } else {
            throw new IllegalArgumentException("start cannot be negative");
        }
    }

    public final void f(AbstractC1861g abstractC1861g) {
        AbstractC1394c.e("initCallback cannot be null", abstractC1861g);
        this.f13882a.writeLock().lock();
        try {
            if (this.f13884c != 1 && this.f13884c != 2) {
                this.f13883b.add(abstractC1861g);
                this.f13882a.writeLock().unlock();
            }
            this.f13885d.post(new c4.c(Arrays.asList(abstractC1861g), this.f13884c, (Throwable) null));
            this.f13882a.writeLock().unlock();
        } catch (Throwable th) {
            this.f13882a.writeLock().unlock();
            throw th;
        }
    }
}
