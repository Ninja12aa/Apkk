package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b0 implements ResourceDecoder {

    /* renamed from: a, reason: collision with root package name */
    private final Downsampler f6532a;

    public b0(Downsampler downsampler) {
        this.f6532a = downsampler;
    }

    private boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        if ((!"HUAWEI".equalsIgnoreCase(str) && !"HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) {
            return true;
        }
        return false;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource b(ParcelFileDescriptor parcelFileDescriptor, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return this.f6532a.d(parcelFileDescriptor, i6, i7, eVar);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ParcelFileDescriptor parcelFileDescriptor, com.bumptech.glide.load.e eVar) {
        if (e(parcelFileDescriptor) && this.f6532a.o(parcelFileDescriptor)) {
            return true;
        }
        return false;
    }
}
