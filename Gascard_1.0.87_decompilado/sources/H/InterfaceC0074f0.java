package H;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0074f0 extends InterfaceC0113z0 {

    /* renamed from: g, reason: collision with root package name */
    public static final C0075g f1310g;

    /* renamed from: h, reason: collision with root package name */
    public static final C0075g f1311h;

    /* renamed from: i, reason: collision with root package name */
    public static final C0075g f1312i;

    static {
        Class cls = Integer.TYPE;
        f1310g = new C0075g("camerax.core.imageInput.inputFormat", cls, null);
        f1311h = new C0075g("camerax.core.imageInput.secondaryInputFormat", cls, null);
        f1312i = new C0075g("camerax.core.imageInput.inputDynamicRange", B.E.class, null);
    }

    default int A() {
        return ((Integer) b(f1310g)).intValue();
    }
}
