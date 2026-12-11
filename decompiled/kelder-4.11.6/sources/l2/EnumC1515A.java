package l2;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: l2.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1515A {

    /* renamed from: S, reason: collision with root package name */
    public static final EnumC1515A f10603S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ EnumC1515A[] f10604T;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1515A EF0;

    static {
        EnumC1515A enumC1515A = new EnumC1515A("NOT_SET", 0);
        EnumC1515A enumC1515A2 = new EnumC1515A("EVENT_OVERRIDE", 1);
        f10603S = enumC1515A2;
        f10604T = new EnumC1515A[]{enumC1515A, enumC1515A2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, enumC1515A);
        sparseArray.put(5, enumC1515A2);
    }

    public static EnumC1515A valueOf(String str) {
        return (EnumC1515A) Enum.valueOf(EnumC1515A.class, str);
    }

    public static EnumC1515A[] values() {
        return (EnumC1515A[]) f10604T.clone();
    }
}
