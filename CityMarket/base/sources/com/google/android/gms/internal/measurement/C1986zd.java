package com.google.android.gms.internal.measurement;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.zd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1986zd extends Wd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f18554a;

    private C1986zd(InputStream inputStream, List list) {
        super(inputStream);
        this.f18554a = list;
    }

    public static C1986zd a(ArrayList arrayList, InputStream inputStream) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1649fe interfaceC1649feZza = ((InterfaceC1683he) it.next()).zza();
            if (interfaceC1649feZza != null) {
                arrayList2.add(interfaceC1649feZza);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return new C1986zd(inputStream, arrayList2);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Iterator it = this.f18554a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1649fe) it.next()).getClass();
            } catch (Throwable unused) {
            }
        }
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i10 = ((FilterInputStream) this).in.read();
        if (i10 != -1) {
            Iterator it = this.f18554a.iterator();
            while (it.hasNext()) {
                ((InterfaceC1649fe) it.next()).zza();
            }
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.measurement.Wd, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i10 = ((FilterInputStream) this).in.read(bArr);
        if (i10 != -1) {
            Iterator it = this.f18554a.iterator();
            while (it.hasNext()) {
                ((InterfaceC1649fe) it.next()).zza();
            }
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = ((FilterInputStream) this).in.read(bArr, i10, i11);
        if (i12 != -1) {
            Iterator it = this.f18554a.iterator();
            while (it.hasNext()) {
                ((InterfaceC1649fe) it.next()).zza();
            }
        }
        return i12;
    }
}
