package io.flutter.plugin.editing;

import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import f5.C0976Q;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends SpannableStringBuilder {

    /* renamed from: H, reason: collision with root package name */
    public int f7839H = 0;

    /* renamed from: L, reason: collision with root package name */
    public int f7840L = 0;

    /* renamed from: M, reason: collision with root package name */
    public final ArrayList f7841M = new ArrayList();

    /* renamed from: Q, reason: collision with root package name */
    public final ArrayList f7842Q = new ArrayList();

    /* renamed from: X, reason: collision with root package name */
    public final ArrayList f7843X = new ArrayList();

    /* renamed from: Y, reason: collision with root package name */
    public String f7844Y;

    /* renamed from: Z, reason: collision with root package name */
    public String f7845Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f7846a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f7847b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f7848c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f7849d0;

    /* renamed from: e0, reason: collision with root package name */
    public final e f7850e0;

    public g(C0976Q c0976q, View view) {
        this.f7850e0 = new e(view, this);
        if (c0976q != null) {
            f(c0976q);
        }
    }

    public final void a(f fVar) {
        if (this.f7840L > 0) {
            Log.e("ListenableEditingState", "adding a listener " + fVar.toString() + " in a listener callback");
        }
        if (this.f7839H > 0) {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            this.f7842Q.add(fVar);
        } else {
            this.f7841M.add(fVar);
        }
    }

    public final void b() {
        this.f7839H++;
        if (this.f7840L > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f7839H == 1 && !this.f7841M.isEmpty()) {
            this.f7845Z = toString();
            this.f7846a0 = Selection.getSelectionStart(this);
            this.f7847b0 = Selection.getSelectionEnd(this);
            this.f7848c0 = BaseInputConnection.getComposingSpanStart(this);
            this.f7849d0 = BaseInputConnection.getComposingSpanEnd(this);
        }
    }

    public final void c() {
        boolean z3;
        int i6 = this.f7839H;
        if (i6 == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList = this.f7841M;
        ArrayList arrayList2 = this.f7842Q;
        if (i6 == 1) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                f fVar = (f) it.next();
                this.f7840L++;
                fVar.a(true);
                this.f7840L--;
            }
            if (!arrayList.isEmpty()) {
                arrayList.size();
                boolean z4 = !toString().equals(this.f7845Z);
                boolean z6 = false;
                if (this.f7846a0 == Selection.getSelectionStart(this) && this.f7847b0 == Selection.getSelectionEnd(this)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (this.f7848c0 != BaseInputConnection.getComposingSpanStart(this) || this.f7849d0 != BaseInputConnection.getComposingSpanEnd(this)) {
                    z6 = true;
                }
                d(z4, z3, z6);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.f7839H--;
    }

    public final void d(boolean z3, boolean z4, boolean z6) {
        if (z3 || z4 || z6) {
            Iterator it = this.f7841M.iterator();
            while (it.hasNext()) {
                f fVar = (f) it.next();
                this.f7840L++;
                fVar.a(z3);
                this.f7840L--;
            }
        }
    }

    public final void e(f fVar) {
        if (this.f7840L > 0) {
            Log.e("ListenableEditingState", "removing a listener " + fVar.toString() + " in a listener callback");
        }
        this.f7841M.remove(fVar);
        if (this.f7839H > 0) {
            this.f7842Q.remove(fVar);
        }
    }

    public final void f(C0976Q c0976q) {
        b();
        replace(0, length(), (CharSequence) c0976q.f7532a);
        int i6 = c0976q.f7533b;
        if (i6 >= 0) {
            Selection.setSelection(this, i6, c0976q.f7534c);
        } else {
            Selection.removeSelection(this);
        }
        int i7 = c0976q.f7535d;
        int i8 = c0976q.f7536e;
        if (i7 >= 0 && i7 < i8) {
            this.f7850e0.setComposingRegion(i7, i8);
        } else {
            BaseInputConnection.removeComposingSpans(this);
        }
        this.f7843X.clear();
        c();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [io.flutter.plugin.editing.j, java.lang.Object] */
    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i6, int i7, int i8) {
        super.setSpan(obj, i6, i7, i8);
        String gVar = toString();
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        ?? obj2 = new Object();
        obj2.f7861e = selectionStart;
        obj2.f7862f = selectionEnd;
        obj2.f7863g = composingSpanStart;
        obj2.f7864h = composingSpanEnd;
        obj2.f7857a = gVar;
        obj2.f7858b = "";
        obj2.f7859c = -1;
        obj2.f7860d = -1;
        this.f7843X.add(obj2);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final String toString() {
        String str = this.f7844Y;
        if (str != null) {
            return str;
        }
        String spannableStringBuilder = super.toString();
        this.f7844Y = spannableStringBuilder;
        return spannableStringBuilder;
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [io.flutter.plugin.editing.j, java.lang.Object] */
    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i6, int i7, CharSequence charSequence, int i8, int i9) {
        if (this.f7840L > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String gVar = toString();
        int i10 = i7 - i6;
        boolean z3 = i10 != i9 - i8;
        for (int i11 = 0; i11 < i10 && !z3; i11++) {
            z3 |= charAt(i6 + i11) != charSequence.charAt(i8 + i11);
        }
        if (z3) {
            this.f7844Y = null;
        }
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder replace = super.replace(i6, i7, charSequence, i8, i9);
        int selectionStart2 = Selection.getSelectionStart(this);
        int selectionEnd2 = Selection.getSelectionEnd(this);
        int composingSpanStart2 = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd2 = BaseInputConnection.getComposingSpanEnd(this);
        ?? obj = new Object();
        obj.f7861e = selectionStart2;
        obj.f7862f = selectionEnd2;
        obj.f7863g = composingSpanStart2;
        obj.f7864h = composingSpanEnd2;
        String charSequence2 = charSequence.toString();
        obj.f7857a = gVar;
        obj.f7858b = charSequence2;
        obj.f7859c = i6;
        obj.f7860d = i7;
        this.f7843X.add(obj);
        if (this.f7839H > 0) {
            return replace;
        }
        d(z3, (Selection.getSelectionStart(this) == selectionStart && Selection.getSelectionEnd(this) == selectionEnd) ? false : true, (BaseInputConnection.getComposingSpanStart(this) == composingSpanStart && BaseInputConnection.getComposingSpanEnd(this) == composingSpanEnd) ? false : true);
        return replace;
    }
}
