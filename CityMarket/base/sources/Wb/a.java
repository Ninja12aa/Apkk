package Wb;

import com.appsflyer.AdRevenueScheme;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p136i9.f;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: PropertiesModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR(\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR$\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR(\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R(\u0010\u001d\u001a\u0004\u0018\u00010\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010 \u001a\u0004\u0018\u00010\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR(\u0010&\u001a\u0004\u0018\u00010!2\b\u0010\u0005\u001a\u0004\u0018\u00010!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010,\u001a\u0004\u0018\u00010'2\b\u0010\u0005\u001a\u0004\u0018\u00010'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u00102\u001a\u0004\u0018\u00010-2\b\u0010\u0005\u001a\u0004\u0018\u00010-8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00108\u001a\u0004\u0018\u0001032\b\u0010\u0005\u001a\u0004\u0018\u0001038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, d2 = {"LWb/a;", "Li9/g;", "<init>", "()V", "", "value", "getOnesignalId", "()Ljava/lang/String;", "setOnesignalId", "(Ljava/lang/String;)V", "onesignalId", "getLanguage", "setLanguage", "language", "getCountry", "setCountry", AdRevenueScheme.COUNTRY, "getTimezone", "setTimezone", "timezone", "Li9/f;", "getTags", "()Li9/f;", "tags", "", "getLocationLatitude", "()Ljava/lang/Double;", "setLocationLatitude", "(Ljava/lang/Double;)V", "locationLatitude", "getLocationLongitude", "setLocationLongitude", "locationLongitude", "", "getLocationAccuracy", "()Ljava/lang/Float;", "setLocationAccuracy", "(Ljava/lang/Float;)V", "locationAccuracy", "", "getLocationType", "()Ljava/lang/Integer;", "setLocationType", "(Ljava/lang/Integer;)V", "locationType", "", "getLocationBackground", "()Ljava/lang/Boolean;", "setLocationBackground", "(Ljava/lang/Boolean;)V", "locationBackground", "", "getLocationTimestamp", "()Ljava/lang/Long;", "setLocationTimestamp", "(Ljava/lang/Long;)V", "locationTimestamp", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a extends g {

    /* JADX INFO: renamed from: Wb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PropertiesModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C0122a extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0122a f9165a = new C0122a();

        public C0122a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ String invoke() {
            return "US";
        }
    }

    /* JADX INFO: compiled from: PropertiesModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Li9/f;", "", "invoke", "()Li9/f;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function0<f<String>> {
        public b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final f<String> invoke() {
            return new f<>(a.this, "tags");
        }
    }

    public a() {
        super(null, null, 3, null);
    }

    @NotNull
    public final String getCountry() {
        return P(AdRevenueScheme.COUNTRY, C0122a.f9165a);
    }

    @Nullable
    public final String getLanguage() {
        return O("language", null);
    }

    @Nullable
    public final Float getLocationAccuracy() {
        Intrinsics.checkNotNullParameter("locationAccuracy", Constants.NAME);
        Object objJ = J("locationAccuracy", null);
        if (objJ == null) {
            return null;
        }
        if (objJ instanceof Float) {
            return (Float) objJ;
        }
        if (objJ instanceof Double) {
            return Float.valueOf((float) ((Number) objJ).doubleValue());
        }
        if (objJ instanceof Integer) {
            return Float.valueOf(((Number) objJ).intValue());
        }
        return objJ instanceof Long ? Float.valueOf(((Number) objJ).longValue()) : (Float) objJ;
    }

    @Nullable
    public final Boolean getLocationBackground() {
        return g.K(this, "locationBackground");
    }

    @Nullable
    public final Double getLocationLatitude() {
        return g.L(this, "locationLatitude");
    }

    @Nullable
    public final Double getLocationLongitude() {
        return g.L(this, "locationLongitude");
    }

    @Nullable
    public final Long getLocationTimestamp() {
        return N("locationTimestamp", null);
    }

    @Nullable
    public final Integer getLocationType() {
        return M("locationType", null);
    }

    @NotNull
    public final String getOnesignalId() {
        return P("onesignalId", null);
    }

    @NotNull
    public final f<String> getTags() {
        b bVar = new b();
        Intrinsics.checkNotNullParameter("tags", Constants.NAME);
        Intrinsics.checkNotNullParameter("tags", Constants.NAME);
        f<String> fVar = (f) J("tags", bVar);
        Intrinsics.d(fVar, "null cannot be cast to non-null type com.onesignal.common.modeling.MapModel<T of com.onesignal.common.modeling.Model.getMapModelProperty>");
        return fVar;
    }

    @Nullable
    public final String getTimezone() {
        return O("timezone", null);
    }

    @Override // p136i9.g
    @Nullable
    public final g n(@NotNull String property, @NotNull JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (!property.equals("tags")) {
            return null;
        }
        f fVar = new f(this, "tags");
        Iterator<String> itKeys = jsonObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.c(next);
            String string = jsonObject.getString(next);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            g.f0(fVar, next, string, null, 12);
        }
        return fVar;
    }
}
