package Y3;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p051d3.l;
import p098g3.g;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoggingEventServiceInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J2\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J0\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/emarsys/mobileengage/event/LoggingEventServiceInternal;", "Lcom/emarsys/mobileengage/event/EventServiceInternal;", "klass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "trackCustomEvent", "", Constants.EVENT_NAME, "eventAttributes", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "trackInternalCustomEvent", "trackCustomEventAsync", "", "trackInternalCustomEventAsync", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f9881a;

    public d(@NotNull Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f9881a = klass;
    }

    @Override // Y3.c
    public final void b(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Map mapH = I.h(new Pair("event_name", eventName), new Pair("event_attributes", map), new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        f3.d.a aVar2 = p083f3.d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f9881a, strA, mapH);
        aVar2.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // Y3.c
    @Nullable
    public final String e(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Map mapH = I.h(new Pair("event_name", eventName), new Pair("event_attributes", map), new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        f3.d.a aVar2 = p083f3.d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f9881a, strA, mapH);
        aVar2.getClass();
        f3.d.a.a(gVar, false);
        return null;
    }

    @Override // Y3.c
    public final void g(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Map mapH = I.h(new Pair("event_name", eventName), new Pair("event_attributes", map), new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        f3.d.a aVar2 = p083f3.d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f9881a, strA, mapH);
        aVar2.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // Y3.c
    @Nullable
    public final String h(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Map mapH = I.h(new Pair("event_name", eventName), new Pair("event_attributes", map), new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        f3.d.a aVar2 = p083f3.d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f9881a, strA, mapH);
        aVar2.getClass();
        f3.d.a.a(gVar, false);
        return null;
    }
}
