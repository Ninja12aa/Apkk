package S3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class w {
    private static final /* synthetic */ w[] $VALUES;
    public static final w DEFAULT;
    public static final w STRING;

    static {
        w wVar = new w() { // from class: S3.u
        };
        DEFAULT = wVar;
        w wVar2 = new w() { // from class: S3.v
        };
        STRING = wVar2;
        $VALUES = new w[]{wVar, wVar2};
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) $VALUES.clone();
    }
}
