package N3;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p051d3.l;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoggingMobileEngageInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/emarsys/mobileengage/LoggingMobileEngageInternal;", "Lcom/emarsys/mobileengage/MobileEngageInternal;", "klass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "setContact", "", "contactFieldId", "", "contactFieldValue", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/emarsys/core/api/result/CompletionListener;)V", "setAuthenticatedContact", "openIdToken", "clearContact", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f4991a;

    public g(@NotNull Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f4991a = klass;
    }

    @Override // N3.j
    public final void a(@Nullable Integer num, @Nullable String str, @Nullable p321u3.b bVar) {
        Map mapH = I.h(new Pair("contact_field_id", num), new Pair("contact_field_value", str), new Pair("completion_listener", true));
        String strA = l.a();
        f3.d.a aVar = p083f3.d.f27256h;
        Intrinsics.c(strA);
        p098g3.g gVar = new p098g3.g(this.f4991a, strA, mapH);
        aVar.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // N3.j
    public final void b(@Nullable p304t2.a aVar) {
        Map mapD = H.d(new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        f3.d.a aVar2 = p083f3.d.f27256h;
        Intrinsics.c(strA);
        p098g3.g gVar = new p098g3.g(this.f4991a, strA, mapD);
        aVar2.getClass();
        f3.d.a.a(gVar, false);
    }
}
