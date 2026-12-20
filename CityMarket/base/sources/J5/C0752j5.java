package J5;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: J5.j5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0752j5 implements InterfaceC0731g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3574a;

    public C0752j5(Context context, AbstractC0745i5 abstractC0745i5) {
        ArrayList arrayList = new ArrayList();
        this.f3574a = arrayList;
        if (abstractC0745i5.c()) {
            arrayList.add(new t5(context, abstractC0745i5));
        }
    }

    @Override // J5.InterfaceC0731g5
    public final void a(InterfaceC0724f5 interfaceC0724f5) {
        Iterator it = this.f3574a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0731g5) it.next()).a(interfaceC0724f5);
        }
    }
}
