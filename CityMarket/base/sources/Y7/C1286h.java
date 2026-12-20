package Y7;

import com.google.android.datatransport.Priority;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventGDTLogger.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0007B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LY7/h;", "LY7/i;", "LN7/b;", "LU4/j;", "transportFactoryProvider", "<init>", "(LN7/b;)V", "a", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1286h implements InterfaceC1287i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f10052b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final N7.b<U4.j> f10053a;

    /* JADX INFO: renamed from: Y7.h$a */
    /* JADX INFO: compiled from: EventGDTLogger.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LY7/h$a;", "", "<init>", "()V", "", "AQS_LOG_SOURCE", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    public C1286h(@NotNull N7.b<U4.j> transportFactoryProvider) {
        Intrinsics.checkNotNullParameter(transportFactoryProvider, "transportFactoryProvider");
        this.f10053a = transportFactoryProvider;
    }

    @Override // Y7.InterfaceC1287i
    public final void a(@NotNull F sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        this.f10053a.get().a("FIREBASE_APPQUALITY_SESSION", U4.c.a("json"), new I9.a(this, 2)).b(new U4.a(null, sessionEvent, Priority.DEFAULT, null, null));
    }
}
