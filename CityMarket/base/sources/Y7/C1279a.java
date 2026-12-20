package Y7;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LY7/a;", "", "", "packageName", "versionName", "appBuildVersion", "deviceManufacturer", "LY7/z;", "currentProcessDetails", "", "appProcessDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LY7/z;Ljava/util/List;)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class C1279a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f9979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f9980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f9981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f9982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final z f9983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<z> f9984f;

    public C1279a(@NotNull String packageName, @NotNull String versionName, @NotNull String appBuildVersion, @NotNull String deviceManufacturer, @NotNull z currentProcessDetails, @NotNull List<z> appProcessDetails) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(appBuildVersion, "appBuildVersion");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(currentProcessDetails, "currentProcessDetails");
        Intrinsics.checkNotNullParameter(appProcessDetails, "appProcessDetails");
        this.f9979a = packageName;
        this.f9980b = versionName;
        this.f9981c = appBuildVersion;
        this.f9982d = deviceManufacturer;
        this.f9983e = currentProcessDetails;
        this.f9984f = appProcessDetails;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1279a)) {
            return false;
        }
        C1279a c1279a = (C1279a) obj;
        return Intrinsics.a(this.f9979a, c1279a.f9979a) && Intrinsics.a(this.f9980b, c1279a.f9980b) && Intrinsics.a(this.f9981c, c1279a.f9981c) && Intrinsics.a(this.f9982d, c1279a.f9982d) && Intrinsics.a(this.f9983e, c1279a.f9983e) && Intrinsics.a(this.f9984f, c1279a.f9984f);
    }

    public final int hashCode() {
        return this.f9984f.hashCode() + ((this.f9983e.hashCode() + p183l7.i.a(p183l7.i.a(p183l7.i.a(this.f9979a.hashCode() * 31, 31, this.f9980b), 31, this.f9981c), 31, this.f9982d)) * 31);
    }

    @NotNull
    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f9979a + ", versionName=" + this.f9980b + ", appBuildVersion=" + this.f9981c + ", deviceManufacturer=" + this.f9982d + ", currentProcessDetails=" + this.f9983e + ", appProcessDetails=" + this.f9984f + ')';
    }
}
