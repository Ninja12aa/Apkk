package p1;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final String f32554a;

    /* renamed from: b, reason: collision with root package name */
    public final float f32555b;

    /* renamed from: c, reason: collision with root package name */
    public final float f32556c;

    public h(String str, float f10, float f11) {
        this.f32554a = str;
        this.f32556c = f11;
        this.f32555b = f10;
    }

    public boolean a(String str) {
        if (this.f32554a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f32554a.endsWith("\r")) {
            String str2 = this.f32554a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
