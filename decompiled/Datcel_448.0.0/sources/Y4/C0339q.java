package Y4;

import android.content.Context;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;

/* renamed from: Y4.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0339q implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8001a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f8002b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f8003c;

    public /* synthetic */ C0339q(TaskCompletionSource taskCompletionSource, Context context, int i9) {
        this.f8001a = i9;
        this.f8002b = taskCompletionSource;
        this.f8003c = context;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.f8001a) {
            case 0:
                this.f8002b.setException(exc);
                D2.p.m(this.f8003c);
                break;
            case 1:
                this.f8002b.setException(exc);
                D2.p.m(this.f8003c);
                break;
            default:
                this.f8002b.setException(exc);
                D2.p.m(this.f8003c);
                break;
        }
    }
}
