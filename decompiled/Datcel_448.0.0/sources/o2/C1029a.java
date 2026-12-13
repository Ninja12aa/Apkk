package o2;

import E2.e;
import E4.g;
import I.RunnableC0054c;
import J2.C0077d;
import Y6.i;
import Z6.f;
import Z6.h;
import Z6.j;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import Z6.v;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.content.IntentFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Map;
import l0.AbstractActivityC0918A;
import q.f1;
import w6.AbstractC1422b;

/* renamed from: o2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1029a implements V6.b, W6.a, p, v {

    /* renamed from: b, reason: collision with root package name */
    public Application f14543b;

    /* renamed from: c, reason: collision with root package name */
    public AbstractActivityC0918A f14544c;

    /* renamed from: d, reason: collision with root package name */
    public BluetoothAdapter f14545d;

    /* renamed from: e, reason: collision with root package name */
    public V6.a f14546e;

    /* renamed from: f, reason: collision with root package name */
    public W6.b f14547f;

    /* renamed from: t, reason: collision with root package name */
    public r f14548t;

    /* renamed from: u, reason: collision with root package name */
    public h f14549u;

    /* renamed from: v, reason: collision with root package name */
    public j f14550v;

    /* renamed from: a, reason: collision with root package name */
    public final Object f14542a = new Object();

    /* renamed from: w, reason: collision with root package name */
    public final d f14551w = new d();

    /* renamed from: x, reason: collision with root package name */
    public final b f14552x = new b();

    /* renamed from: y, reason: collision with root package name */
    public final c f14553y = new c();

    /* renamed from: z, reason: collision with root package name */
    public final C0077d f14554z = new C0077d(this, 3);

    /* renamed from: A, reason: collision with root package name */
    public final com.dexterous.flutterlocalnotifications.a f14541A = new com.dexterous.flutterlocalnotifications.a(this);

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        this.f14547f = bVar;
        V6.a aVar = this.f14546e;
        f fVar = aVar.f7108c;
        Application application = (Application) aVar.f7106a;
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) ((f1) bVar).f15288a;
        synchronized (this.f14542a) {
            AbstractC1422b.b("BluetoothPrintPlusPlugin", 3, "setup");
            this.f14544c = abstractActivityC0918A;
            this.f14543b = application;
            r rVar = new r(fVar, "bluetooth_print_plus/methods");
            this.f14548t = rVar;
            rVar.b(this);
            r rVar2 = new r(fVar, "bluetooth_print_plus_tsc");
            d dVar = this.f14551w;
            dVar.f14559a = rVar2;
            rVar2.b(dVar);
            r rVar3 = new r(fVar, "bluetooth_print_plus_cpcl");
            b bVar2 = this.f14552x;
            bVar2.f14555a = rVar3;
            rVar3.b(bVar2);
            r rVar4 = new r(fVar, "bluetooth_print_plus_esc");
            c cVar = this.f14553y;
            cVar.f14557a = rVar4;
            rVar4.b(cVar);
            j jVar = new j(fVar, "bluetooth_print_plus/state");
            this.f14550v = jVar;
            jVar.a(this.f14541A);
            this.f14545d = BluetoothAdapter.getDefaultAdapter();
            ((f1) bVar).b(this);
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.bluetooth.device.action.FOUND");
                intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
                this.f14543b.registerReceiver(this.f14554z, intentFilter);
            } catch (Exception unused) {
            }
        }
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        this.f14546e = aVar;
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        AbstractC1422b.b("BluetoothPrintPlusPlugin", 3, "teardown");
        this.f14543b.unregisterReceiver(this.f14554z);
        this.f14543b = null;
        ((HashSet) ((f1) this.f14547f).f15290c).remove(this);
        this.f14547f = null;
        this.f14548t.b(null);
        this.f14548t = null;
        this.f14550v.a(null);
        this.f14550v = null;
        this.f14545d = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f14546e = null;
    }

    @Override // Z6.p
    public final void onMethodCall(o oVar, q qVar) {
        boolean z8 = true;
        boolean z9 = false;
        if (this.f14545d == null && !"isAvailable".equals(oVar.f8214a)) {
            ((i) qVar).a(null, "bluetooth_unavailable", "the device does not have bluetooth");
            return;
        }
        String str = oVar.f8214a;
        str.getClass();
        switch (str) {
            case "startScan":
                AbstractC1422b.b("BluetoothPrintPlusPlugin", 3, "start scan...");
                try {
                    String[] strArr = {"android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_SCAN", "android.permission.ACCESS_FINE_LOCATION"};
                    Application application = this.f14543b;
                    if (application == null) {
                        throw new IllegalArgumentException("Can't check permissions for null context");
                    }
                    int i9 = 0;
                    while (true) {
                        if (i9 < 5) {
                            if (J.d.a(application, strArr[i9]) != 0) {
                                z8 = false;
                            } else {
                                i9++;
                            }
                        }
                    }
                    if (z8) {
                        this.f14545d.startDiscovery();
                    } else {
                        e.G(this.f14544c, strArr);
                    }
                    ((i) qVar).c(null);
                    return;
                } catch (Exception e9) {
                    ((i) qVar).a(e9, "startScan", e9.getMessage());
                    return;
                }
            case "state":
                try {
                    int state = this.f14545d.getState();
                    if (state == 10) {
                        ((i) qVar).c(1);
                    } else if (state == 12) {
                        ((i) qVar).c(0);
                    }
                    return;
                } catch (SecurityException unused) {
                    ((i) qVar).a(null, "invalid_argument", "argument 'address' not found");
                    return;
                }
            case "write":
                try {
                    boolean r9 = u2.i.f16520a.r((byte[]) oVar.a("data"));
                    AbstractC1422b.b("BluetoothPrintPlusPlugin", 2, r9 ? "发送成功" : "发送失败");
                    ((i) qVar).c(Boolean.valueOf(r9));
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            case "disconnect":
                g gVar = u2.i.f16520a;
                if (gVar != null) {
                    gVar.e();
                    u2.i.f16520a = null;
                }
                ((i) qVar).c(null);
                return;
            case "connect":
                String str2 = (String) ((Map) oVar.f8215b).get("address");
                this.f14545d.cancelDiscovery();
                p2.b.q().e(new RunnableC0054c(28, this, str2, z9));
                ((i) qVar).c(null);
                return;
            case "stopScan":
                this.f14545d.cancelDiscovery();
                ((i) qVar).c(null);
                return;
            default:
                ((i) qVar).b();
                return;
        }
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        onAttachedToActivity(bVar);
    }

    @Override // Z6.v
    public final boolean onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        AbstractC1422b.b("BluetoothPrintPlusPlugin", 2, "onRequestPermissionsResult");
        if (i9 != 1452) {
            return false;
        }
        if (iArr[0] != 0) {
            throw null;
        }
        this.f14545d.startDiscovery();
        return true;
    }
}
