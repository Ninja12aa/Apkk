package p259q5;

import F5.h;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
import p227o5.C3125b;
import p227o5.C3128e;
import p227o5.C3129f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class R0 extends C3197i implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f34989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f34990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f34991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3128e f34992e;

    public R0(InterfaceC3199j interfaceC3199j, C3128e c3128e) {
        super(interfaceC3199j);
        this.f34990c = new AtomicReference(null);
        this.f34991d = new h(Looper.getMainLooper());
        this.f34992e = c3128e;
    }

    @Override // p259q5.C3197i
    public final void d(int i10, int i11, Intent intent) {
        AtomicReference atomicReference = this.f34990c;
        O0 o10 = (O0) atomicReference.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int iC = this.f34992e.c(b(), C3129f.f33902a);
                if (iC == 0) {
                    atomicReference.set(null);
                    k();
                    return;
                } else {
                    if (o10 == null) {
                        return;
                    }
                    if (o10.f34982b.f33888b == 18 && iC == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            atomicReference.set(null);
            k();
            return;
        } else if (i11 == 0) {
            if (o10 != null) {
                C3125b c3125b = new C3125b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, o10.f34982b.toString());
                atomicReference.set(null);
                j(c3125b, o10.f34981a);
                return;
            }
            return;
        }
        if (o10 != null) {
            atomicReference.set(null);
            j(o10.f34982b, o10.f34981a);
        }
    }

    @Override // p259q5.C3197i
    public final void e(Bundle bundle) {
        if (bundle != null) {
            this.f34990c.set(bundle.getBoolean("resolving_error", false) ? new O0(new C3125b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // p259q5.C3197i
    public final void g(Bundle bundle) {
        O0 o10 = (O0) this.f34990c.get();
        if (o10 == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", o10.f34981a);
        C3125b c3125b = o10.f34982b;
        bundle.putInt("failed_status", c3125b.f33888b);
        bundle.putParcelable("failed_resolution", c3125b.f33889c);
    }

    @Override // p259q5.C3197i
    public void h() {
        this.f34989b = true;
    }

    @Override // p259q5.C3197i
    public void i() {
        this.f34989b = false;
    }

    public abstract void j(C3125b c3125b, int i10);

    public abstract void k();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        C3125b c3125b = new C3125b(13, null);
        AtomicReference atomicReference = this.f34990c;
        O0 o10 = (O0) atomicReference.get();
        int i10 = o10 == null ? -1 : o10.f34981a;
        atomicReference.set(null);
        j(c3125b, i10);
    }
}
