package com.onesignal.user.internal.jwt;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: JwtRequirement.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/onesignal/user/internal/jwt/JwtRequirement;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", GrsBaseInfo.CountryCodeSource.UNKNOWN, "NOT_REQUIRED", "REQUIRED", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum JwtRequirement {
    UNKNOWN,
    NOT_REQUIRED,
    REQUIRED;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.onesignal.user.internal.jwt.JwtRequirement$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: JwtRequirement.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/user/internal/jwt/JwtRequirement$a;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static JwtRequirement a(@Nullable Boolean bool) {
            if (bool == null) {
                return JwtRequirement.UNKNOWN;
            }
            if (bool.equals(Boolean.FALSE)) {
                return JwtRequirement.NOT_REQUIRED;
            }
            if (bool.equals(Boolean.TRUE)) {
                return JwtRequirement.REQUIRED;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static a<JwtRequirement> getEntries() {
        return $ENTRIES;
    }
}
