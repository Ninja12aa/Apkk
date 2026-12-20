package Y7;

import com.google.firebase.sessions.DataCollectionState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SessionEvent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LY7/g;", "", "Lcom/google/firebase/sessions/DataCollectionState;", "performance", "crashlytics", "", "sessionSamplingRate", "<init>", "(Lcom/google/firebase/sessions/DataCollectionState;Lcom/google/firebase/sessions/DataCollectionState;D)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class C1285g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final DataCollectionState f10049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final DataCollectionState f10050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f10051c;

    public C1285g() {
        this(null, null, 0.0d, 7, null);
    }

    public C1285g(@NotNull DataCollectionState performance, @NotNull DataCollectionState crashlytics, double d10) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.f10049a = performance;
        this.f10050b = crashlytics;
        this.f10051c = d10;
    }

    public /* synthetic */ C1285g(DataCollectionState dataCollectionState, DataCollectionState dataCollectionState2, double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? DataCollectionState.COLLECTION_SDK_NOT_INSTALLED : dataCollectionState, (i10 & 2) != 0 ? DataCollectionState.COLLECTION_SDK_NOT_INSTALLED : dataCollectionState2, (i10 & 4) != 0 ? 1.0d : d10);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1285g)) {
            return false;
        }
        C1285g c1285g = (C1285g) obj;
        return this.f10049a == c1285g.f10049a && this.f10050b == c1285g.f10050b && Double.compare(this.f10051c, c1285g.f10051c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f10051c) + ((this.f10050b.hashCode() + (this.f10049a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "DataCollectionStatus(performance=" + this.f10049a + ", crashlytics=" + this.f10050b + ", sessionSamplingRate=" + this.f10051c + ')';
    }
}
