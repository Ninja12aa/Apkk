package com.google.android.gms.internal.measurement;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Ad extends Xd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f17281a;

    private Ad(OutputStream outputStream, List list) {
        super(outputStream);
        this.f17281a = list;
    }

    public static Ad a(ArrayList arrayList, OutputStream outputStream) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1666ge interfaceC1666geZzb = ((InterfaceC1683he) it.next()).zzb();
            if (interfaceC1666geZzb != null) {
                arrayList2.add(interfaceC1666geZzb);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return new Ad(outputStream, arrayList2);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Iterator it = this.f17281a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1666ge) it.next()).getClass();
            } catch (Throwable unused) {
            }
        }
        super.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i10) throws IOException {
        ((FilterOutputStream) this).out.write(i10);
        Iterator it = this.f17281a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1666ge) it.next()).zza();
        }
    }

    @Override // com.google.android.gms.internal.measurement.Xd, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        ((FilterOutputStream) this).out.write(bArr);
        for (InterfaceC1666ge interfaceC1666ge : this.f17281a) {
            int length = bArr.length;
            interfaceC1666ge.zza();
        }
    }

    @Override // com.google.android.gms.internal.measurement.Xd, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        ((FilterOutputStream) this).out.write(bArr, i10, i11);
        Iterator it = this.f17281a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1666ge) it.next()).zza();
        }
    }
}
