package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private final String f10486a;

    /* renamed from: b, reason: collision with root package name */
    private final FileStore f10487b;

    public m(String str, FileStore fileStore) {
        this.f10486a = str;
        this.f10487b = fileStore;
    }

    private File b() {
        return new File(this.f10487b.b(), this.f10486a);
    }

    public boolean a() {
        try {
            return b().createNewFile();
        } catch (IOException e6) {
            n3.e.f().e("Error creating marker: " + this.f10486a, e6);
            return false;
        }
    }

    public boolean c() {
        return b().exists();
    }

    public boolean d() {
        return b().delete();
    }
}
