package H1;

import s5.C1677e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {
    private static final /* synthetic */ d[] $VALUES;
    public static final d MTML_APP_EVENT_PREDICTION;
    public static final d MTML_INTEGRITY_DETECT;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, H1.d] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, H1.d] */
    static {
        ?? r02 = new Enum("MTML_INTEGRITY_DETECT", 0);
        MTML_INTEGRITY_DETECT = r02;
        ?? r12 = new Enum("MTML_APP_EVENT_PREDICTION", 1);
        MTML_APP_EVENT_PREDICTION = r12;
        $VALUES = new d[]{r02, r12};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final String a() {
        int i6 = c.f1399a[ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                return "app_event_pred";
            }
            throw new C1677e();
        }
        return "integrity_detect";
    }

    public final String b() {
        int i6 = c.f1399a[ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                return "MTML_APP_EVENT_PRED";
            }
            throw new C1677e();
        }
        return "MTML_INTEGRITY_DETECT";
    }
}
