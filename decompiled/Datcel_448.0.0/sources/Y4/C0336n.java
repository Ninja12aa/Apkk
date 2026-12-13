package Y4;

import I.RunnableC0054c;
import X4.C0310j;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.C1439a;

/* renamed from: Y4.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0336n implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7999a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8000b;

    public /* synthetic */ C0336n(Object obj, int i9) {
        this.f7999a = i9;
        this.f8000b = obj;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.f7999a) {
            case 0:
                if (exc instanceof Q4.k) {
                    C1439a c1439a = C0334l.f7992f;
                    c1439a.e("Failure to refresh token; scheduling refresh after failure", new Object[0]);
                    C0334l c0334l = (C0334l) ((RunnableC0054c) this.f8000b).f2931c;
                    int i9 = (int) c0334l.f7994b;
                    c0334l.f7994b = (i9 == 30 || i9 == 60 || i9 == 120 || i9 == 240 || i9 == 480) ? 2 * c0334l.f7994b : i9 != 960 ? 30L : 960L;
                    c0334l.f7993a = (c0334l.f7994b * 1000) + System.currentTimeMillis();
                    c1439a.e("Scheduling refresh for " + c0334l.f7993a, new Object[0]);
                    c0334l.f7996d.postDelayed(c0334l.f7997e, c0334l.f7994b * 1000);
                    break;
                }
                break;
            default:
                Log.e("s", "Failed to get reCAPTCHA token with error [" + exc.getMessage() + "]- calling backend without app verification");
                boolean z8 = exc instanceof C0310j;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f8000b;
                if (!z8 || !((C0310j) exc).f7558a.endsWith("UNAUTHORIZED_DOMAIN")) {
                    taskCompletionSource.setResult(new N(null, null, null));
                    break;
                } else {
                    taskCompletionSource.setException(exc);
                    break;
                }
                break;
        }
    }
}
