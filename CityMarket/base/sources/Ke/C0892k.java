package Ke;

import Je.AbstractC0874a;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ke.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LKe/k;", "LKe/h;", "LKe/m;", "writer", "LJe/a;", "json", "<init>", "(LKe/m;LJe/a;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0892k extends C0889h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AbstractC0874a f4481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0892k(@NotNull m writer, @NotNull AbstractC0874a json) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.f4481c = json;
    }

    @Override // Ke.C0889h
    public final void a() {
        this.f4478b = true;
        this.f4482d++;
    }

    @Override // Ke.C0889h
    public final void b() {
        this.f4478b = false;
        h("\n");
        int i10 = this.f4482d;
        for (int i11 = 0; i11 < i10; i11++) {
            h(this.f4481c.f4044a.f4076g);
        }
    }

    @Override // Ke.C0889h
    public final void c() {
        if (this.f4478b) {
            this.f4478b = false;
        } else {
            b();
        }
    }

    @Override // Ke.C0889h
    public final void k() {
        e(' ');
    }

    @Override // Ke.C0889h
    public final void l() {
        this.f4482d--;
    }
}
