package A4;

import R.e;
import Y2.T4;
import g3.C1346A;
import g3.C1419z;
import g3.J1;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.l;
import w4.InterfaceC1844a;
import x1.C1870q;
import x4.C1886c;
import y4.EnumC1896a;
import z4.AbstractC1907a;

/* loaded from: classes.dex */
public final class a extends AtomicReference implements InterfaceC1844a {
    private static final long serialVersionUID = -7251123623727029452L;

    /* renamed from: S, reason: collision with root package name */
    public final J1 f41S;

    /* renamed from: T, reason: collision with root package name */
    public final C1870q f42T;

    /* renamed from: U, reason: collision with root package name */
    public final C1419z f43U;

    /* renamed from: V, reason: collision with root package name */
    public final C1346A f44V;

    public a(J1 j12) {
        C1870q c1870q = C1870q.f12557b;
        C1419z c1419z = AbstractC1907a.f12764a;
        C1346A c1346a = AbstractC1907a.f12765b;
        this.f41S = j12;
        this.f42T = c1870q;
        this.f43U = c1419z;
        this.f44V = c1346a;
    }

    public final void a() {
        Object obj = get();
        EnumC1896a enumC1896a = EnumC1896a.f12669S;
        if (obj == enumC1896a) {
            return;
        }
        lazySet(enumC1896a);
        try {
            this.f43U.getClass();
        } catch (Throwable th) {
            T4.a(th);
            e.c(th);
        }
    }

    public final void b(Throwable error) {
        Object obj = get();
        EnumC1896a enumC1896a = EnumC1896a.f12669S;
        if (obj == enumC1896a) {
            e.c(error);
            return;
        }
        lazySet(enumC1896a);
        try {
            this.f42T.getClass();
            l.f(error, "error");
            error.printStackTrace();
        } catch (Throwable th) {
            T4.a(th);
            e.c(new C1886c(error, th));
        }
    }

    @Override // w4.InterfaceC1844a
    public final void dispose() {
        InterfaceC1844a interfaceC1844a;
        InterfaceC1844a interfaceC1844a2 = (InterfaceC1844a) get();
        EnumC1896a enumC1896a = EnumC1896a.f12669S;
        if (interfaceC1844a2 == enumC1896a || (interfaceC1844a = (InterfaceC1844a) getAndSet(enumC1896a)) == enumC1896a || interfaceC1844a == null) {
            return;
        }
        interfaceC1844a.dispose();
    }
}
