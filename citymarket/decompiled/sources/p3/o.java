package p3;

import java.io.Serializable;

/* loaded from: classes.dex */
public class o implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final String f32618a;

    /* renamed from: b, reason: collision with root package name */
    private final String f32619b;

    /* renamed from: c, reason: collision with root package name */
    private final String f32620c;

    public o(t3.b bVar) {
        this.f32618a = bVar.l("Name");
        this.f32619b = bVar.l("InternalName");
        this.f32620c = bVar.l("FileName");
    }

    public String a() {
        return this.f32620c;
    }

    public String getName() {
        return this.f32618a;
    }
}
