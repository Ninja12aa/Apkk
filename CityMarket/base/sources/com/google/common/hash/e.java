package com.google.common.hash;

import java.io.Serializable;
import java.util.zip.Checksum;

/* JADX INFO: compiled from: ChecksumHashFunction.java */
/* JADX INFO: loaded from: classes.dex */
public final class e extends com.google.common.hash.b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<? extends Checksum> f20907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20909c;

    /* JADX INFO: compiled from: ChecksumHashFunction.java */
    public final class b extends com.google.common.hash.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Checksum f20910b;

        private b(Checksum checksum) {
            checksum.getClass();
            this.f20910b = checksum;
        }

        @Override // com.google.common.hash.c
        public final g d() {
            long value = this.f20910b.getValue();
            if (e.this.f20908b == 32) {
                char[] cArr = g.f20912a;
                return new g.b((int) value);
            }
            char[] cArr2 = g.f20912a;
            return new g.c(value);
        }

        @Override // com.google.common.hash.a
        public final void k(byte b10) {
            this.f20910b.update(b10);
        }

        @Override // com.google.common.hash.a
        public final void m(int i10, byte[] bArr) {
            this.f20910b.update(bArr, 0, i10);
        }
    }

    public e(i<? extends Checksum> iVar, int i10, String str) {
        iVar.getClass();
        this.f20907a = iVar;
        com.google.common.base.o.b(i10, "bits (%s) must be either 32 or 64", i10 == 32 || i10 == 64);
        this.f20908b = i10;
        str.getClass();
        this.f20909c = str;
    }

    @Override // com.google.common.hash.h
    public final c a() {
        return new b(this.f20907a.get());
    }

    public final String toString() {
        return this.f20909c;
    }
}
