package V;

import U.L;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class b implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final e3.g f6888a;

    public b(e3.g gVar) {
        this.f6888a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f6888a.equals(((b) obj).f6888a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6888a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z8) {
        l4.j jVar = (l4.j) this.f6888a.f11555b;
        AutoCompleteTextView autoCompleteTextView = jVar.f14060h;
        if (autoCompleteTextView == null || E2.e.s(autoCompleteTextView)) {
            return;
        }
        int i9 = z8 ? 2 : 1;
        WeakHashMap weakHashMap = L.f6624a;
        jVar.f14100d.setImportantForAccessibility(i9);
    }
}
