package x1;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class G {

    /* renamed from: S, reason: collision with root package name */
    public static final G f12433S;

    /* renamed from: T, reason: collision with root package name */
    public static final G f12434T;

    /* renamed from: U, reason: collision with root package name */
    public static final G f12435U;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ G[] f12436V;

    static {
        G g2 = new G("PHOTO", 0);
        f12433S = g2;
        G g6 = new G("VIDEO", 1);
        f12434T = g6;
        G g7 = new G("PREVIEW", 2);
        G g8 = new G("ANALYSIS_ONLY", 3);
        f12435U = g8;
        G[] gArr = {g2, g6, g7, g8};
        f12436V = gArr;
        E2.a(gArr);
    }

    public static G valueOf(String str) {
        return (G) Enum.valueOf(G.class, str);
    }

    public static G[] values() {
        return (G[]) f12436V.clone();
    }
}
