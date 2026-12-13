package com.google.protobuf;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.AbstractList;
import java.util.List;
import org.apache.tika.fork.ContentHandlerProxy;
import z5.C1563d;

/* loaded from: classes.dex */
public final class B extends AbstractList {

    /* renamed from: a, reason: collision with root package name */
    public final List f11272a;

    /* renamed from: b, reason: collision with root package name */
    public final A f11273b;

    public B(List list, A a2) {
        this.f11272a = list;
        this.f11273b = a2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        G6.e eVar;
        Object obj = this.f11272a.get(i9);
        ((C1563d) this.f11273b).getClass();
        switch (((Integer) obj).intValue()) {
            case 0:
                eVar = G6.e.unknown;
                break;
            case 1:
                eVar = G6.e.aztec;
                break;
            case 2:
                eVar = G6.e.code39;
                break;
            case 3:
                eVar = G6.e.code93;
                break;
            case 4:
                eVar = G6.e.ean8;
                break;
            case 5:
                eVar = G6.e.ean13;
                break;
            case 6:
                eVar = G6.e.code128;
                break;
            case 7:
                eVar = G6.e.dataMatrix;
                break;
            case 8:
                eVar = G6.e.qr;
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                eVar = G6.e.interleaved2of5;
                break;
            case 10:
                eVar = G6.e.upce;
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                eVar = G6.e.pdf417;
                break;
            default:
                eVar = null;
                break;
        }
        return eVar == null ? G6.e.UNRECOGNIZED : eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11272a.size();
    }
}
