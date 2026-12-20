package p040c8;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p261q7.e;

/* JADX INFO: compiled from: ComponentMonitor.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements e {
    @Override // p261q7.e
    public final List<p261q7.a<?>> a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (p261q7.a<?> aVarD : componentRegistrar.getComponents()) {
            String str = aVarD.f35205a;
            if (str != null) {
                aVarD = aVarD.d(new Cc.a(4, str, aVarD));
            }
            arrayList.add(aVarD);
        }
        return arrayList;
    }
}
