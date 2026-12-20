package p200ma;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.repositories.impl.InAppRepository", f = "InAppRepository.kt", l = {68}, m = "listInAppMessages")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f33407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f33409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33410d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, b<? super c> bVar) {
        super(bVar);
        this.f33409c = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33408b = obj;
        this.f33410d |= Integer.MIN_VALUE;
        return this.f33409c.b(this);
    }
}
