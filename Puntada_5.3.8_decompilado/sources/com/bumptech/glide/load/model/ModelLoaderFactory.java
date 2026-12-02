package com.bumptech.glide.load.model;

/* loaded from: classes.dex */
public interface ModelLoaderFactory<T, Y> {
    ModelLoader build(MultiModelLoaderFactory multiModelLoaderFactory);

    void teardown();
}
