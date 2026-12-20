package O;

import androidx.camera.core.C1436x;
import androidx.camera.core.impl.CameraInternal;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: CameraRepository.java */
/* JADX INFO: loaded from: classes.dex */
public class D implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5272a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f5273b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f5274c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ListenableFuture<Void> f5275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h0.b.a<Void> f5276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC0968t f5277f;

    @Override // O.U
    public final void c(List<String> list) {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.f5272a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.f5273b.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, this.f5277f.d(str));
            }
            synchronized (this.f5272a) {
                try {
                    HashSet hashSet2 = new HashSet(this.f5273b.keySet());
                    hashSet2.removeAll(list);
                    ArrayList<CameraInternal> arrayList = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        arrayList.add((CameraInternal) this.f5273b.get((String) it.next()));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (String str2 : (ArrayList) list) {
                        if (this.f5273b.containsKey(str2)) {
                            linkedHashMap.put(str2, (CameraInternal) this.f5273b.get(str2));
                        } else {
                            linkedHashMap.put(str2, (CameraInternal) map.get(str2));
                        }
                    }
                    this.f5273b.clear();
                    this.f5273b.putAll(linkedHashMap);
                    for (CameraInternal cameraInternal : arrayList) {
                        if (cameraInternal != null) {
                            cameraInternal.m();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (C1436x e10) {
            throw new F("Failed to create CameraInternal", e10);
        }
    }

    public final CameraInternal g(String str) {
        CameraInternal cameraInternal;
        synchronized (this.f5272a) {
            try {
                cameraInternal = (CameraInternal) this.f5273b.get(str);
                if (cameraInternal == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cameraInternal;
    }

    public final LinkedHashSet<CameraInternal> h() {
        LinkedHashSet<CameraInternal> linkedHashSet;
        synchronized (this.f5272a) {
            linkedHashSet = new LinkedHashSet<>((Collection<? extends CameraInternal>) this.f5273b.values());
        }
        return linkedHashSet;
    }

    public final void i(InterfaceC0968t interfaceC0968t) {
        this.f5277f = interfaceC0968t;
        synchronized (this.f5272a) {
            try {
                for (String str : interfaceC0968t.b()) {
                    androidx.camera.core.h0.a("CameraRepository", "Added camera: " + str);
                    CameraInternal cameraInternal = (CameraInternal) this.f5273b.put(str, interfaceC0968t.d(str));
                    if (cameraInternal != null) {
                        cameraInternal.release();
                    }
                }
            } catch (C1436x e10) {
                throw new androidx.camera.core.f0(e10);
            }
        }
    }
}
