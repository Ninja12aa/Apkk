package Ib;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LoginHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LPb/a;", "identityModel", "LWb/a;", "<anonymous parameter 1>", "", "invoke", "(LPb/a;LWb/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class f extends Lambda implements Function2<Pb.a, Wb.a, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3164a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str) {
        super(2);
        this.f3164a = str;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Unit invoke(Pb.a aVar, Wb.a aVar2) {
        Pb.a identityModel = aVar;
        Intrinsics.checkNotNullParameter(identityModel, "identityModel");
        Intrinsics.checkNotNullParameter(aVar2, "<anonymous parameter 1>");
        identityModel.getClass();
        p136i9.g.e0(identityModel, "external_id", this.f3164a, null, 12);
        return Unit.f31176a;
    }
}
