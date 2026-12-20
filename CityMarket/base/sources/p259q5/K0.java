package p259q5;

import W5.C1246k;
import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import p227o5.C3127d;
import p275r5.C3233b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K0 extends AbstractC3215r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC3218t f34947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1246k f34948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC3216s f34949d;

    public K0(int i10, AbstractC3218t abstractC3218t, C1246k c1246k, InterfaceC3216s interfaceC3216s) {
        super(i10);
        this.f34948c = c1246k;
        this.f34947b = abstractC3218t;
        this.f34949d = interfaceC3216s;
        if (i10 == 2 && abstractC3218t.f35173b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p259q5.M0
    public final void a(@NonNull Status status) {
        ((C3181a) this.f34949d).getClass();
        this.f34948c.c(C3233b.a(status));
    }

    @Override // p259q5.M0
    public final void b(@NonNull RuntimeException runtimeException) {
        this.f34948c.c(runtimeException);
    }

    @Override // p259q5.M0
    public final void c(@NonNull C3224w c3224w, boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Map map = c3224w.f35189b;
        C1246k c1246k = this.f34948c;
        map.put(c1246k, boolValueOf);
        c1246k.f8920a.addOnCompleteListener(new Z0(c3224w, c1246k));
    }

    @Override // p259q5.M0
    public final void d(C3190e0 c3190e0) throws DeadObjectException {
        C1246k c1246k = this.f34948c;
        try {
            this.f34947b.b(c3190e0.f35084f, c1246k);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            a(M0.e(e11));
        } catch (RuntimeException e12) {
            c1246k.c(e12);
        }
    }

    @Override // p259q5.AbstractC3215r0
    public final C3127d[] f(C3190e0 c3190e0) {
        return this.f34947b.f35172a;
    }

    @Override // p259q5.AbstractC3215r0
    public final boolean g(C3190e0 c3190e0) {
        return this.f34947b.f35173b;
    }

    @Override // p259q5.AbstractC3215r0
    public final int h(C3190e0 c3190e0) {
        return this.f34947b.f35174c;
    }
}
