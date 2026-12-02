package j$.util.stream;

import j$.util.Spliterator;
import j$.util.stream.IntStream;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.stream.BaseStream;

/* renamed from: j$.util.stream.h */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1256h implements BaseStream {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC1261i f11188a;

    public /* synthetic */ C1256h(InterfaceC1261i interfaceC1261i) {
        this.f11188a = interfaceC1261i;
    }

    public static /* synthetic */ BaseStream a(InterfaceC1261i interfaceC1261i) {
        if (interfaceC1261i == null) {
            return null;
        }
        return interfaceC1261i instanceof C1251g ? ((C1251g) interfaceC1261i).f11180a : interfaceC1261i instanceof K ? J.a((K) interfaceC1261i) : interfaceC1261i instanceof IntStream ? IntStream.Wrapper.convert((IntStream) interfaceC1261i) : interfaceC1261i instanceof B0 ? A0.a((B0) interfaceC1261i) : interfaceC1261i instanceof InterfaceC1309r3 ? C1305q3.a((InterfaceC1309r3) interfaceC1261i) : new C1256h(interfaceC1261i);
    }

    @Override // java.util.stream.BaseStream, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f11188a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC1261i interfaceC1261i = this.f11188a;
        if (obj instanceof C1256h) {
            obj = ((C1256h) obj).f11188a;
        }
        return interfaceC1261i.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f11188a.hashCode();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ boolean isParallel() {
        return this.f11188a.isParallel();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ Iterator iterator() {
        return this.f11188a.iterator();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream onClose(Runnable runnable) {
        return a(this.f11188a.onClose(runnable));
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream parallel() {
        return a(this.f11188a.parallel());
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream sequential() {
        return a(this.f11188a.sequential());
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(this.f11188a.spliterator());
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream unordered() {
        return a(this.f11188a.unordered());
    }
}
