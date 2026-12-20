package p390y9;

import java.util.UUID;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p374x9.c;

/* JADX INFO: compiled from: InstallIdService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ly9/f;", "Lx9/c;", "LJ9/a;", "_prefs", "<init>", "(LJ9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J9.a f37913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37914b;

    /* JADX INFO: compiled from: InstallIdService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class a extends Lambda implements Function0<UUID> {
        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final UUID invoke() {
            f fVar = f.this;
            String strB = fVar.f37913a.b("OneSignal", "PREFS_OS_INSTALL_ID", null);
            if (strB != null) {
                return UUID.fromString(strB);
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            fVar.f37913a.f("OneSignal", "PREFS_OS_INSTALL_ID", uuidRandomUUID.toString());
            return uuidRandomUUID;
        }
    }

    public f(@NotNull J9.a _prefs) {
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        this.f37913a = _prefs;
        this.f37914b = m.b(new a());
    }

    @Override // p374x9.c
    @Nullable
    public final UUID getId() {
        Object value = this.f37914b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UUID) value;
    }
}
