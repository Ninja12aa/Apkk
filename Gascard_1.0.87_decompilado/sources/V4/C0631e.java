package V4;

import android.os.Build;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0631e implements io.flutter.embedding.engine.renderer.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4707a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4708b;

    public /* synthetic */ C0631e(int i6, Object obj) {
        this.f4707a = i6;
        this.f4708b = obj;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
        switch (this.f4707a) {
            case 0:
                C0634h c0634h = (C0634h) this.f4708b;
                c0634h.f4712a.getClass();
                c0634h.f4719h = false;
                return;
            case 1:
                u uVar = (u) this.f4708b;
                uVar.f4756d0 = false;
                Iterator it = uVar.f4755c0.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.m) it.next()).a();
                }
                return;
            case 2:
                return;
            default:
                ((io.flutter.embedding.engine.renderer.l) this.f4708b).f7797d = false;
                return;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
        switch (this.f4707a) {
            case 0:
                C0634h c0634h = (C0634h) this.f4708b;
                AbstractActivityC0630d abstractActivityC0630d = c0634h.f4712a;
                if (Build.VERSION.SDK_INT >= 29) {
                    abstractActivityC0630d.reportFullyDrawn();
                } else {
                    abstractActivityC0630d.getClass();
                }
                c0634h.f4719h = true;
                c0634h.f4720i = true;
                return;
            case 1:
                u uVar = (u) this.f4708b;
                uVar.f4756d0 = true;
                Iterator it = uVar.f4755c0.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.m) it.next()).b();
                }
                return;
            case 2:
                N n6 = (N) this.f4708b;
                n6.f4688a.setAlpha(1.0f);
                io.flutter.embedding.engine.renderer.l lVar = n6.f4689b;
                if (lVar != null) {
                    lVar.g(this);
                    return;
                }
                return;
            default:
                ((io.flutter.embedding.engine.renderer.l) this.f4708b).f7797d = true;
                return;
        }
    }

    private final void c() {
    }
}
