package p3;

/* loaded from: classes.dex */
public enum d {
    SCALE_TO_FILL("scaleToFill"),
    TILE("tile");


    /* renamed from: a, reason: collision with root package name */
    private final String f32562a;

    d(String str) {
        this.f32562a = str;
    }

    public static d b(String str) {
        for (d dVar : values()) {
            if (dVar.f32562a.equalsIgnoreCase(str)) {
                return dVar;
            }
        }
        return SCALE_TO_FILL;
    }
}
