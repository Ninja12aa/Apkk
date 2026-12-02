package E0;

import androidx.lifecycle.E;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import q2.C1560d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements E {

    /* renamed from: a, reason: collision with root package name */
    public final io.flutter.plugin.editing.a f782a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f783b = false;

    public b(C1560d c1560d, io.flutter.plugin.editing.a aVar) {
        this.f782a = aVar;
    }

    @Override // androidx.lifecycle.E
    public final void a(Object obj) {
        this.f783b = true;
        io.flutter.plugin.editing.a aVar = this.f782a;
        aVar.getClass();
        SignInHubActivity signInHubActivity = (SignInHubActivity) aVar.f7823L;
        signInHubActivity.setResult(signInHubActivity.t0, signInHubActivity.f6526u0);
        signInHubActivity.finish();
    }

    public final String toString() {
        return this.f782a.toString();
    }
}
