package p275r5;

import android.content.ComponentName;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ComponentName f35602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35603d;

    public j0(ComponentName componentName, int i10) {
        this.f35600a = null;
        this.f35601b = null;
        C3247p.h(componentName);
        this.f35602c = componentName;
        this.f35603d = false;
    }

    public j0(String str, int i10, boolean z10) {
        this(str, "com.google.android.gms", 4225, false);
    }

    public j0(String str, String str2, int i10, boolean z10) {
        C3247p.e(str);
        this.f35600a = str;
        C3247p.e(str2);
        this.f35601b = str2;
        this.f35602c = null;
        this.f35603d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return C3246o.a(this.f35600a, j0Var.f35600a) && C3246o.a(this.f35601b, j0Var.f35601b) && C3246o.a(this.f35602c, j0Var.f35602c) && this.f35603d == j0Var.f35603d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f35600a, this.f35601b, this.f35602c, 4225, Boolean.valueOf(this.f35603d)});
    }

    public final String toString() {
        String str = this.f35600a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f35602c;
        C3247p.h(componentName);
        return componentName.flattenToString();
    }
}
