package p217nb;

import com.onesignal.common.threading.F;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: NotificationPermissionController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lnb/h;", "Ln9/b;", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h extends p215n9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p217nb.b f33719a;

    /* JADX INFO: compiled from: NotificationPermissionController.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p217nb.b f33720a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p217nb.b bVar) {
            super(0);
            this.f33720a = bVar;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            p217nb.b bVar = this.f33720a;
            bVar.f33691i = bVar.f33687e.f().getForegroundFetchNotificationPermissionInterval();
            bVar.f33690h.b();
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: NotificationPermissionController.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p217nb.b f33721a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p217nb.b bVar) {
            super(0);
            this.f33721a = bVar;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            p217nb.b bVar = this.f33721a;
            bVar.f33691i = bVar.f33687e.f().getBackgroundFetchNotificationPermissionInterval();
            return Unit.f31176a;
        }
    }

    public h(p217nb.b bVar) {
        this.f33719a = bVar;
    }

    @Override // p215n9.b, p215n9.d
    public final void L(boolean z10) {
        F.e(new a(this.f33719a));
    }

    @Override // p215n9.b, p215n9.d
    public final void u() {
        F.e(new b(this.f33719a));
    }
}
