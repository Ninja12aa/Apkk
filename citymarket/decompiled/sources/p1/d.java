package p1;

import java.util.List;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final List f32543a;

    /* renamed from: b, reason: collision with root package name */
    private final char f32544b;

    /* renamed from: c, reason: collision with root package name */
    private final double f32545c;

    /* renamed from: d, reason: collision with root package name */
    private final double f32546d;

    /* renamed from: e, reason: collision with root package name */
    private final String f32547e;

    /* renamed from: f, reason: collision with root package name */
    private final String f32548f;

    public d(List list, char c10, double d10, double d11, String str, String str2) {
        this.f32543a = list;
        this.f32544b = c10;
        this.f32545c = d10;
        this.f32546d = d11;
        this.f32547e = str;
        this.f32548f = str2;
    }

    public static int c(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List a() {
        return this.f32543a;
    }

    public double b() {
        return this.f32546d;
    }

    public int hashCode() {
        return c(this.f32544b, this.f32548f, this.f32547e);
    }
}
