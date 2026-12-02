package u1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1780o {
    private static final /* synthetic */ EnumC1780o[] $VALUES;
    public static final EnumC1780o EAGER_FLUSHING_EVENT;
    public static final EnumC1780o EVENT_THRESHOLD;
    public static final EnumC1780o EXPLICIT;
    public static final EnumC1780o PERSISTED_EVENTS;
    public static final EnumC1780o SESSION_CHANGE;
    public static final EnumC1780o TIMER;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, u1.o] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, u1.o] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, u1.o] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, u1.o] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, u1.o] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, u1.o] */
    static {
        ?? r02 = new Enum("EXPLICIT", 0);
        EXPLICIT = r02;
        ?? r12 = new Enum("TIMER", 1);
        TIMER = r12;
        ?? r22 = new Enum("SESSION_CHANGE", 2);
        SESSION_CHANGE = r22;
        ?? r32 = new Enum("PERSISTED_EVENTS", 3);
        PERSISTED_EVENTS = r32;
        ?? r42 = new Enum("EVENT_THRESHOLD", 4);
        EVENT_THRESHOLD = r42;
        ?? r52 = new Enum("EAGER_FLUSHING_EVENT", 5);
        EAGER_FLUSHING_EVENT = r52;
        $VALUES = new EnumC1780o[]{r02, r12, r22, r32, r42, r52};
    }

    public static EnumC1780o valueOf(String str) {
        return (EnumC1780o) Enum.valueOf(EnumC1780o.class, str);
    }

    public static EnumC1780o[] values() {
        return (EnumC1780o[]) $VALUES.clone();
    }
}
