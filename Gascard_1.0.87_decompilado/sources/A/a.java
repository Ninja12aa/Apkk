package A;

import O2.AbstractC0161a6;
import a0.k;
import u.C1746f;
import u.C1752l;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements k {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f0H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ e f1L;

    public /* synthetic */ a(e eVar, int i6) {
        this.f0H = i6;
        this.f1L = eVar;
    }

    @Override // a0.k
    public final Object d(final a0.i iVar) {
        switch (this.f0H) {
            case 0:
                final e eVar = this.f1L;
                final int i6 = 1;
                eVar.f13d.execute(new Runnable() { // from class: A.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                e eVar2 = eVar;
                                eVar2.f11b = true;
                                Exception exc = new Exception("Camera2CameraControl was updated with new options.");
                                a0.i iVar2 = eVar2.f16g;
                                if (iVar2 != null) {
                                    iVar2.b(exc);
                                    eVar2.f16g = null;
                                }
                                eVar2.f16g = iVar;
                                if (eVar2.f10a) {
                                    C1752l c1752l = eVar2.f12c;
                                    c1752l.getClass();
                                    K.i.d(AbstractC0161a6.a(new C1746f(c1752l, 0))).a(new d(0, eVar2), eVar2.f13d);
                                    eVar2.f11b = false;
                                    return;
                                }
                                return;
                            default:
                                e eVar3 = eVar;
                                eVar3.f11b = true;
                                Exception exc2 = new Exception("Camera2CameraControl was updated with new options.");
                                a0.i iVar3 = eVar3.f16g;
                                if (iVar3 != null) {
                                    iVar3.b(exc2);
                                    eVar3.f16g = null;
                                }
                                eVar3.f16g = iVar;
                                if (eVar3.f10a) {
                                    C1752l c1752l2 = eVar3.f12c;
                                    c1752l2.getClass();
                                    K.i.d(AbstractC0161a6.a(new C1746f(c1752l2, 0))).a(new d(0, eVar3), eVar3.f13d);
                                    eVar3.f11b = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return "addCaptureRequestOptions";
            default:
                final e eVar2 = this.f1L;
                final int i7 = 0;
                eVar2.f13d.execute(new Runnable() { // from class: A.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i7) {
                            case 0:
                                e eVar22 = eVar2;
                                eVar22.f11b = true;
                                Exception exc = new Exception("Camera2CameraControl was updated with new options.");
                                a0.i iVar2 = eVar22.f16g;
                                if (iVar2 != null) {
                                    iVar2.b(exc);
                                    eVar22.f16g = null;
                                }
                                eVar22.f16g = iVar;
                                if (eVar22.f10a) {
                                    C1752l c1752l = eVar22.f12c;
                                    c1752l.getClass();
                                    K.i.d(AbstractC0161a6.a(new C1746f(c1752l, 0))).a(new d(0, eVar22), eVar22.f13d);
                                    eVar22.f11b = false;
                                    return;
                                }
                                return;
                            default:
                                e eVar3 = eVar2;
                                eVar3.f11b = true;
                                Exception exc2 = new Exception("Camera2CameraControl was updated with new options.");
                                a0.i iVar3 = eVar3.f16g;
                                if (iVar3 != null) {
                                    iVar3.b(exc2);
                                    eVar3.f16g = null;
                                }
                                eVar3.f16g = iVar;
                                if (eVar3.f10a) {
                                    C1752l c1752l2 = eVar3.f12c;
                                    c1752l2.getClass();
                                    K.i.d(AbstractC0161a6.a(new C1746f(c1752l2, 0))).a(new d(0, eVar3), eVar3.f13d);
                                    eVar3.f11b = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return "clearCaptureRequestOptions";
        }
    }
}
