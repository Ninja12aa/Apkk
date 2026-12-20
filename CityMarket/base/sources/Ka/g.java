package Ka;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationWillDisplayEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LKa/g;", "LHa/h;", "LKa/c;", "notification", "<init>", "(LKa/c;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g implements Ha.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f4332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4333b;

    public g(@NotNull c notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        this.f4332a = notification;
    }

    @Override // Ha.h
    public final void a() {
        S9.a.b("NotificationWillDisplayEvent.preventDefault(false)");
        this.f4333b = true;
    }

    @Override // Ha.h
    /* JADX INFO: renamed from: b, reason: from getter */
    public final c getF4332a() {
        return this.f4332a;
    }
}
