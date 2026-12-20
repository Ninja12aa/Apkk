package p174kotlin.collections;

import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.collections.h, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ArrayDeque.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \\*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\\B\u0011\bV\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\t\bV¢\u0006\u0004\b\u0005\u0010\u0007B\u0017\bV\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0005\u0010\nJ\u0012\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0004H\u0082\u0080\u0004J\u0012\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0004H\u0082\u0080\u0004J\u0017\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0004H\u0083\u0088\u0004¢\u0006\u0002\u0010\u001bJ\u0012\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0082\u0080\u0004J\u0012\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0082\u0080\u0004J\u0012\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0083\u0088\u0004J\u0012\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0082\u0080\u0004J\u0012\u0010 \u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0082\u0080\u0004J\n\u0010!\u001a\u00020\"H\u0096\u0080\u0004J\u000f\u0010#\u001a\u00028\u0000H\u0086\u0080\u0004¢\u0006\u0002\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00018\u0000H\u0086\u0080\u0004¢\u0006\u0002\u0010$J\u000f\u0010&\u001a\u00028\u0000H\u0086\u0080\u0004¢\u0006\u0002\u0010$J\u0011\u0010'\u001a\u0004\u0018\u00018\u0000H\u0086\u0080\u0004¢\u0006\u0002\u0010$J\u0017\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00028\u0000H\u0086\u0080\u0004¢\u0006\u0002\u0010*J\u0017\u0010+\u001a\u00020\u00152\u0006\u0010)\u001a\u00028\u0000H\u0086\u0080\u0004¢\u0006\u0002\u0010*J\u000f\u0010,\u001a\u00028\u0000H\u0087\u0080\b¢\u0006\u0002\u0010$J\u0011\u0010-\u001a\u0004\u0018\u00018\u0000H\u0087\u0080\b¢\u0006\u0002\u0010$J\u000f\u0010.\u001a\u00028\u0000H\u0087\u0080\b¢\u0006\u0002\u0010$J\u0011\u0010/\u001a\u0004\u0018\u00018\u0000H\u0087\u0080\b¢\u0006\u0002\u0010$J\u0017\u00100\u001a\u00020\"2\u0006\u0010)\u001a\u00028\u0000H\u0097\u0080\b¢\u0006\u0002\u00101J\u001f\u00100\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010)\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u00102J \u00103\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0082\u0080\u0004J\u0018\u00104\u001a\u00020\"2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0097\u0080\bJ \u00104\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0097\u0080\bJ\u0017\u00105\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u0004H\u0096\u0082\u0004¢\u0006\u0002\u0010\u001bJ\u001f\u00106\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010)\u001a\u00028\u0000H\u0097\u0082\b¢\u0006\u0002\u00107J\u0017\u00108\u001a\u00020\"2\u0006\u0010)\u001a\u00028\u0000H\u0096\u0082\u0004¢\u0006\u0002\u00101J\u0017\u00109\u001a\u00020\u00042\u0006\u0010)\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u0010:J\u0017\u0010;\u001a\u00020\u00042\u0006\u0010)\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u0010:J\u0017\u0010<\u001a\u00020\"2\u0006\u0010)\u001a\u00028\u0000H\u0097\u0080\b¢\u0006\u0002\u00101J\u0017\u0010=\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u0004H\u0097\u0080\b¢\u0006\u0002\u0010\u001bJ\u0018\u0010>\u001a\u00020\"2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0097\u0080\bJ\u0018\u0010?\u001a\u00020\"2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0097\u0080\bJ\u001e\u0010@\u001a\u00020\"2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\"0BH\u0082\u0088\u0004J\n\u0010C\u001a\u00020\u0015H\u0096\u0080\u0004J)\u0010D\u001a\b\u0012\u0004\u0012\u0002HE0\r\"\u0004\b\u0001\u0010E2\f\u0010F\u001a\b\u0012\u0004\u0012\u0002HE0\rH\u0096\u0080\u0004¢\u0006\u0002\u0010GJ\u0017\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0096\u0080\u0004¢\u0006\u0002\u0010HJ\u001a\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u0004H\u0094\u0080\u0004J\u001a\u0010L\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u0004H\u0082\u0080\u0004J\u001a\u0010M\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u0004H\u0082\u0080\u0004J\u001a\u0010N\u001a\u00020\u00152\u0006\u0010O\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u0004H\u0082\u0080\u0004J\n\u0010Q\u001a\u00020\u0015H\u0082\u0080\u0004J+\u0010R\u001a\b\u0012\u0004\u0012\u0002HE0\r\"\u0004\b\u0001\u0010E2\f\u0010F\u001a\b\u0012\u0004\u0012\u0002HE0\rH\u0080\u0080\u0004¢\u0006\u0004\bS\u0010GJ\u0019\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0080\u0080\u0004¢\u0006\u0004\bS\u0010HJ\u001f\u0010T\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u0004H\u0080\u0080\u0004¢\u0006\u0002\bUJO\u0010V\u001a\u00020\u00152>\u0010W\u001a:\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bY\u0012\b\bZ\u0012\u0004\b\b(\u000b\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\f\bY\u0012\b\bZ\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00150XH\u0080\u0080\u0004¢\u0006\u0002\b[R\u000f\u0010\u000b\u001a\u00020\u0004X\u0082\u008e\b¢\u0006\u0002\n\u0000R\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0082\u008e\b¢\u0006\u0004\n\u0002\u0010\u000fR\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004@RX\u0096\u008e\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006]"}, d2 = {"Lkotlin/collections/ArrayDeque;", "E", "Lkotlin/collections/AbstractMutableList;", "initialCapacity", "", "<init>", "(I)V", "()V", "elements", "", "(Ljava/util/Collection;)V", "head", "elementData", "", "", "[Ljava/lang/Object;", "value", "size", "getSize", "()I", "ensureCapacity", "", "minCapacity", "copyElements", "newCapacity", "internalGet", "internalIndex", "(I)Ljava/lang/Object;", "positiveMod", "index", "negativeMod", "incremented", "decremented", "isEmpty", "", "first", "()Ljava/lang/Object;", "firstOrNull", "last", "lastOrNull", "addFirst", "element", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "removeFirstOrNull", "removeLast", "removeLastOrNull", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "copyCollectionElements", "addAll", "get", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "removeAt", "removeAll", "retainAll", "filterInPlace", "predicate", "Lkotlin/Function1;", "clear", "toArray", "T", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "removeRange", "fromIndex", "toIndex", "removeRangeShiftPreceding", "removeRangeShiftSucceeding", "nullifyNonEmpty", "internalFromIndex", "internalToIndex", "registerModification", "testToArray", "testToArray$kotlin_stdlib", "testRemoveRange", "testRemoveRange$kotlin_stdlib", "internalStructure", "structure", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "internalStructure$kotlin_stdlib", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ArrayDeque<E> extends AbstractMutableList<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f31197d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Object[] f31198e = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public Object[] f31200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31201c;

    /* JADX INFO: renamed from: kotlin.collections.h$a */
    /* JADX INFO: compiled from: ArrayDeque.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u0084\b¢\u0006\u0004\n\u0002\u0010\u0006R\u000f\u0010\u0007\u001a\u00020\bX\u0082Ô\b¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lkotlin/collections/ArrayDeque$Companion;", "", "<init>", "()V", "emptyElementData", "", "[Ljava/lang/Object;", "defaultMinCapacity", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ArrayDeque() {
        this.f31200b = f31198e;
    }

    public ArrayDeque(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = f31198e;
        } else {
            if (i10 <= 0) {
                throw new IllegalArgumentException(Dc.a.k(i10, "Illegal Capacity: "));
            }
            objArr = new Object[i10];
        }
        this.f31200b = objArr;
    }

    public ArrayDeque(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object[] array = elements.toArray(new Object[0]);
        this.f31200b = array;
        this.f31201c = array.length;
        if (array.length == 0) {
            this.f31200b = f31198e;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int index, E element) {
        int length;
        AbstractList.Companion aVar = AbstractList.INSTANCE;
        int i10 = this.f31201c;
        aVar.getClass();
        AbstractList.Companion.b(index, i10);
        if (index == this.f31201c) {
            addLast(element);
            return;
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        q();
        e(this.f31201c + 1);
        int iP = p(this.f31199a + index);
        int i11 = this.f31201c;
        if (index < ((i11 + 1) >> 1)) {
            if (iP == 0) {
                Object[] objArr = this.f31200b;
                Intrinsics.checkNotNullParameter(objArr, "<this>");
                iP = objArr.length;
            }
            int i12 = iP - 1;
            int i13 = this.f31199a;
            if (i13 == 0) {
                Object[] objArr2 = this.f31200b;
                Intrinsics.checkNotNullParameter(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i13 - 1;
            }
            int i14 = this.f31199a;
            if (i12 >= i14) {
                Object[] objArr3 = this.f31200b;
                objArr3[length] = objArr3[i14];
                l.e(objArr3, i14, objArr3, i14 + 1, i12 + 1);
            } else {
                Object[] objArr4 = this.f31200b;
                l.e(objArr4, i14 - 1, objArr4, i14, objArr4.length);
                Object[] objArr5 = this.f31200b;
                objArr5[objArr5.length - 1] = objArr5[0];
                l.e(objArr5, 0, objArr5, 1, i12 + 1);
            }
            this.f31200b[i12] = element;
            this.f31199a = length;
        } else {
            int iP2 = p(i11 + this.f31199a);
            if (iP < iP2) {
                Object[] objArr6 = this.f31200b;
                l.e(objArr6, iP + 1, objArr6, iP, iP2);
            } else {
                Object[] objArr7 = this.f31200b;
                l.e(objArr7, 1, objArr7, 0, iP2);
                Object[] objArr8 = this.f31200b;
                objArr8[0] = objArr8[objArr8.length - 1];
                l.e(objArr8, iP + 1, objArr8, iP, objArr8.length - 1);
            }
            this.f31200b[iP] = element;
        }
        this.f31201c++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E element) {
        addLast(element);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int index, @NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        AbstractList.Companion aVar = AbstractList.INSTANCE;
        int i10 = this.f31201c;
        aVar.getClass();
        AbstractList.Companion.b(index, i10);
        if (elements.isEmpty()) {
            return false;
        }
        if (index == this.f31201c) {
            return addAll(elements);
        }
        q();
        e(elements.size() + this.f31201c);
        int iP = p(this.f31201c + this.f31199a);
        int iP2 = p(this.f31199a + index);
        int size = elements.size();
        if (index < ((this.f31201c + 1) >> 1)) {
            int i11 = this.f31199a;
            int length = i11 - size;
            if (iP2 < i11) {
                Object[] objArr = this.f31200b;
                l.e(objArr, length, objArr, i11, objArr.length);
                if (size >= iP2) {
                    Object[] objArr2 = this.f31200b;
                    l.e(objArr2, objArr2.length - size, objArr2, 0, iP2);
                } else {
                    Object[] objArr3 = this.f31200b;
                    l.e(objArr3, objArr3.length - size, objArr3, 0, size);
                    Object[] objArr4 = this.f31200b;
                    l.e(objArr4, 0, objArr4, size, iP2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f31200b;
                l.e(objArr5, length, objArr5, i11, iP2);
            } else {
                Object[] objArr6 = this.f31200b;
                length += objArr6.length;
                int i12 = iP2 - i11;
                int length2 = objArr6.length - length;
                if (length2 >= i12) {
                    l.e(objArr6, length, objArr6, i11, iP2);
                } else {
                    l.e(objArr6, length, objArr6, i11, i11 + length2);
                    Object[] objArr7 = this.f31200b;
                    l.e(objArr7, 0, objArr7, this.f31199a + length2, iP2);
                }
            }
            this.f31199a = length;
            d(h(iP2 - size), elements);
        } else {
            int i13 = iP2 + size;
            if (iP2 < iP) {
                int i14 = size + iP;
                Object[] objArr8 = this.f31200b;
                if (i14 <= objArr8.length) {
                    l.e(objArr8, i13, objArr8, iP2, iP);
                } else if (i13 >= objArr8.length) {
                    l.e(objArr8, i13 - objArr8.length, objArr8, iP2, iP);
                } else {
                    int length3 = iP - (i14 - objArr8.length);
                    l.e(objArr8, 0, objArr8, length3, iP);
                    Object[] objArr9 = this.f31200b;
                    l.e(objArr9, i13, objArr9, iP2, length3);
                }
            } else {
                Object[] objArr10 = this.f31200b;
                l.e(objArr10, size, objArr10, 0, iP);
                Object[] objArr11 = this.f31200b;
                if (i13 >= objArr11.length) {
                    l.e(objArr11, i13 - objArr11.length, objArr11, iP2, objArr11.length);
                } else {
                    l.e(objArr11, 0, objArr11, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f31200b;
                    l.e(objArr12, i13, objArr12, iP2, objArr12.length - size);
                }
            }
            d(iP2, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        q();
        e(elements.size() + getF10762b());
        d(p(getF10762b() + this.f31199a), elements);
        return true;
    }

    public final void addFirst(E element) {
        q();
        e(this.f31201c + 1);
        int length = this.f31199a;
        if (length == 0) {
            Object[] objArr = this.f31200b;
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            length = objArr.length;
        }
        int i10 = length - 1;
        this.f31199a = i10;
        this.f31200b[i10] = element;
        this.f31201c++;
    }

    public final void addLast(E element) {
        q();
        e(getF10762b() + 1);
        this.f31200b[p(getF10762b() + this.f31199a)] = element;
        this.f31201c = getF10762b() + 1;
    }

    @Override // p174kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getF10762b() {
        return this.f31201c;
    }

    @Override // p174kotlin.collections.AbstractMutableList
    public final E c(int i10) {
        AbstractList.Companion aVar = AbstractList.INSTANCE;
        int i11 = this.f31201c;
        aVar.getClass();
        AbstractList.Companion.a(i10, i11);
        if (i10 == p.f(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        q();
        int iP = p(this.f31199a + i10);
        Object[] objArr = this.f31200b;
        E e10 = (E) objArr[iP];
        if (i10 < (this.f31201c >> 1)) {
            int i12 = this.f31199a;
            if (iP >= i12) {
                l.e(objArr, i12 + 1, objArr, i12, iP);
            } else {
                l.e(objArr, 1, objArr, 0, iP);
                Object[] objArr2 = this.f31200b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i13 = this.f31199a;
                l.e(objArr2, i13 + 1, objArr2, i13, objArr2.length - 1);
            }
            Object[] objArr3 = this.f31200b;
            int i14 = this.f31199a;
            objArr3[i14] = null;
            this.f31199a = g(i14);
        } else {
            int iP2 = p(p.f(this) + this.f31199a);
            if (iP <= iP2) {
                Object[] objArr4 = this.f31200b;
                l.e(objArr4, iP, objArr4, iP + 1, iP2 + 1);
            } else {
                Object[] objArr5 = this.f31200b;
                l.e(objArr5, iP, objArr5, iP + 1, objArr5.length);
                Object[] objArr6 = this.f31200b;
                objArr6[objArr6.length - 1] = objArr6[0];
                l.e(objArr6, 0, objArr6, 1, iP2 + 1);
            }
            this.f31200b[iP2] = null;
        }
        this.f31201c--;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            q();
            i(this.f31199a, p(getF10762b() + this.f31199a));
        }
        this.f31199a = 0;
        this.f31201c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    public final void d(int i10, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f31200b.length;
        while (i10 < length && it.hasNext()) {
            this.f31200b[i10] = it.next();
            i10++;
        }
        int i11 = this.f31199a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f31200b[i12] = it.next();
        }
        this.f31201c = collection.size() + getF10762b();
    }

    public final void e(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f31200b;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == f31198e) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.f31200b = new Object[i10];
            return;
        }
        AbstractList.Companion aVar = AbstractList.INSTANCE;
        int length = objArr.length;
        aVar.getClass();
        Object[] objArr2 = new Object[AbstractList.Companion.d(length, i10)];
        Object[] objArr3 = this.f31200b;
        l.e(objArr3, 0, objArr2, this.f31199a, objArr3.length);
        Object[] objArr4 = this.f31200b;
        int length2 = objArr4.length;
        int i11 = this.f31199a;
        l.e(objArr4, length2 - i11, objArr2, 0, i11);
        this.f31199a = 0;
        this.f31200b = objArr2;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.f31200b[this.f31199a];
    }

    public final int g(int i10) {
        Object[] objArr = this.f31200b;
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        if (i10 == objArr.length - 1) {
            return 0;
        }
        return i10 + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int index) {
        AbstractList.Companion aVar = AbstractList.INSTANCE;
        int i10 = this.f31201c;
        aVar.getClass();
        AbstractList.Companion.a(index, i10);
        return (E) this.f31200b[p(this.f31199a + index)];
    }

    public final int h(int i10) {
        return i10 < 0 ? i10 + this.f31200b.length : i10;
    }

    public final void i(int i10, int i11) {
        if (i10 < i11) {
            l.j(i10, i11, this.f31200b);
            return;
        }
        Object[] objArr = this.f31200b;
        l.j(i10, objArr.length, objArr);
        l.j(0, i11, this.f31200b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object element) {
        int i10;
        int iP = p(getF10762b() + this.f31199a);
        int length = this.f31199a;
        if (length < iP) {
            while (length < iP) {
                if (Intrinsics.a(element, this.f31200b[length])) {
                    i10 = this.f31199a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.f31199a) < iP) {
            return -1;
        }
        int length2 = this.f31200b.length;
        while (length < length2) {
            if (Intrinsics.a(element, this.f31200b[length])) {
                i10 = this.f31199a;
            } else {
                length++;
            }
        }
        for (int i11 = 0; i11 < iP; i11++) {
            if (Intrinsics.a(element, this.f31200b[i11])) {
                length = i11 + this.f31200b.length;
                i10 = this.f31199a;
            }
        }
        return -1;
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return getF10762b() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object element) {
        int length;
        int i10;
        int iP = p(this.f31201c + this.f31199a);
        int i11 = this.f31199a;
        if (i11 < iP) {
            length = iP - 1;
            if (i11 <= length) {
                while (!Intrinsics.a(element, this.f31200b[length])) {
                    if (length != i11) {
                        length--;
                    }
                }
                i10 = this.f31199a;
                return length - i10;
            }
            return -1;
        }
        if (!isEmpty() && this.f31199a >= iP) {
            for (int i12 = iP - 1; -1 < i12; i12--) {
                if (Intrinsics.a(element, this.f31200b[i12])) {
                    length = i12 + this.f31200b.length;
                    i10 = this.f31199a;
                    return length - i10;
                }
            }
            Object[] objArr = this.f31200b;
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            length = objArr.length - 1;
            int i13 = this.f31199a;
            if (i13 <= length) {
                while (!Intrinsics.a(element, this.f31200b[length])) {
                    if (length != i13) {
                        length--;
                    }
                }
                i10 = this.f31199a;
                return length - i10;
            }
        }
        return -1;
    }

    public final int p(int i10) {
        Object[] objArr = this.f31200b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    public final void q() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf == -1) {
            return false;
        }
        c(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(@NotNull Collection<?> elements) {
        int iP;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f31200b.length != 0) {
            int iP2 = p(this.f31201c + this.f31199a);
            int i10 = this.f31199a;
            if (i10 < iP2) {
                iP = i10;
                while (i10 < iP2) {
                    Object obj = this.f31200b[i10];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f31200b[iP] = obj;
                        iP++;
                    }
                    i10++;
                }
                l.j(iP, iP2, this.f31200b);
            } else {
                int length = this.f31200b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f31200b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f31200b[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iP = p(i11);
                for (int i12 = 0; i12 < iP2; i12++) {
                    Object[] objArr2 = this.f31200b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f31200b[iP] = obj3;
                        iP = g(iP);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                q();
                this.f31201c = h(iP - this.f31199a);
            }
        }
        return z10;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        q();
        Object[] objArr = this.f31200b;
        int i10 = this.f31199a;
        E e10 = (E) objArr[i10];
        objArr[i10] = null;
        this.f31199a = g(i10);
        this.f31201c = getF10762b() - 1;
        return e10;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        q();
        int iP = p(p.f(this) + this.f31199a);
        Object[] objArr = this.f31200b;
        E e10 = (E) objArr[iP];
        objArr[iP] = null;
        this.f31201c = getF10762b() - 1;
        return e10;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int fromIndex, int toIndex) {
        AbstractList.Companion aVar = AbstractList.INSTANCE;
        int i10 = this.f31201c;
        aVar.getClass();
        AbstractList.Companion.c(fromIndex, toIndex, i10);
        int i11 = toIndex - fromIndex;
        if (i11 == 0) {
            return;
        }
        if (i11 == this.f31201c) {
            clear();
            return;
        }
        if (i11 == 1) {
            c(fromIndex);
            return;
        }
        q();
        if (fromIndex < this.f31201c - toIndex) {
            int iP = p(this.f31199a + (fromIndex - 1));
            int iP2 = p(this.f31199a + (toIndex - 1));
            while (fromIndex > 0) {
                int i12 = iP + 1;
                int iMin = Math.min(fromIndex, Math.min(i12, iP2 + 1));
                Object[] objArr = this.f31200b;
                int i13 = iP2 - iMin;
                int i14 = iP - iMin;
                l.e(objArr, i13 + 1, objArr, i14 + 1, i12);
                iP = h(i14);
                iP2 = h(i13);
                fromIndex -= iMin;
            }
            int iP3 = p(this.f31199a + i11);
            i(this.f31199a, iP3);
            this.f31199a = iP3;
        } else {
            int iP4 = p(this.f31199a + toIndex);
            int iP5 = p(this.f31199a + fromIndex);
            int i15 = this.f31201c;
            while (true) {
                i15 -= toIndex;
                if (i15 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f31200b;
                toIndex = Math.min(i15, Math.min(objArr2.length - iP4, objArr2.length - iP5));
                Object[] objArr3 = this.f31200b;
                int i16 = iP4 + toIndex;
                l.e(objArr3, iP5, objArr3, iP4, i16);
                iP4 = p(i16);
                iP5 = p(iP5 + toIndex);
            }
            int iP6 = p(this.f31201c + this.f31199a);
            i(h(iP6 - i11), iP6);
        }
        this.f31201c -= i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(@NotNull Collection<?> elements) {
        int iP;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f31200b.length != 0) {
            int iP2 = p(this.f31201c + this.f31199a);
            int i10 = this.f31199a;
            if (i10 < iP2) {
                iP = i10;
                while (i10 < iP2) {
                    Object obj = this.f31200b[i10];
                    if (elements.contains(obj)) {
                        this.f31200b[iP] = obj;
                        iP++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                l.j(iP, iP2, this.f31200b);
            } else {
                int length = this.f31200b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f31200b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.f31200b[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iP = p(i11);
                for (int i12 = 0; i12 < iP2; i12++) {
                    Object[] objArr2 = this.f31200b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.f31200b[iP] = obj3;
                        iP = g(iP);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                q();
                this.f31201c = h(iP - this.f31199a);
            }
        }
        return z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int index, E element) {
        AbstractList.Companion aVar = AbstractList.INSTANCE;
        int i10 = this.f31201c;
        aVar.getClass();
        AbstractList.Companion.a(index, i10);
        int iP = p(this.f31199a + index);
        Object[] objArr = this.f31200b;
        E e10 = (E) objArr[iP];
        objArr[iP] = element;
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final Object[] toArray() {
        return toArray(new Object[getF10762b()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        int i10 = this.f31201c;
        if (length < i10) {
            Intrinsics.checkNotNullParameter(array, "reference");
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), i10);
            Intrinsics.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (T[]) ((Object[]) objNewInstance);
        }
        int iP = p(this.f31201c + this.f31199a);
        int i11 = this.f31199a;
        if (i11 < iP) {
            l.g(this.f31200b, i11, array, iP, 2);
        } else if (!isEmpty()) {
            Object[] objArr = this.f31200b;
            l.e(objArr, 0, array, this.f31199a, objArr.length);
            Object[] objArr2 = this.f31200b;
            l.e(objArr2, objArr2.length - this.f31199a, array, 0, iP);
        }
        int i12 = this.f31201c;
        Intrinsics.checkNotNullParameter(array, "array");
        if (i12 < array.length) {
            array[i12] = null;
        }
        return array;
    }
}
