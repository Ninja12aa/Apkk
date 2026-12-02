package j$.util.stream;

import j$.util.Spliterator;
import j$.util.stream.IntStream;
import java.util.Iterator;
import java.util.stream.BaseStream;
import java.util.stream.DoubleStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/* renamed from: j$.util.stream.g */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1251g implements InterfaceC1261i {

    /* renamed from: a */
    public final /* synthetic */ BaseStream f11180a;

    public /* synthetic */ C1251g(BaseStream baseStream) {
        this.f11180a = baseStream;
    }

    public static /* synthetic */ InterfaceC1261i a(BaseStream baseStream) {
        if (baseStream == null) {
            return null;
        }
        return baseStream instanceof C1256h ? ((C1256h) baseStream).f11188a : baseStream instanceof DoubleStream ? I.a((DoubleStream) baseStream) : baseStream instanceof java.util.stream.IntStream ? IntStream.VivifiedWrapper.convert((java.util.stream.IntStream) baseStream) : baseStream instanceof LongStream ? C1346z0.a((LongStream) baseStream) : baseStream instanceof Stream ? C1300p3.a((Stream) baseStream) : new C1251g(baseStream);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f11180a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        BaseStream baseStream = this.f11180a;
        if (obj instanceof C1251g) {
            obj = ((C1251g) obj).f11180a;
        }
        return baseStream.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f11180a.hashCode();
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ boolean isParallel() {
        return this.f11180a.isParallel();
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ Iterator iterator() {
        return this.f11180a.iterator();
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i onClose(Runnable runnable) {
        return a(this.f11180a.onClose(runnable));
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i parallel() {
        return a(this.f11180a.parallel());
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i sequential() {
        return a(this.f11180a.sequential());
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ Spliterator spliterator() {
        return j$.util.F.a(this.f11180a.spliterator());
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i unordered() {
        return a(this.f11180a.unordered());
    }
}
