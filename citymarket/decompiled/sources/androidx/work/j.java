package androidx.work;

import java.util.List;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5183a = l.f("InputMerger");

    public static j a(String str) {
        try {
            return (j) Class.forName(str).newInstance();
        } catch (Exception e10) {
            l.c().b(f5183a, "Trouble instantiating + " + str, e10);
            return null;
        }
    }

    public abstract e b(List list);
}
