package g;

import B0.T;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends AbstractC0999c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7589a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e.j f7590b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7591c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T f7592d;

    public /* synthetic */ g(e.j jVar, String str, T t6, int i6) {
        this.f7589a = i6;
        this.f7590b = jVar;
        this.f7591c = str;
        this.f7592d = t6;
    }

    @Override // g.AbstractC0999c
    public final void a(Object obj) {
        switch (this.f7589a) {
            case 0:
                e.j jVar = this.f7590b;
                ArrayList arrayList = jVar.f7207d;
                LinkedHashMap linkedHashMap = jVar.f7205b;
                String str = this.f7591c;
                Object obj2 = linkedHashMap.get(str);
                T t6 = this.f7592d;
                if (obj2 != null) {
                    int intValue = ((Number) obj2).intValue();
                    arrayList.add(str);
                    try {
                        jVar.b(intValue, t6, obj);
                        return;
                    } catch (Exception e5) {
                        arrayList.remove(str);
                        throw e5;
                    }
                }
                throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + t6 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
            default:
                e.j jVar2 = this.f7590b;
                ArrayList arrayList2 = jVar2.f7207d;
                LinkedHashMap linkedHashMap2 = jVar2.f7205b;
                String str2 = this.f7591c;
                Object obj3 = linkedHashMap2.get(str2);
                T t7 = this.f7592d;
                if (obj3 != null) {
                    int intValue2 = ((Number) obj3).intValue();
                    arrayList2.add(str2);
                    try {
                        jVar2.b(intValue2, t7, obj);
                        return;
                    } catch (Exception e6) {
                        arrayList2.remove(str2);
                        throw e6;
                    }
                }
                throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + t7 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
    }

    public void b() {
        this.f7590b.e(this.f7591c);
    }
}
