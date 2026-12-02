package o5;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1509F {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ EnumC1509F[] $VALUES;
    public static final C1508E Companion;
    public static final EnumC1509F JSON_ENCODED;
    public static final EnumC1509F PLATFORM_ENCODED;
    public static final EnumC1509F UNEXPECTED_STRING;
    private final int raw;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, o5.E] */
    static {
        EnumC1509F enumC1509F = new EnumC1509F("PLATFORM_ENCODED", 0, 0);
        PLATFORM_ENCODED = enumC1509F;
        EnumC1509F enumC1509F2 = new EnumC1509F("JSON_ENCODED", 1, 1);
        JSON_ENCODED = enumC1509F2;
        EnumC1509F enumC1509F3 = new EnumC1509F("UNEXPECTED_STRING", 2, 2);
        UNEXPECTED_STRING = enumC1509F3;
        EnumC1509F[] enumC1509FArr = {enumC1509F, enumC1509F2, enumC1509F3};
        $VALUES = enumC1509FArr;
        $ENTRIES = AbstractC0522q.a(enumC1509FArr);
        Companion = new Object();
    }

    public EnumC1509F(String str, int i6, int i7) {
        this.raw = i7;
    }

    public static EnumC1509F valueOf(String str) {
        return (EnumC1509F) Enum.valueOf(EnumC1509F.class, str);
    }

    public static EnumC1509F[] values() {
        return (EnumC1509F[]) $VALUES.clone();
    }

    public final int a() {
        return this.raw;
    }
}
