package O;

import androidx.camera.core.InterfaceC1431s;
import androidx.camera.core.InterfaceC1433u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: LensFacingCameraFilter.java */
/* JADX INFO: loaded from: classes.dex */
public class V implements InterfaceC1431s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5310b;

    public V(int i10) {
        this.f5310b = i10;
    }

    @Override // androidx.camera.core.InterfaceC1431s
    public final ArrayList a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1433u interfaceC1433u = (InterfaceC1433u) it.next();
            D0.f.a("The camera info doesn't contain internal implementation.", interfaceC1433u instanceof InterfaceC0969u);
            if (interfaceC1433u.s() == this.f5310b) {
                arrayList.add(interfaceC1433u);
            }
        }
        return arrayList;
    }
}
