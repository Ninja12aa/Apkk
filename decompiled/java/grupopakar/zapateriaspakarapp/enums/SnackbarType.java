package com.grupopakar.zapateriaspakarapp.enums;

import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SnackbarType.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/SnackbarType;", "", "background", "Landroidx/compose/ui/graphics/Color;", "mensaje", "", "<init>", "(Ljava/lang/String;IJLjava/lang/String;)V", "getBackground-0d7_KjU", "()J", "J", "getMensaje", "()Ljava/lang/String;", "SUCCESS", "ERROR", "WARNING", "INFO", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SnackbarType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SnackbarType[] $VALUES;
    private final long background;
    private final String mensaje;
    public static final SnackbarType SUCCESS = new SnackbarType("SUCCESS", 0, ColorsApp.INSTANCE.m8381getGreen0d7_KjU(), "");
    public static final SnackbarType ERROR = new SnackbarType("ERROR", 1, ColorsApp.INSTANCE.m8384getRed0d7_KjU(), "");
    public static final SnackbarType WARNING = new SnackbarType("WARNING", 2, ColorsApp.INSTANCE.m8383getOrange0d7_KjU(), "");
    public static final SnackbarType INFO = new SnackbarType("INFO", 3, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), "");

    private static final /* synthetic */ SnackbarType[] $values() {
        return new SnackbarType[]{SUCCESS, ERROR, WARNING, INFO};
    }

    public static EnumEntries<SnackbarType> getEntries() {
        return $ENTRIES;
    }

    public static SnackbarType valueOf(String str) {
        return (SnackbarType) Enum.valueOf(SnackbarType.class, str);
    }

    public static SnackbarType[] values() {
        return (SnackbarType[]) $VALUES.clone();
    }

    private SnackbarType(String str, int i, long j, String str2) {
        this.background = j;
        this.mensaje = str2;
    }

    /* renamed from: getBackground-0d7_KjU, reason: not valid java name and from getter */
    public final long getBackground() {
        return this.background;
    }

    public final String getMensaje() {
        return this.mensaje;
    }

    static {
        SnackbarType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
