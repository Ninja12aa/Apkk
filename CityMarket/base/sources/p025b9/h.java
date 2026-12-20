package p025b9;

import java.util.Collections;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyMap;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneSignalUserProfile.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lb9/h;", "", "Lb9/h$a;", "builder", "<init>", "(Lb9/h$a;)V", "a", "b", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final b f16381c = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f16382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f16383b;

    /* JADX INFO: compiled from: OneSignalUserProfile.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb9/h$a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final EmptyMap f16384a = I.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final EmptyMap f16385b = I.f();
    }

    /* JADX INFO: compiled from: OneSignalUserProfile.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb9/h$b;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private h(a aVar) {
        aVar.getClass();
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(I.o(aVar.f16384a));
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(...)");
        this.f16382a = mapUnmodifiableMap;
        Map<String, String> mapUnmodifiableMap2 = Collections.unmodifiableMap(I.o(aVar.f16385b));
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap2, "unmodifiableMap(...)");
        this.f16383b = mapUnmodifiableMap2;
    }

    public /* synthetic */ h(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        hVar.getClass();
        if (Intrinsics.a(null, null)) {
            hVar.getClass();
            if (Intrinsics.a(null, null)) {
                hVar.getClass();
                if (Intrinsics.a(null, null)) {
                    hVar.getClass();
                    if (Intrinsics.a(null, null) && Intrinsics.a(this.f16382a, hVar.f16382a) && Intrinsics.a(this.f16383b, hVar.f16383b)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f16383b.hashCode() + (this.f16382a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OneSignalUserProfile(email=null, emailEnabled=null, sms=null, smsEnabled=null, tags=");
        f16381c.getClass();
        sb2.append(this.f16382a.size());
        sb2.append(", aliases=");
        sb2.append(this.f16383b.size());
        sb2.append(')');
        return sb2.toString();
    }
}
