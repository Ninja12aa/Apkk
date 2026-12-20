package p382y1;

import B.l;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.camera.camera2.pipe.internal.j;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: TransitionValues.java */
/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f37783b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f37782a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<n> f37784c = new ArrayList<>();

    @Deprecated
    public u() {
    }

    public u(@NonNull View view) {
        this.f37783b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f37783b == uVar.f37783b && this.f37782a.equals(uVar.f37782a);
    }

    public final int hashCode() {
        return this.f37782a.hashCode() + (this.f37783b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbL = l.l("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbL.append(this.f37783b);
        sbL.append("\n");
        String strL = j.l(sbL.toString(), "    values:");
        HashMap map = this.f37782a;
        for (String str : map.keySet()) {
            strL = strL + "    " + str + ": " + map.get(str) + "\n";
        }
        return strL;
    }
}
