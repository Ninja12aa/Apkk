package U9;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IFeatureFlagsHttp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LU9/e;", "", "", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "", "body", "<init>", "(ILjava/lang/String;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f8352b;

    public e(int i10, @Nullable String str) {
        this.f8351a = i10;
        this.f8352b = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f8351a == eVar.f8351a && Intrinsics.a(this.f8352b, eVar.f8352b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f8351a) * 31;
        String str = this.f8352b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FeatureFlagsHttpResponse(statusCode=");
        sb2.append(this.f8351a);
        sb2.append(", body=");
        return p183l7.h.h(sb2, this.f8352b, ')');
    }
}
