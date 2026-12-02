package com.bumptech.glide.request.transition;

import com.bumptech.glide.request.transition.Transition;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements Transition {

    /* renamed from: a, reason: collision with root package name */
    static final a f6710a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static final TransitionFactory f6711b = new C0085a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.bumptech.glide.request.transition.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0085a implements TransitionFactory {
        @Override // com.bumptech.glide.request.transition.TransitionFactory
        public Transition a(com.bumptech.glide.load.a aVar, boolean z6) {
            return a.f6710a;
        }
    }

    public static TransitionFactory b() {
        return f6711b;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    public boolean a(Object obj, Transition.ViewAdapter viewAdapter) {
        return false;
    }
}
