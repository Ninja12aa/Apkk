package na;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class r extends qa.k implements SensorEventListener {

    /* renamed from: b, reason: collision with root package name */
    private Sensor f31923b;

    /* renamed from: c, reason: collision with root package name */
    private SensorManager f31924c;

    /* renamed from: d, reason: collision with root package name */
    private JSONObject f31925d;

    /* renamed from: e, reason: collision with root package name */
    private JSONArray f31926e;

    /* renamed from: f, reason: collision with root package name */
    private Handler f31927f;

    /* renamed from: g, reason: collision with root package name */
    private JSONArray f31928g;

    /* renamed from: h, reason: collision with root package name */
    private e f31929h;

    /* renamed from: i, reason: collision with root package name */
    private int f31930i;

    /* renamed from: j, reason: collision with root package name */
    private Context f31931j;

    /* renamed from: k, reason: collision with root package name */
    private long f31932k = 0;

    r(Context context, e eVar, Handler handler, int i10) {
        this.f31927f = handler;
        this.f31929h = eVar;
        SensorManager sensorManager = (SensorManager) eVar.b().getSystemService("sensor");
        this.f31924c = sensorManager;
        this.f31930i = i10;
        this.f31923b = sensorManager.getDefaultSensor(i10);
        this.f31931j = context;
    }

    private void c(SensorManager sensorManager) {
        f(sensorManager);
    }

    private void f(SensorManager sensorManager) {
        try {
            Sensor sensor = this.f31923b;
            if (sensor != null) {
                sensorManager.registerListener(this, sensor, 50000, this.f31927f);
                JSONObject i10 = g.i(this.f31925d, g.h(this.f31923b));
                this.f31925d = i10;
                if (this.f31930i == 1) {
                    i10.put("t", "ac");
                }
                if (this.f31930i == 4) {
                    this.f31925d.put("t", "gy");
                }
            }
        } catch (JSONException e10) {
            pa.a.b(getClass(), 3, e10);
        }
    }

    private void g(SensorManager sensorManager) {
        sensorManager.unregisterListener(this);
    }

    private void h() {
        try {
            this.f31925d.put("p", this.f31928g);
            this.f31926e.put(this.f31925d);
        } catch (JSONException e10) {
            pa.a.b(getClass(), 3, e10);
        }
    }

    public void b() {
        this.f31925d = new JSONObject();
        this.f31928g = new JSONArray();
        this.f31926e = new JSONArray();
        a();
    }

    public JSONObject d() {
        if (this.f31923b == null) {
            return new JSONObject();
        }
        g(this.f31924c);
        h();
        return this.f31925d;
    }

    public void e() {
        c(this.f31924c);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f31932k <= 25 || this.f31928g.length() >= 150) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(String.valueOf(sensorEvent.values[0]));
        jSONArray.put(String.valueOf(sensorEvent.values[1]));
        jSONArray.put(String.valueOf(sensorEvent.values[2]));
        jSONArray.put(currentTimeMillis);
        this.f31928g.put(jSONArray);
        this.f31932k = currentTimeMillis;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f31927f == null) {
            return;
        }
        e();
    }
}
