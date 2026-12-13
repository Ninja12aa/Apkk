package Y4;

import android.content.Context;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class r implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8004a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f8005b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f8006c;

    public /* synthetic */ r(TaskCompletionSource taskCompletionSource, Context context, int i9) {
        this.f8004a = i9;
        this.f8005b = taskCompletionSource;
        this.f8006c = context;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        switch (this.f8004a) {
            case 0:
                this.f8005b.setResult((W) obj);
                D2.p.m(this.f8006c);
                break;
            case 1:
                this.f8005b.setResult((W) obj);
                D2.p.m(this.f8006c);
                break;
            default:
                this.f8005b.setResult((W) obj);
                D2.p.m(this.f8006c);
                break;
        }
    }
}
