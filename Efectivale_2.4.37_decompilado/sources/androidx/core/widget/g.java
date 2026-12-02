package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.DoNotInline;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class g {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
