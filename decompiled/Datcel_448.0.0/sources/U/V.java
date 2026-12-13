package U;

import C0.AbstractC0021n;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class V extends WindowInsetsAnimation$Callback {

    /* renamed from: a, reason: collision with root package name */
    public final J5.v f6646a;

    /* renamed from: b, reason: collision with root package name */
    public List f6647b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f6648c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f6649d;

    public V(J5.v vVar) {
        super(0);
        this.f6649d = new HashMap();
        this.f6646a = vVar;
    }

    public final Y a(WindowInsetsAnimation windowInsetsAnimation) {
        Y y8 = (Y) this.f6649d.get(windowInsetsAnimation);
        if (y8 == null) {
            y8 = new Y(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                y8.f6655a = new W(windowInsetsAnimation);
            }
            this.f6649d.put(windowInsetsAnimation, y8);
        }
        return y8;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        J5.v vVar = this.f6646a;
        a(windowInsetsAnimation);
        ((View) vVar.f3957d).setTranslationY(0.0f);
        this.f6649d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        J5.v vVar = this.f6646a;
        a(windowInsetsAnimation);
        View view = (View) vVar.f3957d;
        int[] iArr = (int[]) vVar.f3958e;
        view.getLocationOnScreen(iArr);
        vVar.f3954a = iArr[1];
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        float fraction;
        ArrayList arrayList = this.f6648c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f6648c = arrayList2;
            this.f6647b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation n2 = AbstractC0021n.n(list.get(size));
            Y a2 = a(n2);
            fraction = n2.getFraction();
            a2.f6655a.d(fraction);
            this.f6648c.add(a2);
        }
        J5.v vVar = this.f6646a;
        q0 g2 = q0.g(null, windowInsets);
        vVar.e(g2, this.f6647b);
        return g2.f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        J5.v vVar = this.f6646a;
        a(windowInsetsAnimation);
        lowerBound = bounds.getLowerBound();
        L.c c3 = L.c.c(lowerBound);
        upperBound = bounds.getUpperBound();
        L.c c9 = L.c.c(upperBound);
        View view = (View) vVar.f3957d;
        int[] iArr = (int[]) vVar.f3958e;
        view.getLocationOnScreen(iArr);
        int i9 = vVar.f3954a - iArr[1];
        vVar.f3955b = i9;
        view.setTranslationY(i9);
        AbstractC0021n.x();
        return AbstractC0021n.l(c3.d(), c9.d());
    }
}
