package p193m3;

import G4.b;
import I2.a;
import N3.i;
import com.emarsys.common.feature.InnerFeature;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: EmarsysDependencyInjection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u0018\u001a\u00020\u0019H\u0007J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002¨\u0006\u001d"}, d2 = {"Lcom/emarsys/di/EmarsysDependencyInjection;", "", "<init>", "()V", "mobileEngageApi", "Lcom/emarsys/mobileengage/MobileEngageApi;", "predictRestrictedApi", "Lcom/emarsys/predict/PredictRestrictedApi;", "inApp", "Lcom/emarsys/inapp/InAppApi;", "onEventAction", "Lcom/emarsys/oneventaction/OnEventActionApi;", "deepLinkApi", "Lcom/emarsys/deeplink/DeepLinkApi;", "clientServiceApi", "Lcom/emarsys/clientservice/ClientServiceApi;", "eventServiceApi", "Lcom/emarsys/eventservice/EventServiceApi;", "push", "Lcom/emarsys/push/PushApi;", "predict", "Lcom/emarsys/predict/PredictApi;", "messageInbox", "Lcom/emarsys/inbox/MessageInboxApi;", "geofence", "Lcom/emarsys/geofence/GeofenceApi;", "isMobileEngageEnabled", "", "isPredictEnabled", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final n f33370a = new n();

    private n() {
    }

    @NotNull
    public static final i a() {
        f33370a.getClass();
        return a.c(InnerFeature.MOBILE_ENGAGE) ? ((j) m.a()).f33351u : ((j) m.a()).f33354v;
    }

    @NotNull
    public static final b b() {
        f33370a.getClass();
        return a.c(InnerFeature.MOBILE_ENGAGE) ? ((j) m.a()).f33330n : ((j) m.a()).f33333o;
    }
}
