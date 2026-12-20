package p174kotlin.reflect.jvm.internal.impl.protobuf;

import B8.h;
import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public class m extends AbstractList<String> implements RandomAccess, n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f32489b = new w(new m());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f32490a;

    public m() {
        this.f32490a = new ArrayList();
    }

    public m(n nVar) {
        this.f32490a = new ArrayList(nVar.size());
        addAll(nVar);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.n
    public final c G0(int i10) {
        c oVar;
        ArrayList arrayList = this.f32490a;
        Object obj = arrayList.get(i10);
        if (obj instanceof c) {
            oVar = (c) obj;
        } else if (obj instanceof String) {
            String str = (String) obj;
            o oVar2 = c.f32436a;
            try {
                oVar = new o(str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException("UTF-8 not supported?", e10);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            o oVar3 = c.f32436a;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            oVar = new o(bArr2);
        }
        if (oVar != obj) {
            arrayList.set(i10, oVar);
        }
        return oVar;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.n
    public final w P0() {
        return new w(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        this.f32490a.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends String> collection) {
        if (collection instanceof n) {
            collection = ((n) collection).o();
        }
        boolean zAddAll = this.f32490a.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(this.f32490a.size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f32490a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        String str;
        ArrayList arrayList = this.f32490a;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            str = cVar.w();
            if (cVar.h()) {
                arrayList.set(i10, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = i.f32484a;
            try {
                str = new String(bArr, "UTF-8");
                if (h.r(0, bArr.length, bArr) == 0) {
                    arrayList.set(i10, str);
                }
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException("UTF-8 not supported?", e10);
            }
        }
        return str;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.n
    public final void i0(o oVar) {
        this.f32490a.add(oVar);
        ((AbstractList) this).modCount++;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.n
    public final List<?> o() {
        return Collections.unmodifiableList(this.f32490a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        Object objRemove = this.f32490a.remove(i10);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (objRemove instanceof c) {
            return ((c) objRemove).w();
        }
        byte[] bArr = (byte[]) objRemove;
        byte[] bArr2 = i.f32484a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        Object obj2 = this.f32490a.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof c) {
            return ((c) obj2).w();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = i.f32484a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32490a.size();
    }
}
