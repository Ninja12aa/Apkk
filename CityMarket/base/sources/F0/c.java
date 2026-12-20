package F0;

import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AccessibilityManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1942a;

    public c(@NonNull b bVar) {
        this.f1942a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f1942a.equals(((c) obj).f1942a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1942a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z10) {
        this.f1942a.onTouchExplorationStateChanged(z10);
    }
}
