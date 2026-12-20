package p020b4;

import P3.a;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p051d3.l;
import p083f3.d;
import p098g3.g;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoggingInAppInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J2\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J0\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R(\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/emarsys/mobileengage/iam/LoggingInAppInternal;", "Lcom/emarsys/mobileengage/iam/InAppInternal;", "klass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "trackCustomEvent", "", Constants.EVENT_NAME, "eventAttributes", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "trackInternalCustomEvent", "trackCustomEventAsync", "", "trackInternalCustomEventAsync", "pause", "resume", "isPaused", "", "()Z", "value", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "eventHandler", "getEventHandler", "()Lcom/emarsys/mobileengage/api/event/EventHandler;", "setEventHandler", "(Lcom/emarsys/mobileengage/api/event/EventHandler;)V", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f16238a;

    public f(@NotNull Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f16238a = klass;
    }

    @Override // p020b4.c
    public final void a(@Nullable a aVar) {
        Map mapD = H.d(new Pair("event_handler", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        d.a aVar2 = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f16238a, strA, mapD);
        aVar2.getClass();
        d.a.a(gVar, false);
    }

    @Override // Y3.c
    public final void b(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Map mapH = I.h(new Pair("event_name", eventName), new Pair("event_attributes", map), new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        d.a aVar2 = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f16238a, strA, mapH);
        aVar2.getClass();
        d.a.a(gVar, false);
    }

    @Override // p020b4.c
    public final boolean c() {
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f16238a, strA, null);
        aVar.getClass();
        d.a.a(gVar, false);
        return false;
    }

    @Override // Y3.c
    @Nullable
    public final String e(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Map mapH = I.h(new Pair("event_name", eventName), new Pair("event_attributes", map), new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        d.a aVar2 = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f16238a, strA, mapH);
        aVar2.getClass();
        d.a.a(gVar, false);
        return null;
    }

    @Override // p020b4.c
    @Nullable
    public final a f() {
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f16238a, strA, null);
        aVar.getClass();
        d.a.a(gVar, false);
        return null;
    }

    @Override // Y3.c
    public final void g(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Map mapH = I.h(new Pair("event_name", eventName), new Pair("event_attributes", map), new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        d.a aVar2 = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f16238a, strA, mapH);
        aVar2.getClass();
        d.a.a(gVar, false);
    }

    @Override // Y3.c
    @Nullable
    public final String h(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Map mapH = I.h(new Pair("event_name", eventName), new Pair("event_attributes", map), new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        d.a aVar2 = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f16238a, strA, mapH);
        aVar2.getClass();
        d.a.a(gVar, false);
        return null;
    }

    @Override // p020b4.c
    public final void pause() {
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f16238a, strA, null);
        aVar.getClass();
        d.a.a(gVar, false);
    }

    @Override // p020b4.c
    public final void resume() {
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f16238a, strA, null);
        aVar.getClass();
        d.a.a(gVar, false);
    }
}
