package v0;

import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final List f15297a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        final Class f15298a;

        /* renamed from: b, reason: collision with root package name */
        final Class f15299b;

        /* renamed from: c, reason: collision with root package name */
        final ResourceTranscoder f15300c;

        a(Class cls, Class cls2, ResourceTranscoder resourceTranscoder) {
            this.f15298a = cls;
            this.f15299b = cls2;
            this.f15300c = resourceTranscoder;
        }

        public boolean a(Class cls, Class cls2) {
            if (this.f15298a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f15299b)) {
                return true;
            }
            return false;
        }
    }

    public synchronized ResourceTranscoder a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return f.b();
        }
        for (a aVar : this.f15297a) {
            if (aVar.a(cls, cls2)) {
                return aVar.f15300c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f15297a) {
            if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f15299b)) {
                arrayList.add(aVar.f15299b);
            }
        }
        return arrayList;
    }

    public synchronized void c(Class cls, Class cls2, ResourceTranscoder resourceTranscoder) {
        this.f15297a.add(new a(cls, cls2, resourceTranscoder));
    }
}
