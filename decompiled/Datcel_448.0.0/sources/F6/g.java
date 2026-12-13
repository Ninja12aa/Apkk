package F6;

import Y6.i;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2262a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2263b;

    public /* synthetic */ g(Object obj, int i9) {
        this.f2262a = i9;
        this.f2263b = obj;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception it) {
        switch (this.f2262a) {
            case 0:
                k.f(it, "it");
                ((i) this.f2263b).a(null, "TASK_FAILURE", it.getMessage());
                break;
            default:
                ((TaskCompletionSource) this.f2263b).setException(it);
                break;
        }
    }
}
