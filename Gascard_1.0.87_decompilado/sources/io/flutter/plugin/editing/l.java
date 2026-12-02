package io.flutter.plugin.editing;

import O3.y;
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
import f5.C0966G;
import f5.C0973N;
import f5.C0976Q;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.t;
import io.flutter.plugin.platform.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements f {

    /* renamed from: a, reason: collision with root package name */
    public final View f7865a;

    /* renamed from: b, reason: collision with root package name */
    public final InputMethodManager f7866b;

    /* renamed from: c, reason: collision with root package name */
    public final AutofillManager f7867c;

    /* renamed from: d, reason: collision with root package name */
    public final V0.a f7868d;

    /* renamed from: e, reason: collision with root package name */
    public D3.b f7869e = new D3.b(0, k.NO_TARGET);

    /* renamed from: f, reason: collision with root package name */
    public C0973N f7870f;

    /* renamed from: g, reason: collision with root package name */
    public SparseArray f7871g;

    /* renamed from: h, reason: collision with root package name */
    public g f7872h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f7873i;
    public InputConnection j;

    /* renamed from: k, reason: collision with root package name */
    public final u f7874k;

    /* renamed from: l, reason: collision with root package name */
    public final t f7875l;

    /* renamed from: m, reason: collision with root package name */
    public Rect f7876m;

    /* renamed from: n, reason: collision with root package name */
    public final ImeSyncDeferringInsetsCallback f7877n;

    /* renamed from: o, reason: collision with root package name */
    public C0976Q f7878o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f7879p;

    public l(View view, V0.a aVar, C0966G c0966g, u uVar, t tVar) {
        this.f7865a = view;
        this.f7872h = new g(null, view);
        this.f7866b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            this.f7867c = B1.a.f(view.getContext().getSystemService(B1.a.g()));
        } else {
            this.f7867c = null;
        }
        if (i6 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view);
            this.f7877n = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
            imeSyncDeferringInsetsCallback.setImeVisibilityListener(new Q3.c(29, this));
        }
        this.f7868d = aVar;
        aVar.f4559M = new F3.j(this);
        ((MethodChannel) aVar.f4558L).a("TextInputClient.requestExistingInputState", null, null);
        this.f7874k = uVar;
        uVar.f7969Z = this;
        this.f7875l = tVar;
        tVar.f7951Y = this;
    }

    public static void b(l lVar) {
        View view = lVar.f7865a;
        if (Build.VERSION.SDK_INT >= 26 && lVar.f7867c != null && lVar.f7871g != null) {
            String str = (String) lVar.f7870f.j.f3284H;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect(lVar.f7876m);
            rect.offset(iArr[0], iArr[1]);
            lVar.f7867c.notifyViewEntered(view, str.hashCode(), rect);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0084, code lost:
    
        if (r7 == r0.f7536e) goto L44;
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // io.flutter.plugin.editing.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z3) {
        AutofillManager autofillManager;
        if (z3) {
            String gVar = this.f7872h.toString();
            if (Build.VERSION.SDK_INT >= 26 && (autofillManager = this.f7867c) != null && this.f7871g != null) {
                autofillManager.notifyValueChanged(this.f7865a, ((String) this.f7870f.j.f3284H).hashCode(), AutofillValue.forText(gVar));
            }
        }
        g gVar2 = this.f7872h;
        gVar2.getClass();
        int selectionStart = Selection.getSelectionStart(gVar2);
        g gVar3 = this.f7872h;
        gVar3.getClass();
        int selectionEnd = Selection.getSelectionEnd(gVar3);
        g gVar4 = this.f7872h;
        gVar4.getClass();
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(gVar4);
        g gVar5 = this.f7872h;
        gVar5.getClass();
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(gVar5);
        g gVar6 = this.f7872h;
        gVar6.getClass();
        ArrayList arrayList = gVar6.f7843X;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        if (this.f7878o != null) {
            if (this.f7872h.toString().equals(this.f7878o.f7532a)) {
                C0976Q c0976q = this.f7878o;
                if (selectionStart == c0976q.f7533b) {
                    if (selectionEnd == c0976q.f7534c) {
                        if (composingSpanStart == c0976q.f7535d) {
                        }
                    }
                }
            }
            this.f7872h.toString();
            boolean z4 = this.f7870f.f7521e;
            V0.a aVar = this.f7868d;
            if (z4) {
                int i6 = this.f7869e.f747a;
                aVar.getClass();
                arrayList2.size();
                HashMap hashMap = new HashMap();
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    j jVar = (j) it.next();
                    jVar.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("oldText", jVar.f7857a.toString());
                        jSONObject.put("deltaText", jVar.f7858b.toString());
                        jSONObject.put("deltaStart", jVar.f7859c);
                        jSONObject.put("deltaEnd", jVar.f7860d);
                        jSONObject.put("selectionBase", jVar.f7861e);
                        jSONObject.put("selectionExtent", jVar.f7862f);
                        jSONObject.put("composingBase", jVar.f7863g);
                        jSONObject.put("composingExtent", jVar.f7864h);
                    } catch (JSONException e5) {
                        Log.e("TextEditingDelta", "unable to create JSONObject: " + e5);
                    }
                    jSONArray.put(jSONObject);
                }
                hashMap.put("deltas", jSONArray);
                ((MethodChannel) aVar.f4558L).a("TextInputClient.updateEditingStateWithDeltas", Arrays.asList(Integer.valueOf(i6), hashMap), null);
                this.f7872h.f7843X.clear();
            } else {
                int i7 = this.f7869e.f747a;
                String gVar7 = this.f7872h.toString();
                aVar.getClass();
                ((MethodChannel) aVar.f4558L).a("TextInputClient.updateEditingState", Arrays.asList(Integer.valueOf(i7), V0.a.P(gVar7, selectionStart, selectionEnd, composingSpanStart, composingSpanEnd)), null);
            }
            this.f7878o = new C0976Q(this.f7872h.toString(), selectionStart, selectionEnd, composingSpanStart, composingSpanEnd);
            return;
        }
        this.f7872h.f7843X.clear();
    }

    public final void c(SparseArray sparseArray) {
        C0973N c0973n;
        y yVar;
        y yVar2;
        if (Build.VERSION.SDK_INT >= 26 && (c0973n = this.f7870f) != null && this.f7871g != null && (yVar = c0973n.j) != null) {
            HashMap hashMap = new HashMap();
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                C0973N c0973n2 = (C0973N) this.f7871g.get(sparseArray.keyAt(i6));
                if (c0973n2 != null && (yVar2 = c0973n2.j) != null) {
                    String charSequence = ((AutofillValue) sparseArray.valueAt(i6)).getTextValue().toString();
                    C0976Q c0976q = new C0976Q(charSequence, charSequence.length(), charSequence.length(), -1, -1);
                    if (((String) yVar2.f3284H).equals((String) yVar.f3284H)) {
                        this.f7872h.f(c0976q);
                    } else {
                        hashMap.put((String) yVar2.f3284H, c0976q);
                    }
                }
            }
            int i7 = this.f7869e.f747a;
            V0.a aVar = this.f7868d;
            aVar.getClass();
            hashMap.size();
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry : hashMap.entrySet()) {
                C0976Q c0976q2 = (C0976Q) entry.getValue();
                hashMap2.put((String) entry.getKey(), V0.a.P(c0976q2.f7532a, c0976q2.f7533b, c0976q2.f7534c, -1, -1));
            }
            ((MethodChannel) aVar.f4558L).a("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i7), hashMap2), null);
        }
    }

    public final void d(int i6) {
        D3.b bVar = this.f7869e;
        k kVar = (k) bVar.f748b;
        if ((kVar == k.VIRTUAL_DISPLAY_PLATFORM_VIEW || kVar == k.PHYSICAL_DISPLAY_PLATFORM_VIEW) && bVar.f747a == i6) {
            this.f7869e = new D3.b(0, k.NO_TARGET);
            f();
            View view = this.f7865a;
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            InputMethodManager inputMethodManager = this.f7866b;
            inputMethodManager.hideSoftInputFromWindow(applicationWindowToken, 0);
            inputMethodManager.restartInput(view);
            this.f7873i = false;
        }
    }

    public final void e() {
        this.f7874k.f7969Z = null;
        this.f7875l.f7951Y = null;
        this.f7868d.f4559M = null;
        f();
        this.f7872h.e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.f7877n;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    public final void f() {
        AutofillManager autofillManager;
        C0973N c0973n;
        y yVar;
        if (Build.VERSION.SDK_INT >= 26 && (autofillManager = this.f7867c) != null && (c0973n = this.f7870f) != null && (yVar = c0973n.j) != null && this.f7871g != null) {
            autofillManager.notifyViewExited(this.f7865a, ((String) yVar.f3284H).hashCode());
        }
    }

    public final void g(C0973N c0973n) {
        y yVar;
        if (Build.VERSION.SDK_INT >= 26) {
            if (c0973n != null && (yVar = c0973n.j) != null) {
                C0973N[] c0973nArr = c0973n.f7527l;
                SparseArray sparseArray = new SparseArray();
                this.f7871g = sparseArray;
                if (c0973nArr == null) {
                    sparseArray.put(((String) yVar.f3284H).hashCode(), c0973n);
                    return;
                }
                for (C0973N c0973n2 : c0973nArr) {
                    y yVar2 = c0973n2.j;
                    if (yVar2 != null) {
                        String str = (String) yVar2.f3284H;
                        this.f7871g.put(str.hashCode(), c0973n2);
                        this.f7867c.notifyValueChanged(this.f7865a, str.hashCode(), AutofillValue.forText(((C0976Q) yVar2.f3286M).f7532a));
                    }
                }
                return;
            }
            this.f7871g = null;
        }
    }
}
