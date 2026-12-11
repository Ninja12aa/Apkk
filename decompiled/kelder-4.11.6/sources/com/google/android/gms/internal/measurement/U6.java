package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class U6 extends AbstractC0860i7 {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ int f7143T = 0;

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f7144S;

    public U6(InputStream inputStream, ArrayList arrayList) {
        super(inputStream);
        this.f7144S = arrayList;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.f7144S.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            try {
                throw null;
            } catch (Throwable unused) {
            }
        }
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read = ((FilterInputStream) this).in.read();
        if (read != -1) {
            Iterator it = this.f7144S.iterator();
            if (it.hasNext()) {
                throw AbstractC0020i.h(it);
            }
        }
        return read;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0860i7, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        int read = ((FilterInputStream) this).in.read(bArr);
        if (read != -1) {
            Iterator it = this.f7144S.iterator();
            if (it.hasNext()) {
                throw AbstractC0020i.h(it);
            }
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        int read = ((FilterInputStream) this).in.read(bArr, i5, i6);
        if (read != -1) {
            Iterator it = this.f7144S.iterator();
            if (it.hasNext()) {
                throw AbstractC0020i.h(it);
            }
        }
        return read;
    }
}
