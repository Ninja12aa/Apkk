package com.bumptech.glide.util;

import a1.j;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class GlideSuppliers {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface GlideSupplier<T> {
        Object get();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements GlideSupplier {

        /* renamed from: a, reason: collision with root package name */
        private volatile Object f6712a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ GlideSupplier f6713b;

        a(GlideSupplier glideSupplier) {
            this.f6713b = glideSupplier;
        }

        @Override // com.bumptech.glide.util.GlideSuppliers.GlideSupplier
        public Object get() {
            if (this.f6712a == null) {
                synchronized (this) {
                    try {
                        if (this.f6712a == null) {
                            this.f6712a = j.e(this.f6713b.get());
                        }
                    } finally {
                    }
                }
            }
            return this.f6712a;
        }
    }

    public static GlideSupplier a(GlideSupplier glideSupplier) {
        return new a(glideSupplier);
    }
}
