package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.j;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final EmojiCompat.g f3249a;

    /* renamed from: b, reason: collision with root package name */
    private final j f3250b;

    /* renamed from: c, reason: collision with root package name */
    private EmojiCompat.GlyphChecker f3251c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f3252d;

    /* renamed from: e, reason: collision with root package name */
    private final int[] f3253e;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        static int a(CharSequence charSequence, int i6, int i7) {
            int length = charSequence.length();
            if (i6 < 0 || length < i6 || i7 < 0) {
                return -1;
            }
            while (true) {
                boolean z6 = false;
                while (i7 != 0) {
                    i6--;
                    if (i6 < 0) {
                        if (z6) {
                            return -1;
                        }
                        return 0;
                    }
                    char charAt = charSequence.charAt(i6);
                    if (z6) {
                        if (!Character.isHighSurrogate(charAt)) {
                            return -1;
                        }
                        i7--;
                    } else if (!Character.isSurrogate(charAt)) {
                        i7--;
                    } else {
                        if (Character.isHighSurrogate(charAt)) {
                            return -1;
                        }
                        z6 = true;
                    }
                }
                return i6;
            }
        }

        static int b(CharSequence charSequence, int i6, int i7) {
            int length = charSequence.length();
            if (i6 < 0 || length < i6 || i7 < 0) {
                return -1;
            }
            while (true) {
                boolean z6 = false;
                while (i7 != 0) {
                    if (i6 >= length) {
                        if (z6) {
                            return -1;
                        }
                        return length;
                    }
                    char charAt = charSequence.charAt(i6);
                    if (z6) {
                        if (!Character.isLowSurrogate(charAt)) {
                            return -1;
                        }
                        i7--;
                        i6++;
                    } else if (!Character.isSurrogate(charAt)) {
                        i7--;
                        i6++;
                    } else {
                        if (Character.isLowSurrogate(charAt)) {
                            return -1;
                        }
                        i6++;
                        z6 = true;
                    }
                }
                return i6;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f3254a = 1;

        /* renamed from: b, reason: collision with root package name */
        private final j.a f3255b;

        /* renamed from: c, reason: collision with root package name */
        private j.a f3256c;

        /* renamed from: d, reason: collision with root package name */
        private j.a f3257d;

        /* renamed from: e, reason: collision with root package name */
        private int f3258e;

        /* renamed from: f, reason: collision with root package name */
        private int f3259f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean f3260g;

        /* renamed from: h, reason: collision with root package name */
        private final int[] f3261h;

        b(j.a aVar, boolean z6, int[] iArr) {
            this.f3255b = aVar;
            this.f3256c = aVar;
            this.f3260g = z6;
            this.f3261h = iArr;
        }

        private static boolean d(int i6) {
            if (i6 == 65039) {
                return true;
            }
            return false;
        }

        private static boolean f(int i6) {
            if (i6 == 65038) {
                return true;
            }
            return false;
        }

        private int g() {
            this.f3254a = 1;
            this.f3256c = this.f3255b;
            this.f3259f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f3256c.b().j() || d(this.f3258e)) {
                return true;
            }
            if (this.f3260g) {
                if (this.f3261h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f3261h, this.f3256c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i6) {
            j.a a7 = this.f3256c.a(i6);
            int i7 = 2;
            if (this.f3254a != 2) {
                if (a7 == null) {
                    i7 = g();
                } else {
                    this.f3254a = 2;
                    this.f3256c = a7;
                    this.f3259f = 1;
                }
            } else if (a7 != null) {
                this.f3256c = a7;
                this.f3259f++;
            } else if (f(i6)) {
                i7 = g();
            } else if (!d(i6)) {
                if (this.f3256c.b() != null) {
                    i7 = 3;
                    if (this.f3259f == 1) {
                        if (h()) {
                            this.f3257d = this.f3256c;
                            g();
                        } else {
                            i7 = g();
                        }
                    } else {
                        this.f3257d = this.f3256c;
                        g();
                    }
                } else {
                    i7 = g();
                }
            }
            this.f3258e = i6;
            return i7;
        }

        EmojiMetadata b() {
            return this.f3256c.b();
        }

        EmojiMetadata c() {
            return this.f3257d.b();
        }

        boolean e() {
            if (this.f3254a == 2 && this.f3256c.b() != null) {
                if (this.f3259f > 1 || h()) {
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(j jVar, EmojiCompat.g gVar, EmojiCompat.GlyphChecker glyphChecker, boolean z6, int[] iArr) {
        this.f3249a = gVar;
        this.f3250b = jVar;
        this.f3251c = glyphChecker;
        this.f3252d = z6;
        this.f3253e = iArr;
    }

    private void a(Spannable spannable, EmojiMetadata emojiMetadata, int i6, int i7) {
        spannable.setSpan(this.f3249a.a(emojiMetadata), i6, i7, 33);
    }

    private static boolean b(Editable editable, KeyEvent keyEvent, boolean z6) {
        g[] gVarArr;
        if (g(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!f(selectionStart, selectionEnd) && (gVarArr = (g[]) editable.getSpans(selectionStart, selectionEnd, g.class)) != null && gVarArr.length > 0) {
            for (g gVar : gVarArr) {
                int spanStart = editable.getSpanStart(gVar);
                int spanEnd = editable.getSpanEnd(gVar);
                if ((z6 && spanStart == selectionStart) || ((!z6 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(InputConnection inputConnection, Editable editable, int i6, int i7, boolean z6) {
        int max;
        int min;
        if (editable != null && inputConnection != null && i6 >= 0 && i7 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (f(selectionStart, selectionEnd)) {
                return false;
            }
            if (z6) {
                max = a.a(editable, selectionStart, Math.max(i6, 0));
                min = a.b(editable, selectionEnd, Math.max(i7, 0));
                if (max == -1 || min == -1) {
                    return false;
                }
            } else {
                max = Math.max(selectionStart - i6, 0);
                min = Math.min(selectionEnd + i7, editable.length());
            }
            g[] gVarArr = (g[]) editable.getSpans(max, min, g.class);
            if (gVarArr != null && gVarArr.length > 0) {
                for (g gVar : gVarArr) {
                    int spanStart = editable.getSpanStart(gVar);
                    int spanEnd = editable.getSpanEnd(gVar);
                    max = Math.min(spanStart, max);
                    min = Math.max(spanEnd, min);
                }
                int max2 = Math.max(max, 0);
                int min2 = Math.min(min, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(max2, min2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(Editable editable, int i6, KeyEvent keyEvent) {
        boolean b7;
        if (i6 != 67) {
            if (i6 != 112) {
                b7 = false;
            } else {
                b7 = b(editable, keyEvent, true);
            }
        } else {
            b7 = b(editable, keyEvent, false);
        }
        if (!b7) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean e(CharSequence charSequence, int i6, int i7, EmojiMetadata emojiMetadata) {
        if (emojiMetadata.d() == 0) {
            emojiMetadata.k(this.f3251c.a(charSequence, i6, i7, emojiMetadata.h()));
        }
        if (emojiMetadata.d() == 2) {
            return true;
        }
        return false;
    }

    private static boolean f(int i6, int i7) {
        if (i6 != -1 && i7 != -1 && i6 == i7) {
            return false;
        }
        return true;
    }

    private static boolean g(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0124, code lost:
    
        r12 = (androidx.emoji2.text.k) r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0049 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:101:0x000e, B:104:0x0013, B:106:0x0017, B:108:0x0024, B:9:0x003a, B:11:0x0042, B:13:0x0045, B:15:0x0049, B:17:0x0055, B:19:0x0058, B:23:0x0065, B:29:0x0074, B:30:0x0080, B:34:0x009b, B:60:0x00ab, B:64:0x00b7, B:65:0x00c1, B:47:0x00cb, B:50:0x00d2, B:37:0x00d7, B:39:0x00e2, B:71:0x00e9, B:75:0x00f3, B:78:0x00ff, B:79:0x0104, B:81:0x010d, B:6:0x002f), top: B:100:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ff A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:101:0x000e, B:104:0x0013, B:106:0x0017, B:108:0x0024, B:9:0x003a, B:11:0x0042, B:13:0x0045, B:15:0x0049, B:17:0x0055, B:19:0x0058, B:23:0x0065, B:29:0x0074, B:30:0x0080, B:34:0x009b, B:60:0x00ab, B:64:0x00b7, B:65:0x00c1, B:47:0x00cb, B:50:0x00d2, B:37:0x00d7, B:39:0x00e2, B:71:0x00e9, B:75:0x00f3, B:78:0x00ff, B:79:0x0104, B:81:0x010d, B:6:0x002f), top: B:100:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010d A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #0 {all -> 0x002a, blocks: (B:101:0x000e, B:104:0x0013, B:106:0x0017, B:108:0x0024, B:9:0x003a, B:11:0x0042, B:13:0x0045, B:15:0x0049, B:17:0x0055, B:19:0x0058, B:23:0x0065, B:29:0x0074, B:30:0x0080, B:34:0x009b, B:60:0x00ab, B:64:0x00b7, B:65:0x00c1, B:47:0x00cb, B:50:0x00d2, B:37:0x00d7, B:39:0x00e2, B:71:0x00e9, B:75:0x00f3, B:78:0x00ff, B:79:0x0104, B:81:0x010d, B:6:0x002f), top: B:100:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CharSequence h(CharSequence charSequence, int i6, int i7, int i8, boolean z6) {
        o oVar;
        b bVar;
        int codePointAt;
        o oVar2;
        int i9;
        int a7;
        g[] gVarArr;
        boolean z7 = charSequence instanceof k;
        if (z7) {
            ((k) charSequence).a();
        }
        if (!z7) {
            try {
                if (!(charSequence instanceof Spannable)) {
                    if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i6 - 1, i7 + 1, g.class) <= i7) {
                        oVar = new o(charSequence);
                    } else {
                        oVar = null;
                    }
                    if (oVar != null && (gVarArr = (g[]) oVar.getSpans(i6, i7, g.class)) != null && gVarArr.length > 0) {
                        for (g gVar : gVarArr) {
                            int spanStart = oVar.getSpanStart(gVar);
                            int spanEnd = oVar.getSpanEnd(gVar);
                            if (spanStart != i7) {
                                oVar.removeSpan(gVar);
                            }
                            i6 = Math.min(spanStart, i6);
                            i7 = Math.max(spanEnd, i7);
                        }
                    }
                    if (i6 != i7 && i6 < charSequence.length()) {
                        if (i8 != Integer.MAX_VALUE && oVar != null) {
                            i8 -= ((g[]) oVar.getSpans(0, oVar.length(), g.class)).length;
                        }
                        bVar = new b(this.f3250b.f(), this.f3252d, this.f3253e);
                        codePointAt = Character.codePointAt(charSequence, i6);
                        int i10 = 0;
                        oVar2 = oVar;
                        loop1: while (true) {
                            i9 = i6;
                            while (i6 < i7 && i10 < i8) {
                                a7 = bVar.a(codePointAt);
                                if (a7 == 1) {
                                    if (a7 != 2) {
                                        if (a7 == 3) {
                                            if (z6 || !e(charSequence, i9, i6, bVar.c())) {
                                                if (oVar2 == null) {
                                                    oVar2 = new o((Spannable) new SpannableString(charSequence));
                                                }
                                                a(oVar2, bVar.c(), i9, i6);
                                                i10++;
                                            }
                                        }
                                    } else {
                                        i6 += Character.charCount(codePointAt);
                                        if (i6 < i7) {
                                            codePointAt = Character.codePointAt(charSequence, i6);
                                        }
                                    }
                                } else {
                                    i9 += Character.charCount(Character.codePointAt(charSequence, i9));
                                    if (i9 < i7) {
                                        codePointAt = Character.codePointAt(charSequence, i9);
                                    }
                                    i6 = i9;
                                }
                            }
                        }
                        if (bVar.e() && i10 < i8 && (z6 || !e(charSequence, i9, i6, bVar.b()))) {
                            if (oVar2 == null) {
                                oVar2 = new o(charSequence);
                            }
                            a(oVar2, bVar.b(), i9, i6);
                        }
                        if (oVar2 == null) {
                            Spannable b7 = oVar2.b();
                            if (z7) {
                                ((k) charSequence).d();
                            }
                            return b7;
                        }
                        if (z7) {
                            k kVar = (k) charSequence;
                            kVar.d();
                        }
                        return charSequence;
                    }
                    return charSequence;
                }
            } catch (Throwable th) {
                if (z7) {
                    ((k) charSequence).d();
                }
                throw th;
            }
        }
        oVar = new o((Spannable) charSequence);
        if (oVar != null) {
            while (r6 < r5) {
            }
        }
        if (i6 != i7) {
            if (i8 != Integer.MAX_VALUE) {
                i8 -= ((g[]) oVar.getSpans(0, oVar.length(), g.class)).length;
            }
            bVar = new b(this.f3250b.f(), this.f3252d, this.f3253e);
            codePointAt = Character.codePointAt(charSequence, i6);
            int i102 = 0;
            oVar2 = oVar;
            loop1: while (true) {
                i9 = i6;
                while (i6 < i7) {
                    a7 = bVar.a(codePointAt);
                    if (a7 == 1) {
                    }
                }
            }
            if (bVar.e()) {
                if (oVar2 == null) {
                }
                a(oVar2, bVar.b(), i9, i6);
            }
            if (oVar2 == null) {
            }
        }
        return charSequence;
    }
}
