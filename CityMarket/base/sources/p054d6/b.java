package p054d6;

import E0.L;
import E0.V;
import F0.j;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.e;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SwipeDismissBehavior.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f26487a;

    public b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f26487a = swipeDismissBehavior;
    }

    @Override // F0.j
    public final boolean a(@NonNull View view) {
        SwipeDismissBehavior swipeDismissBehavior = this.f26487a;
        if (!swipeDismissBehavior.w(view)) {
            return false;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        boolean z10 = view.getLayoutDirection() == 1;
        int i10 = swipeDismissBehavior.f19577e;
        view.offsetLeftAndRight((!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        e eVar = swipeDismissBehavior.f19574b;
        if (eVar != null) {
            eVar.a(view);
        }
        return true;
    }
}
