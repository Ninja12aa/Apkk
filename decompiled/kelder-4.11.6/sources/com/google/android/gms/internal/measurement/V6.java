package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class V6 extends AbstractC0870j7 {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ int f7162T = 0;

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f7163S;

    public V6(OutputStream outputStream, ArrayList arrayList) {
        super(outputStream);
        this.f7163S = arrayList;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.f7163S.iterator();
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

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i5) {
        ((FilterOutputStream) this).out.write(i5);
        Iterator it = this.f7163S.iterator();
        if (it.hasNext()) {
            throw AbstractC0020i.h(it);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0870j7, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        ((FilterOutputStream) this).out.write(bArr);
        Iterator it = this.f7163S.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                int length = bArr.length;
                throw null;
            }
            throw new ClassCastException();
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0870j7, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) {
        ((FilterOutputStream) this).out.write(bArr, i5, i6);
        Iterator it = this.f7163S.iterator();
        if (it.hasNext()) {
            throw AbstractC0020i.h(it);
        }
    }
}
