package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.google.protobuf.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1218b implements InterfaceC1243n0 {
    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        addAll((Iterable) iterable, (List) collection);
    }

    public static H0 newUninitializedMessageException(InterfaceC1245o0 interfaceC1245o0) {
        return new H0();
    }

    public final String b() {
        return "Reading " + getClass().getName() + " from a ByteString threw an IOException (should never happen).";
    }

    public abstract AbstractC1218b internalMergeFrom(AbstractC1220c abstractC1220c);

    public boolean mergeDelimitedFrom(InputStream inputStream, C1259w c1259w) {
        int read = inputStream.read();
        if (read == -1) {
            return false;
        }
        m26mergeFrom((InputStream) new C1216a(inputStream, AbstractC1244o.s(inputStream, read)), c1259w);
        return true;
    }

    /* renamed from: mergeFrom */
    public abstract AbstractC1218b m17mergeFrom(AbstractC1244o abstractC1244o, C1259w c1259w);

    /* renamed from: mergeFrom */
    public abstract AbstractC1218b m18mergeFrom(byte[] bArr, int i5, int i6);

    /* renamed from: mergeFrom */
    public abstract AbstractC1218b m19mergeFrom(byte[] bArr, int i5, int i6, C1259w c1259w);

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        Charset charset = V.f8300a;
        iterable.getClass();
        if (iterable instanceof InterfaceC1217a0) {
            List n4 = ((InterfaceC1217a0) iterable).n();
            InterfaceC1217a0 interfaceC1217a0 = (InterfaceC1217a0) list;
            int size = list.size();
            for (Object obj : n4) {
                if (obj == null) {
                    String str = "Element at index " + (interfaceC1217a0.size() - size) + " is null.";
                    for (int size2 = interfaceC1217a0.size() - 1; size2 >= size; size2--) {
                        interfaceC1217a0.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof AbstractC1236k) {
                    interfaceC1217a0.e((AbstractC1236k) obj);
                } else {
                    interfaceC1217a0.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC1260w0) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size3 = list.size();
        for (T t3 : iterable) {
            if (t3 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                throw new NullPointerException(str2);
            }
            list.add(t3);
        }
    }

    public boolean mergeDelimitedFrom(InputStream inputStream) {
        return mergeDelimitedFrom(inputStream, C1259w.a());
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC1218b m24mergeFrom(AbstractC1244o abstractC1244o) {
        return m17mergeFrom(abstractC1244o, C1259w.a());
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC1218b m21mergeFrom(AbstractC1236k abstractC1236k) {
        try {
            AbstractC1244o l6 = abstractC1236k.l();
            m24mergeFrom(l6);
            l6.a(0);
            return this;
        } catch (X e6) {
            throw e6;
        } catch (IOException e7) {
            throw new RuntimeException(b(), e7);
        }
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC1218b m22mergeFrom(AbstractC1236k abstractC1236k, C1259w c1259w) {
        try {
            AbstractC1244o l6 = abstractC1236k.l();
            m17mergeFrom(l6, c1259w);
            l6.a(0);
            return this;
        } catch (X e6) {
            throw e6;
        } catch (IOException e7) {
            throw new RuntimeException(b(), e7);
        }
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC1218b m27mergeFrom(byte[] bArr) {
        return m18mergeFrom(bArr, 0, bArr.length);
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC1218b m28mergeFrom(byte[] bArr, C1259w c1259w) {
        return m19mergeFrom(bArr, 0, bArr.length, c1259w);
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC1218b m25mergeFrom(InputStream inputStream) {
        AbstractC1244o g2 = AbstractC1244o.g(inputStream);
        m24mergeFrom(g2);
        g2.a(0);
        return this;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC1218b m26mergeFrom(InputStream inputStream, C1259w c1259w) {
        AbstractC1244o g2 = AbstractC1244o.g(inputStream);
        m17mergeFrom(g2, c1259w);
        g2.a(0);
        return this;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC1218b m23mergeFrom(InterfaceC1245o0 interfaceC1245o0) {
        if (getDefaultInstanceForType().getClass().isInstance(interfaceC1245o0)) {
            return internalMergeFrom((AbstractC1220c) interfaceC1245o0);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
