package j5;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import com.genexus.android.core.controls.GxTextView;
import com.genexus.android.core.controls.c1;
import java.util.Calendar;
import java.util.Date;
import u3.a0;
import u3.g0;

/* loaded from: classes.dex */
public class d extends com.genexus.android.core.controls.e implements c1 {

    /* renamed from: k, reason: collision with root package name */
    private boolean f29566k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f29567l;

    /* renamed from: m, reason: collision with root package name */
    private Context f29568m;

    /* renamed from: n, reason: collision with root package name */
    private k3.w f29569n;

    /* renamed from: o, reason: collision with root package name */
    private Calendar f29570o;

    /* renamed from: p, reason: collision with root package name */
    private String f29571p;

    /* renamed from: q, reason: collision with root package name */
    private String f29572q;

    /* renamed from: r, reason: collision with root package name */
    private int f29573r;

    /* renamed from: s, reason: collision with root package name */
    private int f29574s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f29575t;

    /* renamed from: u, reason: collision with root package name */
    private long f29576u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f29577v;

    /* renamed from: w, reason: collision with root package name */
    private long f29578w;

    public d(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        this.f29566k = true;
        this.f29567l = false;
        this.f29575t = false;
        this.f29577v = false;
        this.f29568m = context;
        String string = Settings.System.getString(context.getContentResolver(), "time_12_24");
        setIs24HourView((string == null || string.equals("12")) ? false : true);
        setShowDate(this.f29566k);
        setShowTime(this.f29567l);
        if (this.f29575t || this.f29577v) {
            f();
        }
        if (this.f29575t) {
            setMinDate(this.f29576u);
        }
        if (this.f29577v) {
            setMaxDate(this.f29578w);
        }
        Calendar calendar = this.f29570o;
        if (calendar != null) {
            setCurrentValue(calendar);
        }
        setLayoutDefinition(wVar);
        d(cVar, this);
    }

    private static Date k(Calendar calendar) {
        calendar.set(13, 0);
        return calendar.getTime();
    }

    private void setAttType(String str) {
        this.f29572q = str;
        if (str.equals("date")) {
            this.f29566k = true;
            this.f29567l = false;
            return;
        }
        if (!this.f29572q.equals("dtime") && !this.f29572q.equals("datetime")) {
            if (this.f29572q.equals("time")) {
                this.f29566k = false;
                this.f29567l = true;
                return;
            }
            return;
        }
        this.f29566k = true;
        this.f29567l = true;
        if ((!x3.v.d(this.f29571p) || this.f29571p.length() > 5) && this.f29573r != 0) {
            return;
        }
        this.f29566k = false;
    }

    private void setInputType(String str) {
        this.f29571p = str;
    }

    private void setLayoutDefinition(k3.w wVar) {
        this.f29569n = wVar;
        String c10 = wVar.d1().c();
        String T0 = this.f29569n.b1().T0();
        this.f29573r = this.f29569n.b1().getLength();
        this.f29574s = this.f29569n.b1().l();
        setInputType(T0);
        setAttType(c10);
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
        Date k10 = k(getCalendar());
        if (f3.c.k(this.f29572q, this.f29573r)) {
            return g0.f34473r.l(k10, true, this.f29574s == 12);
        }
        if (this.f29572q.equals("date")) {
            return g0.f34473r.x(k10);
        }
        return g0.f34473r.l(k10, false, this.f29574s == 12);
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return new GxTextView(getContext(), this.f29569n);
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
        Date C;
        if (str == null || str.length() <= 0) {
            return;
        }
        if (f3.c.k(this.f29572q, this.f29573r)) {
            a0 a0Var = g0.f34473r;
            int i10 = this.f29574s;
            C = a0Var.C(str, true, i10 >= 8, i10 == 12);
        } else if (!this.f29572q.equals("date") && (this.f29572q.equals("dtime") || this.f29572q.equals("datetime"))) {
            a0 a0Var2 = g0.f34473r;
            int i11 = this.f29574s;
            C = a0Var2.C(str, false, i11 >= 8, i11 == 12);
        } else {
            C = g0.f34473r.getDate(str);
        }
        if (C != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(C);
            this.f29570o = calendar;
            setCurrentValue(calendar);
        }
    }

    @Override // com.genexus.android.core.controls.e
    public void setMaxDate(long j10) {
        this.f29577v = true;
        this.f29578w = j10;
    }

    @Override // com.genexus.android.core.controls.e
    public void setMinDate(long j10) {
        this.f29575t = true;
        this.f29576u = j10;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }
}
