package p252pe;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyIterator;
import p174kotlin.sequences.Sequence;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\t\bB¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0096\u0082\u0004J\u0012\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0096\u0080\u0004J\u0012\u0010\u000b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0096\u0080\u0004¨\u0006\f"}, d2 = {"Lkotlin/sequences/EmptySequence;", "Lkotlin/sequences/Sequence;", "", "Lkotlin/sequences/DropTakeSequence;", "<init>", "()V", "iterator", "", "drop", "n", "", "take", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class d implements Sequence, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f34517a = new d();

    private d() {
    }

    @Override // p252pe.c
    public final Sequence a(int i10) {
        return f34517a;
    }

    @Override // p174kotlin.sequences.Sequence
    @NotNull
    public final Iterator iterator() {
        return EmptyIterator.f31206a;
    }
}
