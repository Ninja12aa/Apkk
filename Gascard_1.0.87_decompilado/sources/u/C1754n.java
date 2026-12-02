package u;

import O2.AbstractC0161a6;
import O2.W7;
import d3.InterfaceFutureC0908a;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import m0.AbstractC1394c;
import v.C1821a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1754n implements a0.k {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13329H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1737A f13330L;

    public /* synthetic */ C1754n(C1737A c1737a, int i6) {
        this.f13329H = i6;
        this.f13330L = c1737a;
    }

    @Override // a0.k
    public Object d(final a0.i iVar) {
        boolean z3;
        switch (this.f13329H) {
            case 0:
                C1737A c1737a = this.f13330L;
                try {
                    ArrayList arrayList = new ArrayList(c1737a.f13089H.D().b().f1163c);
                    arrayList.add((L) c1737a.f13115v0.f13244Y);
                    arrayList.add(new C1759t(c1737a, iVar));
                    c1737a.f13090L.f13676a.w(c1737a.f13098c0.f13120a, c1737a.f13091M, W7.a(arrayList));
                    return "configAndCloseTask";
                } catch (RuntimeException | C1821a e5) {
                    c1737a.u("Unable to open camera for configAndClose: " + e5.getMessage(), e5);
                    iVar.b(e5);
                    return "configAndCloseTask";
                }
            case 1:
                final C1737A c1737a2 = this.f13330L;
                final int i6 = 0;
                c1737a2.f13091M.execute(new Runnable() { // from class: u.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        e3.m mVar;
                        boolean L3;
                        switch (i6) {
                            case 0:
                                C1737A c1737a3 = c1737a2;
                                a0.i iVar2 = iVar;
                                if (c1737a3.h0 == null) {
                                    if (c1737a3.f13093X != EnumC1763x.RELEASED) {
                                        c1737a3.h0 = AbstractC0161a6.a(new C1754n(c1737a3, 3));
                                    } else {
                                        c1737a3.h0 = K.k.f1612M;
                                    }
                                }
                                InterfaceFutureC0908a interfaceFutureC0908a = c1737a3.h0;
                                boolean z4 = true;
                                switch (c1737a3.f13093X.ordinal()) {
                                    case 1:
                                    case 5:
                                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                    case 8:
                                        if (!c1737a3.f13097b0.a() && ((mVar = (e3.m) c1737a3.f13088E0.f10417L) == null || ((AtomicBoolean) mVar.f7338Q).get())) {
                                            z4 = false;
                                        }
                                        c1737a3.f13088E0.p();
                                        c1737a3.E(EnumC1763x.RELEASING);
                                        if (z4) {
                                            AbstractC1394c.f(null, c1737a3.f13104j0.isEmpty());
                                            c1737a3.s();
                                            break;
                                        }
                                        break;
                                    case 2:
                                    case 3:
                                    case 4:
                                        if (c1737a3.f13099d0 != null) {
                                            z4 = false;
                                        }
                                        AbstractC1394c.f(null, z4);
                                        c1737a3.E(EnumC1763x.RELEASING);
                                        AbstractC1394c.f(null, c1737a3.f13104j0.isEmpty());
                                        c1737a3.s();
                                        break;
                                    case 9:
                                    case 10:
                                        c1737a3.E(EnumC1763x.RELEASING);
                                        c1737a3.r();
                                        break;
                                    default:
                                        c1737a3.u("release() ignored due to being in state: " + c1737a3.f13093X, null);
                                        break;
                                }
                                K.i.e(interfaceFutureC0908a, iVar2);
                                return;
                            default:
                                C1737A c1737a4 = c1737a2;
                                a0.i iVar3 = iVar;
                                f0 f0Var = c1737a4.f13114u0;
                                if (f0Var == null) {
                                    L3 = false;
                                } else {
                                    L3 = c1737a4.f13089H.L(C1737A.x(f0Var));
                                }
                                iVar3.a(Boolean.valueOf(L3));
                                return;
                        }
                    }
                });
                return "Release[request=" + c1737a2.f13102g0.getAndIncrement() + "]";
            case 2:
            default:
                final C1737A c1737a3 = this.f13330L;
                try {
                    final int i7 = 1;
                    c1737a3.f13091M.execute(new Runnable() { // from class: u.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            e3.m mVar;
                            boolean L3;
                            switch (i7) {
                                case 0:
                                    C1737A c1737a32 = c1737a3;
                                    a0.i iVar2 = iVar;
                                    if (c1737a32.h0 == null) {
                                        if (c1737a32.f13093X != EnumC1763x.RELEASED) {
                                            c1737a32.h0 = AbstractC0161a6.a(new C1754n(c1737a32, 3));
                                        } else {
                                            c1737a32.h0 = K.k.f1612M;
                                        }
                                    }
                                    InterfaceFutureC0908a interfaceFutureC0908a = c1737a32.h0;
                                    boolean z4 = true;
                                    switch (c1737a32.f13093X.ordinal()) {
                                        case 1:
                                        case 5:
                                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        case 8:
                                            if (!c1737a32.f13097b0.a() && ((mVar = (e3.m) c1737a32.f13088E0.f10417L) == null || ((AtomicBoolean) mVar.f7338Q).get())) {
                                                z4 = false;
                                            }
                                            c1737a32.f13088E0.p();
                                            c1737a32.E(EnumC1763x.RELEASING);
                                            if (z4) {
                                                AbstractC1394c.f(null, c1737a32.f13104j0.isEmpty());
                                                c1737a32.s();
                                                break;
                                            }
                                            break;
                                        case 2:
                                        case 3:
                                        case 4:
                                            if (c1737a32.f13099d0 != null) {
                                                z4 = false;
                                            }
                                            AbstractC1394c.f(null, z4);
                                            c1737a32.E(EnumC1763x.RELEASING);
                                            AbstractC1394c.f(null, c1737a32.f13104j0.isEmpty());
                                            c1737a32.s();
                                            break;
                                        case 9:
                                        case 10:
                                            c1737a32.E(EnumC1763x.RELEASING);
                                            c1737a32.r();
                                            break;
                                        default:
                                            c1737a32.u("release() ignored due to being in state: " + c1737a32.f13093X, null);
                                            break;
                                    }
                                    K.i.e(interfaceFutureC0908a, iVar2);
                                    return;
                                default:
                                    C1737A c1737a4 = c1737a3;
                                    a0.i iVar3 = iVar;
                                    f0 f0Var = c1737a4.f13114u0;
                                    if (f0Var == null) {
                                        L3 = false;
                                    } else {
                                        L3 = c1737a4.f13089H.L(C1737A.x(f0Var));
                                    }
                                    iVar3.a(Boolean.valueOf(L3));
                                    return;
                            }
                        }
                    });
                    return "isMeteringRepeatingAttached";
                } catch (RejectedExecutionException unused) {
                    iVar.b(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
                    return "isMeteringRepeatingAttached";
                }
            case 3:
                C1737A c1737a4 = this.f13330L;
                if (c1737a4.f13103i0 == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC1394c.f("Camera can only be released once, so release completer should be null on creation.", z3);
                c1737a4.f13103i0 = iVar;
                return "Release[camera=" + c1737a4 + "]";
        }
    }
}
