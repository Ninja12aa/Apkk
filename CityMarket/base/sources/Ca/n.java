package Ca;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ILogHttpSender.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LCa/n;", "", "", "success", "", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "", "message", "<init>", "(ZILjava/lang/String;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f1016c;

    public n(boolean z10, int i10, @Nullable String str) {
        this.f1014a = z10;
        this.f1015b = i10;
        this.f1016c = str;
    }

    public /* synthetic */ n(boolean z10, int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, i10, (i11 & 4) != 0 ? null : str);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f1014a == nVar.f1014a && this.f1015b == nVar.f1015b && Intrinsics.a(this.f1016c, nVar.f1016c);
    }

    public final int hashCode() {
        int iE = p183l7.h.e(this.f1015b, Boolean.hashCode(this.f1014a) * 31, 31);
        String str = this.f1016c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LogHttpResponse(success=");
        sb2.append(this.f1014a);
        sb2.append(", statusCode=");
        sb2.append(this.f1015b);
        sb2.append(", message=");
        return p183l7.h.h(sb2, this.f1016c, ')');
    }
}
