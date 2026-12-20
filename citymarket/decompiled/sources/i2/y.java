package i2;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class y {

    private static class a implements b {

        /* renamed from: a, reason: collision with root package name */
        private final View f29210a;

        a(View view) {
            this.f29210a = view;
        }

        @Override // i2.y.b
        public Collection getCustomViewChildren() {
            View view = this.f29210a;
            if (!(view instanceof ViewGroup)) {
                return Collections.emptyList();
            }
            ViewGroup viewGroup = (ViewGroup) view;
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                arrayList.add(viewGroup.getChildAt(i10));
            }
            return Collections.unmodifiableCollection(arrayList);
        }
    }

    public interface b {
        Collection getCustomViewChildren();
    }

    public static View a(View view, String str) {
        k3.w wVar = (k3.w) view.getTag(com.genexus.android.layout.s.f7720a);
        if (wVar != null && str.equalsIgnoreCase(wVar.getName())) {
            return view;
        }
        Iterator it = c(view).getCustomViewChildren().iterator();
        while (it.hasNext()) {
            View a10 = a((View) it.next(), str);
            if (a10 != null) {
                return a10;
            }
        }
        return null;
    }

    public static Object b(Class cls, View view) {
        if (view == null) {
            return null;
        }
        return cls.isInstance(view) ? cls.cast(view) : b(cls, (View) n5.d.a(View.class, view.getParent()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static b c(View view) {
        return view instanceof b ? (b) view : new a(view);
    }

    public static List d(Class cls, View view) {
        ArrayList arrayList = new ArrayList();
        if (cls != null && view != null) {
            e(cls, view, arrayList);
        }
        return arrayList;
    }

    private static void e(Class cls, View view, List list) {
        if (cls.isInstance(view)) {
            list.add(cls.cast(view));
        }
        Iterator it = c(view).getCustomViewChildren().iterator();
        while (it.hasNext()) {
            e(cls, (View) it.next(), list);
        }
    }
}
