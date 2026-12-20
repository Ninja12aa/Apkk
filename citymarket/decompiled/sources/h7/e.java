package h7;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import com.onesignal.e2;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
public abstract class e implements i7.c {

    /* renamed from: a, reason: collision with root package name */
    private final e2 f28717a;

    /* renamed from: b, reason: collision with root package name */
    private final b f28718b;

    /* renamed from: c, reason: collision with root package name */
    private final l f28719c;

    public e(e2 e2Var, b bVar, l lVar) {
        aa.k.f(e2Var, "logger");
        aa.k.f(bVar, "outcomeEventsCache");
        aa.k.f(lVar, "outcomeEventsService");
        this.f28717a = e2Var;
        this.f28718b = bVar;
        this.f28719c = lVar;
    }

    @Override // i7.c
    public void a(i7.b bVar) {
        aa.k.f(bVar, Constants.FirelogAnalytics.PARAM_EVENT);
        this.f28718b.k(bVar);
    }

    @Override // i7.c
    public List b(String str, List list) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        aa.k.f(list, "influences");
        List g10 = this.f28718b.g(str, list);
        this.f28717a.b("OneSignal getNotCachedUniqueOutcome influences: " + g10);
        return g10;
    }

    @Override // i7.c
    public void c(i7.b bVar) {
        aa.k.f(bVar, "eventParams");
        this.f28718b.m(bVar);
    }

    @Override // i7.c
    public List d() {
        return this.f28718b.e();
    }

    @Override // i7.c
    public void e(Set set) {
        aa.k.f(set, "unattributedUniqueOutcomeEvents");
        this.f28717a.b("OneSignal save unattributedUniqueOutcomeEvents: " + set);
        this.f28718b.l(set);
    }

    @Override // i7.c
    public void g(String str, String str2) {
        aa.k.f(str, "notificationTableName");
        aa.k.f(str2, "notificationIdColumnName");
        this.f28718b.c(str, str2);
    }

    @Override // i7.c
    public Set h() {
        Set i10 = this.f28718b.i();
        this.f28717a.b("OneSignal getUnattributedUniqueOutcomeEventsSentByChannel: " + i10);
        return i10;
    }

    @Override // i7.c
    public void i(i7.b bVar) {
        aa.k.f(bVar, "outcomeEvent");
        this.f28718b.d(bVar);
    }

    protected final e2 j() {
        return this.f28717a;
    }

    public final l k() {
        return this.f28719c;
    }
}
