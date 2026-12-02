package com.bumptech.glide.load.engine;

import androidx.core.util.Pools$Pool;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.DecodePath;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private final Class f6330a;

    /* renamed from: b, reason: collision with root package name */
    private final Pools$Pool f6331b;

    /* renamed from: c, reason: collision with root package name */
    private final List f6332c;

    /* renamed from: d, reason: collision with root package name */
    private final String f6333d;

    public m(Class cls, Class cls2, Class cls3, List list, Pools$Pool pools$Pool) {
        this.f6330a = cls;
        this.f6331b = pools$Pool;
        this.f6332c = (List) a1.j.d(list);
        this.f6333d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private Resource b(DataRewinder dataRewinder, com.bumptech.glide.load.e eVar, int i6, int i7, DecodePath.DecodeCallback decodeCallback, List list) {
        int size = this.f6332c.size();
        Resource resource = null;
        for (int i8 = 0; i8 < size; i8++) {
            try {
                resource = ((DecodePath) this.f6332c.get(i8)).a(dataRewinder, i6, i7, eVar, decodeCallback);
            } catch (k e6) {
                list.add(e6);
            }
            if (resource != null) {
                break;
            }
        }
        if (resource != null) {
            return resource;
        }
        throw new k(this.f6333d, new ArrayList(list));
    }

    public Resource a(DataRewinder dataRewinder, com.bumptech.glide.load.e eVar, int i6, int i7, DecodePath.DecodeCallback decodeCallback) {
        List list = (List) a1.j.e((List) this.f6331b.b());
        try {
            return b(dataRewinder, eVar, i6, i7, decodeCallback, list);
        } finally {
            this.f6331b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f6332c.toArray()) + '}';
    }
}
