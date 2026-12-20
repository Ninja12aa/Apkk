package p258q4;

import N3.k;
import W2.b;
import com.emarsys.common.feature.InnerFeature;
import com.emarsys.core.storage.i;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p338v4.a;

/* JADX INFO: compiled from: DeviceEventStateRequestMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/emarsys/mobileengage/request/mapper/DeviceEventStateRequestMapper;", "Lcom/emarsys/mobileengage/request/mapper/AbstractRequestMapper;", "requestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "deviceEventStateStorage", "Lcom/emarsys/core/storage/Storage;", "", "<init>", "(Lcom/emarsys/mobileengage/MobileEngageRequestContext;Lcom/emarsys/mobileengage/util/RequestModelHelper;Lcom/emarsys/core/storage/Storage;)V", "getRequestContext", "()Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "getRequestModelHelper", "()Lcom/emarsys/mobileengage/util/RequestModelHelper;", "createPayload", "", "", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "shouldMapRequestModel", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f34903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final i<String> f34904b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull k requestContext, @NotNull a requestModelHelper, @NotNull i<String> deviceEventStateStorage) {
        super(requestContext, requestModelHelper);
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        Intrinsics.checkNotNullParameter(deviceEventStateStorage, "deviceEventStateStorage");
        this.f34903a = requestModelHelper;
        this.f34904b = deviceEventStateStorage;
    }

    @Override // p258q4.a
    @NotNull
    public final Map<String, Object> c(@NotNull b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Map<String, Object> map = requestModel.f8813b;
        LinkedHashMap linkedHashMapQ = map != null ? I.q(map) : new LinkedHashMap();
        String str = this.f34904b.get();
        Intrinsics.c(str);
        linkedHashMapQ.put("deviceEventState", new JSONObject(str));
        return linkedHashMapQ;
    }

    @Override // p258q4.a
    public final boolean d(@NotNull b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        a aVar = this.f34903a;
        return (aVar.b(requestModel) || aVar.a(requestModel)) && this.f34904b.get() != null && I2.a.c(InnerFeature.EVENT_SERVICE_V4);
    }
}
