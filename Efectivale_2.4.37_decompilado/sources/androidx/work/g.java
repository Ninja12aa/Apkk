package androidx.work;

import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4984a = i.f("InputMerger");

    public static g a(String str) {
        try {
            return (g) Class.forName(str).newInstance();
        } catch (Exception e6) {
            i.c().b(f4984a, "Trouble instantiating + " + str, e6);
            return null;
        }
    }

    public abstract d b(List list);
}
