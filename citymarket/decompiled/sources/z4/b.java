package z4;

import android.content.Intent;
import com.google.common.net.HttpHeaders;
import java.io.Serializable;
import x4.i;
import y3.f1;

/* loaded from: classes.dex */
public class b implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final String f36716a;

    /* renamed from: b, reason: collision with root package name */
    private final int f36717b;

    /* renamed from: c, reason: collision with root package name */
    private final int f36718c;

    /* renamed from: d, reason: collision with root package name */
    private final String f36719d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f36720e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f36721f;

    b(String str, i iVar) {
        this.f36716a = str;
        this.f36717b = iVar.d();
        this.f36718c = iVar.e();
        this.f36719d = iVar.f();
        this.f36720e = iVar.j();
        this.f36721f = iVar.i();
    }

    public static b a(Intent intent) {
        return (b) f1.i(intent, "EntityServiceResponse", b.class);
    }

    public static String d(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? "Unknown" : HttpHeaders.SERVER : "Local" : "None";
    }

    public static void h(Intent intent, b bVar) {
        intent.putExtra("EntityServiceResponse", bVar);
    }

    public String b() {
        return this.f36716a;
    }

    public int c() {
        return this.f36717b;
    }

    public int e() {
        return this.f36718c;
    }

    public String f() {
        return this.f36719d;
    }

    public boolean g() {
        return this.f36721f;
    }
}
