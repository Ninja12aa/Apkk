package p258q4;

import N3.k;
import W2.b;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultRequestHeaderMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/emarsys/mobileengage/request/mapper/DefaultRequestHeaderMapper;", "Lcom/emarsys/mobileengage/request/mapper/AbstractRequestMapper;", "requestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "<init>", "(Lcom/emarsys/mobileengage/MobileEngageRequestContext;)V", "getRequestContext", "()Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "shouldMapRequestModel", "", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "createHeaders", "", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f34902a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull k requestContext) {
        super(requestContext, null, 2, null);
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        this.f34902a = requestContext;
    }

    @Override // p258q4.a
    @NotNull
    public final Map<String, String> b(@NotNull b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        LinkedHashMap linkedHashMapQ = I.q(requestModel.f8814c);
        linkedHashMapQ.put("Content-Type", "application/json");
        k kVar = this.f34902a;
        linkedHashMapQ.put("X-EMARSYS-SDK-VERSION", kVar.f4996d.f1986p);
        linkedHashMapQ.put("X-EMARSYS-SDK-MODE", kVar.f4996d.f1985o ? "debug" : "production");
        return linkedHashMapQ;
    }

    @Override // p258q4.a
    public final boolean d(@NotNull b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        return true;
    }
}
