package p316te;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p183l7.h;

/* JADX INFO: renamed from: te.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/Empty;", "Lkotlinx/coroutines/Incomplete;", "isActive", "", "<init>", "(Z)V", "()Z", "list", "Lkotlinx/coroutines/NodeList;", "getList", "()Lkotlinx/coroutines/NodeList;", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class C3272c0 implements InterfaceC3292m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36295a;

    public C3272c0(boolean z10) {
        this.f36295a = z10;
    }

    @Override // p316te.InterfaceC3292m0
    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getF36295a() {
        return this.f36295a;
    }

    @Override // p316te.InterfaceC3292m0
    @Nullable
    /* JADX INFO: renamed from: b */
    public final D0 getF36362a() {
        return null;
    }

    @NotNull
    public final String toString() {
        return h.h(new StringBuilder("Empty{"), this.f36295a ? "Active" : "New", '}');
    }
}
