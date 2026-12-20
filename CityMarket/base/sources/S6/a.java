package S6;

/* JADX INFO: compiled from: CharEscapers.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f7856a = new c("-_.*", true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f7857b;

    static {
        new c("-_.!~*'()@:$&,;=", false);
        f7857b = new c("-_.!~*'()@:$&,;=+/?", false);
        new c("-_.!~*'():$&,;=", false);
        new c("-_.!~*'()@:$,;/?:", false);
    }

    private a() {
    }
}
