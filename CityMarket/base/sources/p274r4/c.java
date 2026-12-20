package p274r4;

import C2.d;
import com.emarsys.common.feature.InnerFeature;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppCleanUpResponseHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B7\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/emarsys/mobileengage/responsehandler/InAppCleanUpResponseHandler;", "Lcom/emarsys/core/response/AbstractResponseHandler;", "displayedIamRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/mobileengage/iam/model/displayediam/DisplayedIam;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "buttonClickedRepository", "Lcom/emarsys/mobileengage/iam/model/buttonclicked/ButtonClicked;", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "<init>", "(Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/mobileengage/util/RequestModelHelper;)V", "shouldHandleResponse", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "isCustomEventResponseModel", "handleResponse", "", "Companion", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends Z2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C2.c<p115h4.a, d> f35452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C2.c<p099g4.a, d> f35453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p338v4.a f35454c;

    /* JADX INFO: compiled from: InAppCleanUpResponseHandler.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/emarsys/mobileengage/responsehandler/InAppCleanUpResponseHandler$Companion;", "", "<init>", "()V", "OLD_MESSAGES", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public c(@NotNull C2.c<p115h4.a, d> displayedIamRepository, @NotNull C2.c<p099g4.a, d> buttonClickedRepository, @NotNull p338v4.a requestModelHelper) {
        Intrinsics.checkNotNullParameter(displayedIamRepository, "displayedIamRepository");
        Intrinsics.checkNotNullParameter(buttonClickedRepository, "buttonClickedRepository");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        this.f35452a = displayedIamRepository;
        this.f35453b = buttonClickedRepository;
        this.f35454c = requestModelHelper;
    }

    @Override // Z2.a
    public final void a(@NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        JSONObject jSONObjectB = responseModel.b();
        Intrinsics.c(jSONObjectB);
        JSONArray jSONArrayOptJSONArray = jSONObjectB.optJSONArray("oldCampaigns");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            String[] strArr = new String[length];
            int length2 = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length2; i10++) {
                strArr[i10] = jSONArrayOptJSONArray.optString(i10);
            }
            this.f35452a.b(new p147j4.a((String[]) Arrays.copyOf(strArr, length)));
            this.f35453b.b(new p147j4.a((String[]) Arrays.copyOf(strArr, length)));
        }
    }

    @Override // Z2.a
    public final boolean b(@NotNull Z2.c responseModel) {
        JSONObject jSONObjectB;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        return !I2.a.c(InnerFeature.EVENT_SERVICE_V4) && (jSONObjectB = responseModel.b()) != null && jSONObjectB.has("oldCampaigns") && this.f35454c.a(responseModel.f10169g) && (jSONArrayOptJSONArray = jSONObjectB.optJSONArray("oldCampaigns")) != null && jSONArrayOptJSONArray.length() > 0;
    }
}
