package androidx.emoji2.text;

import U0.i;
import U0.j;
import U0.k;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: EmojiProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final androidx.emoji2.text.d.j f14865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final h f14866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final androidx.emoji2.text.d.e f14867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f14868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f14869e;

    /* JADX INFO: compiled from: EmojiProcessor.java */
    public static class a implements b<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k f14870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.emoji2.text.d.j f14871b;

        public a(k kVar, androidx.emoji2.text.d.j jVar) {
            this.f14870a = kVar;
            this.f14871b = jVar;
        }

        @Override // androidx.emoji2.text.f.b
        public final boolean a(@NonNull CharSequence charSequence, int i10, int i11, i iVar) {
            if ((iVar.f8260c & 4) > 0) {
                return true;
            }
            if (this.f14870a == null) {
                this.f14870a = new k(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            ((androidx.emoji2.text.d.C0190d) this.f14871b).getClass();
            this.f14870a.setSpan(new j(iVar), i10, i11, 33);
            return true;
        }

        @Override // androidx.emoji2.text.f.b
        public final k b() {
            return this.f14870a;
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    public interface b<T> {
        boolean a(@NonNull CharSequence charSequence, int i10, int i11, i iVar);

        T b();
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    public static class c implements b<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14872a;

        public c(String str) {
            this.f14872a = str;
        }

        @Override // androidx.emoji2.text.f.b
        public final boolean a(@NonNull CharSequence charSequence, int i10, int i11, i iVar) {
            if (!TextUtils.equals(charSequence.subSequence(i10, i11), this.f14872a)) {
                return true;
            }
            iVar.f8260c = (iVar.f8260c & 3) | 4;
            return false;
        }

        @Override // androidx.emoji2.text.f.b
        public final c b() {
            return this;
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14873a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h.a f14874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h.a f14875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public h.a f14876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f14879g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int[] f14880h;

        public d(h.a aVar, boolean z10, int[] iArr) {
            this.f14874b = aVar;
            this.f14875c = aVar;
            this.f14879g = z10;
            this.f14880h = iArr;
        }

        public final void a() {
            this.f14873a = 1;
            this.f14875c = this.f14874b;
            this.f14878f = 0;
        }

        public final boolean b() {
            int[] iArr;
            V0.a aVarC = this.f14875c.f14895b.c();
            int iA = aVarC.a(6);
            if ((iA == 0 || aVarC.f8417b.get(iA + aVarC.f8416a) == 0) && this.f14877e != 65039) {
                return this.f14879g && ((iArr = this.f14880h) == null || Arrays.binarySearch(iArr, this.f14875c.f14895b.a(0)) < 0);
            }
            return true;
        }
    }

    public f(@NonNull h hVar, @NonNull androidx.emoji2.text.d.j jVar, @NonNull androidx.emoji2.text.d.e eVar, boolean z10, int[] iArr, @NonNull Set<int[]> set) {
        this.f14865a = jVar;
        this.f14866b = hVar;
        this.f14867c = eVar;
        this.f14868d = z10;
        this.f14869e = iArr;
        if (set.isEmpty()) {
            return;
        }
        for (int[] iArr2 : set) {
            String str = new String(iArr2, 0, iArr2.length);
            c(str, 0, str.length(), 1, true, new c(str));
        }
    }

    public static boolean a(@NonNull Editable editable, @NonNull KeyEvent keyEvent, boolean z10) {
        U0.f[] fVarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (fVarArr = (U0.f[]) editable.getSpans(selectionStart, selectionEnd, U0.f.class)) != null && fVarArr.length > 0) {
            for (U0.f fVar : fVarArr) {
                int spanStart = editable.getSpanStart(fVar);
                int spanEnd = editable.getSpanEnd(fVar);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(CharSequence charSequence, int i10, int i11, i iVar) {
        if ((iVar.f8260c & 3) == 0) {
            androidx.emoji2.text.d.e eVar = this.f14867c;
            V0.a aVarC = iVar.c();
            int iA = aVarC.a(8);
            if (iA != 0) {
                aVarC.f8417b.getShort(iA + aVarC.f8416a);
            }
            androidx.emoji2.text.b bVar = (androidx.emoji2.text.b) eVar;
            bVar.getClass();
            ThreadLocal<StringBuilder> threadLocal = androidx.emoji2.text.b.f14841b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb2 = threadLocal.get();
            sb2.setLength(0);
            while (i10 < i11) {
                sb2.append(charSequence.charAt(i10));
                i10++;
            }
            TextPaint textPaint = bVar.f14842a;
            String string = sb2.toString();
            int i12 = p318u0.c.f36480a;
            boolean zA = u0.c.a.a(textPaint, string);
            int i13 = iVar.f8260c & 4;
            iVar.f8260c = zA ? i13 | 2 : i13 | 1;
        }
        return (iVar.f8260c & 3) == 2;
    }

    public final <T> T c(@NonNull CharSequence charSequence, int i10, int i11, int i12, boolean z10, b<T> bVar) {
        int i13;
        char c10;
        d dVar = new d(this.f14866b.f14892c, this.f14868d, this.f14869e);
        int iCodePointAt = Character.codePointAt(charSequence, i10);
        boolean zA = true;
        int i14 = 0;
        int iCharCount = i10;
        loop0: while (true) {
            i13 = iCharCount;
            while (true) {
                if (iCharCount < i11 && i14 < i12 && zA) {
                    SparseArray<h.a> sparseArray = dVar.f14875c.f14894a;
                    h.a aVar = sparseArray == null ? null : sparseArray.get(iCodePointAt);
                    if (dVar.f14873a == 2) {
                        if (aVar != null) {
                            dVar.f14875c = aVar;
                            dVar.f14878f++;
                        } else {
                            if (iCodePointAt == 65038) {
                                dVar.a();
                            } else if (iCodePointAt != 65039) {
                                h.a aVar2 = dVar.f14875c;
                                if (aVar2.f14895b != null) {
                                    if (dVar.f14878f != 1) {
                                        dVar.f14876d = aVar2;
                                        dVar.a();
                                    } else if (dVar.b()) {
                                        dVar.f14876d = dVar.f14875c;
                                        dVar.a();
                                    } else {
                                        dVar.a();
                                    }
                                    c10 = 3;
                                } else {
                                    dVar.a();
                                }
                            }
                            c10 = 1;
                        }
                        c10 = 2;
                    } else if (aVar == null) {
                        dVar.a();
                        c10 = 1;
                    } else {
                        dVar.f14873a = 2;
                        dVar.f14875c = aVar;
                        dVar.f14878f = 1;
                        c10 = 2;
                    }
                    dVar.f14877e = iCodePointAt;
                    if (c10 == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i13)) + i13;
                        if (iCharCount >= i11) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c10 == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i11) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c10 == 3) {
                        if (!z10 && b(charSequence, i13, iCharCount, dVar.f14876d.f14895b)) {
                            break;
                        }
                        zA = bVar.a(charSequence, i13, iCharCount, dVar.f14876d.f14895b);
                        i14++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (dVar.f14873a == 2 && dVar.f14875c.f14895b != null && ((dVar.f14878f > 1 || dVar.b()) && i14 < i12 && zA && (z10 || !b(charSequence, i13, iCharCount, dVar.f14875c.f14895b)))) {
            bVar.a(charSequence, i13, iCharCount, dVar.f14875c.f14895b);
        }
        return bVar.b();
    }
}
