package io.flutter.plugin.editing;

import Y6.n;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class f extends SpannableStringBuilder {

    /* renamed from: a, reason: collision with root package name */
    public int f12724a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f12725b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f12726c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f12727d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f12728e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public String f12729f;

    /* renamed from: t, reason: collision with root package name */
    public String f12730t;

    /* renamed from: u, reason: collision with root package name */
    public int f12731u;

    /* renamed from: v, reason: collision with root package name */
    public int f12732v;

    /* renamed from: w, reason: collision with root package name */
    public int f12733w;

    /* renamed from: x, reason: collision with root package name */
    public int f12734x;

    /* renamed from: y, reason: collision with root package name */
    public final d f12735y;

    public f(n nVar, View view) {
        this.f12735y = new d(view, this);
        if (nVar != null) {
            f(nVar);
        }
    }

    public final void a(e eVar) {
        if (this.f12725b > 0) {
            Log.e("ListenableEditingState", "adding a listener " + eVar.toString() + " in a listener callback");
        }
        if (this.f12724a <= 0) {
            this.f12726c.add(eVar);
        } else {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            this.f12727d.add(eVar);
        }
    }

    public final void b() {
        this.f12724a++;
        if (this.f12725b > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f12724a != 1 || this.f12726c.isEmpty()) {
            return;
        }
        this.f12730t = toString();
        this.f12731u = Selection.getSelectionStart(this);
        this.f12732v = Selection.getSelectionEnd(this);
        this.f12733w = BaseInputConnection.getComposingSpanStart(this);
        this.f12734x = BaseInputConnection.getComposingSpanEnd(this);
    }

    public final void c() {
        int i9 = this.f12724a;
        if (i9 == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList = this.f12726c;
        ArrayList arrayList2 = this.f12727d;
        if (i9 == 1) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                this.f12725b++;
                eVar.a(true);
                this.f12725b--;
            }
            if (!arrayList.isEmpty()) {
                arrayList.size();
                d(!toString().equals(this.f12730t), (this.f12731u == Selection.getSelectionStart(this) && this.f12732v == Selection.getSelectionEnd(this)) ? false : true, (this.f12733w == BaseInputConnection.getComposingSpanStart(this) && this.f12734x == BaseInputConnection.getComposingSpanEnd(this)) ? false : true);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.f12724a--;
    }

    public final void d(boolean z8, boolean z9, boolean z10) {
        if (z8 || z9 || z10) {
            Iterator it = this.f12726c.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                this.f12725b++;
                eVar.a(z8);
                this.f12725b--;
            }
        }
    }

    public final void e(e eVar) {
        if (this.f12725b > 0) {
            Log.e("ListenableEditingState", "removing a listener " + eVar.toString() + " in a listener callback");
        }
        this.f12726c.remove(eVar);
        if (this.f12724a > 0) {
            this.f12727d.remove(eVar);
        }
    }

    public final void f(n nVar) {
        int i9;
        b();
        replace(0, length(), (CharSequence) nVar.f8091a);
        int i10 = nVar.f8092b;
        if (i10 >= 0) {
            Selection.setSelection(this, i10, nVar.f8093c);
        } else {
            Selection.removeSelection(this);
        }
        int i11 = nVar.f8094d;
        if (i11 < 0 || i11 >= (i9 = nVar.f8095e)) {
            BaseInputConnection.removeComposingSpans(this);
        } else {
            this.f12735y.setComposingRegion(i11, i9);
        }
        this.f12728e.clear();
        c();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i9, int i10, int i11) {
        super.setSpan(obj, i9, i10, i11);
        ArrayList arrayList = this.f12728e;
        String fVar = toString();
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        h hVar = new h();
        hVar.f12744e = selectionStart;
        hVar.f12745f = selectionEnd;
        hVar.f12746g = composingSpanStart;
        hVar.f12747h = composingSpanEnd;
        hVar.f12740a = fVar;
        hVar.f12741b = StringUtils.EMPTY;
        hVar.f12742c = -1;
        hVar.f12743d = -1;
        arrayList.add(hVar);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final String toString() {
        String str = this.f12729f;
        if (str != null) {
            return str;
        }
        String spannableStringBuilder = super.toString();
        this.f12729f = spannableStringBuilder;
        return spannableStringBuilder;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i9, int i10, CharSequence charSequence, int i11, int i12) {
        if (this.f12725b > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String fVar = toString();
        int i13 = i10 - i9;
        boolean z8 = i13 != i12 - i11;
        for (int i14 = 0; i14 < i13 && !z8; i14++) {
            z8 |= charAt(i9 + i14) != charSequence.charAt(i11 + i14);
        }
        if (z8) {
            this.f12729f = null;
        }
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder replace = super.replace(i9, i10, charSequence, i11, i12);
        ArrayList arrayList = this.f12728e;
        int selectionStart2 = Selection.getSelectionStart(this);
        int selectionEnd2 = Selection.getSelectionEnd(this);
        int composingSpanStart2 = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd2 = BaseInputConnection.getComposingSpanEnd(this);
        h hVar = new h();
        hVar.f12744e = selectionStart2;
        hVar.f12745f = selectionEnd2;
        hVar.f12746g = composingSpanStart2;
        hVar.f12747h = composingSpanEnd2;
        String charSequence2 = charSequence.toString();
        hVar.f12740a = fVar;
        hVar.f12741b = charSequence2;
        hVar.f12742c = i9;
        hVar.f12743d = i10;
        arrayList.add(hVar);
        if (this.f12724a > 0) {
            return replace;
        }
        d(z8, (Selection.getSelectionStart(this) == selectionStart && Selection.getSelectionEnd(this) == selectionEnd) ? false : true, (BaseInputConnection.getComposingSpanStart(this) == composingSpanStart && BaseInputConnection.getComposingSpanEnd(this) == composingSpanEnd) ? false : true);
        return replace;
    }
}
