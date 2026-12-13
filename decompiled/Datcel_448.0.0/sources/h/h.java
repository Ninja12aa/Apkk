package h;

import f.k;
import i.C0794g;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class h extends c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12317a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f12318b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12319c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t2.c f12320d;

    public /* synthetic */ h(k kVar, String str, t2.c cVar, int i9) {
        this.f12317a = i9;
        this.f12318b = kVar;
        this.f12319c = str;
        this.f12320d = cVar;
    }

    @Override // h.c
    public final void a(Object obj) {
        switch (this.f12317a) {
            case 0:
                k kVar = this.f12318b;
                LinkedHashMap linkedHashMap = kVar.f11860b;
                String str = this.f12319c;
                Object obj2 = linkedHashMap.get(str);
                C0794g c0794g = (C0794g) this.f12320d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + c0794g + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue = ((Number) obj2).intValue();
                ArrayList arrayList = kVar.f11862d;
                arrayList.add(str);
                try {
                    kVar.b(intValue, c0794g, obj);
                    return;
                } catch (Exception e9) {
                    arrayList.remove(str);
                    throw e9;
                }
            default:
                k kVar2 = this.f12318b;
                LinkedHashMap linkedHashMap2 = kVar2.f11860b;
                String str2 = this.f12319c;
                Object obj3 = linkedHashMap2.get(str2);
                t2.c cVar = this.f12320d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + cVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue2 = ((Number) obj3).intValue();
                ArrayList arrayList2 = kVar2.f11862d;
                arrayList2.add(str2);
                try {
                    kVar2.b(intValue2, cVar, obj);
                    return;
                } catch (Exception e10) {
                    arrayList2.remove(str2);
                    throw e10;
                }
        }
    }

    public void b() {
        this.f12318b.e(this.f12319c);
    }
}
