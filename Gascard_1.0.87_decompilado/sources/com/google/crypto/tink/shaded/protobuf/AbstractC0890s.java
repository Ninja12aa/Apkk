package com.google.crypto.tink.shaded.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0890s {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7063a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f7064b;

    static {
        int[] iArr = new int[H.values().length];
        f7064b = iArr;
        try {
            iArr[H.BYTE_STRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7064b[H.MESSAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7064b[H.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[EnumC0891t.values().length];
        f7063a = iArr2;
        try {
            iArr2[EnumC0891t.MAP.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7063a[EnumC0891t.VECTOR.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f7063a[EnumC0891t.SCALAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
