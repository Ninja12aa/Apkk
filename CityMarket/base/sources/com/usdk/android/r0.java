package com.usdk.android;

import android.graphics.ColorSpace;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f26303a = new ArrayList(Arrays.asList(TransactionStatus.AUTHENTICATED, TransactionStatus.NOT_AUTHENTICATED));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f26304b = new ArrayList(Arrays.asList(MessageType.C_RES, MessageType.ERROR));

    /* JADX WARN: Multi-variable type inference failed */
    public static Enum a(Class cls, String str) {
        for (ColorSpace.Named named : (Enum[]) cls.getEnumConstants()) {
            if (((e0) named).getValue().equals(str)) {
                return named;
            }
        }
        return null;
    }
}
