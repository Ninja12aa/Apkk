package p161k2;

import N3.k;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmarsysRequestModelFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/emarsys/EmarsysRequestModelFactory;", "", "mobileEngageRequestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "<init>", "(Lcom/emarsys/mobileengage/MobileEngageRequestContext;)V", "createRemoteConfigRequest", "Lcom/emarsys/core/request/model/RequestModel;", "createRemoteConfigSignatureRequest", "emarsys_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f31021a;

    public d(@NotNull k mobileEngageRequestContext) {
        Intrinsics.checkNotNullParameter(mobileEngageRequestContext, "mobileEngageRequestContext");
        this.f31021a = mobileEngageRequestContext;
    }
}
