package kotlin.text;

import kotlin.UnsignedKt;

/* compiled from: UStrings.kt */
/* loaded from: classes2.dex */
public abstract class UStringsKt {
    /* renamed from: toString-V7xB4Y4, reason: not valid java name */
    public static final String m455toStringV7xB4Y4(int i, int i2) {
        return UnsignedKt.ulongToString(i & 4294967295L, CharsKt__CharJVMKt.checkRadix(i2));
    }
}
