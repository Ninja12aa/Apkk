package U;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.linn.datcel.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f6620d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f6621a;

    /* renamed from: b, reason: collision with root package name */
    public SparseArray f6622b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f6623c;

    public final View a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f6621a;
        if (weakHashMap == null || !weakHashMap.containsKey(view)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View a2 = a(viewGroup.getChildAt(childCount));
                if (a2 != null) {
                    return a2;
                }
            }
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            return null;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }
}
