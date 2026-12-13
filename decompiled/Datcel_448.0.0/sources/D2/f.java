package D2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f1398a;

    /* renamed from: b, reason: collision with root package name */
    public static final f f1399b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f[] f1400c;

    static {
        f fVar = new f("MOBILE_INSTALL_EVENT", 0);
        f1398a = fVar;
        f fVar2 = new f("CUSTOM_APP_EVENTS", 1);
        f1399b = fVar2;
        f1400c = new f[]{fVar, fVar2};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f1400c.clone();
    }
}
