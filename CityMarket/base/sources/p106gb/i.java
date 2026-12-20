package p106gb;

import p120h9.a;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: NotificationLifecycleService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class i extends Lambda implements Function1<Exception, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f27605a = new i();

    public i() {
        super(1);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(Exception exc) {
        Exception ex = exc;
        Intrinsics.checkNotNullParameter(ex, "ex");
        if (ex instanceof a) {
            StringBuilder sb2 = new StringBuilder("Notification opened confirmation failed with statusCode: ");
            a aVar = (a) ex;
            sb2.append(aVar.f28705a);
            sb2.append(" response: ");
            sb2.append(aVar.f28706b);
            S9.a.d(sb2.toString(), null);
        } else {
            S9.a.d("Unexpected error in notification opened confirmation", ex);
        }
        return Unit.f31176a;
    }
}
