package O2;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.x8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0392x8 implements InterfaceC0382w8 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3131a;

    public C0392x8(Context context, C0372v8 c0372v8) {
        ArrayList arrayList = new ArrayList();
        this.f3131a = arrayList;
        c0372v8.getClass();
        arrayList.add(new E8(context, c0372v8));
    }

    @Override // O2.InterfaceC0382w8
    public final void a(M4.j jVar) {
        Iterator it = this.f3131a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0382w8) it.next()).a(jVar);
        }
    }
}
