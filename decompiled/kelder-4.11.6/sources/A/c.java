package A;

import B.C0028p;
import X2.K3;
import androidx.concurrent.futures.k;
import androidx.concurrent.futures.l;
import u.C1772l;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f5S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ e f6T;

    public /* synthetic */ c(e eVar, int i5) {
        this.f5S = i5;
        this.f6T = eVar;
    }

    @Override // androidx.concurrent.futures.l
    public final Object s(final k kVar) {
        switch (this.f5S) {
            case 0:
                final e eVar = this.f6T;
                eVar.getClass();
                final int i5 = 1;
                eVar.f13d.execute(new Runnable() { // from class: A.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i5) {
                            case 0:
                                k kVar2 = kVar;
                                e eVar2 = eVar;
                                eVar2.f11b = true;
                                C0028p c0028p = new C0028p("Camera2CameraControl was updated with new options.", 0);
                                k kVar3 = eVar2.f16g;
                                if (kVar3 != null) {
                                    kVar3.d(c0028p);
                                    eVar2.f16g = null;
                                }
                                eVar2.f16g = kVar2;
                                if (eVar2.f10a) {
                                    C1772l c1772l = eVar2.f12c;
                                    c1772l.getClass();
                                    H.l.f(K3.a(new k2.b(5, c1772l))).addListener(new b(0, eVar2), eVar2.f13d);
                                    eVar2.f11b = false;
                                    break;
                                }
                                break;
                            default:
                                k kVar4 = kVar;
                                e eVar3 = eVar;
                                eVar3.f11b = true;
                                C0028p c0028p2 = new C0028p("Camera2CameraControl was updated with new options.", 0);
                                k kVar5 = eVar3.f16g;
                                if (kVar5 != null) {
                                    kVar5.d(c0028p2);
                                    eVar3.f16g = null;
                                }
                                eVar3.f16g = kVar4;
                                if (eVar3.f10a) {
                                    C1772l c1772l2 = eVar3.f12c;
                                    c1772l2.getClass();
                                    H.l.f(K3.a(new k2.b(5, c1772l2))).addListener(new b(0, eVar3), eVar3.f13d);
                                    eVar3.f11b = false;
                                    break;
                                }
                                break;
                        }
                    }
                });
                return "addCaptureRequestOptions";
            default:
                final e eVar2 = this.f6T;
                eVar2.getClass();
                final int i6 = 0;
                eVar2.f13d.execute(new Runnable() { // from class: A.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                k kVar2 = kVar;
                                e eVar22 = eVar2;
                                eVar22.f11b = true;
                                C0028p c0028p = new C0028p("Camera2CameraControl was updated with new options.", 0);
                                k kVar3 = eVar22.f16g;
                                if (kVar3 != null) {
                                    kVar3.d(c0028p);
                                    eVar22.f16g = null;
                                }
                                eVar22.f16g = kVar2;
                                if (eVar22.f10a) {
                                    C1772l c1772l = eVar22.f12c;
                                    c1772l.getClass();
                                    H.l.f(K3.a(new k2.b(5, c1772l))).addListener(new b(0, eVar22), eVar22.f13d);
                                    eVar22.f11b = false;
                                    break;
                                }
                                break;
                            default:
                                k kVar4 = kVar;
                                e eVar3 = eVar2;
                                eVar3.f11b = true;
                                C0028p c0028p2 = new C0028p("Camera2CameraControl was updated with new options.", 0);
                                k kVar5 = eVar3.f16g;
                                if (kVar5 != null) {
                                    kVar5.d(c0028p2);
                                    eVar3.f16g = null;
                                }
                                eVar3.f16g = kVar4;
                                if (eVar3.f10a) {
                                    C1772l c1772l2 = eVar3.f12c;
                                    c1772l2.getClass();
                                    H.l.f(K3.a(new k2.b(5, c1772l2))).addListener(new b(0, eVar3), eVar3.f13d);
                                    eVar3.f11b = false;
                                    break;
                                }
                                break;
                        }
                    }
                });
                return "clearCaptureRequestOptions";
        }
    }
}
