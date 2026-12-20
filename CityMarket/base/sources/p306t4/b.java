package p306t4;

import Y2.a;
import android.content.Context;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteMessageMapperFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/emarsys/mobileengage/service/mapper/RemoteMessageMapperFactory;", "", "metaDataReader", "Lcom/emarsys/core/resource/MetaDataReader;", "context", "Landroid/content/Context;", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "<init>", "(Lcom/emarsys/core/resource/MetaDataReader;Landroid/content/Context;Lcom/emarsys/core/provider/uuid/UUIDProvider;)V", "create", "Lcom/emarsys/mobileengage/service/mapper/RemoteMessageMapper;", "remoteMessageData", "", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f36042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f36043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final R2.a f36044c;

    public b(@NotNull a metaDataReader, @NotNull Context context, @NotNull R2.a uuidProvider) {
        Intrinsics.checkNotNullParameter(metaDataReader, "metaDataReader");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        this.f36042a = metaDataReader;
        this.f36043b = context;
        this.f36044c = uuidProvider;
    }
}
