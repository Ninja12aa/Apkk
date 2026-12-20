package p259q5;

import W5.C1246k;
import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import p243p5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class H0 extends AbstractC3215r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1246k f34939b;

    public H0(int i10, C1246k c1246k) {
        super(i10);
        this.f34939b = c1246k;
    }

    @Override // p259q5.M0
    public final void a(@NonNull Status status) {
        this.f34939b.c(new b(status));
    }

    @Override // p259q5.M0
    public final void b(@NonNull RuntimeException runtimeException) {
        this.f34939b.c(runtimeException);
    }

    @Override // p259q5.M0
    public void c(@NonNull C3224w c3224w, boolean z10) {
    }

    @Override // p259q5.M0
    public final void d(C3190e0 c3190e0) throws DeadObjectException {
        try {
            i(c3190e0);
        } catch (DeadObjectException e10) {
            a(M0.e(e10));
            throw e10;
        } catch (RemoteException e11) {
            a(M0.e(e11));
        } catch (RuntimeException e12) {
            this.f34939b.c(e12);
        }
    }

    public abstract void i(C3190e0 c3190e0);
}
