package p274r4;

import Z2.c;
import com.emarsys.core.storage.i;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MobileEngageClientStateResponseHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/emarsys/mobileengage/responsehandler/MobileEngageClientStateResponseHandler;", "Lcom/emarsys/core/response/AbstractResponseHandler;", "clientStateStorage", "Lcom/emarsys/core/storage/Storage;", "", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "<init>", "(Lcom/emarsys/core/storage/Storage;Lcom/emarsys/mobileengage/util/RequestModelHelper;)V", "shouldHandleResponse", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "handleResponse", "", "getClientState", "Companion", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends Z2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i<String> f35459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p338v4.a f35460b;

    /* JADX INFO: compiled from: MobileEngageClientStateResponseHandler.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/emarsys/mobileengage/responsehandler/MobileEngageClientStateResponseHandler$Companion;", "", "<init>", "()V", "X_CLIENT_STATE", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public f(@NotNull i<String> clientStateStorage, @NotNull p338v4.a requestModelHelper) {
        Intrinsics.checkNotNullParameter(clientStateStorage, "clientStateStorage");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        this.f35459a = clientStateStorage;
        this.f35460b = requestModelHelper;
    }

    public static String c(c cVar) {
        String lowerCase;
        String next;
        String lowerCase2;
        Map<String, String> map = cVar.f10165c;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Iterator<String> it = map.keySet().iterator();
        do {
            lowerCase = null;
            if (it.hasNext()) {
                next = it.next();
                if (next != null) {
                    lowerCase = next.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                lowerCase2 = "X-Client-State".toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            }
            return lowerCase;
        } while (!Intrinsics.a(lowerCase, lowerCase2));
        lowerCase = map.get(next);
        return lowerCase;
    }

    @Override // Z2.a
    public final void a(@NotNull c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        this.f35459a.set(c(responseModel));
    }

    @Override // Z2.a
    public final boolean b(@NotNull c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        return this.f35460b.d(responseModel.f10169g) && (c(responseModel) != null);
    }
}
