package b1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;

/* renamed from: b1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0702a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f6328a;

    public C0702a(e registry) {
        l.f(registry, "registry");
        this.f6328a = new LinkedHashSet();
        registry.c("androidx.savedstate.Restarter", this);
    }

    @Override // b1.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f6328a));
        return bundle;
    }
}
