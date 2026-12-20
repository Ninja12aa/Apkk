package com.genexus.android.core.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.RelativeLayout;
import android.widget.TimePicker;
import java.util.Calendar;

/* loaded from: classes.dex */
public abstract class e extends RelativeLayout implements View.OnClickListener, DatePicker.OnDateChangedListener, TimePicker.OnTimeChangedListener {

    /* renamed from: a, reason: collision with root package name */
    private DatePicker f6721a;

    /* renamed from: b, reason: collision with root package name */
    private TimePicker f6722b;

    /* renamed from: c, reason: collision with root package name */
    private Calendar f6723c;

    /* renamed from: d, reason: collision with root package name */
    private d5.c f6724d;

    /* renamed from: e, reason: collision with root package name */
    private c1 f6725e;

    /* renamed from: f, reason: collision with root package name */
    private long f6726f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6727g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f6728h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f6729i;

    /* renamed from: j, reason: collision with root package name */
    private o f6730j;

    public e(Context context) {
        this(context, null);
    }

    public void d(d5.c cVar, c1 c1Var) {
        this.f6724d = cVar;
        this.f6725e = c1Var;
    }

    public void f() {
        this.f6730j = new o();
    }

    public Calendar getCalendar() {
        return this.f6723c;
    }

    public long getDateTimeMillis() {
        return this.f6723c.getTimeInMillis();
    }

    public void h(int i10, int i11, int i12) {
        this.f6721a.updateDate(i10, i11, i12);
    }

    public void j(int i10, int i11) {
        this.f6722b.setCurrentHour(Integer.valueOf(i10));
        this.f6722b.setCurrentMinute(Integer.valueOf(i11));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // android.widget.DatePicker.OnDateChangedListener
    public void onDateChanged(DatePicker datePicker, int i10, int i11, int i12) {
        o oVar = this.f6730j;
        if (oVar != null) {
            oVar.g(datePicker, i10, i11, i12);
            i10 = this.f6730j.e();
            i11 = this.f6730j.d();
            i12 = this.f6730j.b();
        }
        Calendar calendar = this.f6723c;
        calendar.set(i10, i11, i12, calendar.get(11), this.f6723c.get(12));
        if (this.f6724d == null || this.f6725e == null || this.f6723c.getTimeInMillis() == this.f6726f || this.f6727g) {
            return;
        }
        this.f6724d.x(this.f6725e, true);
        this.f6726f = this.f6723c.getTimeInMillis();
    }

    @Override // android.widget.TimePicker.OnTimeChangedListener
    public void onTimeChanged(TimePicker timePicker, int i10, int i11) {
        Calendar calendar = this.f6723c;
        calendar.set(calendar.get(1), this.f6723c.get(2), this.f6723c.get(5), i10, i11, 0);
    }

    public void setCurrentValue(Calendar calendar) {
        this.f6727g = true;
        h(calendar.get(1), calendar.get(2), calendar.get(5));
        j(calendar.get(11), calendar.get(12));
        this.f6726f = calendar.getTimeInMillis();
        this.f6727g = false;
    }

    public void setIs24HourView(boolean z10) {
        Integer currentHour = z10 ? this.f6722b.getCurrentHour() : null;
        this.f6722b.setIs24HourView(Boolean.valueOf(z10));
        if (currentHour != null) {
            this.f6722b.setCurrentHour(currentHour);
        }
    }

    public void setMaxDate(long j10) {
        this.f6730j.h(j10);
    }

    public void setMinDate(long j10) {
        this.f6730j.i(j10);
    }

    public void setShowDate(boolean z10) {
        this.f6728h = z10;
        this.f6721a.setVisibility(z10 ? 0 : 8);
    }

    public void setShowTime(boolean z10) {
        this.f6729i = z10;
        this.f6722b.setVisibility(z10 ? 0 : 8);
    }

    public e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public e(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f6727g = false;
        this.f6728h = true;
        this.f6729i = true;
        this.f6730j = null;
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(i2.u.f29134d, (ViewGroup) this, true);
        this.f6723c = Calendar.getInstance();
        DatePicker datePicker = (DatePicker) findViewById(i2.t.f29096h);
        this.f6721a = datePicker;
        datePicker.init(this.f6723c.get(1), this.f6723c.get(2), this.f6723c.get(5), this);
        if (u3.g0.f34458c.j() < 720) {
            this.f6721a.setCalendarViewShown(false);
        }
        TimePicker timePicker = (TimePicker) findViewById(i2.t.f29114q);
        this.f6722b = timePicker;
        timePicker.setOnTimeChangedListener(this);
    }
}
