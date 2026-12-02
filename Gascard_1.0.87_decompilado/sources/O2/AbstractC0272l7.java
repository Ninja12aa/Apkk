package O2;

import B.AbstractC0025m0;
import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import com.github.dart_lang.jni.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.l7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0272l7 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f2990a = false;

    /* renamed from: b, reason: collision with root package name */
    public static Method f2991b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, n0.y] */
    public static boolean a(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        Field field = n0.z.f12105a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = n0.y.f12101d;
            n0.y yVar = (n0.y) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            n0.y yVar2 = yVar;
            if (yVar == null) {
                ?? obj = new Object();
                obj.f12102a = null;
                obj.f12103b = null;
                obj.f12104c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, obj);
                yVar2 = obj;
            }
            WeakReference weakReference2 = yVar2.f12104c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                yVar2.f12104c = new WeakReference(keyEvent);
                if (yVar2.f12103b == null) {
                    yVar2.f12103b = new SparseArray();
                }
                SparseArray sparseArray = yVar2.f12103b;
                if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
                    sparseArray.removeAt(indexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    throw AbstractC0025m0.g(arrayList, size);
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
