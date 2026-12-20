package com.usdk.android;

import javax.crypto.spec.SecretKeySpec;
import p107gc.C2807s;
import p107gc.Z1;

/* JADX INFO: loaded from: classes3.dex */
public class H extends Z1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f26057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f26058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f26059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f26060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f26061h;

    public H(String str) {
        super(str);
    }

    @Override // p107gc.Z1
    public final SecretKeySpec b(SecretKeySpec secretKeySpec, int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        return a(secretKeySpec, this.f26056c, C2807s.h(this.f26057d, this.f26059f, this.f26058e, this.f26060g, this.f26061h));
    }
}
