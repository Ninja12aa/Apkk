package m2;

import android.app.Activity;
import androidx.fragment.app.w;
import java.io.Serializable;

/* loaded from: classes.dex */
public class c implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final String f30975a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30976b;

    /* renamed from: c, reason: collision with root package name */
    private final int f30977c;

    /* renamed from: d, reason: collision with root package name */
    private final int f30978d;

    /* renamed from: e, reason: collision with root package name */
    private final int f30979e;

    /* renamed from: f, reason: collision with root package name */
    private final int f30980f;

    public c(String str, int i10, int i11) {
        this(str, i10, i11, i10, i11);
    }

    public void a(Activity activity) {
        y3.b.b(activity, this.f30978d, this.f30976b);
    }

    public void b(w wVar) {
        wVar.r(this.f30978d, this.f30977c);
    }

    public void c(Activity activity) {
        y3.b.a(activity, this.f30980f, this.f30979e);
    }

    public String getName() {
        return this.f30975a;
    }

    public String toString() {
        return this.f30975a;
    }

    public c(String str, int i10, int i11, int i12, int i13) {
        this(str, i10, i10, i11, i12, i13);
    }

    public c(String str, int i10, int i11, int i12, int i13, int i14) {
        this.f30975a = str;
        this.f30976b = i10;
        this.f30977c = i11;
        this.f30978d = i12;
        this.f30979e = i13;
        this.f30980f = i14;
    }
}
