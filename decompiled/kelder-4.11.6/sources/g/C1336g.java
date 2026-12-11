package g;

import h.AbstractC1423b;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: g.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1336g extends AbstractC1332c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8922a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1337h f8923b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8924c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC1423b f8925d;

    public /* synthetic */ C1336g(AbstractC1337h abstractC1337h, String str, AbstractC1423b abstractC1423b, int i5) {
        this.f8922a = i5;
        this.f8923b = abstractC1337h;
        this.f8924c = str;
        this.f8925d = abstractC1423b;
    }

    @Override // g.AbstractC1332c
    public final void a(Object obj) {
        switch (this.f8922a) {
            case 0:
                AbstractC1337h abstractC1337h = this.f8923b;
                LinkedHashMap linkedHashMap = abstractC1337h.f8927b;
                String str = this.f8924c;
                Object obj2 = linkedHashMap.get(str);
                AbstractC1423b abstractC1423b = this.f8925d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC1423b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue = ((Number) obj2).intValue();
                ArrayList arrayList = abstractC1337h.f8929d;
                arrayList.add(str);
                try {
                    abstractC1337h.b(intValue, abstractC1423b, obj);
                    return;
                } catch (Exception e6) {
                    arrayList.remove(str);
                    throw e6;
                }
            default:
                AbstractC1337h abstractC1337h2 = this.f8923b;
                LinkedHashMap linkedHashMap2 = abstractC1337h2.f8927b;
                String str2 = this.f8924c;
                Object obj3 = linkedHashMap2.get(str2);
                AbstractC1423b abstractC1423b2 = this.f8925d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC1423b2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue2 = ((Number) obj3).intValue();
                ArrayList arrayList2 = abstractC1337h2.f8929d;
                arrayList2.add(str2);
                try {
                    abstractC1337h2.b(intValue2, abstractC1423b2, obj);
                    return;
                } catch (Exception e7) {
                    arrayList2.remove(str2);
                    throw e7;
                }
        }
    }

    public void b() {
        this.f8923b.f(this.f8924c);
    }
}
