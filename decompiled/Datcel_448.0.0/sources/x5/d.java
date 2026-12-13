package x5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f17626a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ d[] f17627b;

    static {
        d dVar = new d("DEFAULT", 0);
        f17626a = dVar;
        f17627b = new d[]{dVar, new d("SIGNED", 1), new d("FIXED", 2)};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f17627b.clone();
    }
}
