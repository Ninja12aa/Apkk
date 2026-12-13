package s2;

import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: s2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1235c {

    /* renamed from: d, reason: collision with root package name */
    public static final CopyOnWriteArraySet f15979d = new CopyOnWriteArraySet();

    /* renamed from: a, reason: collision with root package name */
    public final String f15980a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15981b;

    /* renamed from: c, reason: collision with root package name */
    public final List f15982c;

    public C1235c(String str, List list, String str2) {
        this.f15980a = str;
        this.f15981b = str2;
        this.f15982c = list;
    }

    public static final /* synthetic */ CopyOnWriteArraySet a() {
        if (O2.a.b(C1235c.class)) {
            return null;
        }
        try {
            return f15979d;
        } catch (Throwable th) {
            O2.a.a(th, C1235c.class);
            return null;
        }
    }

    public final String b() {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            return this.f15980a;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }
}
