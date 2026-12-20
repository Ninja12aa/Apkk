package p091fc;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BatchOperation.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends p091fc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f27389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f27390b = new a(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27391c;

    /* JADX INFO: compiled from: BatchOperation.java */
    public class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Serializable f27392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f27393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f27394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public HashMap f27395d;

        public a(c cVar) {
        }

        @Override // p091fc.f
        public final void c(Serializable serializable) {
            this.f27392a = serializable;
        }

        @Override // p091fc.f
        public final void f(String str, HashMap map) {
            this.f27393b = "sqlite_error";
            this.f27394c = str;
            this.f27395d = map;
        }
    }

    public c(Map<String, Object> map, boolean z10) {
        this.f27389a = map;
        this.f27391c = z10;
    }

    @Override // p091fc.e
    public final <T> T a(String str) {
        return (T) this.f27389a.get(str);
    }

    @Override // p091fc.b, p091fc.e
    public final boolean b() {
        return this.f27391c;
    }

    @Override // p091fc.e
    public final String d() {
        return (String) this.f27389a.get(Constants.METHOD);
    }

    @Override // p091fc.e
    public final boolean e() {
        return this.f27389a.containsKey("transactionId");
    }

    @Override // p091fc.a
    public final f g() {
        return this.f27390b;
    }

    public final void h(ArrayList arrayList) {
        if (this.f27391c) {
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        a aVar = this.f27390b;
        map2.put("code", aVar.f27393b);
        map2.put("message", aVar.f27394c);
        map2.put("data", aVar.f27395d);
        map.put("error", map2);
        arrayList.add(map);
    }

    public final void i(ArrayList arrayList) {
        if (this.f27391c) {
            return;
        }
        HashMap map = new HashMap();
        map.put("result", this.f27390b.f27392a);
        arrayList.add(map);
    }
}
