package B6;

import E0.L;
import E0.V;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MaterialShapeUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class i {
    private i() {
    }

    @NonNull
    public static d a(int i10) {
        if (i10 != 0 && i10 == 1) {
            return new e();
        }
        return new k();
    }

    public static void b(@NonNull View view, @NonNull g gVar) {
        p260q6.a aVar = gVar.f370a.f395b;
        if (aVar == null || !aVar.f35200a) {
            return;
        }
        float fI = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            fI += L.d.i((View) parent);
        }
        g.b bVar = gVar.f370a;
        if (bVar.f405l != fI) {
            bVar.f405l = fI;
            gVar.w();
        }
    }
}
