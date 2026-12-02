package com.bumptech.glide;

import com.bumptech.glide.request.transition.TransitionFactory;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class k implements Cloneable {

    /* renamed from: b, reason: collision with root package name */
    private TransitionFactory f5967b = com.bumptech.glide.request.transition.a.b();

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final k clone() {
        try {
            return (k) super.clone();
        } catch (CloneNotSupportedException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final TransitionFactory b() {
        return this.f5967b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return a1.k.d(this.f5967b, ((k) obj).f5967b);
        }
        return false;
    }

    public int hashCode() {
        TransitionFactory transitionFactory = this.f5967b;
        if (transitionFactory != null) {
            return transitionFactory.hashCode();
        }
        return 0;
    }
}
