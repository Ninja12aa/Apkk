package Y3;

import android.content.Context;
import com.emarsys.common.feature.InnerFeature;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CacheableEventHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0016J\"\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0016R(\u0010\u0004\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00060\u0005X\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0001X\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/emarsys/mobileengage/event/CacheableEventHandler;", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "<init>", "()V", "events", "", "Lkotlin/Triple;", "Landroid/content/Context;", "", "Lorg/json/JSONObject;", "eventHandler", "setEventHandler", "", "newEventHandler", "handleEvent", "context", Constants.EVENT_NAME, "payload", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements P3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f9877a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public P3.a f9878b;

    @Override // P3.a
    public final void a(@NotNull Context context, @NotNull String eventName, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (I2.a.c(InnerFeature.APP_EVENT_CACHE) && this.f9878b == null) {
            this.f9877a.add(new Triple(context, eventName, jSONObject));
            return;
        }
        P3.a aVar = this.f9878b;
        if (aVar != null) {
            aVar.a(context, eventName, jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(@Nullable P3.a aVar) {
        if (aVar != null) {
            ArrayList<Triple> arrayList = this.f9877a;
            for (Triple triple : arrayList) {
                aVar.a((Context) triple.f10360a, (String) triple.f10361b, (JSONObject) triple.f10362c);
            }
            arrayList.clear();
        }
        this.f9878b = aVar;
    }
}
