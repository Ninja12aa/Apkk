package p110h;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p126i.a;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"Lh/h;", "Lh/c;", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h extends c<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f28587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f28588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a<Object, Object> f28589c;

    public h(e eVar, String str, a<Object, Object> aVar) {
        this.f28587a = eVar;
        this.f28588b = str;
        this.f28589c = aVar;
    }

    public final void a(Object obj) {
        e eVar = this.f28587a;
        LinkedHashMap linkedHashMap = eVar.f28576b;
        String str = this.f28588b;
        Object obj2 = linkedHashMap.get(str);
        a<Object, Object> aVar = this.f28589c;
        if (obj2 == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int iIntValue = ((Number) obj2).intValue();
        ArrayList arrayList = eVar.f28578d;
        arrayList.add(str);
        try {
            eVar.b(iIntValue, aVar, obj);
        } catch (Exception e10) {
            arrayList.remove(str);
            throw e10;
        }
    }

    public final void b() {
        this.f28587a.f(this.f28588b);
    }
}
