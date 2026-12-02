package io.flutter.plugin.platform;

import H.AbstractC0089n;
import H.Y;
import io.flutter.plugin.common.MethodChannel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import u.o0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugin.platform.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1060f implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7911H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ int f7912L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f7913M;

    public /* synthetic */ RunnableC1060f(Object obj, int i6, int i7) {
        this.f7911H = i7;
        this.f7913M = obj;
        this.f7912L = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7911H) {
            case 0:
                ViewOnSystemUiVisibilityChangeListenerC1061g viewOnSystemUiVisibilityChangeListenerC1061g = (ViewOnSystemUiVisibilityChangeListenerC1061g) this.f7913M;
                int i6 = this.f7912L;
                V0.a aVar = viewOnSystemUiVisibilityChangeListenerC1061g.f7915b.f7920b;
                if ((i6 & 4) == 0) {
                    ((MethodChannel) aVar.f4558L).a("SystemChrome.systemUIChange", Arrays.asList(Boolean.TRUE), null);
                    return;
                } else {
                    ((MethodChannel) aVar.f4558L).a("SystemChrome.systemUIChange", Arrays.asList(Boolean.FALSE), null);
                    return;
                }
            case 1:
                ((AbstractC0089n) this.f7913M).a(this.f7912L);
                return;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.f7913M;
                int i7 = this.f7912L;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    o0 o0Var = (o0) it.next();
                    if (i7 == 5) {
                        synchronized (o0Var.f13354p) {
                            try {
                                if (o0Var.l() && o0Var.f13355q != null) {
                                    o0Var.k("Close DeferrableSurfaces for CameraDevice error.");
                                    Iterator it2 = o0Var.f13355q.iterator();
                                    while (it2.hasNext()) {
                                        ((Y) it2.next()).a();
                                    }
                                }
                            } finally {
                            }
                        }
                    } else {
                        o0Var.getClass();
                    }
                }
                return;
        }
    }
}
