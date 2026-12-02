package v0;

import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final List f15309a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        final Class f15310a;

        /* renamed from: b, reason: collision with root package name */
        final Class f15311b;

        /* renamed from: c, reason: collision with root package name */
        final ResourceTranscoder f15312c;

        a(Class cls, Class cls2, ResourceTranscoder resourceTranscoder) {
            this.f15310a = cls;
            this.f15311b = cls2;
            this.f15312c = resourceTranscoder;
        }

        public boolean a(Class cls, Class cls2) {
            if (this.f15310a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f15311b)) {
                return true;
            }
            return false;
        }
    }

    public synchronized ResourceTranscoder a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return f.b();
        }
        for (a aVar : this.f15309a) {
            if (aVar.a(cls, cls2)) {
                return aVar.f15312c;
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
        for (a aVar : this.f15309a) {
            if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f15311b)) {
                arrayList.add(aVar.f15311b);
            }
        }
        return arrayList;
    }

    public synchronized void c(Class cls, Class cls2, ResourceTranscoder resourceTranscoder) {
        this.f15309a.add(new a(cls, cls2, resourceTranscoder));
    }
}
