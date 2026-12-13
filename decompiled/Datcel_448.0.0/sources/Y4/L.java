package Y4;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class L implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7919a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f7920b;

    public /* synthetic */ L(int i9, TaskCompletionSource taskCompletionSource) {
        this.f7919a = i9;
        this.f7920b = taskCompletionSource;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        switch (this.f7919a) {
            case 0:
                this.f7920b.setResult(new N(null, null, (String) obj));
                break;
            default:
                this.f7920b.setResult(new N((String) obj, null, null));
                break;
        }
    }
}
