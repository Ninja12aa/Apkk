package r5;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Location;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.app.c;
import com.genexus.android.core.activities.k;
import com.genexus.android.core.activities.y;
import com.genexus.android.core.controls.GxTextView;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.controls.q;
import com.google.firebase.analytics.FirebaseAnalytics;
import d3.g;
import d3.j;
import i2.d0;
import i4.e;
import k3.w;
import n5.t;
import q5.s0;
import u3.g0;
import x3.v;
import z5.f;

/* loaded from: classes.dex */
public class b extends RelativeLayout implements c1, g, j {

    /* renamed from: a, reason: collision with root package name */
    private final q f33417a;

    /* renamed from: b, reason: collision with root package name */
    private final Button f33418b;

    /* renamed from: c, reason: collision with root package name */
    private final Activity f33419c;

    /* renamed from: d, reason: collision with root package name */
    private final c1 f33420d;

    /* renamed from: e, reason: collision with root package name */
    private final w f33421e;

    /* renamed from: f, reason: collision with root package name */
    private final e f33422f;

    /* renamed from: g, reason: collision with root package name */
    private final int f33423g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f33424h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f33425i;

    /* renamed from: j, reason: collision with root package name */
    private c f33426j;

    /* renamed from: k, reason: collision with root package name */
    private d5.c f33427k;

    /* renamed from: l, reason: collision with root package name */
    private final View.OnClickListener f33428l;

    class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        private DialogInterface.OnClickListener f33429a = new DialogInterfaceOnClickListenerC0283a();

        /* renamed from: r5.b$a$a, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0283a implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0283a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
                if (i10 == 0) {
                    b.this.t();
                } else {
                    if (i10 != 1) {
                        throw new IllegalArgumentException("Option should only be 0 or 1");
                    }
                    b.this.q();
                }
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (b.this.f33425i) {
                b.this.q();
                return;
            }
            c.a aVar = new c.a(b.this.f33419c);
            String[] strArr = {g0.f34473r.q(s0.f32956d), g0.f34473r.q(s0.f32957e)};
            aVar.setTitle(s0.f32959g);
            aVar.setItems(strArr, this.f33429a);
            aVar.create().show();
        }
    }

    public b(Context context, d5.c cVar, w wVar) {
        super(context);
        this.f33425i = false;
        a aVar = new a();
        this.f33428l = aVar;
        this.f33421e = wVar;
        this.f33420d = this;
        this.f33419c = (Activity) context;
        this.f33427k = cVar;
        this.f33422f = e.f29257c.a(wVar.W0().y("@SDGeoLocationMapType"));
        this.f33423g = wVar.W0().H0("@SDGeoLocationMapZoom", 15);
        this.f33424h = wVar.W0().R("@SDGeolocationShowMyLocation");
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        q qVar = new q(context, cVar, wVar);
        this.f33417a = qVar;
        androidx.appcompat.widget.g gVar = new androidx.appcompat.widget.g(context);
        this.f33418b = gVar;
        gVar.setText(s0.f32965m);
        addView(qVar, new RelativeLayout.LayoutParams(-1, -1));
        addView(gVar, new RelativeLayout.LayoutParams(-2, -1));
        u();
        gVar.setOnClickListener(aVar);
    }

    private String getInternalValue() {
        c cVar = this.f33426j;
        return cVar != null ? cVar.getGxValue() : this.f33417a.getGxValue();
    }

    private void n() {
        y.f6654q = this.f33420d.getGxTag();
        k.l(this.f33419c, getInternalValue(), this.f33422f, this.f33424h, this.f33423g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (f.d(getContext())) {
            r();
        } else {
            n();
        }
    }

    private void r() {
        Intent a10 = f.a(this.f33419c, getInternalValue(), this.f33422f, this.f33424h, this.f33423g);
        if (a10 != null) {
            if (this.f33427k.p().f() != null) {
                this.f33427k.p().f().T(this);
            }
            this.f33419c.startActivityForResult(a10, 151);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        Location b10 = g0.f34464i.b();
        if (b10 != null) {
            setEditValue(x3.c.d(b10.getLatitude(), b10.getLongitude()));
        } else {
            Toast.makeText(getContext(), s0.f32953a, 0).show();
        }
    }

    private void setEditValue(String str) {
        String gxValue;
        String gxValue2;
        c cVar = this.f33426j;
        if (cVar != null) {
            gxValue = cVar.getGxValue();
            this.f33426j.setGxValue(str);
            gxValue2 = this.f33426j.getGxValue();
        } else {
            gxValue = this.f33417a.getGxValue();
            this.f33417a.setGxValue(str);
            this.f33417a.setTextAsEdited(str);
            gxValue2 = this.f33417a.getGxValue();
        }
        boolean z10 = !TextUtils.equals(gxValue2, gxValue);
        d5.c cVar2 = this.f33427k;
        if (cVar2 == null || !z10) {
            return;
        }
        cVar2.x(this, true);
    }

    private void setHint(String str) {
        if (this.f33425i) {
            return;
        }
        this.f33417a.setHint(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        new d0.b((Activity) getContext()).o(g0.f34464i.m()).r(152).c().k(new Runnable() { // from class: r5.a
            @Override // java.lang.Runnable
            public final void run() {
                b.this.s();
            }
        }).d().l();
    }

    private void u() {
        if (!this.f33425i) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(11);
            this.f33418b.setLayoutParams(layoutParams);
            this.f33418b.setId(75);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams2.addRule(0, 75);
            this.f33417a.setLayoutParams(layoutParams2);
            setHint(this.f33421e.l1());
            return;
        }
        removeView(this.f33417a);
        removeView(this.f33418b);
        c cVar = new c(getContext(), this.f33427k, this.f33421e);
        this.f33426j = cVar;
        cVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f33426j.setOnClickListener(this.f33428l);
        addView(this.f33426j);
        addView(this.f33418b);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        this.f33418b.setLayoutParams(layoutParams3);
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        t.N(this.f33417a, jVar);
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
        return x3.c.f(getInternalValue(), this.f33421e.b1());
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return new GxTextView(getContext(), this.f33421e);
    }

    @Override // d3.j
    public boolean k(int i10, int i11, Intent intent) {
        if (i10 != 151) {
            return false;
        }
        String b10 = f.b(getContext(), i11, intent);
        if (!v.d(b10)) {
            return true;
        }
        setEditValue(b10);
        return true;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled();
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        String g10 = x3.c.g(str, this.f33421e.b1());
        c cVar = this.f33426j;
        if (cVar != null) {
            cVar.setGxValue(g10);
        } else {
            this.f33417a.setGxValue(g10);
        }
    }

    public void setShowMap(boolean z10) {
        this.f33425i = z10;
        u();
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
        setEditValue(intent.getStringExtra(FirebaseAnalytics.Param.LOCATION));
    }
}
