package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class p {

    /* renamed from: b, reason: collision with root package name */
    public View f4650b;

    /* renamed from: a, reason: collision with root package name */
    public final Map f4649a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f4651c = new ArrayList();

    public p(View view) {
        this.f4650b = view;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f4650b == pVar.f4650b && this.f4649a.equals(pVar.f4649a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return (this.f4650b.hashCode() * 31) + this.f4649a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f4650b + "\n") + "    values:";
        for (String str2 : this.f4649a.keySet()) {
            str = str + "    " + str2 + ": " + this.f4649a.get(str2) + "\n";
        }
        return str;
    }
}
