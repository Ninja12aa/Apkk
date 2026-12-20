package Y7;

import com.google.firebase.sessions.EventType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionEvent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LY7/F;", "", "Lcom/google/firebase/sessions/EventType;", "eventType", "LY7/N;", "sessionData", "LY7/b;", "applicationInfo", "<init>", "(Lcom/google/firebase/sessions/EventType;LY7/N;LY7/b;)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final EventType f9921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final N f9922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C1280b f9923c;

    public F(@NotNull EventType eventType, @NotNull N sessionData, @NotNull C1280b applicationInfo) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        this.f9921a = eventType;
        this.f9922b = sessionData;
        this.f9923c = applicationInfo;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return this.f9921a == f10.f9921a && Intrinsics.a(this.f9922b, f10.f9922b) && Intrinsics.a(this.f9923c, f10.f9923c);
    }

    public final int hashCode() {
        return this.f9923c.hashCode() + ((this.f9922b.hashCode() + (this.f9921a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "SessionEvent(eventType=" + this.f9921a + ", sessionData=" + this.f9922b + ", applicationInfo=" + this.f9923c + ')';
    }
}
