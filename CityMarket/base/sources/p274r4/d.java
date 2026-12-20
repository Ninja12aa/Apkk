package p274r4;

import C2.c;
import W2.b;
import Z2.a;
import com.emarsys.common.feature.InnerFeature;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppCleanUpResponseHandlerV4.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J/\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u001a\u0010\u0015\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00170\u0016H\u0002¢\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/emarsys/mobileengage/responsehandler/InAppCleanUpResponseHandlerV4;", "Lcom/emarsys/core/response/AbstractResponseHandler;", "displayedIamRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/mobileengage/iam/model/displayediam/DisplayedIam;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "buttonClickedRepository", "Lcom/emarsys/mobileengage/iam/model/buttonclicked/ButtonClicked;", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "<init>", "(Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/mobileengage/util/RequestModelHelper;)V", "shouldHandleResponse", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "handleResponse", "", "collectCampaignIds", "", "", "items", "", "", "", "(Ljava/util/List;)[Ljava/lang/String;", "hasObject", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", Constants.KEY, "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c<p115h4.a, C2.d> f35455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c<p099g4.a, C2.d> f35456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p338v4.a f35457c;

    public d(@NotNull c<p115h4.a, C2.d> displayedIamRepository, @NotNull c<p099g4.a, C2.d> buttonClickedRepository, @NotNull p338v4.a requestModelHelper) {
        Intrinsics.checkNotNullParameter(displayedIamRepository, "displayedIamRepository");
        Intrinsics.checkNotNullParameter(buttonClickedRepository, "buttonClickedRepository");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        this.f35455a = displayedIamRepository;
        this.f35456b = buttonClickedRepository;
        this.f35457c = requestModelHelper;
    }

    public static String[] c(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(q.m(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Object obj = ((Map) it.next()).get("campaignId");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) obj);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Override // Z2.a
    public final void a(@NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        Map<String, Object> map = responseModel.f10169g.f8813b;
        if (map != null && map.containsKey("clicks")) {
            Object obj = map.get("clicks");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any?>>");
            String[] strArrC = c((List) obj);
            if (strArrC.length != 0) {
                this.f35456b.b(new p147j4.a((String[]) Arrays.copyOf(strArrC, strArrC.length)));
            }
        }
        if (map == null || !map.containsKey("viewedMessages")) {
            return;
        }
        Object obj2 = map.get("viewedMessages");
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any?>>");
        String[] strArrC2 = c((List) obj2);
        if (strArrC2.length == 0) {
            return;
        }
        this.f35455a.b(new p147j4.a((String[]) Arrays.copyOf(strArrC2, strArrC2.length)));
    }

    @Override // Z2.a
    public final boolean b(@NotNull Z2.c responseModel) {
        int i10;
        Map<String, Object> map;
        Map<String, Object> map2;
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        b bVar = responseModel.f10169g;
        return I2.a.c(InnerFeature.EVENT_SERVICE_V4) && this.f35457c.a(responseModel.f10169g) && 200 <= (i10 = responseModel.f10163a) && i10 < 300 && !(((map = bVar.f8813b) == null || map.isEmpty() || !map.containsKey("viewedMessages")) && ((map2 = bVar.f8813b) == null || map2.isEmpty() || !map2.containsKey("clicks")));
    }
}
