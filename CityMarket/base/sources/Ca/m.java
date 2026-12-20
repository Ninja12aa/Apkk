package Ca;

import E.z;
import java.util.Arrays;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ILogHttpSender.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LCa/m;", "", "", "url", "", "headers", "contentType", "", "body", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[B)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f1011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f1012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final byte[] f1013d;

    public m(@NotNull String url, @NotNull Map<String, String> headers, @NotNull String contentType, @NotNull byte[] body) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f1010a = url;
        this.f1011b = headers;
        this.f1012c = contentType;
        this.f1013d = body;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.a(this.f1010a, mVar.f1010a) && Intrinsics.a(this.f1011b, mVar.f1011b) && Intrinsics.a(this.f1012c, mVar.f1012c) && Arrays.equals(this.f1013d, mVar.f1013d);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1013d) + p183l7.i.a(z.c(this.f1011b, this.f1010a.hashCode() * 31, 31), 31, this.f1012c);
    }

    @NotNull
    public final String toString() {
        return "LogHttpRequest(url=" + this.f1010a + ", headers=" + this.f1011b + ", contentType=" + this.f1012c + ", body=" + Arrays.toString(this.f1013d) + ')';
    }
}
