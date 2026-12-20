package p258q4;

import N3.k;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p338v4.a;

/* JADX INFO: compiled from: ContactTokenHeaderMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0012H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/emarsys/mobileengage/request/mapper/ContactTokenHeaderMapper;", "Lcom/emarsys/mobileengage/request/mapper/AbstractRequestMapper;", "requestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "<init>", "(Lcom/emarsys/mobileengage/MobileEngageRequestContext;Lcom/emarsys/mobileengage/util/RequestModelHelper;)V", "getRequestContext", "()Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "getRequestModelHelper", "()Lcom/emarsys/mobileengage/util/RequestModelHelper;", "createHeaders", "", "", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "shouldMapRequestModel", "", "isNotSetContactAndNotRefreshContactTokenMobileEngageRequest", "isPredictRequest", "isContactTokenAvailable", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f34900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f34901b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull k requestContext, @NotNull a requestModelHelper) {
        super(requestContext, requestModelHelper);
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        this.f34900a = requestContext;
        this.f34901b = requestModelHelper;
    }

    @Override // p258q4.a
    @NotNull
    public final Map<String, String> b(@NotNull W2.b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        LinkedHashMap linkedHashMapQ = I.q(requestModel.f8814c);
        String str = this.f34900a.f5000h.get();
        if (str != null) {
            linkedHashMapQ.put("X-Contact-Token", str);
        }
        return linkedHashMapQ;
    }

    @Override // p258q4.a
    public final boolean d(@NotNull W2.b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        a aVar = this.f34901b;
        if (!aVar.d(requestModel) || aVar.c(requestModel) || aVar.e(requestModel)) {
            Intrinsics.checkNotNullParameter(requestModel, "requestModel");
            String strA = aVar.f36628d.a();
            String string = requestModel.f8818g.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (!n.q(string, strA, false)) {
                return false;
            }
        }
        return this.f34900a.f5000h.get() != null;
    }
}
