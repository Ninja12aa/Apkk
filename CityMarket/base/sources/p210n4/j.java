package p210n4;

import Y3.c;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrackActionClickCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/emarsys/mobileengage/notification/command/TrackActionClickCommand;", "Ljava/lang/Runnable;", "eventServiceInternal", "Lcom/emarsys/mobileengage/event/EventServiceInternal;", "buttonId", "", "sid", "<init>", "(Lcom/emarsys/mobileengage/event/EventServiceInternal;Ljava/lang/String;Ljava/lang/String;)V", "getSid", "()Ljava/lang/String;", "run", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f33588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f33589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f33590c;

    public j(@NotNull c eventServiceInternal, @NotNull String buttonId, @NotNull String sid) {
        Intrinsics.checkNotNullParameter(eventServiceInternal, "eventServiceInternal");
        Intrinsics.checkNotNullParameter(buttonId, "buttonId");
        Intrinsics.checkNotNullParameter(sid, "sid");
        this.f33588a = eventServiceInternal;
        this.f33589b = buttonId;
        this.f33590c = sid;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("button_id", this.f33589b);
        map.put("origin", "button");
        map.put("sid", this.f33590c);
        this.f33588a.g("push:click", map, null);
    }
}
