package com.google.gson.internal;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class h extends AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11235a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f11236b;

    public /* synthetic */ h(j jVar, int i9) {
        this.f11235a = i9;
        this.f11236b = jVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f11235a) {
            case 0:
                this.f11236b.clear();
                break;
            default:
                this.f11236b.clear();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean contains(Object obj) {
        i a2;
        switch (this.f11235a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                j jVar = this.f11236b;
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                i iVar = null;
                if (key != null) {
                    try {
                        a2 = jVar.a(key, false);
                    } catch (ClassCastException unused) {
                    }
                    if (a2 != null && Objects.equals(a2.f11244u, entry.getValue())) {
                        iVar = a2;
                    }
                    return iVar == null;
                }
                a2 = null;
                if (a2 != null) {
                    iVar = a2;
                }
                if (iVar == null) {
                }
            default:
                return this.f11236b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f11235a) {
            case 0:
                return new g(this.f11236b, 0);
            default:
                return new g(this.f11236b, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj) {
        i a2;
        switch (this.f11235a) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    j jVar = this.f11236b;
                    Object key = entry.getKey();
                    i iVar = null;
                    if (key != null) {
                        try {
                            a2 = jVar.a(key, false);
                        } catch (ClassCastException unused) {
                        }
                        if (a2 != null && Objects.equals(a2.f11244u, entry.getValue())) {
                            iVar = a2;
                        }
                        if (iVar == null) {
                            jVar.c(iVar, true);
                            break;
                        }
                    }
                    a2 = null;
                    if (a2 != null) {
                        iVar = a2;
                    }
                    if (iVar == null) {
                    }
                }
                break;
            default:
                j jVar2 = this.f11236b;
                i iVar2 = null;
                if (obj != null) {
                    try {
                        iVar2 = jVar2.a(obj, false);
                    } catch (ClassCastException unused2) {
                    }
                }
                if (iVar2 != null) {
                    jVar2.c(iVar2, true);
                }
                if (iVar2 != null) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f11235a) {
        }
        return this.f11236b.f11250d;
    }
}
