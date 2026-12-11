package g3;

import com.google.android.gms.internal.measurement.C0795c2;
import com.google.android.gms.internal.measurement.C0824f1;
import com.google.android.gms.internal.measurement.C0844h1;
import com.google.android.gms.internal.measurement.C0855i2;
import com.google.android.gms.internal.measurement.C0949s2;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;
import v2.InterfaceC1810a;

/* renamed from: g3.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1419z implements InterfaceC1412w, InterfaceC1810a {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9813T = new C1419z(0);

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9814U = new C1419z(1);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9815V = new C1419z(2);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9816W = new C1419z(3);

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9817X = new C1419z(4);

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9818Y = new C1419z(5);

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9819Z = new C1419z(6);

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9820a0 = new C1419z(7);

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9821b0 = new C1419z(8);

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9822c0 = new C1419z(9);

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9823d0 = new C1419z(10);

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ C1419z f9824e0 = new C1419z(11);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9825S;

    public /* synthetic */ C1419z(int i5) {
        this.f9825S = i5;
    }

    @Override // v2.InterfaceC1810a
    public long a() {
        return System.currentTimeMillis();
    }

    public String toString() {
        switch (this.f9825S) {
            case 15:
                return "EmptyAction";
            default:
                return super.toString();
        }
    }

    @Override // g3.InterfaceC1412w
    public Object zza() {
        switch (this.f9825S) {
            case 0:
                List list = G.f9110a;
                com.google.android.gms.internal.measurement.R1.f7106T.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.T1.f7127a.f(-2L, "measurement.test.int_flag", 3).get()).longValue());
            case 1:
                List list2 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(100L, "measurement.max_bundles_per_iteration", 3).get()).longValue());
            case 2:
                List list3 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(1L, "measurement.dma_consent.max_daily_dcu_realtime_events", 18).get()).longValue());
            case 3:
                List list4 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(32, "measurement.rb.attribution.app_allowlist", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING).get();
            case 4:
                List list5 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(864000000L, "measurement.rb.attribution.max_queue_time", 57).get();
            case 5:
                List list6 = G.f9110a;
                C0824f1.f7316T.get();
                return (Boolean) C0844h1.f7349a.b(2, "measurement.config.bundle_for_all_apps_on_backgrounded", true).get();
            case 6:
                List list7 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(65536L, "measurement.upload.max_bundle_size", 66).get()).longValue());
            case 7:
                List list8 = G.f9110a;
                return (Boolean) C0949s2.f7545a.get();
            case 8:
                List list9 = G.f9110a;
                return (Boolean) C0855i2.f7369a.get();
            case 9:
                List list10 = G.f9110a;
                com.google.android.gms.internal.measurement.U1.f7137T.get();
                return (Boolean) com.google.android.gms.internal.measurement.W1.f7174a.b(8, "measurement.rb.attribution.uuid_generation", true).get();
            case 10:
                List list11 = G.f9110a;
                return (Boolean) C0795c2.f7276b.get();
            default:
                return new Boolean(((Boolean) com.google.android.gms.internal.measurement.J1.f6917b.get()).booleanValue());
        }
    }
}
