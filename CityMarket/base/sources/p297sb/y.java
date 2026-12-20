package p297sb;

import W5.K;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.a;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p183l7.f;

/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/google/android/gms/tasks/Task;", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class y extends Lambda implements Function0<Task<String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f35953a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(f fVar) {
        super(0);
        this.f35953a = fVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Task<String> invoke() {
        K id2 = a.f(this.f35953a).getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        return id2;
    }
}
