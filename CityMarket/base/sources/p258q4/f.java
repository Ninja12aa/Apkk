package p258q4;

import N3.k;
import W2.b;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p338v4.a;

/* JADX INFO: compiled from: OpenIdTokenRequestMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/emarsys/mobileengage/request/mapper/OpenIdTokenRequestMapper;", "Lcom/emarsys/mobileengage/request/mapper/AbstractRequestMapper;", "requestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "<init>", "(Lcom/emarsys/mobileengage/MobileEngageRequestContext;Lcom/emarsys/mobileengage/util/RequestModelHelper;)V", "getRequestContext", "()Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "getRequestModelHelper", "()Lcom/emarsys/mobileengage/util/RequestModelHelper;", "createPayload", "", "", "", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "shouldMapRequestModel", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f34907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f34908b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull k requestContext, @NotNull a requestModelHelper) {
        super(requestContext, requestModelHelper);
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        this.f34907a = requestContext;
        this.f34908b = requestModelHelper;
    }

    @Override // p258q4.a
    @NotNull
    public final Map<String, Object> c(@NotNull b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Map<String, Object> map = requestModel.f8813b;
        LinkedHashMap linkedHashMapQ = map != null ? I.q(map) : new LinkedHashMap();
        linkedHashMapQ.put("openIdToken", this.f34907a.f4995c);
        return linkedHashMapQ;
    }

    @Override // p258q4.a
    public final boolean d(@NotNull b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        a aVar = this.f34908b;
        return aVar.d(requestModel) && aVar.e(requestModel) && this.f34907a.f4995c != null;
    }
}
