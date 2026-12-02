package com.easytrip.user.ui.fragments.home.paymentMethods;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ValuesRecharge.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/ValuesRecharge;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "VALUE_200", "VALUE_400", "VALUE_600", "VALUE_800", "VALUE_1000", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ValuesRecharge {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ValuesRecharge[] $VALUES;
    private final String value;
    public static final ValuesRecharge VALUE_200 = new ValuesRecharge("VALUE_200", 0, "200");
    public static final ValuesRecharge VALUE_400 = new ValuesRecharge("VALUE_400", 1, "400");
    public static final ValuesRecharge VALUE_600 = new ValuesRecharge("VALUE_600", 2, "600");
    public static final ValuesRecharge VALUE_800 = new ValuesRecharge("VALUE_800", 3, "800");
    public static final ValuesRecharge VALUE_1000 = new ValuesRecharge("VALUE_1000", 4, "1000");

    private static final /* synthetic */ ValuesRecharge[] $values() {
        return new ValuesRecharge[]{VALUE_200, VALUE_400, VALUE_600, VALUE_800, VALUE_1000};
    }

    public static EnumEntries<ValuesRecharge> getEntries() {
        return $ENTRIES;
    }

    public static ValuesRecharge valueOf(String str) {
        return (ValuesRecharge) Enum.valueOf(ValuesRecharge.class, str);
    }

    public static ValuesRecharge[] values() {
        return (ValuesRecharge[]) $VALUES.clone();
    }

    private ValuesRecharge(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        ValuesRecharge[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
