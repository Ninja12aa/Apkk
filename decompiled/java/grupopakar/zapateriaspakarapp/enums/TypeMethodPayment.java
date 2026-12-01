package com.grupopakar.zapateriaspakarapp.enums;

import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeMethodPayment.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/TypeMethodPayment;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MERCADO_PAGO", "SANTANDER", "APLAZO", "PAYPAL", "KUESKI", "CONTRA_ENTREGA", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TypeMethodPayment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TypeMethodPayment[] $VALUES;
    private final String value;
    public static final TypeMethodPayment MERCADO_PAGO = new TypeMethodPayment("MERCADO_PAGO", 0, "Mercado");
    public static final TypeMethodPayment SANTANDER = new TypeMethodPayment("SANTANDER", 1, Strings.accion_santander);
    public static final TypeMethodPayment APLAZO = new TypeMethodPayment("APLAZO", 2, "Aplazo");
    public static final TypeMethodPayment PAYPAL = new TypeMethodPayment("PAYPAL", 3, "PayPal");
    public static final TypeMethodPayment KUESKI = new TypeMethodPayment("KUESKI", 4, "KueskiPay");
    public static final TypeMethodPayment CONTRA_ENTREGA = new TypeMethodPayment("CONTRA_ENTREGA", 5, "Contra");

    private static final /* synthetic */ TypeMethodPayment[] $values() {
        return new TypeMethodPayment[]{MERCADO_PAGO, SANTANDER, APLAZO, PAYPAL, KUESKI, CONTRA_ENTREGA};
    }

    public static EnumEntries<TypeMethodPayment> getEntries() {
        return $ENTRIES;
    }

    public static TypeMethodPayment valueOf(String str) {
        return (TypeMethodPayment) Enum.valueOf(TypeMethodPayment.class, str);
    }

    public static TypeMethodPayment[] values() {
        return (TypeMethodPayment[]) $VALUES.clone();
    }

    private TypeMethodPayment(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        TypeMethodPayment[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
