package androidx.fragment.app;

import android.view.View;
import e1.C1301n;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class t0 {

    /* renamed from: a, reason: collision with root package name */
    public static final y0 f6075a = new y0();

    /* renamed from: b, reason: collision with root package name */
    public static final A0 f6076b;

    static {
        A0 a02;
        try {
            a02 = (A0) C1301n.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            a02 = null;
        }
        f6076b = a02;
    }

    public static final void a(int i5, ArrayList views) {
        kotlin.jvm.internal.l.f(views, "views");
        Iterator it = views.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i5);
        }
    }
}
