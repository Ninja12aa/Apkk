package p038c6;

import E0.L;
import E0.V;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ViewOffsetHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f16516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16519d;

    public f(View view) {
        this.f16516a = view;
    }

    public final void a() {
        int i10 = this.f16519d;
        View view = this.f16516a;
        int top = i10 - (view.getTop() - this.f16517b);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f16518c));
    }
}
