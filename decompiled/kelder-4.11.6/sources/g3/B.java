package g3;

import android.media.CamcorderProfile;
import com.google.android.gms.internal.measurement.C0824f1;
import com.google.android.gms.internal.measurement.C0825f2;
import com.google.android.gms.internal.measurement.C0844h1;
import com.google.android.gms.internal.measurement.C0874k1;
import com.google.android.gms.internal.measurement.C0914o2;
import java.util.List;
import m.InterfaceC1575n;
import m.MenuC1570i;
import u.InterfaceC1765e;
import w0.InterfaceC1834t;

/* loaded from: classes.dex */
public final /* synthetic */ class B implements InterfaceC1412w, InterfaceC1575n, InterfaceC1765e, InterfaceC1834t {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ B f8981T = new B(0);

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ B f8982U = new B(1);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ B f8983V = new B(2);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ B f8984W = new B(3);

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ B f8985X = new B(4);

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ B f8986Y = new B(5);

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ B f8987Z = new B(6);

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ B f8988a0 = new B(7);

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ B f8989b0 = new B(8);

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ B f8990c0 = new B(9);

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ B f8991d0 = new B(10);

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ B f8992e0 = new B(11);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8993S;

    public /* synthetic */ B(int i5) {
        this.f8993S = i5;
    }

    @Override // u.InterfaceC1765e
    public CamcorderProfile c(int i5, int i6) {
        return CamcorderProfile.get(i5, i6);
    }

    @Override // u.InterfaceC1765e
    public boolean d(int i5, int i6) {
        return CamcorderProfile.hasProfile(i5, i6);
    }

    @Override // m.InterfaceC1575n
    public boolean e(MenuC1570i menuC1570i) {
        return false;
    }

    @Override // g3.InterfaceC1412w
    public Object zza() {
        switch (this.f8993S) {
            case 0:
                List list = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(50L, "measurement.experiment.max_ids", 21).get()).longValue());
            case 1:
                List list2 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(7200000L, "measurement.redaction.app_instance_id.ttl", 62).get();
            case 2:
                List list3 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(56, "measurement.rb.attribution.uri_authority", "google-analytics.com").get();
            case 3:
                List list4 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(13, "measurement.rb.attribution.event_params", "value|currency").get();
            case 4:
                List list5 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(90L, "measurement.rb.attribution.client.min_time_after_boot_seconds", 55).get()).longValue());
            case 5:
                List list6 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(3000L, "measurement.rb.attribution.notify_app_delay_millis", 30).get()).longValue());
            case 6:
                List list7 = G.f9110a;
                return (Boolean) com.google.android.gms.internal.measurement.D1.f6781a.get();
            case 7:
                List list8 = G.f9110a;
                return Integer.valueOf((int) ((Long) C0874k1.f7409a.get()).longValue());
            case 8:
                List list9 = G.f9110a;
                return (Boolean) C0914o2.f7472a.get();
            case 9:
                List list10 = G.f9110a;
                com.google.android.gms.internal.measurement.U1.f7137T.get();
                return (Boolean) com.google.android.gms.internal.measurement.W1.f7174a.b(4, "measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true).get();
            case 10:
                List list11 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(100000L, "measurement.upload.max_events_per_day", 71).get()).longValue());
            default:
                return new Boolean(((Boolean) C0825f2.f7318a.get()).booleanValue());
        }
    }

    @Override // m.InterfaceC1575n
    public void a(MenuC1570i menuC1570i, boolean z2) {
    }

    @Override // w0.InterfaceC1834t
    public void b(int i5, int i6, int i7, boolean z2) {
    }

    @Override // w0.InterfaceC1834t
    public void f(int i5, int i6, int i7, int i8) {
    }
}
