package Jb;

import com.appsflyer.AdRevenueScheme;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PropertiesObject.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001B]\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LJb/f;", "", "", "", "tags", "language", "timezoneId", AdRevenueScheme.COUNTRY, "", "latitude", "longitude", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f3864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f3865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f3866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f3867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Double f3868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Double f3869f;

    public f() {
        this(null, null, null, null, null, null, 63, null);
    }

    public f(@Nullable Map<String, String> map, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Double d10, @Nullable Double d11) {
        this.f3864a = map;
        this.f3865b = str;
        this.f3866c = str2;
        this.f3867d = str3;
        this.f3868e = d10;
        this.f3869f = d11;
    }

    public /* synthetic */ f(Map map, String str, String str2, String str3, Double d10, Double d11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : d10, (i10 & 32) != 0 ? null : d11);
    }
}
