package E0;

import C0.C0014g;
import C0.I;
import android.os.Handler;
import v0.a0;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f1923a;

    /* renamed from: b, reason: collision with root package name */
    public final I f1924b;

    public h(Handler handler, I i9, int i10) {
        switch (i10) {
            case 1:
                if (i9 != null) {
                    handler.getClass();
                } else {
                    handler = null;
                }
                this.f1923a = handler;
                this.f1924b = i9;
                break;
            default:
                this.f1923a = handler;
                this.f1924b = i9;
                break;
        }
    }

    public void a(C0014g c0014g) {
        synchronized (c0014g) {
        }
        Handler handler = this.f1923a;
        if (handler != null) {
            handler.post(new A6.l(10, this, c0014g));
        }
    }

    public void b(a0 a0Var) {
        Handler handler = this.f1923a;
        if (handler != null) {
            handler.post(new A6.l(26, this, a0Var));
        }
    }
}
