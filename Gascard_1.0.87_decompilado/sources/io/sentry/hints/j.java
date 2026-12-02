package io.sentry.hints;

import B.C0003b0;
import L2.w;
import O2.AbstractC0384x0;
import U3.o;
import android.location.Location;
import android.media.CamcorderProfile;
import android.os.Parcel;
import android.text.Editable;
import android.text.Selection;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.OutputStream;
import java.security.KeyFactory;
import java.security.Provider;
import java.util.TreeSet;
import l3.q;
import p4.C1546a;
import q.InterfaceC1555a;
import t1.InterfaceC1698d;
import t2.InterfaceC1718n;
import u.InterfaceC1745e;
import u2.p;
import v2.InterfaceC1848j;
import w0.t;
import y0.C1914b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j implements E4.c, InterfaceC1555a, p, U3.p, io.sentry.cache.tape.d, w3.c, r3.k, InterfaceC1698d, InterfaceC1745e, InterfaceC1848j {

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ j f9920L = new j(6);

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9921H;

    public /* synthetic */ j(int i6) {
        this.f9921H = i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0075, code lost:
    
        if (r11 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
    
        if (r10 != (-1)) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean h(C1914b c1914b, Editable editable, int i6, int i7, boolean z3) {
        int min;
        if (editable != null && i6 >= 0 && i7 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z3) {
                    int max = Math.max(i6, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z4 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z4) {
                                        selectionStart = 0;
                                    }
                                } else {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z4) {
                                        break;
                                    }
                                    if (Character.isSurrogate(charAt)) {
                                        if (Character.isHighSurrogate(charAt)) {
                                            break loop0;
                                        }
                                        z4 = true;
                                    } else {
                                        max--;
                                    }
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i7, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z6 = false;
                            while (true) {
                                if (max2 == 0) {
                                    min = selectionEnd;
                                    break loop2;
                                }
                                if (selectionEnd < min) {
                                    char charAt2 = editable.charAt(selectionEnd);
                                    if (z6) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt2)) {
                                        max2--;
                                        selectionEnd++;
                                    } else {
                                        if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        }
                                        selectionEnd++;
                                        z6 = true;
                                    }
                                }
                            }
                            max2--;
                            selectionEnd++;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i6, 0);
                    min = Math.min(selectionEnd + i7, editable.length());
                }
                t[] tVarArr = (t[]) editable.getSpans(selectionStart, min, t.class);
                if (tVarArr != null && tVarArr.length > 0) {
                    for (t tVar : tVarArr) {
                        int spanStart = editable.getSpanStart(tVar);
                        int spanEnd = editable.getSpanEnd(tVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    c1914b.beginBatchEdit();
                    editable.delete(max3, min2);
                    c1914b.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // t1.InterfaceC1698d
    public String a() {
        return "oauth/access_token";
    }

    @Override // u2.p
    public void accept(Object obj, Object obj2) {
        s2.d dVar;
        b3.j jVar = (b3.j) obj2;
        L2.h hVar = (L2.h) obj;
        T2.a aVar = new T2.a(Long.MAX_VALUE, 0, false, null);
        s2.d[] h6 = hVar.h();
        s2.d dVar2 = null;
        if (h6 != null) {
            int i6 = 0;
            while (true) {
                if (i6 < h6.length) {
                    dVar = h6[i6];
                    if ("location_updates_with_callback".equals(dVar.f12772H)) {
                        break;
                    } else {
                        i6++;
                    }
                } else {
                    dVar = null;
                    break;
                }
            }
            if (dVar != null && dVar.b() >= 1) {
                w wVar = (w) hVar.q();
                L2.j jVar2 = new L2.j(4, null, new L2.d(1, jVar), null, null);
                Parcel o6 = wVar.o();
                L2.b.b(o6, aVar);
                L2.b.b(o6, jVar2);
                wVar.r(o6, 90);
                return;
            }
        }
        s2.d[] h7 = hVar.h();
        if (h7 != null) {
            int i7 = 0;
            while (true) {
                if (i7 >= h7.length) {
                    break;
                }
                s2.d dVar3 = h7[i7];
                if ("get_last_location_with_request".equals(dVar3.f12772H)) {
                    dVar2 = dVar3;
                    break;
                }
                i7++;
            }
            if (dVar2 != null && dVar2.b() >= 1) {
                w wVar2 = (w) hVar.q();
                L2.d dVar4 = new L2.d(1, jVar);
                Parcel o7 = wVar2.o();
                L2.b.b(o7, aVar);
                o7.writeStrongBinder(dVar4);
                wVar2.r(o7, 82);
                return;
            }
        }
        w wVar3 = (w) hVar.q();
        Parcel o8 = wVar3.o();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                wVar3.f1415f.transact(7, o8, obtain, 0);
                obtain.readException();
                o8.recycle();
                Location location = (Location) L2.b.a(obtain, Location.CREATOR);
                obtain.recycle();
                jVar.b(location);
            } catch (RuntimeException e5) {
                obtain.recycle();
                throw e5;
            }
        } catch (Throwable th) {
            o8.recycle();
            throw th;
        }
    }

    @Override // v2.InterfaceC1848j
    public /* bridge */ /* synthetic */ Object b(InterfaceC1718n interfaceC1718n) {
        return null;
    }

    @Override // r3.k
    public Object c(String str, Provider provider) {
        if (provider == null) {
            return KeyFactory.getInstance(str);
        }
        return KeyFactory.getInstance(str, provider);
    }

    @Override // io.sentry.cache.tape.d
    public void d(Comparable comparable, OutputStream outputStream) {
        io.sentry.android.core.anr.f fVar = (io.sentry.android.core.anr.f) comparable;
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        try {
            fVar.a(dataOutputStream);
            dataOutputStream.flush();
            outputStream.flush();
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // u.InterfaceC1745e
    public CamcorderProfile e(int i6, int i7) {
        return CamcorderProfile.get(i6, i7);
    }

    @Override // u.InterfaceC1745e
    public boolean f(int i6, int i7) {
        return CamcorderProfile.hasProfile(i6, i7);
    }

    @Override // t1.InterfaceC1698d
    public String g() {
        return "fb_extend_sso_token";
    }

    @Override // w3.c
    public Object j(q qVar) {
        return new C1546a(0);
    }

    @Override // io.sentry.cache.tape.d
    public Object k(byte[] bArr) {
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        try {
            if (dataInputStream.readShort() == 1) {
                long readLong = dataInputStream.readLong();
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 1000) {
                    StackTraceElement[] stackTraceElementArr = new StackTraceElement[readInt];
                    for (int i6 = 0; i6 < readInt; i6++) {
                        String readUTF = dataInputStream.readUTF();
                        String readUTF2 = dataInputStream.readUTF();
                        boolean readBoolean = dataInputStream.readBoolean();
                        String readUTF3 = dataInputStream.readUTF();
                        if (readBoolean) {
                            readUTF3 = null;
                        }
                        stackTraceElementArr[i6] = new StackTraceElement(readUTF, readUTF2, readUTF3, dataInputStream.readInt());
                    }
                    return new io.sentry.android.core.anr.f(readLong, stackTraceElementArr);
                }
            }
        } catch (EOFException unused) {
        }
        return null;
    }

    @Override // E4.c
    public void l(E4.d dVar) {
        StringBuilder sb;
        boolean z3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (true) {
            boolean b6 = dVar.b();
            sb = dVar.f909c;
            if (!b6) {
                break;
            }
            sb2.append(dVar.a());
            int i6 = dVar.f910d + 1;
            dVar.f910d = i6;
            if (AbstractC0384x0.f(dVar.f907a, i6, 5) != 5) {
                dVar.f911e = 0;
                break;
            }
        }
        int length = sb2.length() - 1;
        int length2 = sb.length() + length + 1;
        dVar.c(length2);
        if (dVar.f912f.f920b - length2 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (dVar.b() || z3) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else if (length <= 1555) {
                sb2.setCharAt(0, (char) ((length / 250) + 249));
                sb2.insert(1, (char) (length % 250));
            } else {
                throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
            }
        }
        int length3 = sb2.length();
        for (int i7 = 0; i7 < length3; i7++) {
            int length4 = (((sb.length() + 1) * 149) % 255) + 1 + sb2.charAt(i7);
            if (length4 > 255) {
                length4 -= 256;
            }
            dVar.d((char) length4);
        }
    }

    @Override // U3.p
    public Object n() {
        switch (this.f9921H) {
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return new TreeSet();
            default:
                return new o(true);
        }
    }

    public j(C0003b0 c0003b0) {
        this.f9921H = 1;
    }

    @Override // q.InterfaceC1555a
    public Object apply(Object obj) {
        return obj;
    }
}
