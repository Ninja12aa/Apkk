package com.genexus.android.core.controls;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.genexus.android.layout.GxLayout;
import g3.q;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class d extends GxLinearLayout implements c1, d1, d3.d, d3.e, d3.l, d3.h {

    /* renamed from: b, reason: collision with root package name */
    private final k3.w f6713b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6714c;

    /* renamed from: d, reason: collision with root package name */
    private final GxTextView f6715d;

    /* renamed from: e, reason: collision with root package name */
    private final View f6716e;

    /* renamed from: f, reason: collision with root package name */
    private final p3.r f6717f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f6718g;

    /* renamed from: h, reason: collision with root package name */
    private r3.b f6719h;

    /* renamed from: i, reason: collision with root package name */
    private p3.j f6720i;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d(Context context, d5.c cVar, k3.w wVar, GxTextView gxTextView, View view, ImageView imageView, boolean z10) {
        super(context, wVar);
        LinearLayout linearLayout;
        char c10;
        if (imageView == null) {
            linearLayout = this;
        } else {
            linearLayout = new LinearLayout(context);
            setOrientation(0);
            addView(linearLayout, new LinearLayout.LayoutParams(-1, -1, 1.0f));
            addView(imageView, new LinearLayout.LayoutParams(-2, -1));
        }
        String o12 = wVar.o1();
        switch (o12.hashCode()) {
            case 84277:
                if (o12.equals("Top")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case 2364455:
                if (o12.equals("Left")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 2433880:
                if (o12.equals("None")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            case 67973692:
                if (o12.equals("Float")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case 78959100:
                if (o12.equals("Right")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 1405719444:
                if (o12.equals("Platform Default")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 1995605579:
                if (o12.equals("Bottom")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        if (c10 == 0 || c10 == 1) {
            linearLayout.setOrientation(1);
        } else {
            if (c10 == 2) {
                linearLayout.setOrientation(1);
            } else if (c10 == 3) {
                linearLayout.setOrientation(0);
            } else if (c10 != 4) {
                if (!wVar.w1() || wVar.z1()) {
                    linearLayout.addView(view, -1, -1);
                    this.f6713b = wVar;
                    this.f6717f = new p3.r();
                    this.f6714c = o12;
                    this.f6715d = gxTextView;
                    this.f6716e = view;
                    this.f6718g = z10;
                    setCaption(wVar.getCaption());
                    if (view instanceof d3.i) {
                        return;
                    }
                    ((d3.i) view).setGxEditThemeableStateChangeListener(this);
                    return;
                }
                linearLayout.addView(view);
                this.f6713b = wVar;
                this.f6717f = new p3.r();
                this.f6714c = o12;
                this.f6715d = gxTextView;
                this.f6716e = view;
                this.f6718g = z10;
                setCaption(wVar.getCaption());
                if (view instanceof d3.i) {
                }
            } else {
                linearLayout.setOrientation(0);
            }
            linearLayout.addView(view);
            linearLayout.addView(gxTextView);
            this.f6713b = wVar;
            this.f6717f = new p3.r();
            this.f6714c = o12;
            this.f6715d = gxTextView;
            this.f6716e = view;
            this.f6718g = z10;
            setCaption(wVar.getCaption());
            if (view instanceof d3.i) {
            }
        }
        linearLayout.addView(gxTextView);
        linearLayout.addView(view);
        this.f6713b = wVar;
        this.f6717f = new p3.r();
        this.f6714c = o12;
        this.f6715d = gxTextView;
        this.f6716e = view;
        this.f6718g = z10;
        setCaption(wVar.getCaption());
        if (view instanceof d3.i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m(p3.j jVar) {
        GxTextView gxTextView;
        int q12;
        View attribute = getAttribute();
        attribute.setTag(com.genexus.android.layout.s.f7721b, jVar);
        if (jVar != null) {
            if (this.f6718g && jVar.U1() != null) {
                jVar = jVar.U1();
            }
            super.setThemeClass(jVar);
            if (this.f6715d != null) {
                if (jVar.A1() != null) {
                    com.genexus.android.layout.m.b(this.f6715d, jVar.A1());
                }
                if (u3.g0.f34456a.j()) {
                    gxTextView = this.f6715d;
                    q12 = jVar.z1();
                } else {
                    gxTextView = this.f6715d;
                    q12 = jVar.q1() | jVar.n2();
                }
                gxTextView.setGravity(q12);
                if (Build.VERSION.SDK_INT >= 26) {
                    this.f6715d.setJustificationMode(jVar.x1());
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f6715d.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.gravity = u3.g0.f34456a.j() ? jVar.z1() : jVar.y1();
                    this.f6715d.setLayoutParams(layoutParams);
                }
                r2 = this.f6715d.getGravity() != 0;
                if (jVar.B1() != null && this.f6715d.getLayoutParams() != null) {
                    ViewGroup.LayoutParams layoutParams2 = this.f6715d.getLayoutParams();
                    layoutParams2.width = jVar.B1().intValue();
                    this.f6715d.setLayoutParams(layoutParams2);
                }
            }
            if (attribute instanceof d3.g) {
                ((d3.g) attribute).C(jVar);
            }
            if (r2) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f6716e.getLayoutParams();
                layoutParams3.gravity = this.f6713b.Q0();
                layoutParams3.weight = 1.0f;
                this.f6716e.setLayoutParams(layoutParams3);
                setGravityIfNeeded(attribute);
            }
        } else {
            setGravity(this.f6713b.Q0());
        }
        if (this.f6713b.o1().equals("Float") && this.f6713b.Q0() == 0 && (attribute instanceof s)) {
            setGravity(5);
            ((TextView) attribute).setGravity(5);
        } else {
            setGravity(this.f6713b.Q0());
            setGravityIfNeeded(attribute);
        }
    }

    private void setGravity(TextView textView) {
        textView.setGravity(u3.g0.f34456a.j() ? this.f6713b.R0() : this.f6713b.Q0());
    }

    private void setGravityIfNeeded(View view) {
        if (u3.g0.f34456a.j() || !(this.f6713b.Q0() == 16 || this.f6713b.Q0() == 0)) {
            if (view instanceof TextView) {
                setGravity((TextView) view);
            }
            if (view instanceof t0) {
                setGravity((t0) view);
                return;
            }
            return;
        }
        if (this.f6713b.Q0() == 0 && this.f6713b.W0() != null && "Edit".equals(this.f6713b.W0().N0()) && this.f6713b.X0().equals("NumericTextBox") && (view instanceof GxTextView)) {
            ((TextView) view).setGravity(8388613);
        }
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        KeyEvent.Callback callback = this.f6716e;
        if (callback instanceof d3.d) {
            ((d3.d) callback).B(str, bVar);
        }
    }

    public View getAttribute() {
        return this.f6716e;
    }

    public k3.w getDefinition() {
        return this.f6713b;
    }

    @Override // com.genexus.android.core.controls.d1
    public List<String> getDependencies() {
        KeyEvent.Callback callback = this.f6716e;
        return callback instanceof d1 ? ((d1) callback).getDependencies() : Collections.emptyList();
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    public r3.b getEntity() {
        return this.f6719h;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return ((c1) this.f6716e).getGxTag();
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        return ((c1) this.f6716e).getGxValue();
    }

    public GxTextView getLabel() {
        return this.f6715d;
    }

    @Override // d3.l
    public p3.r getThemeOverrideProperties() {
        return this.f6717f;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // d3.l
    public void j(String str, String str2) {
        this.f6717f.d(str, str2);
        KeyEvent.Callback callback = this.f6716e;
        if (callback instanceof d3.l) {
            ((d3.l) callback).j(str, str2);
        }
        A(this.f6679a.getThemeClass());
    }

    @Override // d3.h
    public void k(boolean z10) {
        p3.j j12;
        p3.j jVar = this.f6720i;
        if (jVar == null || (j12 = jVar.j1()) == null) {
            return;
        }
        if (z10) {
            m(j12);
        } else {
            m(this.f6720i);
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return ((c1) this.f6716e).o();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        KeyEvent.Callback callback = this.f6716e;
        if (callback instanceof i1) {
            ((i1) callback).d();
        }
    }

    @Override // d3.d
    public q.b r(String str) {
        KeyEvent.Callback callback = this.f6716e;
        if (callback instanceof d3.d) {
            return ((d3.d) callback).r(str);
        }
        return null;
    }

    @Override // com.genexus.android.core.controls.GxLinearLayout
    protected void setBackgroundBorderProperties(p3.j jVar) {
        n5.t.J(this, jVar, n5.a.b(this.f6713b));
    }

    public void setCaption(String str) {
        if ("Float".equalsIgnoreCase(this.f6714c) || "None".equalsIgnoreCase(this.f6714c)) {
            if ("Float".equalsIgnoreCase(this.f6714c)) {
                ((t0) this.f6716e).setCaption(str);
            }
        } else {
            g4.q.b(this.f6715d, str, this.f6713b);
            if (getParent() instanceof GxLayout) {
                ((GxLayout) getParent()).t();
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f6716e.setEnabled(z10);
    }

    public void setEntity(r3.b bVar) {
        this.f6719h = bVar;
    }

    @Override // d3.e
    public void setExecutionContext(y3.a0 a0Var) {
        KeyEvent.Callback callback = this.f6716e;
        if (callback instanceof d3.e) {
            ((d3.e) callback).setExecutionContext(a0Var);
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        ((c1) this.f6716e).setGxTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        ((c1) this.f6716e).setGxValue(str);
    }

    @Override // com.genexus.android.core.controls.GxLinearLayout, com.genexus.android.core.controls.g1
    @SuppressLint({"RtlHardcoded"})
    public void setThemeClass(p3.j jVar) {
        if (jVar == null) {
            jVar = this.f6713b.getThemeClass();
        }
        m(jVar);
        this.f6720i = jVar;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
        ((c1) this.f6716e).setValueFromIntent(intent);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        this.f6716e.setVisibility(i10);
        super.setVisibility(i10);
    }

    @Override // com.genexus.android.core.controls.d1
    public void v(String str, Object obj) {
        KeyEvent.Callback callback = this.f6716e;
        if (callback instanceof d1) {
            ((d1) callback).v(str, obj);
        }
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        KeyEvent.Callback callback = this.f6716e;
        if (callback instanceof d3.d) {
            return ((d3.d) callback).z(str, list);
        }
        return null;
    }

    private void setGravity(t0 t0Var) {
        t0Var.setGravity(u3.g0.f34456a.j() ? this.f6713b.R0() : this.f6713b.Q0());
    }
}
