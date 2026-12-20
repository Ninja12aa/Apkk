package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.f;
import androidx.emoji2.text.n;
import java.util.Arrays;

/* loaded from: classes.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    private final f.i f3395a;

    /* renamed from: b, reason: collision with root package name */
    private final n f3396b;

    /* renamed from: c, reason: collision with root package name */
    private f.d f3397c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f3398d;

    /* renamed from: e, reason: collision with root package name */
    private final int[] f3399e;

    private static final class a {
        static int a(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    i10--;
                    if (i10 < 0) {
                        return z10 ? -1 : 0;
                    }
                    char charAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isHighSurrogate(charAt)) {
                            return -1;
                        }
                        i11--;
                    } else if (!Character.isSurrogate(charAt)) {
                        i11--;
                    } else {
                        if (Character.isHighSurrogate(charAt)) {
                            return -1;
                        }
                        z10 = true;
                    }
                }
                return i10;
            }
        }

        static int b(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    if (i10 >= length) {
                        if (z10) {
                            return -1;
                        }
                        return length;
                    }
                    char charAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isLowSurrogate(charAt)) {
                            return -1;
                        }
                        i11--;
                        i10++;
                    } else if (!Character.isSurrogate(charAt)) {
                        i11--;
                        i10++;
                    } else {
                        if (Character.isLowSurrogate(charAt)) {
                            return -1;
                        }
                        i10++;
                        z10 = true;
                    }
                }
                return i10;
            }
        }
    }

    static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f3400a = 1;

        /* renamed from: b, reason: collision with root package name */
        private final n.a f3401b;

        /* renamed from: c, reason: collision with root package name */
        private n.a f3402c;

        /* renamed from: d, reason: collision with root package name */
        private n.a f3403d;

        /* renamed from: e, reason: collision with root package name */
        private int f3404e;

        /* renamed from: f, reason: collision with root package name */
        private int f3405f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean f3406g;

        /* renamed from: h, reason: collision with root package name */
        private final int[] f3407h;

        b(n.a aVar, boolean z10, int[] iArr) {
            this.f3401b = aVar;
            this.f3402c = aVar;
            this.f3406g = z10;
            this.f3407h = iArr;
        }

        private static boolean d(int i10) {
            return i10 == 65039;
        }

        private static boolean f(int i10) {
            return i10 == 65038;
        }

        private int g() {
            this.f3400a = 1;
            this.f3402c = this.f3401b;
            this.f3405f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f3402c.b().j() || d(this.f3404e)) {
                return true;
            }
            if (this.f3406g) {
                if (this.f3407h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f3407h, this.f3402c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i10) {
            n.a a10 = this.f3402c.a(i10);
            int i11 = 2;
            if (this.f3400a != 2) {
                if (a10 != null) {
                    this.f3400a = 2;
                    this.f3402c = a10;
                    this.f3405f = 1;
                }
                i11 = g();
            } else if (a10 != null) {
                this.f3402c = a10;
                this.f3405f++;
            } else {
                if (!f(i10)) {
                    if (!d(i10)) {
                        if (this.f3402c.b() != null) {
                            i11 = 3;
                            if (this.f3405f != 1 || h()) {
                                this.f3403d = this.f3402c;
                                g();
                            }
                        }
                    }
                }
                i11 = g();
            }
            this.f3404e = i10;
            return i11;
        }

        h b() {
            return this.f3402c.b();
        }

        h c() {
            return this.f3403d.b();
        }

        boolean e() {
            return this.f3400a == 2 && this.f3402c.b() != null && (this.f3405f > 1 || h());
        }
    }

    i(n nVar, f.i iVar, f.d dVar, boolean z10, int[] iArr) {
        this.f3395a = iVar;
        this.f3396b = nVar;
        this.f3397c = dVar;
        this.f3398d = z10;
        this.f3399e = iArr;
    }

    private void a(Spannable spannable, h hVar, int i10, int i11) {
        spannable.setSpan(this.f3395a.a(hVar), i10, i11, 33);
    }

    private static boolean b(Editable editable, KeyEvent keyEvent, boolean z10) {
        j[] jVarArr;
        if (g(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!f(selectionStart, selectionEnd) && (jVarArr = (j[]) editable.getSpans(selectionStart, selectionEnd, j.class)) != null && jVarArr.length > 0) {
            for (j jVar : jVarArr) {
                int spanStart = editable.getSpanStart(jVar);
                int spanEnd = editable.getSpanEnd(jVar);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean c(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        int max;
        int min;
        if (editable != null && inputConnection != null && i10 >= 0 && i11 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (f(selectionStart, selectionEnd)) {
                return false;
            }
            if (z10) {
                max = a.a(editable, selectionStart, Math.max(i10, 0));
                min = a.b(editable, selectionEnd, Math.max(i11, 0));
                if (max == -1 || min == -1) {
                    return false;
                }
            } else {
                max = Math.max(selectionStart - i10, 0);
                min = Math.min(selectionEnd + i11, editable.length());
            }
            j[] jVarArr = (j[]) editable.getSpans(max, min, j.class);
            if (jVarArr != null && jVarArr.length > 0) {
                for (j jVar : jVarArr) {
                    int spanStart = editable.getSpanStart(jVar);
                    int spanEnd = editable.getSpanEnd(jVar);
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

    static boolean d(Editable editable, int i10, KeyEvent keyEvent) {
        boolean b10;
        if (i10 != 67) {
            if (i10 == 112) {
                b10 = b(editable, keyEvent, true);
            }
            return false;
        }
        b10 = b(editable, keyEvent, false);
        if (b10) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            return true;
        }
        return false;
    }

    private boolean e(CharSequence charSequence, int i10, int i11, h hVar) {
        if (hVar.d() == 0) {
            hVar.k(this.f3397c.a(charSequence, i10, i11, hVar.h()));
        }
        return hVar.d() == 2;
    }

    private static boolean f(int i10, int i11) {
        return i10 == -1 || i11 == -1 || i10 != i11;
    }

    private static boolean g(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:100:0x000e, B:103:0x0013, B:105:0x0017, B:107:0x0024, B:9:0x003a, B:11:0x0042, B:13:0x0045, B:15:0x0049, B:17:0x0055, B:19:0x0058, B:23:0x0065, B:29:0x0074, B:30:0x0080, B:34:0x009b, B:60:0x00ab, B:64:0x00b7, B:65:0x00c1, B:47:0x00cb, B:50:0x00d2, B:37:0x00d7, B:39:0x00e2, B:71:0x00e9, B:75:0x00f3, B:78:0x00ff, B:79:0x0104, B:81:0x010d, B:6:0x002f), top: B:99:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ff A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:100:0x000e, B:103:0x0013, B:105:0x0017, B:107:0x0024, B:9:0x003a, B:11:0x0042, B:13:0x0045, B:15:0x0049, B:17:0x0055, B:19:0x0058, B:23:0x0065, B:29:0x0074, B:30:0x0080, B:34:0x009b, B:60:0x00ab, B:64:0x00b7, B:65:0x00c1, B:47:0x00cb, B:50:0x00d2, B:37:0x00d7, B:39:0x00e2, B:71:0x00e9, B:75:0x00f3, B:78:0x00ff, B:79:0x0104, B:81:0x010d, B:6:0x002f), top: B:99:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010d A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #0 {all -> 0x002a, blocks: (B:100:0x000e, B:103:0x0013, B:105:0x0017, B:107:0x0024, B:9:0x003a, B:11:0x0042, B:13:0x0045, B:15:0x0049, B:17:0x0055, B:19:0x0058, B:23:0x0065, B:29:0x0074, B:30:0x0080, B:34:0x009b, B:60:0x00ab, B:64:0x00b7, B:65:0x00c1, B:47:0x00cb, B:50:0x00d2, B:37:0x00d7, B:39:0x00e2, B:71:0x00e9, B:75:0x00f3, B:78:0x00ff, B:79:0x0104, B:81:0x010d, B:6:0x002f), top: B:99:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    CharSequence h(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
        s sVar;
        b bVar;
        s sVar2;
        int codePointAt;
        int i13;
        int a10;
        j[] jVarArr;
        boolean z11 = charSequence instanceof o;
        if (z11) {
            ((o) charSequence).a();
        }
        if (!z11) {
            try {
                if (!(charSequence instanceof Spannable)) {
                    sVar = (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i10 + (-1), i11 + 1, j.class) > i11) ? null : new s(charSequence);
                    if (sVar != null && (jVarArr = (j[]) sVar.getSpans(i10, i11, j.class)) != null && jVarArr.length > 0) {
                        for (j jVar : jVarArr) {
                            int spanStart = sVar.getSpanStart(jVar);
                            int spanEnd = sVar.getSpanEnd(jVar);
                            if (spanStart != i11) {
                                sVar.removeSpan(jVar);
                            }
                            i10 = Math.min(spanStart, i10);
                            i11 = Math.max(spanEnd, i11);
                        }
                    }
                    if (i10 != i11 && i10 < charSequence.length()) {
                        if (i12 != Integer.MAX_VALUE && sVar != null) {
                            i12 -= ((j[]) sVar.getSpans(0, sVar.length(), j.class)).length;
                        }
                        bVar = new b(this.f3396b.f(), this.f3398d, this.f3399e);
                        sVar2 = sVar;
                        codePointAt = Character.codePointAt(charSequence, i10);
                        int i14 = 0;
                        loop1: while (true) {
                            i13 = i10;
                            while (i10 < i11 && i14 < i12) {
                                a10 = bVar.a(codePointAt);
                                if (a10 != 1) {
                                    i13 += Character.charCount(Character.codePointAt(charSequence, i13));
                                    if (i13 < i11) {
                                        codePointAt = Character.codePointAt(charSequence, i13);
                                    }
                                    i10 = i13;
                                } else if (a10 == 2) {
                                    i10 += Character.charCount(codePointAt);
                                    if (i10 < i11) {
                                        codePointAt = Character.codePointAt(charSequence, i10);
                                    }
                                } else if (a10 == 3) {
                                    if (z10 || !e(charSequence, i13, i10, bVar.c())) {
                                        if (sVar2 == null) {
                                            sVar2 = new s((Spannable) new SpannableString(charSequence));
                                        }
                                        a(sVar2, bVar.c(), i13, i10);
                                        i14++;
                                    }
                                }
                            }
                        }
                        if (bVar.e() && i14 < i12 && (z10 || !e(charSequence, i13, i10, bVar.b()))) {
                            if (sVar2 == null) {
                                sVar2 = new s(charSequence);
                            }
                            a(sVar2, bVar.b(), i13, i10);
                        }
                        if (sVar2 != null) {
                            if (z11) {
                                ((o) charSequence).d();
                            }
                            return charSequence;
                        }
                        Spannable b10 = sVar2.b();
                        if (z11) {
                            ((o) charSequence).d();
                        }
                        return b10;
                    }
                    return charSequence;
                }
            } finally {
                if (z11) {
                    ((o) charSequence).d();
                }
            }
        }
        sVar = new s((Spannable) charSequence);
        if (sVar != null) {
            while (r6 < r5) {
            }
        }
        if (i10 != i11) {
            if (i12 != Integer.MAX_VALUE) {
                i12 -= ((j[]) sVar.getSpans(0, sVar.length(), j.class)).length;
            }
            bVar = new b(this.f3396b.f(), this.f3398d, this.f3399e);
            sVar2 = sVar;
            codePointAt = Character.codePointAt(charSequence, i10);
            int i142 = 0;
            loop1: while (true) {
                i13 = i10;
                while (i10 < i11) {
                    a10 = bVar.a(codePointAt);
                    if (a10 != 1) {
                    }
                }
            }
            if (bVar.e()) {
                if (sVar2 == null) {
                }
                a(sVar2, bVar.b(), i13, i10);
            }
            if (sVar2 != null) {
            }
        }
        return charSequence;
    }
}
