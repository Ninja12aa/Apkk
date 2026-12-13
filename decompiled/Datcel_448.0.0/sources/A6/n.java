package A6;

import Z6.q;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* loaded from: classes.dex */
public final class n implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f165a;

    /* renamed from: b, reason: collision with root package name */
    public final Y6.i f166b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f167c;

    public n(Y6.i iVar, int i9) {
        this.f165a = i9;
        switch (i9) {
            case 1:
                this.f167c = new Handler(Looper.getMainLooper());
                this.f166b = iVar;
                break;
            default:
                this.f166b = iVar;
                this.f167c = new Handler(Looper.getMainLooper());
                break;
        }
    }

    @Override // Z6.q
    public final void a(Object obj, String errorCode, String str) {
        switch (this.f165a) {
            case 0:
                kotlin.jvm.internal.k.f(errorCode, "errorCode");
                this.f167c.post(new k(this, errorCode, str, obj, 0));
                break;
            default:
                this.f167c.post(new k(this, errorCode, str, obj, 11));
                break;
        }
    }

    @Override // Z6.q
    public final void b() {
        switch (this.f165a) {
            case 0:
                this.f167c.post(new m(this, 0));
                break;
            default:
                Handler handler = this.f167c;
                Y6.i iVar = this.f166b;
                Objects.requireNonNull(iVar);
                handler.post(new C6.a(iVar, 3));
                break;
        }
    }

    @Override // Z6.q
    public final void c(Object obj) {
        switch (this.f165a) {
            case 0:
                this.f167c.post(new l(0, this, obj));
                break;
            default:
                this.f167c.post(new s2.d(7, this, obj));
                break;
        }
    }
}
