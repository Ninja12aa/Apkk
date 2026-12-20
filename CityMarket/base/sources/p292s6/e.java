package p292s6;

import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.h;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f35816a;

    public e(h hVar) {
        this.f35816a = hVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        h hVar = this.f35816a;
        float rotation = hVar.f20107w.getRotation();
        if (hVar.f20100p == rotation) {
            return true;
        }
        hVar.f20100p = rotation;
        hVar.q();
        return true;
    }
}
