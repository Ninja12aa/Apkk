package p344va;

import android.location.Location;
import io.flutter.plugins.firebase.analytics.Constants;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.jetbrains.annotations.NotNull;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p375xa.b;

/* JADX INFO: compiled from: LocationCapturer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lva/a;", "Lxa/b;", "Lua/a;", "Ln9/e;", "_applicationService", "LN9/a;", "_time", "LAa/a;", "_prefs", "LWb/b;", "_propertiesModelStore", "Lxa/a;", "_controller", "<init>", "(Ln9/e;LN9/a;LAa/a;LWb/b;Lxa/a;)V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements b, p328ua.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f36694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final N9.a f36695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Aa.a f36696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Wb.b f36697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p375xa.a f36698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36699f;

    public a(@NotNull e _applicationService, @NotNull N9.a _time, @NotNull Aa.a _prefs, @NotNull Wb.b _propertiesModelStore, @NotNull p375xa.a _controller) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_time, "_time");
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_controller, "_controller");
        this.f36694a = _applicationService;
        this.f36695b = _time;
        this.f36696c = _prefs;
        this.f36697d = _propertiesModelStore;
        this.f36698e = _controller;
        _controller.q(this);
    }

    @Override // p328ua.a
    public final void a() {
        Location locationB = this.f36698e.b();
        if (locationB != null) {
            c(locationB);
        } else {
            this.f36696c.a(this.f36695b.b());
        }
    }

    @Override // p328ua.a
    public final void b() {
        this.f36699f = true;
    }

    public final void c(Location location) {
        p360wa.a aVar = new p360wa.a();
        aVar.f36881c = Float.valueOf(location.getAccuracy());
        aVar.f36883e = Boolean.valueOf(!this.f36694a.a());
        aVar.f36882d = this.f36699f ? 0 : 1;
        aVar.f36884f = Long.valueOf(location.getTime());
        if (this.f36699f) {
            BigDecimal bigDecimal = new BigDecimal(location.getLatitude());
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            aVar.f36879a = Double.valueOf(bigDecimal.setScale(7, roundingMode).doubleValue());
            aVar.f36880b = Double.valueOf(new BigDecimal(location.getLongitude()).setScale(7, roundingMode).doubleValue());
        } else {
            aVar.f36879a = Double.valueOf(location.getLatitude());
            aVar.f36880b = Double.valueOf(location.getLongitude());
        }
        Wb.a aVarF = this.f36697d.f();
        g.d0(aVarF, "locationLongitude", aVar.f36880b);
        g.d0(aVarF, "locationLatitude", aVar.f36879a);
        Float f10 = aVar.f36881c;
        Intrinsics.checkNotNullParameter("locationAccuracy", Constants.NAME);
        Intrinsics.checkNotNullParameter("NORMAL", "tag");
        aVarF.a0("locationAccuracy", f10, "NORMAL", false);
        g.c0(aVarF, "locationBackground", aVar.f36883e);
        Integer num = aVar.f36882d;
        Intrinsics.checkNotNullParameter("locationType", Constants.NAME);
        Intrinsics.checkNotNullParameter("NORMAL", "tag");
        aVarF.a0("locationType", num, "NORMAL", false);
        Long l9 = aVar.f36884f;
        Intrinsics.checkNotNullParameter("locationTimestamp", Constants.NAME);
        Intrinsics.checkNotNullParameter("NORMAL", "tag");
        aVarF.a0("locationTimestamp", l9, "NORMAL", false);
        this.f36696c.a(this.f36695b.b());
    }

    @Override // p375xa.b
    public final void onLocationChanged(@NotNull Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        S9.a.b("LocationController fireCompleteForLocation with location: " + location);
        c(location);
    }
}
