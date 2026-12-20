package Ca;

import com.onesignal.logger.LogSeverity;
import com.onesignal.logger.ObservabilityEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.C3279g;
import p316te.G;
import p316te.H;
import p316te.X;

/* JADX INFO: compiled from: ObservabilityEventRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"LCa/q;", "LCa/l;", "LU9/l;", "flags", "LCa/j;", "logger", "", "maxQueued", "processCap", "Lte/G;", "scope", "<init>", "(LU9/l;LCa/j;IILte/G;)V", "a", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class q implements l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f1023j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final U9.l f1024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final j f1025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final G f1028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final U9.o f1029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public g f1030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final ArrayList<o> f1031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1032i;

    /* JADX INFO: compiled from: ObservabilityEventRecorder.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LCa/q$a;", "", "<init>", "()V", "", "DEFAULT_MAX_QUEUED", "I", "DEFAULT_PROCESS_CAP", "", "EVENT_NAME_ATTRIBUTE", "Ljava/lang/String;", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ObservabilityEventRecorder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "LCa/o;", "invoke", "()Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function0<List<? extends o>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ g f1034b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(g gVar) {
            super(0);
            this.f1034b = gVar;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final List<? extends o> invoke() {
            g gVar = this.f1034b;
            q qVar = q.this;
            qVar.f1030g = gVar;
            ArrayList<o> arrayList = qVar.f1031h;
            List<? extends o> listI0 = CollectionsKt.i0(arrayList);
            arrayList.clear();
            return listI0;
        }
    }

    /* JADX INFO: compiled from: ObservabilityEventRecorder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ g f1036b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(g gVar) {
            super(0);
            this.f1036b = gVar;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            q qVar = q.this;
            if (Intrinsics.a(qVar.f1030g, this.f1036b)) {
                qVar.f1030g = null;
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    static {
        new a(null);
    }

    public q(@NotNull U9.l flags, @NotNull j logger, int i10, int i11, @NotNull G scope) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f1024a = flags;
        this.f1025b = logger;
        this.f1026c = i10;
        this.f1027d = i11;
        this.f1028e = scope;
        this.f1029f = new U9.o();
        this.f1031h = new ArrayList<>();
    }

    public q(U9.l lVar, j jVar, int i10, int i11, G g10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, jVar, (i12 & 4) != 0 ? 20 : i10, (i12 & 8) != 0 ? 20 : i11, (i12 & 16) != 0 ? H.a(CoroutineContext.Element.a.c(X.f36277a, C3279g.c())) : g10);
    }

    @Override // Ca.l
    public final void a(@NotNull g telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        d(((Boolean) this.f1029f.a(new c(telemetry))).booleanValue() ? "remote telemetry detached" : "ignored a detach of telemetry that is not attached");
    }

    @Override // Ca.l
    public final void b(@NotNull g telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        try {
            List list = (List) this.f1029f.a(new b(telemetry));
            d("remote telemetry attached, flushing " + list.size() + " queued event(s)");
            if (list.isEmpty()) {
                return;
            }
            C3279g.e(this.f1028e, null, null, new r(list, telemetry, this, null), 3);
        } catch (Throwable th) {
            e("failed to attach remote telemetry: " + th.getMessage());
        }
    }

    @Override // Ca.l
    public final void c(@NotNull ObservabilityEvent event, @NotNull LinkedHashMap attributes) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        try {
            if (event.allows$kmp_release(this.f1024a)) {
                String str = (String) this.f1029f.a(new s(this, event, new o(LogSeverity.INFO, event.getEventName(), I.k(attributes, new Pair("event.name", event.getEventName())), null, Long.valueOf(System.currentTimeMillis() * 1000000), 8, null)));
                if (str != null) {
                    d(str);
                    return;
                }
                return;
            }
            d("dropped " + event.getEventName() + ", " + event.blockedBy$kmp_release());
        } catch (Throwable th) {
            e("failed to record " + event.getEventName() + ": " + th.getMessage());
        }
    }

    public final void d(String str) {
        try {
            this.f1025b.b("ObservabilityEventRecorder: " + str);
        } catch (Throwable unused) {
        }
    }

    public final void e(String str) {
        try {
            this.f1025b.d("ObservabilityEventRecorder: " + str);
        } catch (Throwable unused) {
        }
    }
}
