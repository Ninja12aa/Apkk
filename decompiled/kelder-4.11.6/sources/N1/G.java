package N1;

import java.util.EnumSet;

/* loaded from: classes.dex */
public enum G {
    /* JADX INFO: Fake field, exist only in values array */
    None(0),
    Enabled(1),
    RequireConfirm(2);


    /* renamed from: T, reason: collision with root package name */
    public static final EnumSet f2584T;

    /* renamed from: S, reason: collision with root package name */
    public final long f2588S;

    static {
        EnumSet allOf = EnumSet.allOf(G.class);
        kotlin.jvm.internal.l.e(allOf, "allOf(SmartLoginOption::class.java)");
        f2584T = allOf;
    }

    G(long j) {
        this.f2588S = j;
    }
}
