package j5;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.widget.Chronometer;
import com.genexus.android.core.controls.c1;
import g3.q;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public class c extends Chronometer implements c1, d3.g, d3.d, Chronometer.OnChronometerTickListener {

    /* renamed from: a, reason: collision with root package name */
    private d5.c f29559a;

    /* renamed from: b, reason: collision with root package name */
    private k3.w f29560b;

    /* renamed from: c, reason: collision with root package name */
    private long f29561c;

    /* renamed from: d, reason: collision with root package name */
    private long f29562d;

    /* renamed from: e, reason: collision with root package name */
    private String f29563e;

    /* renamed from: f, reason: collision with root package name */
    private long f29564f;

    /* renamed from: g, reason: collision with root package name */
    private int f29565g;

    public c(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        String str;
        this.f29560b = wVar;
        this.f29559a = cVar;
        this.f29564f = 0L;
        this.f29565g = -1;
        k3.m W0 = wVar.W0();
        if (W0 != null) {
            this.f29561c = g0.f34473r.a(W0.k("@SDChronometerTickInterval"), 1L);
            this.f29562d = g0.f34473r.a(W0.k("@SDChronometerMaxValue"), 0L);
            str = W0.k("@SDChronometerMaxValueText");
        } else {
            this.f29561c = 1L;
            this.f29562d = 0L;
            str = "";
        }
        this.f29563e = str;
        setDisplayText(this);
    }

    private void setDisplayText(Chronometer chronometer) {
        long j10 = this.f29564f / 1000;
        long j11 = j10 / 3600;
        long j12 = j10 % 60;
        long j13 = (j10 / 60) % 60;
        long j14 = this.f29562d;
        chronometer.setText((j14 <= 0 || j10 < j14) ? String.format("%02d:%02d:%02d", Long.valueOf(j11), Long.valueOf(j13), Long.valueOf(j12)) : this.f29563e);
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        if (str.equalsIgnoreCase("MaxValue")) {
            this.f29562d = bVar.h();
            return;
        }
        if (str.equalsIgnoreCase("MaxValueText")) {
            this.f29563e = bVar.l();
            return;
        }
        g0.f34465j.t("GxChronometer", "Unsupported property: " + str);
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        n5.t.N(this, jVar);
    }

    public void f() {
        g0.f34465j.b("Gx Chronometer reset");
        this.f29564f = 0L;
        this.f29565g = -1;
        setBase(SystemClock.elapsedRealtime());
        setDisplayText(this);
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
        return Long.toString(this.f29564f / 1000);
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return true;
    }

    @Override // android.widget.Chronometer.OnChronometerTickListener
    public void onChronometerTick(Chronometer chronometer) {
        g0.f34465j.b("Gx Chronometer On Tick");
        this.f29564f = SystemClock.elapsedRealtime() - chronometer.getBase();
        setDisplayText(chronometer);
        int i10 = this.f29565g + 1;
        this.f29565g = i10;
        if (this.f29564f > 0 && this.f29559a != null) {
            long j10 = this.f29561c;
            if (j10 > 0 && i10 >= j10) {
                g0.f34465j.b("Gx Chronometer run On Tick Event");
                this.f29559a.y(this, "Tick");
                this.f29565g = 0;
            }
        }
        long j11 = this.f29564f / 1000;
        long j12 = this.f29562d;
        if (j12 <= 0 || j11 < j12) {
            return;
        }
        g0.f34465j.b("Gx Chronometer On Tick, stop because MaxValue " + this.f29562d + " reached in seconds " + j11 + " .");
        stop();
    }

    @Override // d3.d
    public q.b r(String str) {
        str.hashCode();
        if (str.equals("MaxValueText")) {
            return q.b.G(this.f29563e);
        }
        if (str.equals("MaxValue")) {
            return q.b.E(this.f29562d);
        }
        return null;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        this.f29564f = Long.parseLong(str) * 1000;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    @Override // android.widget.Chronometer
    public void start() {
        g0.f34465j.b("Gx Chronometer start");
        setBase(SystemClock.elapsedRealtime() - this.f29564f);
        setOnChronometerTickListener(this);
        super.start();
    }

    @Override // android.widget.Chronometer
    public void stop() {
        g0.f34465j.b("Gx Chronometer stop");
        this.f29565g = -1;
        setOnChronometerTickListener(null);
        super.stop();
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        if ("Start".equalsIgnoreCase(str) && list.size() == 0) {
            start();
            return null;
        }
        if ("Stop".equalsIgnoreCase(str) && list.size() == 0) {
            stop();
            return null;
        }
        if (!"Reset".equalsIgnoreCase(str) || list.size() != 0) {
            return null;
        }
        f();
        return null;
    }
}
