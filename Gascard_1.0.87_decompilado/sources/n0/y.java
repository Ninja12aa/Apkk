package n0;

import B.AbstractC0025m0;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.github.dart_lang.jni.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f12101d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f12102a;

    /* renamed from: b, reason: collision with root package name */
    public SparseArray f12103b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f12104c;

    public final View a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f12102a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View a6 = a(viewGroup.getChildAt(childCount));
                    if (a6 != null) {
                        return a6;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                throw AbstractC0025m0.g(arrayList, size);
            }
            return null;
        }
        return null;
    }
}
