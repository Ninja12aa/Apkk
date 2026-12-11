package g3;

import com.google.android.gms.internal.measurement.C0824f1;
import com.google.android.gms.internal.measurement.C0844h1;
import com.google.android.gms.internal.measurement.C0885l2;
import com.google.android.gms.internal.measurement.Z1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class C implements InterfaceC1412w {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ C f9003T = new C(0);

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ C f9004U = new C(1);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ C f9005V = new C(2);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ C f9006W = new C(3);

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ C f9007X = new C(4);

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ C f9008Y = new C(5);

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ C f9009Z = new C(6);

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ C f9010a0 = new C(7);

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ C f9011b0 = new C(8);

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ C f9012c0 = new C(9);

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ C f9013d0 = new C(10);

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ C f9014e0 = new C(11);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9015S;

    public /* synthetic */ C(int i5) {
        this.f9015S = i5;
    }

    @Override // g3.InterfaceC1412w
    public Object zza() {
        switch (this.f9015S) {
            case 0:
                List list = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(27L, "measurement.upload.max_item_scoped_custom_parameters", 23).get()).longValue());
            case 1:
                List list2 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(100L, "measurement.upload.max_bundles", 67).get()).longValue());
            case 2:
                List list3 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(58, "measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion").get();
            case 3:
                List list4 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(59, "measurement.rb.attribution.query_parameters_to_remove", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING).get();
            case 4:
                List list5 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(0L, "measurement.rb.attribution.max_trigger_uris_queried_at_once", 25).get()).longValue());
            case 5:
                List list6 = G.f9110a;
                C0824f1.f7316T.get();
                return (Boolean) C0844h1.f7349a.b(10, "measurement.config.default_flag_values", true).get();
            case 6:
                List list7 = G.f9110a;
                return (Boolean) com.google.android.gms.internal.measurement.D1.f6783c.get();
            case 7:
                List list8 = G.f9110a;
                return (Boolean) com.google.android.gms.internal.measurement.A1.f6726a.get();
            case 8:
                List list9 = G.f9110a;
                com.google.android.gms.internal.measurement.U1.f7137T.get();
                return (Boolean) com.google.android.gms.internal.measurement.W1.f7174a.b(6, "measurement.rb.attribution.service", true).get();
            case 9:
                List list10 = G.f9110a;
                return (Boolean) Z1.f7224a.get();
            case 10:
                List list11 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(10000L, "measurement.ad_id_cache_time", 0).get();
            default:
                return new Boolean(((Boolean) C0885l2.f7426a.get()).booleanValue());
        }
    }
}
