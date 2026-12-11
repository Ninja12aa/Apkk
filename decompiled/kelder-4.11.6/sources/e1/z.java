package e1;

import B.AbstractC0020i;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: b, reason: collision with root package name */
    public final View f8616b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f8615a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f8617c = new ArrayList();

    public z(View view) {
        this.f8616b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f8616b == zVar.f8616b && this.f8615a.equals(zVar.f8615a);
    }

    public final int hashCode() {
        return this.f8615a.hashCode() + (this.f8616b.hashCode() * 31);
    }

    public final String toString() {
        String i5 = AbstractC0020i.i(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f8616b + "\n", "    values:");
        HashMap hashMap = this.f8615a;
        for (String str : hashMap.keySet()) {
            i5 = i5 + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return i5;
    }
}
