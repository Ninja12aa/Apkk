package n0;

import android.util.TypedValue;
import android.view.View;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final TypedValue f13888a = new TypedValue();

    public static Object a(View view, int i6, String str, Class cls) {
        try {
            return cls.cast(view);
        } catch (ClassCastException e6) {
            throw new IllegalStateException("View '" + d(view, i6) + "' with ID " + i6 + " for " + str + " was of the wrong type. See cause for more info.", e6);
        }
    }

    public static View b(View view, int i6, String str) {
        View findViewById = view.findViewById(i6);
        if (findViewById != null) {
            return findViewById;
        }
        throw new IllegalStateException("Required view '" + d(view, i6) + "' with ID " + i6 + " for " + str + " was not found. If this view is optional add '@Nullable' (fields) or '@Optional' (methods) annotation.");
    }

    public static Object c(View view, int i6, String str, Class cls) {
        return a(b(view, i6, str), i6, str, cls);
    }

    private static String d(View view, int i6) {
        if (view.isInEditMode()) {
            return "<unavailable while editing>";
        }
        return view.getContext().getResources().getResourceEntryName(i6);
    }
}
