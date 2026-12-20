package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.io.IOUtils;

/* loaded from: classes.dex */
public class t {

    /* renamed from: b, reason: collision with root package name */
    public View f4784b;

    /* renamed from: a, reason: collision with root package name */
    public final Map f4783a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f4785c = new ArrayList();

    public t(View view) {
        this.f4784b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f4784b == tVar.f4784b && this.f4783a.equals(tVar.f4783a);
    }

    public int hashCode() {
        return (this.f4784b.hashCode() * 31) + this.f4783a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f4784b + IOUtils.LINE_SEPARATOR_UNIX) + "    values:";
        for (String str2 : this.f4783a.keySet()) {
            str = str + "    " + str2 + ": " + this.f4783a.get(str2) + IOUtils.LINE_SEPARATOR_UNIX;
        }
        return str;
    }
}
