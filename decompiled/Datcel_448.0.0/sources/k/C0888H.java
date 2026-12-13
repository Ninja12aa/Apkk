package k;

import U.L;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* renamed from: k.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0888H extends E2.e {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13486c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0890J f13487d;

    public /* synthetic */ C0888H(C0890J c0890j, int i9) {
        this.f13486c = i9;
        this.f13487d = c0890j;
    }

    @Override // U.Q
    public final void a() {
        View view;
        C0890J c0890j = this.f13487d;
        switch (this.f13486c) {
            case 0:
                if (c0890j.f13507p && (view = c0890j.f13501h) != null) {
                    view.setTranslationY(0.0f);
                    c0890j.f13498e.setTranslationY(0.0f);
                }
                c0890j.f13498e.setVisibility(8);
                c0890j.f13498e.setTransitioning(false);
                c0890j.f13511t = null;
                b5.m mVar = c0890j.l;
                if (mVar != null) {
                    mVar.S(c0890j.f13504k);
                    c0890j.f13504k = null;
                    c0890j.l = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = c0890j.f13497d;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = L.f6624a;
                    U.B.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                c0890j.f13511t = null;
                c0890j.f13498e.requestLayout();
                break;
        }
    }
}
