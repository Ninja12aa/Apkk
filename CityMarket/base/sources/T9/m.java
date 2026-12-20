package T9;

import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.B;

/* JADX INFO: compiled from: LoggerIdResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
public final /* synthetic */ class m extends B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f7998b = new m();

    public m() {
        super(p311t9.a.class, "remoteLoggingParams", "getRemoteLoggingParams()Lcom/onesignal/core/internal/config/RemoteLoggingConfigModel;", 0);
    }

    @Override // p174kotlin.jvm.internal.B, p174kotlin.reflect.l
    @Nullable
    public final Object get(@Nullable Object obj) {
        return ((p311t9.a) obj).getRemoteLoggingParams();
    }
}
