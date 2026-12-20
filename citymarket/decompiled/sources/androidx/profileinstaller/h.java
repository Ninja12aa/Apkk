package androidx.profileinstaller;

import java.util.Arrays;

/* loaded from: classes.dex */
abstract class h {

    /* renamed from: a, reason: collision with root package name */
    static final byte[] f4079a = {48, 49, 53, 0};

    /* renamed from: b, reason: collision with root package name */
    static final byte[] f4080b = {48, 49, 48, 0};

    /* renamed from: c, reason: collision with root package name */
    static final byte[] f4081c = {48, 48, 57, 0};

    /* renamed from: d, reason: collision with root package name */
    static final byte[] f4082d = {48, 48, 53, 0};

    /* renamed from: e, reason: collision with root package name */
    static final byte[] f4083e = {48, 48, 49, 0};

    /* renamed from: f, reason: collision with root package name */
    static final byte[] f4084f = {48, 48, 49, 0};

    /* renamed from: g, reason: collision with root package name */
    static final byte[] f4085g = {48, 48, 50, 0};

    static String a(byte[] bArr) {
        return (Arrays.equals(bArr, f4083e) || Arrays.equals(bArr, f4082d)) ? ":" : "!";
    }
}
