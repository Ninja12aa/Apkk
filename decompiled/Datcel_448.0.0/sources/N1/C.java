package N1;

import android.database.Observable;

/* loaded from: classes.dex */
public final class C extends Observable {
    public final boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }
}
