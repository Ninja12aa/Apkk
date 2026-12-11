package U;

import B.InterfaceC0027o;
import D.C;
import D.D;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.EnumC0690o;
import androidx.lifecycle.G;
import androidx.lifecycle.InterfaceC0694t;
import androidx.lifecycle.InterfaceC0695u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class b implements InterfaceC0694t, InterfaceC0027o {

    /* renamed from: T, reason: collision with root package name */
    public final InterfaceC0695u f3111T;

    /* renamed from: U, reason: collision with root package name */
    public final I.g f3112U;

    /* renamed from: S, reason: collision with root package name */
    public final Object f3110S = new Object();

    /* renamed from: V, reason: collision with root package name */
    public boolean f3113V = false;

    public b(InterfaceC0695u interfaceC0695u, I.g gVar) {
        this.f3111T = interfaceC0695u;
        this.f3112U = gVar;
        if (((C0697w) interfaceC0695u.getLifecycle()).f6195c.compareTo(EnumC0690o.f6187V) >= 0) {
            gVar.e();
        } else {
            gVar.r();
        }
        interfaceC0695u.getLifecycle().a(this);
    }

    @Override // B.InterfaceC0027o
    public final C a() {
        return this.f3112U.f2086i0;
    }

    @Override // B.InterfaceC0027o
    public final D b() {
        return this.f3112U.f2087j0;
    }

    public final List e() {
        List unmodifiableList;
        synchronized (this.f3110S) {
            unmodifiableList = Collections.unmodifiableList(this.f3112U.v());
        }
        return unmodifiableList;
    }

    public final void h() {
        synchronized (this.f3110S) {
            try {
                if (this.f3113V) {
                    return;
                }
                onStop(this.f3111T);
                this.f3113V = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        synchronized (this.f3110S) {
            try {
                if (this.f3113V) {
                    this.f3113V = false;
                    if (((C0697w) this.f3111T.getLifecycle()).f6195c.compareTo(EnumC0690o.f6187V) >= 0) {
                        onStart(this.f3111T);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @G(EnumC0689n.ON_DESTROY)
    public void onDestroy(InterfaceC0695u interfaceC0695u) {
        synchronized (this.f3110S) {
            I.g gVar = this.f3112U;
            gVar.y((ArrayList) gVar.v());
        }
    }

    @G(EnumC0689n.ON_PAUSE)
    public void onPause(InterfaceC0695u interfaceC0695u) {
        this.f3112U.f2070S.d(false);
    }

    @G(EnumC0689n.ON_RESUME)
    public void onResume(InterfaceC0695u interfaceC0695u) {
        this.f3112U.f2070S.d(true);
    }

    @G(EnumC0689n.ON_START)
    public void onStart(InterfaceC0695u interfaceC0695u) {
        synchronized (this.f3110S) {
            try {
                if (!this.f3113V) {
                    this.f3112U.e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @G(EnumC0689n.ON_STOP)
    public void onStop(InterfaceC0695u interfaceC0695u) {
        synchronized (this.f3110S) {
            try {
                if (!this.f3113V) {
                    this.f3112U.r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
