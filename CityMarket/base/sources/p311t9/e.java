package p311t9;

import com.onesignal.debug.LogLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConfigModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lt9/e;", "Li9/g;", "parentModel", "", "parentProperty", "<init>", "(Li9/g;Ljava/lang/String;)V", "Lcom/onesignal/debug/LogLevel;", "value", "getLogLevel", "()Lcom/onesignal/debug/LogLevel;", "setLogLevel", "(Lcom/onesignal/debug/LogLevel;)V", "logLevel", "", "isEnabled", "()Z", "setEnabled", "(Z)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e extends g {

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class a extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f36234a = new a();

        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull g parentModel, @NotNull String parentProperty) {
        super(parentModel, parentProperty);
        Intrinsics.checkNotNullParameter(parentModel, "parentModel");
        Intrinsics.checkNotNullParameter(parentProperty, "parentProperty");
    }

    @Nullable
    public final LogLevel getLogLevel() {
        Enum r10 = null;
        Object objJ = J("logLevel", null);
        if (objJ != null) {
            if (objJ instanceof LogLevel) {
                r10 = (Enum) objJ;
            } else if (objJ instanceof String) {
                for (Enum r11 : LogLevel.values()) {
                    if (Intrinsics.a(r11.name(), objJ)) {
                        r10 = r11;
                        break;
                    }
                }
            } else {
                r10 = (LogLevel) objJ;
            }
        }
        return (LogLevel) r10;
    }

    public final boolean isEnabled() {
        return D("isEnabled", a.f36234a);
    }
}
