package l2;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class K {

    /* renamed from: S, reason: collision with root package name */
    public static final K f10609S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ K[] f10610T;

    static {
        K k6 = new K("DEFAULT", 0);
        f10609S = k6;
        K k7 = new K("UNMETERED_ONLY", 1);
        K k8 = new K("UNMETERED_OR_DAILY", 2);
        K k9 = new K("FAST_IF_RADIO_AWAKE", 3);
        K k10 = new K("NEVER", 4);
        K k11 = new K("UNRECOGNIZED", 5);
        f10610T = new K[]{k6, k7, k8, k9, k10, k11};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, k6);
        sparseArray.put(1, k7);
        sparseArray.put(2, k8);
        sparseArray.put(3, k9);
        sparseArray.put(4, k10);
        sparseArray.put(-1, k11);
    }

    public static K valueOf(String str) {
        return (K) Enum.valueOf(K.class, str);
    }

    public static K[] values() {
        return (K[]) f10610T.clone();
    }
}
