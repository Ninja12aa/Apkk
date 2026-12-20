package T9;

import android.content.Context;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoggerPlatformProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LT9/p;", "", "", "crashStoragePath", "appPackageId", "appVersion", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "getIsInForeground", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f8032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f8033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f8034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Context f8035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Function0<Boolean> f8036e;

    public p(@NotNull String crashStoragePath, @NotNull String appPackageId, @NotNull String appVersion, @Nullable Context context, @Nullable Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(crashStoragePath, "crashStoragePath");
        Intrinsics.checkNotNullParameter(appPackageId, "appPackageId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        this.f8032a = crashStoragePath;
        this.f8033b = appPackageId;
        this.f8034c = appVersion;
        this.f8035d = context;
        this.f8036e = function0;
    }

    public /* synthetic */ p(String str, String str2, String str3, Context context, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : context, (i10 & 16) != 0 ? null : function0);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.a(this.f8032a, pVar.f8032a) && Intrinsics.a(this.f8033b, pVar.f8033b) && Intrinsics.a(this.f8034c, pVar.f8034c) && Intrinsics.a(this.f8035d, pVar.f8035d) && Intrinsics.a(this.f8036e, pVar.f8036e);
    }

    public final int hashCode() {
        int iA = p183l7.i.a(p183l7.i.a(this.f8032a.hashCode() * 31, 31, this.f8033b), 31, this.f8034c);
        Context context = this.f8035d;
        int iHashCode = (iA + (context == null ? 0 : context.hashCode())) * 31;
        Function0<Boolean> function0 = this.f8036e;
        return iHashCode + (function0 != null ? function0.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "LoggerPlatformProviderConfig(crashStoragePath=" + this.f8032a + ", appPackageId=" + this.f8033b + ", appVersion=" + this.f8034c + ", context=" + this.f8035d + ", getIsInForeground=" + this.f8036e + ')';
    }
}
