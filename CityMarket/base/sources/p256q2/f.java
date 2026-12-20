package p256q2;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p246p8.a;

/* JADX INFO: compiled from: ResponseErrorException.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/emarsys/core/api/ResponseErrorException;", "Ljava/lang/Exception;", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "", "statusMessage", "", "body", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getStatusCode", "()I", "getStatusMessage", "()Ljava/lang/String;", "getBody", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "core-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class f extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f34892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f34893c;

    public f(int i10, @Nullable String str, @Nullable String str2) {
        super(str);
        this.f34891a = i10;
        this.f34892b = str;
        this.f34893c = str2;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof f)) {
            return false;
        }
        f fVar = (f) other;
        return this.f34891a == fVar.f34891a && Intrinsics.a(this.f34892b, fVar.f34892b) && Intrinsics.a(this.f34893c, fVar.f34893c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f34891a) * 31;
        String str = this.f34892b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f34893c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ResponseErrorException(statusCode=");
        sb2.append(this.f34891a);
        sb2.append(", statusMessage=");
        sb2.append(this.f34892b);
        sb2.append(", body=");
        return a.h(this.f34893c, ")", sb2);
    }
}
