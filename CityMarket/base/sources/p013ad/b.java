package p013ad;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.AbstractMutableList;
import p174kotlin.collections.l;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010)\n\u0000\n\u0002\u0010+\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0000\u0018\u0000 Q*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\u00060\u0006j\u0002`\u0007:\u0003QRSB\u0013\bF\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0086\u0080\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u0082\u0080\u0004J\n\u0010\u0019\u001a\u00020\u0011H\u0096\u0080\u0004J\u0017\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\tH\u0096\u0082\u0004¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0082\b¢\u0006\u0002\u0010\u001fJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u0010!J\u0017\u0010\"\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u0010!J\u0010\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0096\u0082\u0004J\u0010\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0096\u0080\u0004J\u0018\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000&2\u0006\u0010\u001b\u001a\u00020\tH\u0096\u0080\u0004J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0080\b¢\u0006\u0002\u0010(J\u001f\u0010'\u001a\u00020)2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u0010*J\u0018\u0010+\u001a\u00020\u00112\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0096\u0080\bJ \u0010+\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\t2\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0096\u0080\bJ\n\u0010.\u001a\u00020)H\u0096\u0080\u0004J\u0017\u0010/\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\tH\u0097\u0080\b¢\u0006\u0002\u0010\u001cJ\u0017\u00100\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0080\b¢\u0006\u0002\u0010(J\u0018\u00101\u001a\u00020\u00112\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0096\u0080\bJ\u0018\u00102\u001a\u00020\u00112\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0096\u0080\bJ \u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u00104\u001a\u00020\t2\u0006\u00105\u001a\u00020\tH\u0096\u0080\u0004J'\u00106\u001a\b\u0012\u0004\u0012\u0002H70\r\"\u0004\b\u0001\u001072\f\u00108\u001a\b\u0012\u0004\u0012\u0002H70\rH\u0016¢\u0006\u0002\u00109J\u0015\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\rH\u0016¢\u0006\u0002\u0010:J\u0014\u0010;\u001a\u00020\u00112\b\u0010<\u001a\u0004\u0018\u00010\u0015H\u0096\u0082\u0004J\n\u0010=\u001a\u00020\tH\u0096\u0080\u0004J\n\u0010>\u001a\u00020?H\u0096\u0080\u0004J\n\u0010@\u001a\u00020)H\u0082\u0080\u0004J\n\u0010A\u001a\u00020)H\u0082\u0080\u0004J\u0012\u0010B\u001a\u00020)2\u0006\u0010C\u001a\u00020\tH\u0082\u0080\u0004J\u0012\u0010D\u001a\u00020)2\u0006\u0010E\u001a\u00020\tH\u0082\u0080\u0004J\u0016\u0010F\u001a\u00020\u00112\n\u0010<\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0082\u0080\u0004J\u001a\u0010G\u001a\u00020)2\u0006\u0010H\u001a\u00020\t2\u0006\u0010C\u001a\u00020\tH\u0082\u0080\u0004J\u001f\u0010I\u001a\u00020)2\u0006\u0010H\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00028\u0000H\u0082\u0080\u0004¢\u0006\u0002\u0010*J(\u0010J\u001a\u00020)2\u0006\u0010H\u001a\u00020\t2\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000-2\u0006\u0010C\u001a\u00020\tH\u0082\u0080\u0004J\u0017\u0010K\u001a\u00028\u00002\u0006\u0010H\u001a\u00020\tH\u0082\u0080\u0004¢\u0006\u0002\u0010\u001cJ\u001a\u0010L\u001a\u00020)2\u0006\u0010M\u001a\u00020\t2\u0006\u0010N\u001a\u00020\tH\u0082\u0080\u0004J0\u0010O\u001a\u00020\t2\u0006\u0010M\u001a\u00020\t2\u0006\u0010N\u001a\u00020\t2\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000-2\u0006\u0010P\u001a\u00020\u0011H\u0082\u0080\u0004R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX\u0082\u008e\b¢\u0006\u0004\n\u0002\u0010\u000eR\u000f\u0010\u000f\u001a\u00020\tX\u0082\u008e\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0010\u001a\u00020\u0011X\u0082\u008e\b¢\u0006\u0002\n\u0000R\u0015\u0010\u0016\u001a\u00020\t8VX\u0096\u0084\b¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006T"}, d2 = {"Lkotlin/collections/builders/ListBuilder;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "initialCapacity", "", "<init>", "(I)V", "backing", "", "[Ljava/lang/Object;", "length", "isReadOnly", "", "build", "", "writeReplace", "", "size", "getSize", "()I", "isEmpty", "get", "index", "(I)Ljava/lang/Object;", "set", "element", "(ILjava/lang/Object;)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "iterator", "", "listIterator", "", "add", "(Ljava/lang/Object;)Z", "", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "removeAt", "remove", "removeAll", "retainAll", "subList", "fromIndex", "toIndex", "toArray", "T", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "equals", "other", "hashCode", "toString", "", "registerModification", "checkIsMutable", "ensureExtraCapacity", "n", "ensureCapacityInternal", "minCapacity", "contentEquals", "insertAtInternal", "i", "addAtInternal", "addAllInternal", "removeAtInternal", "removeRangeInternal", "rangeOffset", "rangeLength", "retainOrRemoveAllInternal", "retain", "Companion", "Itr", "BuilderSubList", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final C0149b f10759d = new C0149b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final b f10760e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public E[] f10761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10763c;

    /* JADX INFO: compiled from: ListBuilder.kt */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010)\n\u0000\n\u0002\u0010+\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\f\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\u00060\u0006j\u0002`\u0007:\u0001TBE\bF\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0000\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\n\u0010\u0013\u001a\u00020\u0014H\u0082\u0080\u0004J\u0012\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0082\u0080\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u0096\u0080\u0004J\u0017\u0010\u001e\u001a\u00028\u00012\u0006\u0010\u001f\u001a\u00020\u000bH\u0096\u0082\u0004¢\u0006\u0002\u0010 J\u001f\u0010!\u001a\u00028\u00012\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00028\u0001H\u0096\u0082\b¢\u0006\u0002\u0010#J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00028\u0001H\u0096\u0080\u0004¢\u0006\u0002\u0010%J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00028\u0001H\u0096\u0080\u0004¢\u0006\u0002\u0010%J\u0010\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010(H\u0096\u0082\u0004J\u0010\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010*H\u0096\u0080\u0004J\u0018\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010*2\u0006\u0010\u001f\u001a\u00020\u000bH\u0096\u0080\u0004J\u0017\u0010+\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00028\u0001H\u0096\u0080\b¢\u0006\u0002\u0010,J\u001f\u0010+\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00028\u0001H\u0096\u0080\u0004¢\u0006\u0002\u0010-J\u0018\u0010.\u001a\u00020\u001d2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u000100H\u0096\u0080\bJ \u0010.\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u000100H\u0096\u0080\bJ\n\u00101\u001a\u00020\u0016H\u0096\u0080\u0004J\u0017\u00102\u001a\u00028\u00012\u0006\u0010\u001f\u001a\u00020\u000bH\u0097\u0080\b¢\u0006\u0002\u0010 J\u0017\u00103\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00028\u0001H\u0096\u0080\b¢\u0006\u0002\u0010,J\u0018\u00104\u001a\u00020\u001d2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u000100H\u0096\u0080\bJ\u0018\u00105\u001a\u00020\u001d2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u000100H\u0096\u0080\bJ \u00106\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000bH\u0096\u0080\u0004J'\u00109\u001a\b\u0012\u0004\u0012\u0002H:0\t\"\u0004\b\u0002\u0010:2\f\u0010;\u001a\b\u0012\u0004\u0012\u0002H:0\tH\u0016¢\u0006\u0002\u0010<J\u0015\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\tH\u0016¢\u0006\u0002\u0010=J\u0014\u0010>\u001a\u00020\u001d2\b\u0010?\u001a\u0004\u0018\u00010\u0014H\u0096\u0082\u0004J\n\u0010@\u001a\u00020\u000bH\u0096\u0080\u0004J\n\u0010A\u001a\u00020BH\u0096\u0080\u0004J\n\u0010C\u001a\u00020\u0016H\u0082\u0080\u0004J\n\u0010D\u001a\u00020\u0016H\u0082\u0080\u0004J\n\u0010E\u001a\u00020\u0016H\u0082\u0080\u0004J\u0016\u0010H\u001a\u00020\u001d2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030IH\u0082\u0080\u0004J\u001f\u0010J\u001a\u00020\u00162\u0006\u0010K\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00028\u0001H\u0082\u0080\u0004¢\u0006\u0002\u0010-J(\u0010L\u001a\u00020\u00162\u0006\u0010K\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u0001002\u0006\u0010M\u001a\u00020\u000bH\u0082\u0080\u0004J\u0017\u0010N\u001a\u00028\u00012\u0006\u0010K\u001a\u00020\u000bH\u0082\u0080\u0004¢\u0006\u0002\u0010 J\u001a\u0010O\u001a\u00020\u00162\u0006\u0010P\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020\u000bH\u0082\u0080\u0004J0\u0010R\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u0001002\u0006\u0010S\u001a\u00020\u001dH\u0082\u0080\u0004R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\tX\u0082\u008e\b¢\u0006\u0004\n\u0002\u0010\u0012R\u000f\u0010\n\u001a\u00020\u000bX\u0082\u0084\b¢\u0006\u0002\n\u0000R\u000f\u0010\f\u001a\u00020\u000bX\u0082\u008e\b¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0000X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u000fX\u0082\u0084\b¢\u0006\u0002\n\u0000R\u0015\u0010\u0019\u001a\u00020\u000b8VX\u0096\u0084\b¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010F\u001a\u00020\u001d8BX\u0082\u0084\b¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006U"}, d2 = {"Lkotlin/collections/builders/ListBuilder$BuilderSubList;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "backing", "", "offset", "", "length", "parent", "root", "Lkotlin/collections/builders/ListBuilder;", "<init>", "([Ljava/lang/Object;IILkotlin/collections/builders/ListBuilder$BuilderSubList;Lkotlin/collections/builders/ListBuilder;)V", "[Ljava/lang/Object;", "writeReplace", "", "readObject", "", "input", "Ljava/io/ObjectInputStream;", "size", "getSize", "()I", "isEmpty", "", "get", "index", "(I)Ljava/lang/Object;", "set", "element", "(ILjava/lang/Object;)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "iterator", "", "listIterator", "", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "removeAt", "remove", "removeAll", "retainAll", "subList", "fromIndex", "toIndex", "toArray", "T", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "equals", "other", "hashCode", "toString", "", "registerModification", "checkForComodification", "checkIsMutable", "isReadOnly", "()Z", "contentEquals", "", "addAtInternal", "i", "addAllInternal", "n", "removeAtInternal", "removeRangeInternal", "rangeOffset", "rangeLength", "retainOrRemoveAllInternal", "retain", "Itr", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public E[] f10764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final a<E> f10767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final b<E> f10768e;

        /* JADX INFO: renamed from: ad.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ListBuilder.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\bF\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\u000b\u001a\u00020\fH\u0096\u0080\u0004J\n\u0010\r\u001a\u00020\fH\u0096\u0082\u0004J\n\u0010\u000e\u001a\u00020\u0006H\u0096\u0080\u0004J\n\u0010\u000f\u001a\u00020\u0006H\u0096\u0080\u0004J\u000f\u0010\u0010\u001a\u00028\u0002H\u0096\u0080\u0004¢\u0006\u0002\u0010\u0011J\u000f\u0010\u0012\u001a\u00028\u0002H\u0096\u0082\u0004¢\u0006\u0002\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u0002H\u0096\u0080\u0004¢\u0006\u0002\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u0002H\u0096\u0080\u0004¢\u0006\u0002\u0010\u0016J\n\u0010\u0018\u001a\u00020\u0014H\u0096\u0080\u0004J\n\u0010\u0019\u001a\u00020\u0014H\u0082\u0080\u0004R\u0015\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0005\u001a\u00020\u0006X\u0082\u008e\b¢\u0006\u0002\n\u0000R\u000f\u0010\t\u001a\u00020\u0006X\u0082\u008e\b¢\u0006\u0002\n\u0000R\u000f\u0010\n\u001a\u00020\u0006X\u0082\u008e\b¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lkotlin/collections/builders/ListBuilder$BuilderSubList$Itr;", "E", "", "list", "Lkotlin/collections/builders/ListBuilder$BuilderSubList;", "index", "", "<init>", "(Lkotlin/collections/builders/ListBuilder$BuilderSubList;I)V", "lastIndex", "expectedModCount", "hasPrevious", "", "hasNext", "previousIndex", "nextIndex", "previous", "()Ljava/lang/Object;", "next", "set", "", "element", "(Ljava/lang/Object;)V", "add", "remove", "checkForComodification", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class C0148a<E> implements ListIterator<E>, p219nd.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final a<E> f10769a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f10770b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f10771c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f10772d;

            public C0148a(@NotNull a<E> list, int i10) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.f10769a = list;
                this.f10770b = i10;
                this.f10771c = -1;
                this.f10772d = ((AbstractList) list).modCount;
            }

            @Override // java.util.ListIterator
            public final void add(E element) {
                b();
                int i10 = this.f10770b;
                this.f10770b = i10 + 1;
                a<E> aVar = this.f10769a;
                aVar.add(i10, element);
                this.f10771c = -1;
                this.f10772d = ((AbstractList) aVar).modCount;
            }

            public final void b() {
                if (((AbstractList) this.f10769a.f10768e).modCount != this.f10772d) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                return this.f10770b < this.f10769a.f10766c;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return this.f10770b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final E next() {
                b();
                int i10 = this.f10770b;
                a<E> aVar = this.f10769a;
                if (i10 >= aVar.f10766c) {
                    throw new NoSuchElementException();
                }
                this.f10770b = i10 + 1;
                this.f10771c = i10;
                return aVar.f10764a[aVar.f10765b + i10];
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return this.f10770b;
            }

            @Override // java.util.ListIterator
            public final E previous() {
                b();
                int i10 = this.f10770b;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.f10770b = i11;
                this.f10771c = i11;
                a<E> aVar = this.f10769a;
                return aVar.f10764a[aVar.f10765b + i11];
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return this.f10770b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                b();
                int i10 = this.f10771c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                a<E> aVar = this.f10769a;
                aVar.c(i10);
                this.f10770b = this.f10771c;
                this.f10771c = -1;
                this.f10772d = ((AbstractList) aVar).modCount;
            }

            @Override // java.util.ListIterator
            public final void set(E element) {
                b();
                int i10 = this.f10771c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f10769a.set(i10, element);
            }
        }

        public a(@NotNull E[] backing, int i10, int i11, @Nullable a<E> aVar, @NotNull b<E> root) {
            Intrinsics.checkNotNullParameter(backing, "backing");
            Intrinsics.checkNotNullParameter(root, "root");
            this.f10764a = backing;
            this.f10765b = i10;
            this.f10766c = i11;
            this.f10767d = aVar;
            this.f10768e = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int index, E element) {
            i();
            h();
            p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
            int i10 = this.f10766c;
            aVar.getClass();
            p174kotlin.collections.AbstractList.Companion.b(index, i10);
            g(this.f10765b + index, element);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(E element) {
            i();
            h();
            g(this.f10765b + this.f10766c, element);
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int index, @NotNull Collection<? extends E> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            i();
            h();
            p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
            int i10 = this.f10766c;
            aVar.getClass();
            p174kotlin.collections.AbstractList.Companion.b(index, i10);
            int size = elements.size();
            e(this.f10765b + index, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(@NotNull Collection<? extends E> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            i();
            h();
            int size = elements.size();
            e(this.f10765b + this.f10766c, elements, size);
            return size > 0;
        }

        @Override // p174kotlin.collections.AbstractMutableList
        /* JADX INFO: renamed from: b */
        public final int getF10762b() {
            h();
            return this.f10766c;
        }

        @Override // p174kotlin.collections.AbstractMutableList
        public final E c(int i10) {
            i();
            h();
            p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
            int i11 = this.f10766c;
            aVar.getClass();
            p174kotlin.collections.AbstractList.Companion.a(i10, i11);
            return p(this.f10765b + i10);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            i();
            h();
            q(this.f10765b, this.f10766c);
        }

        public final void e(int i10, Collection<? extends E> collection, int i11) {
            ((AbstractList) this).modCount++;
            b<E> bVar = this.f10768e;
            a<E> aVar = this.f10767d;
            if (aVar != null) {
                aVar.e(i10, collection, i11);
            } else {
                b bVar2 = b.f10760e;
                bVar.e(i10, collection, i11);
            }
            this.f10764a = bVar.f10761a;
            this.f10766c += i11;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(@Nullable Object other) {
            h();
            if (other != this) {
                if (other instanceof List) {
                    if (p013ad.c.a(this.f10764a, this.f10765b, this.f10766c, (List) other)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final void g(int i10, E e10) {
            ((AbstractList) this).modCount++;
            b<E> bVar = this.f10768e;
            a<E> aVar = this.f10767d;
            if (aVar != null) {
                aVar.g(i10, e10);
            } else {
                b bVar2 = b.f10760e;
                bVar.g(i10, e10);
            }
            this.f10764a = bVar.f10761a;
            this.f10766c++;
        }

        @Override // java.util.AbstractList, java.util.List
        public final E get(int index) {
            h();
            p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
            int i10 = this.f10766c;
            aVar.getClass();
            p174kotlin.collections.AbstractList.Companion.a(index, i10);
            return this.f10764a[this.f10765b + index];
        }

        public final void h() {
            if (((AbstractList) this.f10768e).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            h();
            E[] eArr = this.f10764a;
            int i10 = this.f10766c;
            int iHashCode = 1;
            for (int i11 = 0; i11 < i10; i11++) {
                E e10 = eArr[this.f10765b + i11];
                iHashCode = (iHashCode * 31) + (e10 != null ? e10.hashCode() : 0);
            }
            return iHashCode;
        }

        public final void i() {
            if (this.f10768e.f10763c) {
                throw new UnsupportedOperationException();
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object element) {
            h();
            for (int i10 = 0; i10 < this.f10766c; i10++) {
                if (Intrinsics.a(this.f10764a[this.f10765b + i10], element)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            h();
            return this.f10766c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        @NotNull
        public final Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object element) {
            h();
            for (int i10 = this.f10766c - 1; i10 >= 0; i10--) {
                if (Intrinsics.a(this.f10764a[this.f10765b + i10], element)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        @NotNull
        public final ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        @NotNull
        public final ListIterator<E> listIterator(int index) {
            h();
            p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
            int i10 = this.f10766c;
            aVar.getClass();
            p174kotlin.collections.AbstractList.Companion.b(index, i10);
            return new C0148a(this, index);
        }

        public final E p(int i10) {
            E eP;
            ((AbstractList) this).modCount++;
            a<E> aVar = this.f10767d;
            if (aVar != null) {
                eP = aVar.p(i10);
            } else {
                b bVar = b.f10760e;
                eP = this.f10768e.p(i10);
            }
            this.f10766c--;
            return eP;
        }

        public final void q(int i10, int i11) {
            if (i11 > 0) {
                ((AbstractList) this).modCount++;
            }
            a<E> aVar = this.f10767d;
            if (aVar != null) {
                aVar.q(i10, i11);
            } else {
                b bVar = b.f10760e;
                this.f10768e.q(i10, i11);
            }
            this.f10766c -= i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(Object element) {
            i();
            h();
            int iIndexOf = indexOf(element);
            if (iIndexOf >= 0) {
                c(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean removeAll(@NotNull Collection<?> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            i();
            h();
            return s(this.f10765b, this.f10766c, elements, false) > 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean retainAll(@NotNull Collection<?> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            i();
            h();
            return s(this.f10765b, this.f10766c, elements, true) > 0;
        }

        public final int s(int i10, int i11, Collection<? extends E> collection, boolean z10) {
            int iS;
            a<E> aVar = this.f10767d;
            if (aVar != null) {
                iS = aVar.s(i10, i11, collection, z10);
            } else {
                b bVar = b.f10760e;
                iS = this.f10768e.s(i10, i11, collection, z10);
            }
            if (iS > 0) {
                ((AbstractList) this).modCount++;
            }
            this.f10766c -= iS;
            return iS;
        }

        @Override // java.util.AbstractList, java.util.List
        public final E set(int index, E element) {
            i();
            h();
            p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
            int i10 = this.f10766c;
            aVar.getClass();
            p174kotlin.collections.AbstractList.Companion.a(index, i10);
            E[] eArr = this.f10764a;
            int i11 = this.f10765b + index;
            E e10 = eArr[i11];
            eArr[i11] = element;
            return e10;
        }

        @Override // java.util.AbstractList, java.util.List
        @NotNull
        public final List<E> subList(int fromIndex, int toIndex) {
            p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
            int i10 = this.f10766c;
            aVar.getClass();
            p174kotlin.collections.AbstractList.Companion.c(fromIndex, toIndex, i10);
            return new a(this.f10764a, this.f10765b + fromIndex, toIndex - fromIndex, this, this.f10768e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        @NotNull
        public final Object[] toArray() {
            h();
            E[] eArr = this.f10764a;
            int i10 = this.f10766c;
            int i11 = this.f10765b;
            return l.i(i11, i10 + i11, eArr);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        @NotNull
        public final <T> T[] toArray(@NotNull T[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            h();
            int length = array.length;
            int i10 = this.f10766c;
            int i11 = this.f10765b;
            if (length < i10) {
                T[] tArr = (T[]) Arrays.copyOfRange(this.f10764a, i11, i10 + i11, array.getClass());
                Intrinsics.checkNotNullExpressionValue(tArr, "copyOfRange(...)");
                return tArr;
            }
            l.e(this.f10764a, 0, array, i11, i10 + i11);
            int i12 = this.f10766c;
            Intrinsics.checkNotNullParameter(array, "array");
            if (i12 < array.length) {
                array[i12] = null;
            }
            return array;
        }

        @Override // java.util.AbstractCollection
        @NotNull
        public final String toString() {
            h();
            return p013ad.c.b(this.f10764a, this.f10765b, this.f10766c, this);
        }
    }

    /* JADX INFO: renamed from: ad.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ListBuilder.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0084\b¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lkotlin/collections/builders/ListBuilder$Companion;", "", "<init>", "()V", "Empty", "Lkotlin/collections/builders/ListBuilder;", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class C0149b {
        private C0149b() {
        }

        public /* synthetic */ C0149b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ListBuilder.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\bF\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\u000b\u001a\u00020\fH\u0096\u0080\u0004J\n\u0010\r\u001a\u00020\fH\u0096\u0082\u0004J\n\u0010\u000e\u001a\u00020\u0006H\u0096\u0080\u0004J\n\u0010\u000f\u001a\u00020\u0006H\u0096\u0080\u0004J\u000f\u0010\u0010\u001a\u00028\u0001H\u0096\u0080\u0004¢\u0006\u0002\u0010\u0011J\u000f\u0010\u0012\u001a\u00028\u0001H\u0096\u0082\u0004¢\u0006\u0002\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u0001H\u0096\u0080\u0004¢\u0006\u0002\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u0001H\u0096\u0080\u0004¢\u0006\u0002\u0010\u0016J\n\u0010\u0018\u001a\u00020\u0014H\u0096\u0080\u0004J\n\u0010\u0019\u001a\u00020\u0014H\u0082\u0080\u0004R\u0015\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0005\u001a\u00020\u0006X\u0082\u008e\b¢\u0006\u0002\n\u0000R\u000f\u0010\t\u001a\u00020\u0006X\u0082\u008e\b¢\u0006\u0002\n\u0000R\u000f\u0010\n\u001a\u00020\u0006X\u0082\u008e\b¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lkotlin/collections/builders/ListBuilder$Itr;", "E", "", "list", "Lkotlin/collections/builders/ListBuilder;", "index", "", "<init>", "(Lkotlin/collections/builders/ListBuilder;I)V", "lastIndex", "expectedModCount", "hasPrevious", "", "hasNext", "previousIndex", "nextIndex", "previous", "()Ljava/lang/Object;", "next", "set", "", "element", "(Ljava/lang/Object;)V", "add", "remove", "checkForComodification", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class c<E> implements ListIterator<E>, p219nd.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final b<E> f10773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10776d;

        public c(@NotNull b<E> list, int i10) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.f10773a = list;
            this.f10774b = i10;
            this.f10775c = -1;
            this.f10776d = ((AbstractList) list).modCount;
        }

        @Override // java.util.ListIterator
        public final void add(E element) {
            b();
            int i10 = this.f10774b;
            this.f10774b = i10 + 1;
            b<E> bVar = this.f10773a;
            bVar.add(i10, element);
            this.f10775c = -1;
            this.f10776d = ((AbstractList) bVar).modCount;
        }

        public final void b() {
            if (((AbstractList) this.f10773a).modCount != this.f10776d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f10774b < this.f10773a.f10762b;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f10774b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final E next() {
            b();
            int i10 = this.f10774b;
            b<E> bVar = this.f10773a;
            if (i10 >= bVar.f10762b) {
                throw new NoSuchElementException();
            }
            this.f10774b = i10 + 1;
            this.f10775c = i10;
            return bVar.f10761a[i10];
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f10774b;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            b();
            int i10 = this.f10774b;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.f10774b = i11;
            this.f10775c = i11;
            return this.f10773a.f10761a[i11];
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f10774b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            b();
            int i10 = this.f10775c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            b<E> bVar = this.f10773a;
            bVar.c(i10);
            this.f10774b = this.f10775c;
            this.f10775c = -1;
            this.f10776d = ((AbstractList) bVar).modCount;
        }

        @Override // java.util.ListIterator
        public final void set(E element) {
            b();
            int i10 = this.f10775c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f10773a.set(i10, element);
        }
    }

    static {
        b bVar = new b(0);
        bVar.f10763c = true;
        f10760e = bVar;
    }

    public b() {
        this(0, 1, null);
    }

    public b(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f10761a = (E[]) new Object[i10];
    }

    public /* synthetic */ b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int index, E element) {
        h();
        p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
        int i10 = this.f10762b;
        aVar.getClass();
        p174kotlin.collections.AbstractList.Companion.b(index, i10);
        ((AbstractList) this).modCount++;
        i(index, 1);
        this.f10761a[index] = element;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E element) {
        h();
        int i10 = this.f10762b;
        ((AbstractList) this).modCount++;
        i(i10, 1);
        this.f10761a[i10] = element;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int index, @NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        h();
        p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
        int i10 = this.f10762b;
        aVar.getClass();
        p174kotlin.collections.AbstractList.Companion.b(index, i10);
        int size = elements.size();
        e(index, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        h();
        int size = elements.size();
        e(this.f10762b, elements, size);
        return size > 0;
    }

    @Override // p174kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getF10762b() {
        return this.f10762b;
    }

    @Override // p174kotlin.collections.AbstractMutableList
    public final E c(int i10) {
        h();
        p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
        int i11 = this.f10762b;
        aVar.getClass();
        p174kotlin.collections.AbstractList.Companion.a(i10, i11);
        return p(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        q(0, this.f10762b);
    }

    public final void e(int i10, Collection<? extends E> collection, int i11) {
        ((AbstractList) this).modCount++;
        i(i10, i11);
        Iterator<? extends E> it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f10761a[i10 + i12] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(@Nullable Object other) {
        if (other != this) {
            if (!(other instanceof List)) {
                return false;
            }
            if (!p013ad.c.a(this.f10761a, 0, this.f10762b, (List) other)) {
                return false;
            }
        }
        return true;
    }

    public final void g(int i10, E e10) {
        ((AbstractList) this).modCount++;
        i(i10, 1);
        this.f10761a[i10] = e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int index) {
        p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
        int i10 = this.f10762b;
        aVar.getClass();
        p174kotlin.collections.AbstractList.Companion.a(index, i10);
        return this.f10761a[index];
    }

    public final void h() {
        if (this.f10763c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        E[] eArr = this.f10761a;
        int i10 = this.f10762b;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            E e10 = eArr[i11];
            iHashCode = (iHashCode * 31) + (e10 != null ? e10.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i10, int i11) {
        int i12 = this.f10762b + i11;
        if (i12 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.f10761a;
        if (i12 > eArr.length) {
            p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
            int length = eArr.length;
            aVar.getClass();
            int iD = p174kotlin.collections.AbstractList.Companion.d(length, i12);
            E[] eArr2 = this.f10761a;
            Intrinsics.checkNotNullParameter(eArr2, "<this>");
            E[] eArr3 = (E[]) Arrays.copyOf(eArr2, iD);
            Intrinsics.checkNotNullExpressionValue(eArr3, "copyOf(...)");
            this.f10761a = eArr3;
        }
        E[] eArr4 = this.f10761a;
        l.e(eArr4, i10 + i11, eArr4, i10, this.f10762b);
        this.f10762b += i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object element) {
        for (int i10 = 0; i10 < this.f10762b; i10++) {
            if (Intrinsics.a(this.f10761a[i10], element)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f10762b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public final Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object element) {
        for (int i10 = this.f10762b - 1; i10 >= 0; i10--) {
            if (Intrinsics.a(this.f10761a[i10], element)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public final ListIterator<E> listIterator(int index) {
        p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
        int i10 = this.f10762b;
        aVar.getClass();
        p174kotlin.collections.AbstractList.Companion.b(index, i10);
        return new c(this, index);
    }

    public final E p(int i10) {
        ((AbstractList) this).modCount++;
        E[] eArr = this.f10761a;
        E e10 = eArr[i10];
        l.e(eArr, i10, eArr, i10 + 1, this.f10762b);
        E[] eArr2 = this.f10761a;
        int i11 = this.f10762b - 1;
        Intrinsics.checkNotNullParameter(eArr2, "<this>");
        eArr2[i11] = null;
        this.f10762b--;
        return e10;
    }

    public final void q(int i10, int i11) {
        if (i11 > 0) {
            ((AbstractList) this).modCount++;
        }
        E[] eArr = this.f10761a;
        l.e(eArr, i10, eArr, i10 + i11, this.f10762b);
        E[] eArr2 = this.f10761a;
        int i12 = this.f10762b;
        p013ad.c.c(i12 - i11, i12, eArr2);
        this.f10762b -= i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object element) {
        h();
        int iIndexOf = indexOf(element);
        if (iIndexOf >= 0) {
            c(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(@NotNull Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        h();
        return s(0, this.f10762b, elements, false) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(@NotNull Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        h();
        return s(0, this.f10762b, elements, true) > 0;
    }

    public final int s(int i10, int i11, Collection<? extends E> collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f10761a[i14]) == z10) {
                E[] eArr = this.f10761a;
                i12++;
                eArr[i13 + i10] = eArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        E[] eArr2 = this.f10761a;
        l.e(eArr2, i10 + i13, eArr2, i11 + i10, this.f10762b);
        E[] eArr3 = this.f10761a;
        int i16 = this.f10762b;
        p013ad.c.c(i16 - i15, i16, eArr3);
        if (i15 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f10762b -= i15;
        return i15;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int index, E element) {
        h();
        p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
        int i10 = this.f10762b;
        aVar.getClass();
        p174kotlin.collections.AbstractList.Companion.a(index, i10);
        E[] eArr = this.f10761a;
        E e10 = eArr[index];
        eArr[index] = element;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public final List<E> subList(int fromIndex, int toIndex) {
        p174kotlin.collections.AbstractList.Companion aVar = p174kotlin.collections.AbstractList.INSTANCE;
        int i10 = this.f10762b;
        aVar.getClass();
        p174kotlin.collections.AbstractList.Companion.c(fromIndex, toIndex, i10);
        return new a(this.f10761a, fromIndex, toIndex - fromIndex, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final Object[] toArray() {
        return l.i(0, this.f10762b, this.f10761a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        int i10 = this.f10762b;
        if (length < i10) {
            T[] tArr = (T[]) Arrays.copyOfRange(this.f10761a, 0, i10, array.getClass());
            Intrinsics.checkNotNullExpressionValue(tArr, "copyOfRange(...)");
            return tArr;
        }
        l.e(this.f10761a, 0, array, 0, i10);
        int i11 = this.f10762b;
        Intrinsics.checkNotNullParameter(array, "array");
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    @NotNull
    public final String toString() {
        return p013ad.c.b(this.f10761a, 0, this.f10762b, this);
    }
}
