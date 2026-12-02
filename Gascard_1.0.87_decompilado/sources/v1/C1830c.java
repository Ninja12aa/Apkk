package v1;

import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1830c {

    /* renamed from: d, reason: collision with root package name */
    public static final CopyOnWriteArraySet f13695d = new CopyOnWriteArraySet();

    /* renamed from: a, reason: collision with root package name */
    public final String f13696a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13697b;

    /* renamed from: c, reason: collision with root package name */
    public final List f13698c;

    public C1830c(String str, List list, String str2) {
        this.f13696a = str;
        this.f13697b = str2;
        this.f13698c = list;
    }

    public static final /* synthetic */ CopyOnWriteArraySet a() {
        if (R1.a.b(C1830c.class)) {
            return null;
        }
        try {
            return f13695d;
        } catch (Throwable th) {
            R1.a.a(th, C1830c.class);
            return null;
        }
    }

    public final String b() {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            return this.f13696a;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }
}
