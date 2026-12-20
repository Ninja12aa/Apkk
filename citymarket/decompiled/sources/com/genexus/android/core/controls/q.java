package com.genexus.android.core.controls;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.controls.q1;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.medallia.digital.mobilesdk.j3;
import d3.a;
import g3.q;
import g4.d;
import g4.i;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class q extends androidx.appcompat.widget.e implements c1, d3.g, d3.f, d3.a, d3.l, d3.d, d3.j, d3.i {

    /* renamed from: x, reason: collision with root package name */
    private static final Set f6921x = x3.v.g("OnRequest", "Incremental");

    /* renamed from: a, reason: collision with root package name */
    protected int f6922a;

    /* renamed from: b, reason: collision with root package name */
    private d5.c f6923b;

    /* renamed from: c, reason: collision with root package name */
    protected k3.w f6924c;

    /* renamed from: d, reason: collision with root package name */
    private g4.i f6925d;

    /* renamed from: e, reason: collision with root package name */
    private g4.d f6926e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6927f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6928g;

    /* renamed from: h, reason: collision with root package name */
    private String f6929h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f6930i;

    /* renamed from: j, reason: collision with root package name */
    private String f6931j;

    /* renamed from: k, reason: collision with root package name */
    private p3.j f6932k;

    /* renamed from: l, reason: collision with root package name */
    private p3.r f6933l;

    /* renamed from: m, reason: collision with root package name */
    private g f6934m;

    /* renamed from: n, reason: collision with root package name */
    private String f6935n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f6936o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f6937p;

    /* renamed from: q, reason: collision with root package name */
    private q1 f6938q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f6939r;

    /* renamed from: s, reason: collision with root package name */
    private d3.h f6940s;

    /* renamed from: t, reason: collision with root package name */
    private final q1.b f6941t;

    /* renamed from: u, reason: collision with root package name */
    private final TextView.OnEditorActionListener f6942u;

    /* renamed from: v, reason: collision with root package name */
    private final Runnable f6943v;

    /* renamed from: w, reason: collision with root package name */
    private final TextWatcher f6944w;

    class a implements q1.b {
        a() {
        }

        @Override // com.genexus.android.core.controls.q1.b
        public void a() {
            q.this.f6923b.p().f().T(null);
            q.this.S();
        }

        @Override // com.genexus.android.core.controls.q1.b
        public void b(Intent intent) {
            q.this.f6923b.p().f().T(q.this);
            q.this.f6923b.p().e().startActivityForResult(intent, 2122);
            ActivityHelper.R(true);
            q.this.S();
        }
    }

    class b implements TextView.OnEditorActionListener {

        class a implements d.a {
            a() {
            }

            @Override // g4.d.a
            public void a(d3.m mVar) {
                q.this.f6923b.q(q.this.f6935n, new d5.b(q.this));
            }
        }

        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            int i11 = i10 & j3.f23711c;
            if (i11 == 0 || (i11 >= 2 && i11 <= 7)) {
                q.this.dismissDropDown();
            }
            boolean z10 = i11 == 5 || i11 == 7;
            if (q.this.f6934m != g.Custom || z10) {
                return false;
            }
            if (keyEvent != null && keyEvent.getAction() == 0) {
                return true;
            }
            n5.i.b(q.this);
            q.this.f6926e.g(q.this.getText().toString(), new a());
            return true;
        }
    }

    class c implements d.a {
        c() {
        }

        @Override // g4.d.a
        public void a(d3.m mVar) {
            if (q.this.f6923b != null) {
                q.this.f6923b.x(q.this, true);
            }
        }
    }

    class d implements Runnable {

        class a implements d.a {
            a() {
            }

            @Override // g4.d.a
            public void a(d3.m mVar) {
                if (q.this.f6923b != null && (q.this.f6926e instanceof g4.e) && x3.v.d(mVar.f26075b)) {
                    q.this.f6923b.x(q.this, false);
                }
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q.this.f6930i = false;
            q.this.f6926e.g(q.this.getText().toString(), new a());
        }
    }

    class e implements d.a {
        e() {
        }

        @Override // g4.d.a
        public void a(d3.m mVar) {
            if (!x3.v.a(mVar.f26075b, q.this.getText().toString())) {
                q.this.setTextPreservingSelection(mVar.f26075b);
            }
            if (q.this.f6939r && !n5.u.f31618a.b()) {
                q.this.f6929h = mVar.f26075b;
                q qVar = q.this;
                qVar.f6931j = qVar.f6929h;
            }
            q.this.f6928g = false;
            q.this.f6939r = false;
        }
    }

    class f implements TextWatcher {
        f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (!q.this.f6939r || n5.u.f31618a.b()) {
                String charSequence2 = charSequence.toString();
                if (charSequence2.equals(q.this.f6931j)) {
                    return;
                }
                q.this.f6923b.C(q.this, charSequence2);
                q.this.f6931j = charSequence2;
            }
        }
    }

    private enum g {
        Default,
        NextField,
        Done,
        Custom
    }

    public q(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        this.f6933l = new p3.r();
        this.f6936o = true;
        this.f6938q = null;
        this.f6941t = new a();
        this.f6942u = new b();
        this.f6943v = new d();
        f fVar = new f();
        this.f6944w = fVar;
        this.f6923b = cVar;
        this.f6924c = wVar;
        this.f6926e = g4.d.f(cVar, wVar);
        setInputType(1);
        setSelectAllOnFocus(true);
        setHint(wVar.l1());
        setMaxEms(10);
        this.f6929h = "";
        this.f6939r = false;
        this.f6931j = "";
        this.f6937p = W();
        Integer a10 = this.f6926e.a();
        if (a10 != null) {
            setMaximumLength(a10.intValue());
        }
        if (V()) {
            setInputType(147457);
            setGravity(48);
            setHorizontallyScrolling(false);
            setVerticalScrollBarEnabled(true);
        }
        b0();
        this.f6922a = getInputType();
        setUpPasswordInput(getInputType());
        Z();
        a0();
        d0();
        if (wVar.i1("ControlValueChanging") != null) {
            addTextChangedListener(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        q1 q1Var = this.f6938q;
        if (q1Var != null) {
            q1Var.d();
            this.f6938q = null;
        }
    }

    private View T() {
        View focusSearch = focusSearch(66);
        return focusSearch != null ? focusSearch : focusSearch(130);
    }

    private static Integer U(String str) {
        int i10;
        if (!x3.v.d(str)) {
            return null;
        }
        if ("Next".equalsIgnoreCase(str)) {
            i10 = 5;
        } else if ("Done".equalsIgnoreCase(str)) {
            i10 = 6;
        } else if ("Go".equalsIgnoreCase(str)) {
            i10 = 2;
        } else if ("Search".equalsIgnoreCase(str)) {
            i10 = 3;
        } else {
            if (!"Send".equalsIgnoreCase(str)) {
                return null;
            }
            i10 = 4;
        }
        return Integer.valueOf(i10);
    }

    private boolean V() {
        e3.h b12 = this.f6924c.b1();
        return b12 != null && b12.getLength() > 0 && f3.c.h(this.f6924c.d1().c());
    }

    private boolean W() {
        e3.h b12 = this.f6924c.b1();
        return (b12 == null || b12.e() == null || !f3.c.j(b12.e().getName())) ? false : true;
    }

    private void Z() {
        k3.m W0 = this.f6924c.W0();
        if (W0 != null) {
            if (f6921x.contains(W0.k("@EditAutocomplete"))) {
                g4.n nVar = new g4.n(this.f6923b, this.f6924c);
                setThreshold(1);
                setAdapter(nVar);
            } else if (W0.R("@Autocomplete")) {
                this.f6925d = new g4.i(this.f6924c);
                f0();
            }
        }
    }

    private void a0() {
        int intValue;
        this.f6934m = g.Default;
        String k10 = this.f6924c.W0() != null ? this.f6924c.W0().k("@IdEnterEvent") : null;
        if (!x3.v.d(k10) || "<Platform Default>".equals(k10)) {
            return;
        }
        setOnEditorActionListener(this.f6942u);
        if ("<Go To Next Field>".equalsIgnoreCase(k10)) {
            this.f6934m = g.NextField;
            intValue = 5;
        } else {
            if ("<None>".equalsIgnoreCase(k10)) {
                this.f6934m = g.Done;
                setImeOptions(6);
                return;
            }
            this.f6934m = g.Custom;
            this.f6935n = k10.replace("'", "");
            if (V()) {
                setInputType(16385);
            }
            Integer U = U(this.f6924c.W0().k("@IdEnterKeyCaption"));
            if (U == null) {
                U = 6;
            }
            intValue = U.intValue();
        }
        setImeOptions(intValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b0() {
        int i10;
        int i11;
        if (this.f6924c.W0() != null) {
            if (X()) {
                String T0 = this.f6924c.b1().T0();
                if (f3.c.c(this.f6924c.d1().c()) && T0 != null && T0.matches("9+")) {
                    setInputType(2);
                    return;
                }
                return;
            }
            if (this.f6926e.b()) {
                String T02 = this.f6924c.b1().T0();
                if (f3.c.c(this.f6924c.d1().c())) {
                    if (T02 != null && T02.matches("9+")) {
                        setInputType(2);
                    }
                    if (T02 == null || !T02.equals("@!")) {
                        int h10 = u3.g0.f34473r.h(this.f6924c.W0().k("@AutoCapitalization"), "None", "FirstWord", "EachWord");
                        if (h10 == 1) {
                            i11 = 16384;
                        } else if (h10 == 2) {
                            i11 = 8192;
                        }
                    } else {
                        i11 = 4096;
                    }
                    if (this.f6924c.W0().y0("@AutoCorrection", true)) {
                        i10 = i11 | 32768;
                        if (i10 == 524288 || getInputType() != 1) {
                            i10 |= getInputType();
                        }
                        setInputType(i10);
                    }
                }
                i11 = 0;
                if (this.f6924c.W0().y0("@AutoCorrection", true)) {
                }
            }
            i10 = 524288;
            if (i10 == 524288) {
            }
            i10 |= getInputType();
            setInputType(i10);
        }
    }

    private void c0() {
        if (this.f6938q == null) {
            q1 q1Var = new q1(this.f6923b.p().e());
            this.f6938q = q1Var;
            q1Var.b(this.f6941t);
        }
    }

    private void d0() {
        boolean z10 = true;
        if (this.f6924c.W0() != null && !this.f6924c.W0().y0("@IdDisplaysKeyboardOnFocus", true)) {
            z10 = false;
        }
        this.f6936o = z10;
        setShowSoftInputOnFocus(z10);
    }

    private void f0() {
        i.a a10 = this.f6925d.a(getContext(), this.f6924c.getThemeClass());
        setThreshold(1);
        setAdapter(a10);
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        if ("IsPassword".equalsIgnoreCase(str)) {
            setIsPassword(bVar.b().booleanValue());
        }
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        this.f6932k = jVar;
        n5.t.N(this, jVar);
        if (this.f6932k.W1()) {
            return;
        }
        setBackgroundDrawable(null);
    }

    @Override // d3.f
    public void F() {
        R();
    }

    public void R() {
        String obj = getText().toString();
        if (obj.equals(this.f6929h)) {
            return;
        }
        this.f6929h = obj;
        this.f6926e.g(obj, new c());
    }

    public boolean X() {
        if (this.f6924c.W0() != null) {
            return this.f6924c.W0().y0("@IsPassword", false);
        }
        return false;
    }

    protected void Y() {
        if (!this.f6939r || n5.u.f31618a.b()) {
            return;
        }
        String obj = getText().toString();
        if (x3.v.d(obj)) {
            this.f6929h = obj;
            this.f6931j = obj;
        }
    }

    public boolean e0() {
        if (this.f6924c.W0() != null) {
            return this.f6924c.W0().y0("@IdEnableShowPasswordHint", false);
        }
        return false;
    }

    public boolean getDisplaysVirtualKeyboard() {
        return this.f6936o;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return (String) getTag();
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        if (this.f6930i) {
            removeCallbacks(this.f6943v);
            this.f6943v.run();
        }
        return this.f6926e.d();
    }

    public boolean getIsPassword() {
        return (getInputType() & 128) == 128;
    }

    @Override // d3.l
    public p3.r getThemeOverrideProperties() {
        return this.f6933l;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return new GxTextView(getContext(), this.f6923b, this.f6924c, this.f6926e.e());
    }

    @Override // d3.l
    public void j(String str, String str2) {
        this.f6933l.d(str, str2);
        C(this.f6932k);
    }

    @Override // d3.j
    public boolean k(int i10, int i11, Intent intent) {
        if (i10 != 2122) {
            return false;
        }
        if (i11 != -1) {
            u3.g0.f34465j.h("SmsRetriever", "User denied permission to read OTC SMS");
        } else {
            String stringExtra = intent.getStringExtra(SmsRetriever.EXTRA_SMS_MESSAGE);
            String b10 = q1.f6962c.b(stringExtra);
            if (b10 == null) {
                u3.g0.f34465j.b(String.format("Message '%s' doesn't match the specified pattern", stringExtra));
            } else {
                this.f6923b.v(this, true, b10);
            }
        }
        return true;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled();
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f6943v);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView
    public void onEditorAction(int i10) {
        if ((i10 & j3.f23711c) == 6) {
            dismissDropDown();
        }
        super.onEditorAction(i10);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        d3.h hVar = this.f6940s;
        if (hVar != null) {
            hVar.k(z10);
        }
        if (!z10) {
            R();
            return;
        }
        if (this.f6937p) {
            c0();
        }
        if (this.f6934m == g.Default) {
            setImeOptions(T() != null ? 5 : 6);
        }
        if (this.f6936o) {
            return;
        }
        n5.i.b(this);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        requestLayout();
        if (!this.f6927f) {
            this.f6928g = true;
        }
        super.onTextChanged(charSequence, i10, i11, i12);
        if (this.f6927f) {
            return;
        }
        removeCallbacks(this.f6943v);
        postDelayed(this.f6943v, 1000L);
        this.f6930i = true;
    }

    @Override // d3.d
    public q.b r(String str) {
        if ("IsPassword".equalsIgnoreCase(str)) {
            return q.b.t(getIsPassword());
        }
        return null;
    }

    @Override // android.widget.AutoCompleteTextView
    protected void replaceText(CharSequence charSequence) {
        super.replaceText(charSequence);
        this.f6943v.run();
    }

    @Override // d3.a
    public void s(a.EnumC0187a enumC0187a) {
        g4.i iVar;
        if (enumC0187a == a.EnumC0187a.ACTION_CALLED && (iVar = this.f6925d) != null && this.f6928g) {
            iVar.d(this.f6926e.c());
            f0();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setFocusable(z10);
        setFocusableInTouchMode(z10);
    }

    @Override // d3.i
    public void setGxEditThemeableStateChangeListener(d3.h hVar) {
        this.f6940s = hVar;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        this.f6939r = true;
        this.f6926e.h(str, new e());
    }

    public void setIsPassword(boolean z10) {
        setInputType(z10 ? this.f6922a | 128 : this.f6922a);
    }

    protected void setMaximumLength(int i10) {
        if (i10 > 0) {
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f6927f = true;
        super.setText(charSequence, bufferType);
        this.f6927f = false;
    }

    public void setTextAsEdited(CharSequence charSequence) {
        super.setText(charSequence);
        this.f6928g = true;
    }

    protected void setTextPreservingSelection(String str) {
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        int length = length();
        setText((CharSequence) str, false);
        int length2 = length();
        if (selectionStart == length || selectionStart > length2) {
            selectionStart = length2;
        }
        if (selectionEnd == length || selectionEnd > length2) {
            selectionEnd = length2;
        }
        if (selectionStart < 0 || selectionEnd < 0) {
            return;
        }
        setSelection(selectionStart, selectionEnd);
    }

    protected void setUpPasswordInput(int i10) {
        if (X()) {
            setInputType((i10 & 15) == 2 ? i10 | 16 : i10 | 128);
            setTypeface(Typeface.DEFAULT);
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    @Override // d3.d
    public /* synthetic */ q.b z(String str, List list) {
        return d3.c.a(this, str, list);
    }
}
