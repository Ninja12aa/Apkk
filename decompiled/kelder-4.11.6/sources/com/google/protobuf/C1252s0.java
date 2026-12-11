package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0630m;

/* renamed from: com.google.protobuf.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1252s0 implements A0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1245o0 f8412a;

    /* renamed from: b, reason: collision with root package name */
    public final J0 f8413b;

    /* renamed from: c, reason: collision with root package name */
    public final C1261x f8414c;

    public C1252s0(J0 j02, C1261x c1261x, InterfaceC1245o0 interfaceC1245o0) {
        this.f8413b = j02;
        c1261x.getClass();
        this.f8414c = c1261x;
        this.f8412a = interfaceC1245o0;
    }

    @Override // com.google.protobuf.A0
    public final void a(Object obj, Object obj2) {
        B0.k(this.f8413b, obj, obj2);
    }

    @Override // com.google.protobuf.A0
    public final void b(Object obj) {
        this.f8413b.getClass();
        I0 i02 = ((I) obj).unknownFields;
        if (i02.f8281e) {
            i02.f8281e = false;
        }
        this.f8414c.getClass();
        android.support.v4.media.session.a.s(obj);
        throw null;
    }

    @Override // com.google.protobuf.A0
    public final boolean c(Object obj) {
        this.f8414c.getClass();
        android.support.v4.media.session.a.s(obj);
        throw null;
    }

    @Override // com.google.protobuf.A0
    public final Object d() {
        InterfaceC1245o0 interfaceC1245o0 = this.f8412a;
        return interfaceC1245o0 instanceof I ? ((I) interfaceC1245o0).newMutableInstance() : interfaceC1245o0.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.A0
    public final int e(I i5) {
        this.f8413b.getClass();
        I0 i02 = i5.unknownFields;
        int i6 = i02.f8280d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < i02.f8277a; i8++) {
            int i9 = i02.f8278b[i8] >>> 3;
            i7 += AbstractC1251s.z(3, (AbstractC1236k) i02.f8279c[i8]) + AbstractC1251s.E(i9) + AbstractC1251s.D(2) + (AbstractC1251s.D(1) * 2);
        }
        i02.f8280d = i7;
        return i7;
    }

    @Override // com.google.protobuf.A0
    public final void f(Object obj, C1229g0 c1229g0) {
        this.f8414c.getClass();
        android.support.v4.media.session.a.s(obj);
        throw null;
    }

    @Override // com.google.protobuf.A0
    public final boolean g(I i5, I i6) {
        this.f8413b.getClass();
        return i5.unknownFields.equals(i6.unknownFields);
    }

    @Override // com.google.protobuf.A0
    public final void h(Object obj, byte[] bArr, int i5, int i6, com.google.android.gms.internal.measurement.P p6) {
        I i7 = (I) obj;
        if (i7.unknownFields == I0.f8276f) {
            i7.unknownFields = new I0();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.protobuf.A0
    public final int i(I i5) {
        this.f8413b.getClass();
        return i5.unknownFields.hashCode();
    }

    @Override // com.google.protobuf.A0
    public final void j(Object obj, C0630m c0630m, C1259w c1259w) {
        this.f8413b.getClass();
        J0.a(obj);
        this.f8414c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
