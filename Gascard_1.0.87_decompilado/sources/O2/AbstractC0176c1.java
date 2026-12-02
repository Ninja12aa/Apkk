package O2;

import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.c1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0176c1 implements N4.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f2771H = 1;

    @Override // N4.d
    public void a(Object obj) {
        f().a(obj);
    }

    public abstract Object b(String str);

    @Override // N4.d
    public void c(String str, Object obj) {
        f().c(str, obj);
    }

    public abstract String d();

    public boolean e() {
        return Boolean.TRUE.equals(b("noResult"));
    }

    public abstract N4.d f();

    public abstract boolean g();

    public String toString() {
        switch (this.f2771H) {
            case 1:
                return d() + " " + ((String) b("sql")) + " " + ((List) b("arguments"));
            default:
                return super.toString();
        }
    }
}
