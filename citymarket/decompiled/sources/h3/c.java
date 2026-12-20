package h3;

import e3.b0;
import e3.i;
import e3.o;

/* loaded from: classes.dex */
public class c extends o {

    /* renamed from: b, reason: collision with root package name */
    private final String f28631b;

    /* renamed from: c, reason: collision with root package name */
    private final String f28632c;

    c(b0 b0Var, t3.b bVar) {
        super(b0Var);
        this.f28631b = i.c(l3.i.a(bVar.getString("@attribute")));
        this.f28632c = bVar.getString("@description");
    }

    @Override // e3.o
    public String getName() {
        return this.f28631b;
    }
}
