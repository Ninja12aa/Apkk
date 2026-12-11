package g3;

import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.Callable;

/* renamed from: g3.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC1410v0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9786a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V1 f9787b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f9788c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BinderC1413w0 f9789d;

    public CallableC1410v0(BinderC1413w0 binderC1413w0, V1 v1, Bundle bundle, int i5) {
        this.f9786a = i5;
        switch (i5) {
            case 1:
                this.f9787b = v1;
                this.f9788c = bundle;
                Objects.requireNonNull(binderC1413w0);
                this.f9789d = binderC1413w0;
                break;
            default:
                this.f9787b = v1;
                this.f9788c = bundle;
                Objects.requireNonNull(binderC1413w0);
                this.f9789d = binderC1413w0;
                break;
        }
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        switch (this.f9786a) {
            case 0:
                BinderC1413w0 binderC1413w0 = this.f9789d;
                binderC1413w0.f9794c.V();
                V1 v1 = this.f9787b;
                return binderC1413w0.f9794c.d0(this.f9788c, v1);
            default:
                BinderC1413w0 binderC1413w02 = this.f9789d;
                binderC1413w02.f9794c.V();
                V1 v12 = this.f9787b;
                return binderC1413w02.f9794c.d0(this.f9788c, v12);
        }
    }
}
