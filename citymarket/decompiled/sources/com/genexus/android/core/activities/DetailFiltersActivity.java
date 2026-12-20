package com.genexus.android.core.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.genexus.android.core.controls.GxButton;
import com.genexus.android.core.controls.GxLinearLayout;
import com.genexus.android.websockets.WebSocketClient;
import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import x2.h1;
import y3.f1;
import y3.s2;
import y3.v1;

/* loaded from: classes.dex */
public class DetailFiltersActivity extends y {
    private r3.b A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String[] I;
    private String[] J;
    private k3.w K;
    private f3.b O;

    /* renamed from: r, reason: collision with root package name */
    private e3.b0 f6518r;

    /* renamed from: s, reason: collision with root package name */
    private h3.a f6519s;

    /* renamed from: t, reason: collision with root package name */
    private e3.t0 f6520t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f6521u;

    /* renamed from: v, reason: collision with root package name */
    private LinearLayout f6522v;

    /* renamed from: w, reason: collision with root package name */
    private GxLinearLayout f6523w;

    /* renamed from: x, reason: collision with root package name */
    private GxButton f6524x;

    /* renamed from: y, reason: collision with root package name */
    private GxButton f6525y;

    /* renamed from: z, reason: collision with root package name */
    private final ArrayList f6526z = new ArrayList();
    private final String F = HttpHeaders.FROM;
    private final String G = "To";
    private final String H = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
    private e3.p0 L = null;
    private int M = 0;
    private final HashMap N = new LinkedHashMap();
    View.OnClickListener P = new b();
    private final View.OnClickListener Q = new c();
    private final View.OnClickListener R = new d();
    private final n5.k S = new n5.k();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DetailFiltersActivity.this.setResult(0, new Intent());
            DetailFiltersActivity.this.finish();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            String name = DetailFiltersActivity.this.f6519s.getName();
            DetailFiltersActivity.this.u0();
            if (DetailFiltersActivity.this.f6521u) {
                DetailFiltersActivity detailFiltersActivity = DetailFiltersActivity.this;
                detailFiltersActivity.B = detailFiltersActivity.w0(name + HttpHeaders.FROM);
                DetailFiltersActivity detailFiltersActivity2 = DetailFiltersActivity.this;
                detailFiltersActivity2.C = detailFiltersActivity2.w0(name + "To");
                if (DetailFiltersActivity.this.L != null) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList.add(name + HttpHeaders.FROM);
                    arrayList.add(name + "To");
                    arrayList2.add(DetailFiltersActivity.this.v0(name + HttpHeaders.FROM));
                    arrayList2.add(DetailFiltersActivity.this.v0(name + "To"));
                    str = y3.f0.d(arrayList, arrayList2);
                    Intent intent = new Intent();
                    intent.putExtra("AttName", name);
                    intent.putExtra("RangeBegin", DetailFiltersActivity.this.B);
                    intent.putExtra("RangeEnd", DetailFiltersActivity.this.C);
                    intent.putExtra("FilterRangeFk", str);
                    DetailFiltersActivity.this.setResult(-1, intent);
                    DetailFiltersActivity.this.finish();
                }
            } else {
                DetailFiltersActivity detailFiltersActivity3 = DetailFiltersActivity.this;
                detailFiltersActivity3.B = detailFiltersActivity3.w0(name);
            }
            str = "";
            Intent intent2 = new Intent();
            intent2.putExtra("AttName", name);
            intent2.putExtra("RangeBegin", DetailFiltersActivity.this.B);
            intent2.putExtra("RangeEnd", DetailFiltersActivity.this.C);
            intent2.putExtra("FilterRangeFk", str);
            DetailFiltersActivity.this.setResult(-1, intent2);
            DetailFiltersActivity.this.finish();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DetailFiltersActivity.this.M = 0;
            DetailFiltersActivity.this.p0(view);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DetailFiltersActivity.this.M = 1;
            DetailFiltersActivity.this.p0(view);
        }
    }

    private void A0(LinearLayout linearLayout) {
        int childCount = linearLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = linearLayout.getChildAt(i10);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setText(this.f6519s.e());
                return;
            }
        }
    }

    private void B0(int i10, String str) {
        ((com.genexus.android.core.controls.c1) this.f6526z.get(i10)).setGxTag(str);
    }

    private void C0(String str, String str2) {
        this.A.b(str, str2);
    }

    private void o0(LinearLayout linearLayout) {
        Iterator it = this.S.a().iterator();
        while (it.hasNext()) {
            linearLayout.addView((View) it.next());
        }
    }

    private h1 p() {
        return h1.a(this, this.O);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(View view) {
        if (this.L != null) {
            v1.c(p(), this.L);
        }
    }

    private void q0(e3.h hVar) {
        k3.w c10 = y3.f0.c(hVar, this.f6520t);
        boolean X0 = c10.b1().X0();
        c10.b1().b("ReadOnly", String.valueOf(false));
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this).inflate(i2.u.f29145o, (ViewGroup) null);
        s2.e(this, null, linearLayout, this.A, c10, this.f6526z, null);
        A0(linearLayout);
        c10.b1().b("ReadOnly", String.valueOf(X0));
        this.S.put(0, linearLayout);
        o0(this.f6522v);
    }

    private void r0(e3.h hVar) {
        this.K = y3.f0.c(hVar, this.f6518r.g().a());
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this).inflate(i2.u.f29145o, (ViewGroup) null);
        String Y0 = this.K.Y0();
        boolean X0 = this.K.b1().X0();
        boolean c12 = this.K.b1().c1();
        e3.p0 j12 = this.K.j1();
        this.L = j12;
        if (j12 == null) {
            this.K.b1().b("ReadOnly", String.valueOf(false));
            this.K.b1().b("IsKey", String.valueOf(false));
            s0(linearLayout, Y0, null, null);
        } else {
            this.K.b1().b("ReadOnly", String.valueOf(true));
            this.K.b1().b("IsKey", String.valueOf(true));
            s0(linearLayout, Y0, this.Q, this.R);
        }
        this.K.b1().b("ReadOnly", String.valueOf(X0));
        this.K.b1().b("IsKey", String.valueOf(c12));
        this.S.put(0, linearLayout);
        o0(this.f6522v);
    }

    private void s0(LinearLayout linearLayout, String str, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        s2.f(this, null, linearLayout, (short) 3, this.A, this.K, this.f6526z, onClickListener, u3.g0.f34473r.n(i2.w.f29190p, ""));
        B0(0, str + HttpHeaders.FROM);
        s2.f(this, null, linearLayout, (short) 3, this.A, this.K, this.f6526z, onClickListener2, u3.g0.f34473r.n(i2.w.f29192q, ""));
        B0(1, str + "To");
    }

    private void t0(r3.b bVar) {
        if (bVar == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f6526z.size(); i10++) {
            com.genexus.android.core.controls.c1 c1Var = (com.genexus.android.core.controls.c1) this.f6526z.get(i10);
            if (c1Var.getGxTag() != null && bVar.a(c1Var.getGxTag()) != null) {
                c1Var.setGxValue((String) this.N.get(c1Var.getGxTag()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        for (int i10 = 0; i10 < this.f6526z.size(); i10++) {
            com.genexus.android.core.controls.c1 c1Var = (com.genexus.android.core.controls.c1) this.f6526z.get(i10);
            if (c1Var instanceof d3.f) {
                ((d3.f) c1Var).F();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String v0(String str) {
        for (int i10 = 0; i10 < this.f6526z.size(); i10++) {
            com.genexus.android.core.controls.c1 c1Var = (com.genexus.android.core.controls.c1) this.f6526z.get(i10);
            if (c1Var.getGxTag() != null && this.A.a(c1Var.getGxTag()) != null) {
                if (this.A.a(str) != null) {
                    return this.A.a(str).toString();
                }
                String[] strArr = this.I;
                if (strArr == null) {
                    return "";
                }
                if (strArr[0].equalsIgnoreCase(str)) {
                    return this.I[1];
                }
                if (this.J[0].equalsIgnoreCase(str)) {
                    return this.J[1];
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String w0(String str) {
        for (int i10 = 0; i10 < this.f6526z.size(); i10++) {
            com.genexus.android.core.controls.c1 c1Var = (com.genexus.android.core.controls.c1) this.f6526z.get(i10);
            if (str.equalsIgnoreCase(c1Var.getGxTag())) {
                return c1Var.getGxValue();
            }
        }
        return null;
    }

    private boolean x0(Intent intent) {
        String str;
        e3.b0 b0Var = (e3.b0) f1.d(intent, "DataSource", e3.b0.class);
        this.f6518r = b0Var;
        if (b0Var == null) {
            return false;
        }
        this.O = f3.b.c(intent);
        this.f6520t = this.f6518r.i();
        String stringExtra = intent.getStringExtra("AttName");
        h3.a c10 = this.f6518r.getFilter().c(stringExtra);
        this.f6519s = c10;
        if (c10 == null) {
            return false;
        }
        this.f6521u = c10.g().equalsIgnoreCase(HttpHeaders.RANGE);
        this.f6522v = (LinearLayout) findViewById(i2.t.f29106m);
        this.f6523w = (GxLinearLayout) findViewById(i2.t.f29108n);
        this.f6524x = (GxButton) findViewById(i2.t.B);
        this.f6525y = (GxButton) findViewById(i2.t.A);
        this.B = intent.getStringExtra("RangeBegin");
        this.C = intent.getStringExtra("RangeEnd");
        this.D = intent.getStringExtra("FilterDefault");
        String stringExtra2 = intent.getStringExtra("FilterRangeFk");
        this.E = stringExtra2;
        if (stringExtra2 != null) {
            String[] c11 = u3.g0.f34473r.c(stringExtra2, '&');
            this.I = u3.g0.f34473r.c(c11[0], '=');
            this.J = u3.g0.f34473r.c(c11[1], '=');
        }
        setTitle(((Object) getText(i2.w.f29184m)) + " " + this.f6519s.e());
        e3.h b10 = y3.f0.b(this.f6518r, stringExtra);
        this.A = r3.d.f(this.f6520t);
        if (this.f6521u) {
            r0(b10);
        } else {
            q0(b10);
        }
        s2.l(this.f6526z);
        if (!this.f6521u) {
            if (this.B.length() > 0) {
                str = this.B;
            } else {
                if (this.D.length() <= 0) {
                    if (y3.f0.c(b10, this.f6520t).X0().equals("NumericTextBox")) {
                        y0(stringExtra, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
                    }
                    findViewById(i2.t.B).findViewById(i2.t.B).setOnClickListener(this.P);
                    findViewById(i2.t.A).findViewById(i2.t.A).setOnClickListener(new a());
                    y3.f0.h(this.f6524x, this.f6525y, i2.w.f29173g0, i2.w.f29175h0);
                    y3.f0.i(this.f6523w, null, null, null, null, this.f6524x, this.f6525y);
                    return true;
                }
                str = this.D;
            }
            y0(stringExtra, str);
            findViewById(i2.t.B).findViewById(i2.t.B).setOnClickListener(this.P);
            findViewById(i2.t.A).findViewById(i2.t.A).setOnClickListener(new a());
            y3.f0.h(this.f6524x, this.f6525y, i2.w.f29173g0, i2.w.f29175h0);
            y3.f0.i(this.f6523w, null, null, null, null, this.f6524x, this.f6525y);
            return true;
        }
        if (this.B.length() > 0 || this.C.length() > 0) {
            y0(stringExtra + HttpHeaders.FROM, this.B);
            y0(stringExtra + "To", this.C);
        } else if (this.D.length() > 1) {
            String[] split = this.D.split("&", -1);
            y0(stringExtra + HttpHeaders.FROM, split[0]);
            stringExtra = stringExtra + "To";
            str = split[1];
            y0(stringExtra, str);
        } else if (y3.f0.c(b10, this.f6520t).X0().equals("NumericTextBox") && this.L == null) {
            y0(stringExtra + HttpHeaders.FROM, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
            y0(stringExtra + "To", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
        }
        findViewById(i2.t.B).findViewById(i2.t.B).setOnClickListener(this.P);
        findViewById(i2.t.A).findViewById(i2.t.A).setOnClickListener(new a());
        y3.f0.h(this.f6524x, this.f6525y, i2.w.f29173g0, i2.w.f29175h0);
        y3.f0.i(this.f6523w, null, null, null, null, this.f6524x, this.f6525y);
        return true;
    }

    private void y0(String str, String str2) {
        for (int i10 = 0; i10 < this.f6526z.size(); i10++) {
            com.genexus.android.core.controls.c1 c1Var = (com.genexus.android.core.controls.c1) this.f6526z.get(i10);
            if (str.equalsIgnoreCase(c1Var.getGxTag())) {
                c1Var.setGxValue(str2);
            }
        }
    }

    private void z0(String str, String str2) {
        this.N.put(str, str2);
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        StringBuilder sb2;
        String str;
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && i10 == 3 && intent != null) {
            e3.x0 y10 = u3.g0.f34456a.getDefinition().y(intent.getStringExtra("MetaBCName"));
            if (y10 != null) {
                List o12 = y10.a().f27214c.o1();
                String str2 = "";
                int i12 = 0;
                while (i12 < o12.size()) {
                    e3.h hVar = (e3.h) o12.get(i12);
                    String a10 = y3.f0.a(hVar.getName(), this.L);
                    int i13 = this.M;
                    if (i13 == 0) {
                        str = a10 + HttpHeaders.FROM;
                    } else if (i13 == 1) {
                        str = a10 + "To";
                    } else {
                        i12++;
                        str2 = a10;
                    }
                    C0(str, intent.getStringExtra(hVar.getName()));
                    i12++;
                    str2 = a10;
                }
                if (y10.a().f27214c.n1() != null) {
                    e3.h n12 = y10.a().f27214c.n1();
                    int i14 = this.M;
                    if (i14 == 0) {
                        sb2 = new StringBuilder();
                        sb2.append(str2);
                        sb2.append(HttpHeaders.FROM);
                    } else if (i14 == 1) {
                        sb2 = new StringBuilder();
                        sb2.append(str2);
                        sb2.append("To");
                    }
                    z0(sb2.toString(), intent.getStringExtra(n12.getName()));
                }
                t0(this.A);
            }
        }
    }

    @Override // com.genexus.android.core.activities.y, androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        ActivityHelper.E(this);
        super.onCreate(bundle);
        ActivityHelper.q(this, bundle);
        setContentView(i2.u.f29135e);
        ActivityHelper.V(this);
        ActivityHelper.d(this, null);
        if (x0(getIntent())) {
            return;
        }
        u3.g0.f34465j.c("Insufficient information to initialize DetailsFilterActivity.");
        finish();
    }

    @Override // com.genexus.android.core.activities.y, androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onDestroy() {
        ActivityHelper.t(this);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ActivityHelper.v(this, intent);
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onPause() {
        ActivityHelper.w(this);
        super.onPause();
    }

    @Override // com.genexus.android.core.activities.y, androidx.fragment.app.e, android.app.Activity
    protected void onResume() {
        super.onResume();
        ActivityHelper.y(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onStart() {
        super.onStart();
        ActivityHelper.A(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onStop() {
        ActivityHelper.B(this);
        super.onStop();
    }
}
