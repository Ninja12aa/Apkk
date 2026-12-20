package com.google.crypto.tink.shaded.protobuf;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes.dex */
public class C2415h extends AbstractC2416i.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21283a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC2416i f21285c;

    public C2415h(AbstractC2416i abstractC2416i) {
        this.f21285c = abstractC2416i;
        this.f21284b = abstractC2416i.size();
    }

    public final byte c() {
        int i10 = this.f21283a;
        if (i10 >= this.f21284b) {
            throw new NoSuchElementException();
        }
        this.f21283a = i10 + 1;
        return this.f21285c.f(i10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21283a < this.f21284b;
    }
}
