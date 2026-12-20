package com.usdk_nimbusds.jose;

import java.io.Serializable;
import net.jcip.annotations.Immutable;
import p107gc.C2760k;
import p107gc.b5;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class Payload implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f26365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b5 f26366c;

    public enum Origin {
        JSON,
        STRING,
        BYTE_ARRAY,
        BASE64URL,
        JWS_OBJECT,
        SIGNED_JWT
    }

    public Payload(b5 b5Var) {
        if (b5Var == null) {
            throw new IllegalArgumentException("The Base64URL-encoded object must not be null");
        }
        this.f26364a = null;
        this.f26365b = null;
        this.f26366c = b5Var;
        Origin origin = Origin.JSON;
    }

    public Payload(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The string must not be null");
        }
        this.f26364a = str;
        this.f26365b = null;
        this.f26366c = null;
        Origin origin = Origin.JSON;
    }

    public Payload(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("The byte array must not be null");
        }
        this.f26364a = null;
        this.f26365b = bArr;
        this.f26366c = null;
        Origin origin = Origin.JSON;
    }

    public final byte[] a() {
        byte[] bArr = this.f26365b;
        if (bArr != null) {
            return bArr;
        }
        b5 b5Var = this.f26366c;
        if (b5Var != null) {
            return b5Var.a();
        }
        String string = toString();
        if (string != null) {
            return string.getBytes(C2760k.f28305a);
        }
        return null;
    }

    public final String toString() {
        String str = this.f26364a;
        if (str != null) {
            return str;
        }
        byte[] bArr = this.f26365b;
        if (bArr != null) {
            return new String(bArr, C2760k.f28305a);
        }
        b5 b5Var = this.f26366c;
        if (b5Var != null) {
            return new String(b5Var.a(), C2760k.f28305a);
        }
        return null;
    }
}
