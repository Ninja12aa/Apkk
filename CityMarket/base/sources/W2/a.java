package W2;

import com.emarsys.core.request.model.RequestMethod;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositeRequestModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u001bBi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016R\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/emarsys/core/request/model/CompositeRequestModel;", "Lcom/emarsys/core/request/model/RequestModel;", "id", "", "url", Constants.METHOD, "Lcom/emarsys/core/request/model/RequestMethod;", "payload", "", "", "headers", Constants.TIMESTAMP, "", "ttl", "originalRequestIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/emarsys/core/request/model/RequestMethod;Ljava/util/Map;Ljava/util/Map;JJ[Ljava/lang/String;)V", "getOriginalRequestIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "equals", "", "other", "hashCode", "", "toString", "Builder", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String[] f8810h;

    /* JADX INFO: renamed from: W2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CompositeRequestModel.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u001c\u0010\u0010\u001a\u00020\u00002\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00002\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0011H\u0016J\u001c\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0019\u0010\u000b\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/emarsys/core/request/model/CompositeRequestModel$Builder;", "Lcom/emarsys/core/request/model/RequestModel$Builder;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "<init>", "(Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/provider/uuid/UUIDProvider;)V", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "(Lcom/emarsys/core/request/model/RequestModel;)V", "originalRequestIds", "", "", "[Ljava/lang/String;", "url", "queryParams", "", Constants.METHOD, "Lcom/emarsys/core/request/model/RequestMethod;", "payload", "", "headers", "ttl", "", "([Ljava/lang/String;)Lcom/emarsys/core/request/model/CompositeRequestModel$Builder;", "build", "Lcom/emarsys/core/request/model/CompositeRequestModel;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0118a extends b.a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NotNull
        public String[] f8811i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0118a(@NotNull Q2.a timestampProvider, @NotNull R2.a uuidProvider) {
            super(timestampProvider, uuidProvider);
            Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
            Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
            this.f8811i = new String[0];
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0118a(@NotNull b requestModel) {
            super(requestModel);
            Intrinsics.checkNotNullParameter(requestModel, "requestModel");
            this.f8811i = new String[0];
            this.f8811i = ((a) requestModel).f8810h;
        }

        @Override // W2.b.a
        public final /* bridge */ /* synthetic */ b a() {
            throw null;
        }

        @Override // W2.b.a
        public final /* bridge */ /* synthetic */ b.a c(RequestMethod requestMethod) {
            throw null;
        }

        @Override // W2.b.a
        public final /* bridge */ /* synthetic */ b.a d(Map map) {
            throw null;
        }

        @Override // W2.b.a
        public final /* bridge */ /* synthetic */ b.a e(String str) {
            throw null;
        }

        @NotNull
        public final a f() {
            return new a(this.f8825g, b(), this.f8820b, this.f8821c, this.f8822d, this.f8823e, this.f8824f, this.f8811i);
        }

        @NotNull
        public final void g(@NotNull Map headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.f8822d = headers;
        }

        @NotNull
        public final void h(@NotNull RequestMethod method) {
            Intrinsics.checkNotNullParameter(method, "method");
            super.c(method);
        }

        @NotNull
        public final void i(@NotNull Map payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.f8821c = payload;
        }

        @NotNull
        public final void j(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            super.e(url);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull String id2, @NotNull String url, @NotNull RequestMethod method, @Nullable Map<String, ? extends Object> map, @NotNull Map<String, String> headers, long j10, long j11, @NotNull String[] originalRequestIds) {
        super(url, method, map, headers, j10, j11, id2, null, 128, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(originalRequestIds, "originalRequestIds");
        this.f8810h = originalRequestIds;
    }

    @Override // W2.b
    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && getClass().equals(other.getClass()) && super.equals(other)) {
            return Arrays.equals(this.f8810h, ((a) other).f8810h);
        }
        return false;
    }

    @Override // W2.b
    public final int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(this.f8810h);
    }

    @NotNull
    public final String toString() {
        String string = super.toString();
        String string2 = Arrays.toString(this.f8810h);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        StringBuilder sb2 = new StringBuilder("CompositeRequestModel{request=");
        sb2.append(string);
        sb2.append("originalRequestIds=");
        return p246p8.a.h(string2, "}", sb2);
    }
}
