package e5;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import com.genexus.android.core.activities.GenexusActivity;
import e3.h0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static final ArrayList f27333a;

    static {
        ArrayList arrayList = new ArrayList();
        f27333a = arrayList;
        arrayList.add(new g5.b());
        arrayList.add(new i5.b());
        arrayList.add(new h5.a());
    }

    public static i a(GenexusActivity genexusActivity, h0 h0Var) {
        Iterator it = f27333a.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (kVar.b(genexusActivity, h0Var)) {
                return kVar.a(genexusActivity, h0Var);
            }
        }
        return new f5.b(genexusActivity);
    }

    public static j b(l lVar, Intent intent) {
        i s10;
        ComponentCallbacks2 e10 = lVar.a().e();
        return (!(e10 instanceof g) || (s10 = ((g) e10).s()) == null) ? j.NOT_HANDLED : s10.j(lVar, intent);
    }
}
