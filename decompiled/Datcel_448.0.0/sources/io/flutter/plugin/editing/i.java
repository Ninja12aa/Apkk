package io.flutter.plugin.editing;

import D0.j;
import E0.x;
import J5.B;
import R2.C;
import Y6.l;
import Y6.n;
import Z6.r;
import a7.C0363a;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.text.Selection;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import io.flutter.plugin.platform.o;
import io.flutter.plugin.platform.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i implements e {

    /* renamed from: a, reason: collision with root package name */
    public final View f12748a;

    /* renamed from: b, reason: collision with root package name */
    public final InputMethodManager f12749b;

    /* renamed from: c, reason: collision with root package name */
    public final AutofillManager f12750c;

    /* renamed from: d, reason: collision with root package name */
    public final C f12751d;

    /* renamed from: e, reason: collision with root package name */
    public j f12752e = new j(1, 0, 6);

    /* renamed from: f, reason: collision with root package name */
    public l f12753f;

    /* renamed from: g, reason: collision with root package name */
    public SparseArray f12754g;

    /* renamed from: h, reason: collision with root package name */
    public f f12755h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f12756i;

    /* renamed from: j, reason: collision with root package name */
    public InputConnection f12757j;

    /* renamed from: k, reason: collision with root package name */
    public final p f12758k;
    public final o l;
    public Rect m;

    /* renamed from: n, reason: collision with root package name */
    public final ImeSyncDeferringInsetsCallback f12759n;

    /* renamed from: o, reason: collision with root package name */
    public n f12760o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f12761p;

    public i(View view, C c3, x xVar, p pVar, o oVar) {
        this.f12748a = view;
        this.f12755h = new f(null, view);
        this.f12749b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26) {
            this.f12750c = D3.b.h(view.getContext().getSystemService(D3.b.i()));
        } else {
            this.f12750c = null;
        }
        if (i9 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view);
            this.f12759n = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
            imeSyncDeferringInsetsCallback.setImeVisibilityListener(new Y6.f(this, 17));
        }
        this.f12751d = c3;
        c3.f5718c = new C0363a(this, 14);
        ((r) c3.f5717b).a("TextInputClient.requestExistingInputState", null, null);
        this.f12758k = pVar;
        pVar.f12836t = this;
        this.l = oVar;
        oVar.f12811f = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
    
        if (r10 == r0.f8095e) goto L44;
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // io.flutter.plugin.editing.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z8) {
        AutofillManager autofillManager;
        AutofillValue forText;
        if (z8) {
            String fVar = this.f12755h.toString();
            if (Build.VERSION.SDK_INT >= 26 && (autofillManager = this.f12750c) != null && this.f12754g != null) {
                int hashCode = ((String) this.f12753f.f8086j.f3830b).hashCode();
                forText = AutofillValue.forText(fVar);
                autofillManager.notifyValueChanged(this.f12748a, hashCode, forText);
            }
        }
        f fVar2 = this.f12755h;
        fVar2.getClass();
        int selectionStart = Selection.getSelectionStart(fVar2);
        f fVar3 = this.f12755h;
        fVar3.getClass();
        int selectionEnd = Selection.getSelectionEnd(fVar3);
        f fVar4 = this.f12755h;
        fVar4.getClass();
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(fVar4);
        f fVar5 = this.f12755h;
        fVar5.getClass();
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(fVar5);
        f fVar6 = this.f12755h;
        fVar6.getClass();
        ArrayList arrayList = fVar6.f12728e;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        if (this.f12760o != null) {
            if (this.f12755h.toString().equals(this.f12760o.f8091a)) {
                n nVar = this.f12760o;
                if (selectionStart == nVar.f8092b) {
                    if (selectionEnd == nVar.f8093c) {
                        if (composingSpanStart == nVar.f8094d) {
                        }
                    }
                }
            }
            this.f12755h.toString();
            boolean z9 = this.f12753f.f8081e;
            C c3 = this.f12751d;
            if (z9) {
                int i9 = this.f12752e.f1283c;
                c3.getClass();
                arrayList2.size();
                HashMap hashMap = new HashMap();
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    h hVar = (h) it.next();
                    hVar.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("oldText", hVar.f12740a.toString());
                        jSONObject.put("deltaText", hVar.f12741b.toString());
                        jSONObject.put("deltaStart", hVar.f12742c);
                        jSONObject.put("deltaEnd", hVar.f12743d);
                        jSONObject.put("selectionBase", hVar.f12744e);
                        jSONObject.put("selectionExtent", hVar.f12745f);
                        jSONObject.put("composingBase", hVar.f12746g);
                        jSONObject.put("composingExtent", hVar.f12747h);
                    } catch (JSONException e9) {
                        Log.e("TextEditingDelta", "unable to create JSONObject: " + e9);
                    }
                    jSONArray.put(jSONObject);
                }
                hashMap.put("deltas", jSONArray);
                ((r) c3.f5717b).a("TextInputClient.updateEditingStateWithDeltas", Arrays.asList(Integer.valueOf(i9), hashMap), null);
                this.f12755h.f12728e.clear();
            } else {
                int i10 = this.f12752e.f1283c;
                String fVar7 = this.f12755h.toString();
                c3.getClass();
                ((r) c3.f5717b).a("TextInputClient.updateEditingState", Arrays.asList(Integer.valueOf(i10), C.g(fVar7, selectionStart, selectionEnd, composingSpanStart, composingSpanEnd)), null);
            }
            this.f12760o = new n(this.f12755h.toString(), selectionStart, selectionEnd, composingSpanStart, composingSpanEnd);
            return;
        }
        this.f12755h.f12728e.clear();
    }

    public final void b(int i9) {
        j jVar = this.f12752e;
        int i10 = jVar.f1282b;
        if ((i10 == 3 || i10 == 4) && jVar.f1283c == i9) {
            this.f12752e = new j(1, 0, 6);
            d();
            View view = this.f12748a;
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            InputMethodManager inputMethodManager = this.f12749b;
            inputMethodManager.hideSoftInputFromWindow(applicationWindowToken, 0);
            inputMethodManager.restartInput(view);
            this.f12756i = false;
        }
    }

    public final void c() {
        this.f12758k.f12836t = null;
        this.l.f12811f = null;
        this.f12751d.f5718c = null;
        d();
        this.f12755h.e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.f12759n;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    public final void d() {
        AutofillManager autofillManager;
        l lVar;
        B b9;
        if (Build.VERSION.SDK_INT < 26 || (autofillManager = this.f12750c) == null || (lVar = this.f12753f) == null || (b9 = lVar.f8086j) == null || this.f12754g == null) {
            return;
        }
        autofillManager.notifyViewExited(this.f12748a, ((String) b9.f3830b).hashCode());
    }

    public final void e(l lVar) {
        B b9;
        AutofillValue forText;
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (lVar == null || (b9 = lVar.f8086j) == null) {
            this.f12754g = null;
            return;
        }
        SparseArray sparseArray = new SparseArray();
        this.f12754g = sparseArray;
        l[] lVarArr = lVar.l;
        if (lVarArr == null) {
            sparseArray.put(((String) b9.f3830b).hashCode(), lVar);
            return;
        }
        for (l lVar2 : lVarArr) {
            B b10 = lVar2.f8086j;
            if (b10 != null) {
                SparseArray sparseArray2 = this.f12754g;
                String str = (String) b10.f3830b;
                sparseArray2.put(str.hashCode(), lVar2);
                AutofillManager autofillManager = this.f12750c;
                int hashCode = str.hashCode();
                forText = AutofillValue.forText(((n) b10.f3832d).f8091a);
                autofillManager.notifyValueChanged(this.f12748a, hashCode, forText);
            }
        }
    }
}
