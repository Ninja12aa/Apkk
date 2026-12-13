package S1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: b, reason: collision with root package name */
    public final View f6268b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6267a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6269c = new ArrayList();

    public s(View view) {
        this.f6268b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f6268b == sVar.f6268b && this.f6267a.equals(sVar.f6267a);
    }

    public final int hashCode() {
        return this.f6267a.hashCode() + (this.f6268b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder c3 = B.j.c("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        c3.append(this.f6268b);
        c3.append("\n");
        String c9 = AbstractC1330t.c(c3.toString(), "    values:");
        HashMap hashMap = this.f6267a;
        for (String str : hashMap.keySet()) {
            c9 = c9 + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return c9;
    }
}
