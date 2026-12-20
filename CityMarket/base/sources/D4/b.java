package D4;

import Z2.c;
import com.emarsys.core.storage.f;
import java.net.HttpCookie;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: XPResponseHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/emarsys/predict/response/XPResponseHandler;", "Lcom/emarsys/core/response/AbstractResponseHandler;", "keyValueStore", "Lcom/emarsys/core/storage/KeyValueStore;", "predictServiceEndpointProvider", "Lcom/emarsys/core/endpoint/ServiceEndpointProvider;", "<init>", "(Lcom/emarsys/core/storage/KeyValueStore;Lcom/emarsys/core/endpoint/ServiceEndpointProvider;)V", "shouldHandleResponse", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "handleResponse", "", "Companion", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends Z2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f1141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final H2.b f1142b;

    /* JADX INFO: compiled from: XPResponseHandler.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/emarsys/predict/response/XPResponseHandler$Companion;", "", "<init>", "()V", "XP", "", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public b(@NotNull f keyValueStore, @NotNull H2.b predictServiceEndpointProvider) {
        Intrinsics.checkNotNullParameter(keyValueStore, "keyValueStore");
        Intrinsics.checkNotNullParameter(predictServiceEndpointProvider, "predictServiceEndpointProvider");
        this.f1141a = keyValueStore;
        this.f1142b = predictServiceEndpointProvider;
    }

    @Override // Z2.a
    public final void a(@NotNull c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        HttpCookie httpCookie = responseModel.f10166d.get("xp");
        Intrinsics.c(httpCookie);
        this.f1141a.putString("xp", httpCookie.getValue());
    }

    @Override // Z2.a
    public final boolean b(@NotNull c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        String string = responseModel.f10169g.f8818g.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return n.q(string, this.f1142b.a(), false) && (responseModel.f10166d.get("xp") != null);
    }
}
