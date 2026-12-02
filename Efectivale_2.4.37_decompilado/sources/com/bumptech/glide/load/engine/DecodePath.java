package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.core.util.Pools$Pool;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class DecodePath {

    /* renamed from: a, reason: collision with root package name */
    private final Class f6110a;

    /* renamed from: b, reason: collision with root package name */
    private final List f6111b;

    /* renamed from: c, reason: collision with root package name */
    private final ResourceTranscoder f6112c;

    /* renamed from: d, reason: collision with root package name */
    private final Pools$Pool f6113d;

    /* renamed from: e, reason: collision with root package name */
    private final String f6114e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface DecodeCallback<ResourceType> {
        Resource a(Resource resource);
    }

    public DecodePath(Class cls, Class cls2, Class cls3, List list, ResourceTranscoder resourceTranscoder, Pools$Pool pools$Pool) {
        this.f6110a = cls;
        this.f6111b = list;
        this.f6112c = resourceTranscoder;
        this.f6113d = pools$Pool;
        this.f6114e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private Resource b(DataRewinder dataRewinder, int i6, int i7, com.bumptech.glide.load.e eVar) {
        List list = (List) a1.j.e((List) this.f6113d.b());
        try {
            return c(dataRewinder, i6, i7, eVar, list);
        } finally {
            this.f6113d.a(list);
        }
    }

    private Resource c(DataRewinder dataRewinder, int i6, int i7, com.bumptech.glide.load.e eVar, List list) {
        int size = this.f6111b.size();
        Resource resource = null;
        for (int i8 = 0; i8 < size; i8++) {
            ResourceDecoder resourceDecoder = (ResourceDecoder) this.f6111b.get(i8);
            try {
                if (resourceDecoder.a(dataRewinder.a(), eVar)) {
                    resource = resourceDecoder.b(dataRewinder.a(), i6, i7, eVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e6) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(resourceDecoder);
                }
                list.add(e6);
            }
            if (resource != null) {
                break;
            }
        }
        if (resource != null) {
            return resource;
        }
        throw new k(this.f6114e, new ArrayList(list));
    }

    public Resource a(DataRewinder dataRewinder, int i6, int i7, com.bumptech.glide.load.e eVar, DecodeCallback decodeCallback) {
        return this.f6112c.a(decodeCallback.a(b(dataRewinder, i6, i7, eVar)), eVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f6110a + ", decoders=" + this.f6111b + ", transcoder=" + this.f6112c + '}';
    }
}
