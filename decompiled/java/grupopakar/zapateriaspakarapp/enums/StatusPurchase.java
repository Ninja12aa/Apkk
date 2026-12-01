package com.grupopakar.zapateriaspakarapp.enums;

import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StatusPurchase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/StatusPurchase;", "", "expected", "", "value", "color", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;J)V", "getExpected", "()Ljava/lang/String;", "getValue", "getColor-0d7_KjU", "()J", "J", "APPROVED", "PENDING", "PENDIENTE", "REJECTED", "NUEVO", "INDEFINIDO", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StatusPurchase {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StatusPurchase[] $VALUES;
    private final long color;
    private final String expected;
    private final String value;
    public static final StatusPurchase APPROVED = new StatusPurchase("APPROVED", 0, "approved", "Pago aprobado", ColorsApp.INSTANCE.m8381getGreen0d7_KjU());
    public static final StatusPurchase PENDING = new StatusPurchase("PENDING", 1, "pending", "Pago pendiente", ColorsApp.INSTANCE.m8383getOrange0d7_KjU());
    public static final StatusPurchase PENDIENTE = new StatusPurchase("PENDIENTE", 2, "pendiente", "Pago pendiente", ColorsApp.INSTANCE.m8383getOrange0d7_KjU());
    public static final StatusPurchase REJECTED = new StatusPurchase("REJECTED", 3, "rejected", "Pago rechazado", ColorsApp.INSTANCE.m8384getRed0d7_KjU());
    public static final StatusPurchase NUEVO = new StatusPurchase("NUEVO", 4, "NUEVO", "Nuevo", ColorsApp.INSTANCE.m8383getOrange0d7_KjU());
    public static final StatusPurchase INDEFINIDO = new StatusPurchase("INDEFINIDO", 5, "Indefinido", "Pago contra entrega", ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU());

    private static final /* synthetic */ StatusPurchase[] $values() {
        return new StatusPurchase[]{APPROVED, PENDING, PENDIENTE, REJECTED, NUEVO, INDEFINIDO};
    }

    public static EnumEntries<StatusPurchase> getEntries() {
        return $ENTRIES;
    }

    public static StatusPurchase valueOf(String str) {
        return (StatusPurchase) Enum.valueOf(StatusPurchase.class, str);
    }

    public static StatusPurchase[] values() {
        return (StatusPurchase[]) $VALUES.clone();
    }

    private StatusPurchase(String str, int i, String str2, String str3, long j) {
        this.expected = str2;
        this.value = str3;
        this.color = j;
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    public final String getExpected() {
        return this.expected;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        StatusPurchase[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
