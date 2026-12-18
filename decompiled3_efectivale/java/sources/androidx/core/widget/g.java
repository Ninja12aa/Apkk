package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.DoNotInline;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class g {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static class a {
        @DoNotInline
        static boolean a(ListView listView, int i6) {
            return listView.canScrollList(i6);
        }

        @DoNotInline
        static void b(ListView listView, int i6) {
            listView.scrollListBy(i6);
        }
    }

    public static boolean a(ListView listView, int i6) {
        return a.a(listView, i6);
    }

    public static void b(ListView listView, int i6) {
        a.b(listView, i6);
    }
}
