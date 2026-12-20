package Y3;

import N3.k;
import com.emarsys.mobileengage.util.EventType;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultEventServiceInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016JA\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011J0\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J?\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014J2\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J0\u0010\u0016\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/emarsys/mobileengage/event/DefaultEventServiceInternal;", "Lcom/emarsys/mobileengage/event/EventServiceInternal;", "requestModelFactory", "Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "requestManager", "Lcom/emarsys/core/request/RequestManager;", "<init>", "(Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;Lcom/emarsys/core/request/RequestManager;)V", "trackCustomEvent", "", Constants.EVENT_NAME, "eventAttributes", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "triggerTimestamp", "", "(Ljava/lang/String;Ljava/util/Map;Lcom/emarsys/core/api/result/CompletionListener;Ljava/lang/Long;)Ljava/lang/String;", "trackCustomEventAsync", "", "(Ljava/lang/String;Ljava/util/Map;Lcom/emarsys/core/api/result/CompletionListener;Ljava/lang/Long;)V", "trackInternalCustomEvent", "trackInternalCustomEventAsync", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p242p4.a f9879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final U2.b f9880b;

    public b(@NotNull p242p4.a requestModelFactory, @NotNull U2.b requestManager) {
        Intrinsics.checkNotNullParameter(requestModelFactory, "requestModelFactory");
        Intrinsics.checkNotNullParameter(requestManager, "requestManager");
        this.f9879a = requestModelFactory;
        this.f9880b = requestManager;
    }

    @Nullable
    public final String a(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar, @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        p051d3.b.b(eventName, "EventName must not be null!");
        try {
            p242p4.a aVar2 = this.f9879a;
            aVar2.getClass();
            k requestContext = aVar2.f34399a;
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            p338v4.b bVar = p338v4.b.f36629a;
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(requestContext, "requestContext");
            p338v4.b bVar2 = p338v4.b.f36629a;
            EventType eventType = EventType.CUSTOM;
            bVar2.getClass();
            W2.b bVarA = aVar2.a(p338v4.b.a(eventType, eventName, map, requestContext, l9), requestContext);
            this.f9880b.a(bVarA, aVar);
            return bVarA.f8817f;
        } catch (IllegalArgumentException e10) {
            if (aVar != null) {
                aVar.a(e10);
            }
            return null;
        }
    }

    @Override // Y3.c
    public final void b(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        a(eventName, map, aVar, null);
    }

    @Override // Y3.c
    public final void d(@NotNull String eventName, @Nullable Map map, @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        a(eventName, map, null, l9);
    }

    @Override // Y3.c
    @Nullable
    public final String e(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            W2.b bVarC = this.f9879a.c(eventName, map);
            this.f9880b.a(bVarC, aVar);
            return bVarC.f8817f;
        } catch (IllegalArgumentException e10) {
            if (aVar != null) {
                aVar.a(e10);
            }
            return null;
        }
    }

    @Override // Y3.c
    public final void g(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        e(eventName, map, aVar);
    }

    @Override // Y3.c
    @Nullable
    public final String h(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return a(eventName, map, aVar, null);
    }
}
