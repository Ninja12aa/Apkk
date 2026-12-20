package com.genexus.android.core.controls;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.provider.Settings;
import android.view.View;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes.dex */
public class n extends LinearLayout implements c1, d3.g, d3.l {

    /* renamed from: a, reason: collision with root package name */
    private final d5.c f6860a;

    /* renamed from: b, reason: collision with root package name */
    private final k3.w f6861b;

    /* renamed from: c, reason: collision with root package name */
    private TextView f6862c;

    /* renamed from: d, reason: collision with root package name */
    private TextView f6863d;

    /* renamed from: e, reason: collision with root package name */
    private String f6864e;

    /* renamed from: f, reason: collision with root package name */
    private String f6865f;

    /* renamed from: g, reason: collision with root package name */
    private int f6866g;

    /* renamed from: h, reason: collision with root package name */
    private int f6867h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f6868i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f6869j;

    /* renamed from: k, reason: collision with root package name */
    private Date f6870k;

    /* renamed from: l, reason: collision with root package name */
    private p3.j f6871l;

    /* renamed from: m, reason: collision with root package name */
    private p3.r f6872m;

    /* renamed from: n, reason: collision with root package name */
    private final DatePickerDialog.OnDateSetListener f6873n;

    /* renamed from: o, reason: collision with root package name */
    private final TimePickerDialog.OnTimeSetListener f6874o;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n.this.L(null);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n.this.N(null);
        }
    }

    class c implements DatePickerDialog.OnDateSetListener {
        c() {
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
            Calendar calendar = n.this.getCalendar();
            calendar.set(1, i10);
            calendar.set(2, i11);
            calendar.set(5, i12);
            n.this.P(calendar);
        }
    }

    class d implements TimePickerDialog.OnTimeSetListener {
        d() {
        }

        @Override // android.app.TimePickerDialog.OnTimeSetListener
        public void onTimeSet(TimePicker timePicker, int i10, int i11) {
            Calendar calendar = n.this.getCalendar();
            calendar.set(11, i10);
            calendar.set(12, i11);
            calendar.set(13, 0);
            n.this.P(calendar);
        }
    }

    class e implements DatePickerDialog.OnDateSetListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f6879a;

        class a implements TimePickerDialog.OnTimeSetListener {
            a() {
            }

            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public void onTimeSet(TimePicker timePicker, int i10, int i11) {
                n.this.f6874o.onTimeSet(timePicker, i10, i11);
                e eVar = e.this;
                eVar.f6879a.f(n.this.getGxValue(), n.this.getText());
            }
        }

        e(g gVar) {
            this.f6879a = gVar;
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
            n.this.f6873n.onDateSet(datePicker, i10, i11, i12);
            if (n.this.f6869j) {
                n.this.N(new a());
            } else {
                this.f6879a.f(n.this.getGxValue(), n.this.getText());
            }
        }
    }

    class f implements TimePickerDialog.OnTimeSetListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f6882a;

        f(g gVar) {
            this.f6882a = gVar;
        }

        @Override // android.app.TimePickerDialog.OnTimeSetListener
        public void onTimeSet(TimePicker timePicker, int i10, int i11) {
            n.this.f6874o.onTimeSet(timePicker, i10, i11);
            this.f6882a.f(n.this.getGxValue(), n.this.getText());
        }
    }

    public interface g {
        void f(String str, String str2);
    }

    public n(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        TextView textView;
        this.f6872m = new p3.r();
        this.f6873n = new c();
        this.f6874o = new d();
        this.f6861b = wVar;
        this.f6860a = cVar;
        this.f6864e = "date";
        setFocusable(true);
        setFocusableInTouchMode(true);
        G();
        String c10 = wVar.d1().c();
        String T0 = wVar.b1().T0();
        this.f6866g = wVar.b1().getLength();
        this.f6867h = wVar.b1().l();
        K(c10, T0);
        String l12 = getDefinition().l1();
        if (x3.v.d(l12)) {
            if (this.f6868i) {
                textView = this.f6862c;
            } else {
                textView = this.f6869j ? this.f6863d : textView;
            }
            textView.setHint(l12);
        }
        if (this.f6869j) {
            String v12 = getDefinition().v1();
            if (x3.v.d(v12)) {
                this.f6863d.setHint(v12);
            }
        }
        O();
    }

    private TextView B() {
        androidx.appcompat.widget.g gVar = new androidx.appcompat.widget.g(getContext(), null, i2.q.f29053j);
        gVar.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        gVar.setGravity(this.f6861b.Q0());
        gVar.setFocusableInTouchMode(false);
        return gVar;
    }

    private void G() {
        this.f6862c = B();
        this.f6863d = B();
        setOrientation(0);
        addView(this.f6862c);
        addView(this.f6863d);
        this.f6862c.setOnClickListener(new a());
        this.f6863d.setOnClickListener(new b());
    }

    private void J(Calendar calendar) {
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(DatePickerDialog.OnDateSetListener onDateSetListener) {
        Calendar calendar = getCalendar();
        if (onDateSetListener == null) {
            onDateSetListener = this.f6873n;
        }
        new DatePickerDialog(getContext(), onDateSetListener, calendar.get(1), calendar.get(2), calendar.get(5)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(TimePickerDialog.OnTimeSetListener onTimeSetListener) {
        Calendar calendar = getCalendar();
        String string = Settings.System.getString(getContext().getContentResolver(), "time_12_24");
        boolean z10 = string == null || !string.equals("12");
        if (onTimeSetListener == null) {
            onTimeSetListener = this.f6874o;
        }
        new TimePickerDialog(getContext(), onTimeSetListener, calendar.get(11), calendar.get(12), z10).show();
    }

    private void O() {
        TextView textView;
        if (this.f6868i && this.f6869j) {
            String E = u3.g0.f34473r.E(this.f6870k, this.f6865f);
            String D = u3.g0.f34473r.D(this.f6870k, this.f6865f);
            this.f6862c.setText(E);
            this.f6863d.setText(D);
            return;
        }
        String text = getText();
        if (this.f6868i) {
            textView = this.f6862c;
        } else if (!this.f6869j) {
            return;
        } else {
            textView = this.f6863d;
        }
        textView.setText(text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(Calendar calendar) {
        J(calendar);
        Date time = calendar.getTime();
        if (time.equals(this.f6870k)) {
            return;
        }
        this.f6870k = time;
        O();
        d5.c cVar = this.f6860a;
        if (cVar != null) {
            cVar.x(this, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Calendar getCalendar() {
        Calendar calendar = Calendar.getInstance();
        Date date = this.f6870k;
        if (date != null) {
            calendar.setTime(date);
        }
        return calendar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getText() {
        return y3.l0.a(this.f6870k, this.f6864e, this.f6865f);
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        this.f6871l = jVar;
        n5.t.N(this.f6862c, jVar);
        n5.t.N(this.f6863d, jVar);
        androidx.appcompat.widget.g gVar = (androidx.appcompat.widget.g) this.f6862c;
        androidx.appcompat.widget.g gVar2 = (androidx.appcompat.widget.g) this.f6863d;
        if (this.f6871l.W1()) {
            if (this.f6871l.m1()) {
                gVar.setBackgroundResource(f.e.f27512m);
                gVar2.setBackgroundResource(f.e.f27512m);
                return;
            }
            return;
        }
        if (this.f6871l.m1()) {
            gVar.setBackgroundDrawable(null);
            gVar2.setBackgroundDrawable(null);
            return;
        }
        gVar.setBackgroundResource(f.e.D);
        gVar2.setBackgroundResource(f.e.D);
        if (this.f6861b.Q0() == 0) {
            gVar.setGravity(16);
            gVar2.setGravity(16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void K(String str, String str2) {
        this.f6864e = str;
        this.f6865f = str2;
        if (!str.equals("date")) {
            if (this.f6864e.equals("dtime") || this.f6864e.equals("datetime")) {
                this.f6868i = true;
                this.f6869j = true;
                if ((x3.v.d(this.f6865f) && this.f6865f.length() <= 5) || this.f6866g == 0) {
                    this.f6868i = false;
                }
            } else if (this.f6864e.equals("time")) {
                this.f6868i = false;
                this.f6869j = true;
            } else {
                u3.g0.f34465j.d("Unexpected datatype: " + str);
            }
            this.f6862c.setVisibility(!this.f6868i ? 0 : 8);
            this.f6863d.setVisibility(this.f6869j ? 0 : 8);
        }
        this.f6868i = true;
        this.f6869j = false;
        this.f6862c.setVisibility(!this.f6868i ? 0 : 8);
        this.f6863d.setVisibility(this.f6869j ? 0 : 8);
    }

    public void M(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("Listener cannot be null.");
        }
        if (this.f6868i) {
            L(new e(gVar));
        } else if (this.f6869j) {
            N(new f(gVar));
        }
    }

    public TextView getDateButton() {
        return this.f6862c;
    }

    protected k3.w getDefinition() {
        return this.f6861b;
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
        if (f3.c.k(this.f6864e, this.f6866g)) {
            return u3.g0.f34473r.l(this.f6870k, true, this.f6867h == 12);
        }
        if (this.f6864e.equals("date")) {
            return u3.g0.f34473r.x(this.f6870k);
        }
        return u3.g0.f34473r.l(this.f6870k, false, this.f6867h == 12);
    }

    @Override // d3.l
    public p3.r getThemeOverrideProperties() {
        return this.f6872m;
    }

    public TextView getTimeButton() {
        return this.f6863d;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return new GxTextView(getContext(), this.f6861b);
    }

    @Override // d3.l
    public void j(String str, String str2) {
        this.f6872m.d(str, str2);
        C(this.f6871l);
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        g4.h hVar = new g4.h(this);
        if (hVar.a()) {
            hVar.f();
        }
        if (this.f6869j) {
            N(null);
        }
        if (this.f6868i) {
            L(null);
        }
        return super.requestFocus(i10, rect);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f6862c.setEnabled(z10);
        this.f6863d.setEnabled(z10);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        Date C;
        if (f3.c.k(this.f6864e, this.f6866g)) {
            u3.a0 a0Var = u3.g0.f34473r;
            int i10 = this.f6867h;
            C = a0Var.C(str, true, i10 >= 8, i10 == 12);
        } else if (this.f6864e.equals("date")) {
            C = u3.g0.f34473r.getDate(str);
        } else {
            u3.a0 a0Var2 = u3.g0.f34473r;
            int i11 = this.f6867h;
            C = a0Var2.C(str, false, i11 >= 8, i11 == 12);
        }
        this.f6870k = C;
        O();
        if (!f3.c.k(this.f6864e, this.f6866g) || this.f6870k == null) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.f6870k);
        if (calendar.get(11) == 0 && calendar.get(12) == 0 && calendar.get(13) == 0 && calendar.get(14) == 0) {
            this.f6870k = null;
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }
}
