package Y2;

import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import mx.kelder.R;

/* loaded from: classes.dex */
public abstract class G4 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f4495a = false;

    /* renamed from: b, reason: collision with root package name */
    public static Method f4496b;

    public static boolean a(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        Field field = w0.I.f12291a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = w0.H.f12287d;
        w0.H h6 = (w0.H) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (h6 == null) {
            h6 = new w0.H();
            h6.f12288a = null;
            h6.f12289b = null;
            h6.f12290c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, h6);
        }
        WeakReference weakReference2 = h6.f12290c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        h6.f12290c = new WeakReference(keyEvent);
        if (h6.f12289b == null) {
            h6.f12289b = new SparseArray();
        }
        SparseArray sparseArray = h6.f12289b;
        if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
            sparseArray.removeAt(indexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }
}
