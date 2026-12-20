package p013ad;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.AbstractList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010&\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u0084\u0001*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u00060\u0004j\u0002`\u0005:\f\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001BG\bB\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010B\t\bV¢\u0006\u0004\b\u000f\u0010\u0011B\u0011\bV\u0012\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0013J\u0016\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010&H\u0086\u0080\u0004J\n\u0010'\u001a\u00020(H\u0082\u0080\u0004J\u0012\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0082\u0080\u0004J\n\u0010-\u001a\u00020!H\u0096\u0080\u0004J\u0017\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u00100J\u0017\u00101\u001a\u00020!2\u0006\u0010\u0017\u001a\u00028\u0001H\u0096\u0080\u0004¢\u0006\u0002\u00100J\u0019\u00102\u001a\u0004\u0018\u00018\u00012\u0006\u0010/\u001a\u00028\u0000H\u0096\u0082\u0004¢\u0006\u0002\u00103J!\u00104\u001a\u0004\u0018\u00018\u00012\u0006\u0010/\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0001H\u0096\u0080\b¢\u0006\u0002\u00105J \u00106\u001a\u00020*2\u0014\u00107\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010&H\u0096\u0080\u0004J\u0019\u00108\u001a\u0004\u0018\u00018\u00012\u0006\u0010/\u001a\u00028\u0000H\u0096\u0080\b¢\u0006\u0002\u00103J\n\u00109\u001a\u00020*H\u0096\u0080\u0004J\u0014\u0010E\u001a\u00020!2\b\u0010F\u001a\u0004\u0018\u00010(H\u0096\u0082\u0004J\n\u0010G\u001a\u00020\rH\u0096\u0080\u0004J\n\u0010H\u001a\u00020IH\u0096\u0080\u0004J\n\u0010N\u001a\u00020*H\u0082\u0080\u0004J\u000f\u0010O\u001a\u00020*H\u0080\u0080\u0004¢\u0006\u0002\bPJ\u0012\u0010Q\u001a\u00020*2\u0006\u0010R\u001a\u00020\rH\u0082\u0080\u0004J\u0012\u0010S\u001a\u00020!2\u0006\u0010T\u001a\u00020\rH\u0082\u0080\u0004J\u0012\u0010U\u001a\u00020*2\u0006\u0010V\u001a\u00020\rH\u0082\u0080\u0004J\u0015\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0082\u0080\u0004¢\u0006\u0002\u0010XJ\u0017\u0010Y\u001a\u00020\r2\u0006\u0010/\u001a\u00028\u0000H\u0082\u0080\u0004¢\u0006\u0002\u0010ZJ\u0012\u0010[\u001a\u00020*2\u0006\u0010\\\u001a\u00020!H\u0082\u0080\u0004J\u0012\u0010]\u001a\u00020*2\u0006\u0010^\u001a\u00020\rH\u0082\u0080\u0004J\u0012\u0010_\u001a\u00020!2\u0006\u0010`\u001a\u00020\rH\u0082\u0080\u0004J\u0017\u0010a\u001a\u00020\r2\u0006\u0010/\u001a\u00028\u0000H\u0082\u0080\u0004¢\u0006\u0002\u0010ZJ\u0017\u0010b\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00028\u0001H\u0082\u0080\u0004¢\u0006\u0002\u0010ZJ\u0019\u0010c\u001a\u00020\r2\u0006\u0010/\u001a\u00028\u0000H\u0080\u0080\u0004¢\u0006\u0004\bd\u0010ZJ\u0019\u0010e\u001a\u00020!2\u0006\u0010/\u001a\u00028\u0000H\u0080\u0080\u0004¢\u0006\u0004\bf\u00100J\u0012\u0010g\u001a\u00020*2\u0006\u0010h\u001a\u00020\rH\u0082\u0080\u0004J\u0012\u0010i\u001a\u00020*2\u0006\u0010j\u001a\u00020\rH\u0082\u0080\u0004J#\u0010k\u001a\u00020!2\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010mH\u0080\u0080\u0004¢\u0006\u0002\bnJ\u001a\u0010o\u001a\u00020!2\u000e\u0010F\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030&H\u0082\u0080\u0004J\u001b\u0010p\u001a\u00020!2\n\u0010q\u001a\u0006\u0012\u0002\b\u00030rH\u0080\u0080\u0004¢\u0006\u0002\bsJ\u001e\u0010t\u001a\u00020!2\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010mH\u0082\u0080\u0004J$\u0010u\u001a\u00020!2\u0018\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010m0rH\u0083\u0080\bJ#\u0010v\u001a\u00020!2\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010mH\u0080\u0080\u0004¢\u0006\u0002\bwJ\u0019\u0010x\u001a\u00020!2\u0006\u0010y\u001a\u00028\u0001H\u0080\u0080\u0004¢\u0006\u0004\bz\u00100J\u001b\u0010{\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010|H\u0080\u0080\u0004¢\u0006\u0002\b}J\u001c\u0010~\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u007fH\u0080\u0080\u0004¢\u0006\u0003\b\u0080\u0001J\u001e\u0010\u0081\u0001\u001a\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0082\u0001H\u0080\u0080\u0004¢\u0006\u0003\b\u0083\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u008e\b¢\u0006\u0004\n\u0002\u0010\u0014R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007X\u0082\u008e\b¢\u0006\u0004\n\u0002\u0010\u0014R\u000f\u0010\t\u001a\u00020\nX\u0082\u008e\b¢\u0006\u0002\n\u0000R\u000f\u0010\u000b\u001a\u00020\nX\u0082\u008e\b¢\u0006\u0002\n\u0000R\u000f\u0010\f\u001a\u00020\rX\u0082\u008e\b¢\u0006\u0002\n\u0000R\u000f\u0010\u000e\u001a\u00020\rX\u0082\u008e\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0015\u001a\u00020\rX\u0082\u008e\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0016\u001a\u00020\rX\u0082\u008e\b¢\u0006\u0002\n\u0000R\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r@RX\u0096\u008e\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001cX\u0082\u008e\b¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001eX\u0082\u008e\b¢\u0006\u0002\n\u0000R\u001d\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010 X\u0082\u008e\b¢\u0006\u0002\n\u0000R\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020!@BX\u0080\u008e\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001b\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000;8VX\u0096\u0084\b¢\u0006\u0006\u001a\u0004\b<\u0010=R\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00010?8VX\u0096\u0084\b¢\u0006\u0006\u001a\u0004\b@\u0010AR'\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010C0;8VX\u0096\u0084\b¢\u0006\u0006\u001a\u0004\bD\u0010=R\u0015\u0010J\u001a\u00020\r8@X\u0080\u0084\b¢\u0006\u0006\u001a\u0004\bK\u0010\u001aR\u0015\u0010L\u001a\u00020\r8BX\u0082\u0084\b¢\u0006\u0006\u001a\u0004\bM\u0010\u001a¨\u0006\u008a\u0001"}, d2 = {"Lkotlin/collections/builders/MapBuilder;", "K", "V", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "keysArray", "", "valuesArray", "presenceArray", "", "hashArray", "maxProbeDistance", "", "length", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;[I[III)V", "()V", "initialCapacity", "(I)V", "[Ljava/lang/Object;", "hashShift", "modCount", "value", "size", "getSize", "()I", "keysView", "Lkotlin/collections/builders/MapBuilderKeys;", "valuesView", "Lkotlin/collections/builders/MapBuilderValues;", "entriesView", "Lkotlin/collections/builders/MapBuilderEntries;", "", "isReadOnly", "isReadOnly$kotlin_stdlib", "()Z", "build", "", "writeReplace", "", "readObject", "", "input", "Ljava/io/ObjectInputStream;", "isEmpty", "containsKey", Constants.KEY, "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "from", "remove", "clear", "keys", "", "getKeys", "()Ljava/util/Set;", "values", "", "getValues", "()Ljava/util/Collection;", "entries", "", "getEntries", "equals", "other", "hashCode", "toString", "", "capacity", "getCapacity$kotlin_stdlib", "hashSize", "getHashSize", "registerModification", "checkIsMutable", "checkIsMutable$kotlin_stdlib", "ensureExtraCapacity", "n", "shouldCompact", "extraCapacity", "ensureCapacity", "minCapacity", "allocateValuesArray", "()[Ljava/lang/Object;", "hash", "(Ljava/lang/Object;)I", "compact", "updateHashArray", "rehash", "newHashSize", "putRehash", "i", "findKey", "findValue", "addKey", "addKey$kotlin_stdlib", "removeKey", "removeKey$kotlin_stdlib", "removeEntryAt", "index", "removeHashAt", "removedHash", "containsEntry", "entry", "", "containsEntry$kotlin_stdlib", "contentEquals", "containsAllEntries", "m", "", "containsAllEntries$kotlin_stdlib", "putEntry", "putAllEntries", "removeEntry", "removeEntry$kotlin_stdlib", "removeValue", "element", "removeValue$kotlin_stdlib", "keysIterator", "Lkotlin/collections/builders/MapBuilder$KeysItr;", "keysIterator$kotlin_stdlib", "valuesIterator", "Lkotlin/collections/builders/MapBuilder$ValuesItr;", "valuesIterator$kotlin_stdlib", "entriesIterator", "Lkotlin/collections/builders/MapBuilder$EntriesItr;", "entriesIterator$kotlin_stdlib", "Companion", "Itr", "KeysItr", "ValuesItr", "EntriesItr", "EntryRef", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class d<K, V> implements Map<K, V>, Serializable, p219nd.d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final a f10777n = new a(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final d f10778o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public K[] f10779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public V[] f10780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public int[] f10781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public int[] f10782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10787i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public p013ad.f<K> f10788j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public g<V> f10789k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public p013ad.e<K, V> f10790l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10791m;

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0082\u0080\u0004J\u0012\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0082\u0080\u0004R\u000f\u0010\u0004\u001a\u00020\u0005X\u0082Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0006\u001a\u00020\u0005X\u0082Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0007\u001a\u00020\u0005X\u0082Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\b\u001a\u00020\u0005X\u0082Ô\b¢\u0006\u0002\n\u0000R!\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nX\u0080\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lkotlin/collections/builders/MapBuilder$Companion;", "", "<init>", "()V", "MAGIC", "", "INITIAL_CAPACITY", "INITIAL_MAX_PROBE_DISTANCE", "TOMBSTONE", "Empty", "Lkotlin/collections/builders/MapBuilder;", "", "getEmpty$kotlin_stdlib", "()Lkotlin/collections/builders/MapBuilder;", "computeHashSize", "capacity", "computeShift", "hashSize", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00050\u0004B\u001d\bF\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u000bH\u0096\u0082\u0004J\u000f\u0010\f\u001a\u00020\rH\u0080\u0080\u0004¢\u0006\u0002\b\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0012j\u0002`\u0013H\u0086\u0080\u0004¨\u0006\u0014"}, d2 = {"Lkotlin/collections/builders/MapBuilder$EntriesItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "Lkotlin/collections/builders/MapBuilder$EntryRef;", "nextHashCode", "", "nextHashCode$kotlin_stdlib", "nextAppendString", "", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class b<K, V> extends C0150d<K, V> implements Iterator<Map.Entry<K, V>>, p219nd.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull d<K, V> map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public final Object next() {
            b();
            int i10 = this.f10796b;
            d<K, V> dVar = this.f10795a;
            if (i10 >= dVar.f10784f) {
                throw new NoSuchElementException();
            }
            this.f10796b = i10 + 1;
            this.f10797c = i10;
            c cVar = new c(dVar, i10);
            d();
            return cVar;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B%\bF\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0010\u001a\u00028\u00032\u0006\u0010\u0011\u001a\u00028\u0003H\u0096\u0080\b¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0082\u0004J\n\u0010\u0017\u001a\u00020\u0007H\u0096\u0080\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u0096\u0080\u0004J\n\u0010\u001a\u001a\u00020\u001bH\u0082\u0080\u0004R\u001b\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u000f\u0010\u0006\u001a\u00020\u0007X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u000f\u0010\n\u001a\u00020\u0007X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u0015\u0010\u000b\u001a\u00028\u00028VX\u0096\u0084\b¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0015\u0010\u000e\u001a\u00028\u00038VX\u0096\u0084\b¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lkotlin/collections/builders/MapBuilder$EntryRef;", "K", "V", "", "map", "Lkotlin/collections/builders/MapBuilder;", "index", "", "<init>", "(Lkotlin/collections/builders/MapBuilder;I)V", "expectedModCount", Constants.KEY, "getKey", "()Ljava/lang/Object;", "value", "getValue", "setValue", "newValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "equals", "", "other", "", "hashCode", "toString", "", "checkForComodification", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class c<K, V> implements Map.Entry<K, V>, nd.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final d<K, V> f10792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10794c;

        public c(@NotNull d<K, V> map, int i10) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.f10792a = map;
            this.f10793b = i10;
            this.f10794c = map.f10786h;
        }

        public final void b() {
            if (this.f10792a.f10786h != this.f10794c) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public final boolean equals(@Nullable Object other) {
            if (other instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) other;
                if (Intrinsics.a(entry.getKey(), getKey()) && Intrinsics.a(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            b();
            return this.f10792a.f10779a[this.f10793b];
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            b();
            V[] vArr = this.f10792a.f10780b;
            Intrinsics.c(vArr);
            return vArr[this.f10793b];
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            V value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V newValue) {
            b();
            d<K, V> dVar = this.f10792a;
            dVar.d();
            V[] vArr = dVar.f10780b;
            if (vArr == null) {
                int length = dVar.f10779a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                vArr = (V[]) new Object[length];
                dVar.f10780b = vArr;
            }
            int i10 = this.f10793b;
            V v10 = vArr[i10];
            vArr[i10] = newValue;
            return v10;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: ad.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001d\bF\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u0014\u001a\u00020\u0015H\u0080\u0080\u0004¢\u0006\u0002\b\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0086\u0080\u0004J\n\u0010\u0019\u001a\u00020\u0015H\u0086\u0080\u0004J\u000f\u0010\u001a\u001a\u00020\u0015H\u0080\u0080\u0004¢\u0006\u0002\b\u001bR!\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005X\u0080\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000bX\u0080\u008e\b¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u000bX\u0080\u008e\b¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u000f\u0010\u0013\u001a\u00020\u000bX\u0082\u008e\b¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lkotlin/collections/builders/MapBuilder$Itr;", "K", "V", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "getMap$kotlin_stdlib", "()Lkotlin/collections/builders/MapBuilder;", "index", "", "getIndex$kotlin_stdlib", "()I", "setIndex$kotlin_stdlib", "(I)V", "lastIndex", "getLastIndex$kotlin_stdlib", "setLastIndex$kotlin_stdlib", "expectedModCount", "initNext", "", "initNext$kotlin_stdlib", "hasNext", "", "remove", "checkForComodification", "checkForComodification$kotlin_stdlib", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class C0150d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final d<K, V> f10795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10798d;

        public C0150d(@NotNull d<K, V> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.f10795a = map;
            this.f10797c = -1;
            this.f10798d = map.f10786h;
            d();
        }

        public final void b() {
            if (this.f10795a.f10786h != this.f10798d) {
                throw new ConcurrentModificationException();
            }
        }

        public final void d() {
            while (true) {
                int i10 = this.f10796b;
                d<K, V> dVar = this.f10795a;
                if (i10 >= dVar.f10784f || dVar.f10781c[i10] >= 0) {
                    return;
                } else {
                    this.f10796b = i10 + 1;
                }
            }
        }

        public final boolean hasNext() {
            return this.f10796b < this.f10795a.f10784f;
        }

        public final void remove() {
            b();
            if (this.f10797c == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            d<K, V> dVar = this.f10795a;
            dVar.d();
            dVar.n(this.f10797c);
            this.f10797c = -1;
            this.f10798d = dVar.f10786h;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u001d\bF\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00028\u0002H\u0096\u0082\u0004¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/collections/builders/MapBuilder$KeysItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class e<K, V> extends C0150d<K, V> implements Iterator<K>, p219nd.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull d<K, V> map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public final K next() {
            b();
            int i10 = this.f10796b;
            d<K, V> dVar = this.f10795a;
            if (i10 >= dVar.f10784f) {
                throw new NoSuchElementException();
            }
            this.f10796b = i10 + 1;
            this.f10797c = i10;
            K k10 = dVar.f10779a[i10];
            d();
            return k10;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004B\u001d\bF\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00028\u0003H\u0096\u0082\u0004¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/collections/builders/MapBuilder$ValuesItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class f<K, V> extends C0150d<K, V> implements Iterator<V>, p219nd.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull d<K, V> map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public final V next() {
            b();
            int i10 = this.f10796b;
            d<K, V> dVar = this.f10795a;
            if (i10 >= dVar.f10784f) {
                throw new NoSuchElementException();
            }
            this.f10796b = i10 + 1;
            this.f10797c = i10;
            V[] vArr = dVar.f10780b;
            Intrinsics.c(vArr);
            V v10 = vArr[this.f10797c];
            d();
            return v10;
        }
    }

    static {
        d dVar = new d(0);
        dVar.f10791m = true;
        f10778o = dVar;
    }

    public d() {
        this(8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i10];
        int[] iArr = new int[i10];
        f10777n.getClass();
        this(objArr, null, iArr, new int[Integer.highestOneBit((i10 < 1 ? 1 : i10) * 3)], 2, 0);
    }

    private d(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i10, int i11) {
        this.f10779a = kArr;
        this.f10780b = vArr;
        this.f10781c = iArr;
        this.f10782d = iArr2;
        this.f10783e = i10;
        this.f10784f = i11;
        a aVar = f10777n;
        int length = iArr2.length;
        aVar.getClass();
        this.f10785g = Integer.numberOfLeadingZeros(length) + 1;
    }

    public final int b(K k10) {
        d();
        while (true) {
            int iL = l(k10);
            int i10 = this.f10783e * 2;
            int length = this.f10782d.length / 2;
            if (i10 > length) {
                i10 = length;
            }
            int i11 = 0;
            while (true) {
                int[] iArr = this.f10782d;
                int i12 = iArr[iL];
                if (i12 <= 0) {
                    int i13 = this.f10784f;
                    K[] kArr = this.f10779a;
                    if (i13 >= kArr.length) {
                        i(1);
                        break;
                    }
                    int i14 = i13 + 1;
                    this.f10784f = i14;
                    kArr[i13] = k10;
                    this.f10781c[i13] = iL;
                    iArr[iL] = i14;
                    this.f10787i++;
                    this.f10786h++;
                    if (i11 > this.f10783e) {
                        this.f10783e = i11;
                    }
                    return i13;
                }
                if (Intrinsics.a(this.f10779a[i12 - 1], k10)) {
                    return -i12;
                }
                i11++;
                if (i11 > i10) {
                    m(this.f10782d.length * 2);
                    break;
                }
                iL = iL == 0 ? this.f10782d.length - 1 : iL - 1;
            }
        }
    }

    @NotNull
    public final d c() {
        d();
        this.f10791m = true;
        if (this.f10787i > 0) {
            return this;
        }
        d dVar = f10778o;
        Intrinsics.d(dVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return dVar;
    }

    @Override // java.util.Map
    public final void clear() {
        d();
        int i10 = this.f10784f - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f10781c;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.f10782d[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        p013ad.c.c(0, this.f10784f, this.f10779a);
        V[] vArr = this.f10780b;
        if (vArr != null) {
            p013ad.c.c(0, this.f10784f, vArr);
        }
        this.f10787i = 0;
        this.f10784f = 0;
        this.f10786h++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsKey(Object key) {
        return j(key) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsValue(Object value) {
        return k(value) >= 0;
    }

    public final void d() {
        if (this.f10791m) {
            throw new UnsupportedOperationException();
        }
    }

    public final void e(boolean z10) {
        int i10;
        V[] vArr = this.f10780b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f10784f;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f10781c;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                K[] kArr = this.f10779a;
                kArr[i12] = kArr[i11];
                if (vArr != null) {
                    vArr[i12] = vArr[i11];
                }
                if (z10) {
                    iArr[i12] = i13;
                    this.f10782d[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        p013ad.c.c(i12, i10, this.f10779a);
        if (vArr != null) {
            p013ad.c.c(i12, this.f10784f, vArr);
        }
        this.f10784f = i12;
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        p013ad.e<K, V> eVar = this.f10790l;
        if (eVar != null) {
            return eVar;
        }
        p013ad.e<K, V> eVar2 = new p013ad.e<>(this);
        this.f10790l = eVar2;
        return eVar2;
    }

    @Override // java.util.Map
    public final boolean equals(@Nullable Object other) {
        if (other != this) {
            if (other instanceof Map) {
                Map map = (Map) other;
                if (this.f10787i != map.size() || !g(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean g(@NotNull Collection<?> m10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        for (Object obj : m10) {
            if (obj != null) {
                try {
                    if (!h((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @Nullable
    public final V get(Object key) {
        int iJ = j(key);
        if (iJ < 0) {
            return null;
        }
        V[] vArr = this.f10780b;
        Intrinsics.c(vArr);
        return vArr[iJ];
    }

    public final boolean h(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        int iJ = j(entry.getKey());
        if (iJ < 0) {
            return false;
        }
        V[] vArr = this.f10780b;
        Intrinsics.c(vArr);
        return Intrinsics.a(vArr[iJ], entry.getValue());
    }

    @Override // java.util.Map
    public final int hashCode() {
        b bVar = new b(this);
        int i10 = 0;
        while (bVar.hasNext()) {
            int i11 = bVar.f10796b;
            d<K, V> dVar = bVar.f10795a;
            if (i11 >= dVar.f10784f) {
                throw new NoSuchElementException();
            }
            bVar.f10796b = i11 + 1;
            bVar.f10797c = i11;
            K k10 = dVar.f10779a[i11];
            int iHashCode = k10 != null ? k10.hashCode() : 0;
            V[] vArr = dVar.f10780b;
            Intrinsics.c(vArr);
            V v10 = vArr[bVar.f10797c];
            int iHashCode2 = v10 != null ? v10.hashCode() : 0;
            bVar.d();
            i10 += iHashCode ^ iHashCode2;
        }
        return i10;
    }

    public final void i(int i10) {
        V[] vArr;
        K[] kArr = this.f10779a;
        int length = kArr.length;
        int i11 = this.f10784f;
        int i12 = length - i11;
        int i13 = i11 - this.f10787i;
        if (i12 < i10 && i12 + i13 >= i10 && i13 >= kArr.length / 4) {
            e(true);
            return;
        }
        int i14 = i11 + i10;
        if (i14 < 0) {
            throw new OutOfMemoryError();
        }
        if (i14 > kArr.length) {
            AbstractList.Companion aVar = AbstractList.INSTANCE;
            int length2 = kArr.length;
            aVar.getClass();
            int iD = AbstractList.Companion.d(length2, i14);
            K[] kArr2 = this.f10779a;
            Intrinsics.checkNotNullParameter(kArr2, "<this>");
            K[] kArr3 = (K[]) Arrays.copyOf(kArr2, iD);
            Intrinsics.checkNotNullExpressionValue(kArr3, "copyOf(...)");
            this.f10779a = kArr3;
            V[] vArr2 = this.f10780b;
            if (vArr2 != null) {
                Intrinsics.checkNotNullParameter(vArr2, "<this>");
                vArr = (V[]) Arrays.copyOf(vArr2, iD);
                Intrinsics.checkNotNullExpressionValue(vArr, "copyOf(...)");
            } else {
                vArr = null;
            }
            this.f10780b = vArr;
            int[] iArrCopyOf = Arrays.copyOf(this.f10781c, iD);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f10781c = iArrCopyOf;
            f10777n.getClass();
            int iHighestOneBit = Integer.highestOneBit((iD >= 1 ? iD : 1) * 3);
            if (iHighestOneBit > this.f10782d.length) {
                m(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f10787i == 0;
    }

    public final int j(K k10) {
        int iL = l(k10);
        int i10 = this.f10783e;
        while (true) {
            int i11 = this.f10782d[iL];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (Intrinsics.a(this.f10779a[i12], k10)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iL = iL == 0 ? this.f10782d.length - 1 : iL - 1;
        }
    }

    public final int k(V v10) {
        int i10 = this.f10784f;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f10781c[i10] >= 0) {
                V[] vArr = this.f10780b;
                Intrinsics.c(vArr);
                if (Intrinsics.a(vArr[i10], v10)) {
                    return i10;
                }
            }
        }
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        p013ad.f<K> fVar = this.f10788j;
        if (fVar != null) {
            return fVar;
        }
        p013ad.f<K> fVar2 = new p013ad.f<>(this);
        this.f10788j = fVar2;
        return fVar2;
    }

    public final int l(K k10) {
        return ((k10 != null ? k10.hashCode() : 0) * (-1640531527)) >>> this.f10785g;
    }

    public final void m(int i10) {
        int[] iArr;
        this.f10786h++;
        int i11 = 0;
        if (this.f10784f > this.f10787i) {
            e(false);
        }
        this.f10782d = new int[i10];
        f10777n.getClass();
        this.f10785g = Integer.numberOfLeadingZeros(i10) + 1;
        while (i11 < this.f10784f) {
            int i12 = i11 + 1;
            int iL = l(this.f10779a[i11]);
            int i13 = this.f10783e;
            while (true) {
                iArr = this.f10782d;
                if (iArr[iL] == 0) {
                    break;
                }
                i13--;
                if (i13 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iL = iL == 0 ? iArr.length - 1 : iL - 1;
            }
            iArr[iL] = i12;
            this.f10781c[i11] = iL;
            i11 = i12;
        }
    }

    public final void n(int i10) {
        K[] kArr = this.f10779a;
        Intrinsics.checkNotNullParameter(kArr, "<this>");
        kArr[i10] = null;
        V[] vArr = this.f10780b;
        if (vArr != null) {
            Intrinsics.checkNotNullParameter(vArr, "<this>");
            vArr[i10] = null;
        }
        int length = this.f10781c[i10];
        int i11 = this.f10783e * 2;
        int length2 = this.f10782d.length / 2;
        if (i11 > length2) {
            i11 = length2;
        }
        int i12 = i11;
        int i13 = 0;
        int i14 = length;
        do {
            length = length == 0 ? this.f10782d.length - 1 : length - 1;
            i13++;
            if (i13 > this.f10783e) {
                this.f10782d[i14] = 0;
            } else {
                int[] iArr = this.f10782d;
                int i15 = iArr[length];
                if (i15 == 0) {
                    iArr[i14] = 0;
                } else {
                    if (i15 < 0) {
                        iArr[i14] = -1;
                    } else {
                        int i16 = i15 - 1;
                        int iL = l(this.f10779a[i16]) - length;
                        int[] iArr2 = this.f10782d;
                        if ((iL & (iArr2.length - 1)) >= i13) {
                            iArr2[i14] = i15;
                            this.f10781c[i16] = i14;
                        }
                        i12--;
                    }
                    i14 = length;
                    i13 = 0;
                    i12--;
                }
            }
            this.f10781c[i10] = -1;
            this.f10787i--;
            this.f10786h++;
        } while (i12 >= 0);
        this.f10782d[i14] = -1;
        this.f10781c[i10] = -1;
        this.f10787i--;
        this.f10786h++;
    }

    @Override // java.util.Map
    @Nullable
    public final V put(K key, V value) {
        d();
        int iB = b(key);
        V[] vArr = this.f10780b;
        if (vArr == null) {
            int length = this.f10779a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            vArr = (V[]) new Object[length];
            this.f10780b = vArr;
        }
        if (iB >= 0) {
            vArr[iB] = value;
            return null;
        }
        int i10 = (-iB) - 1;
        V v10 = vArr[i10];
        vArr[i10] = value;
        return v10;
    }

    @Override // java.util.Map
    public final void putAll(@NotNull Map<? extends K, ? extends V> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        d();
        Set<Map.Entry<? extends K, ? extends V>> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        i(setEntrySet.size());
        for (Map.Entry<? extends K, ? extends V> entry : setEntrySet) {
            int iB = b(entry.getKey());
            V[] vArr = this.f10780b;
            if (vArr == null) {
                int length = this.f10779a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                vArr = (V[]) new Object[length];
                this.f10780b = vArr;
            }
            if (iB >= 0) {
                vArr[iB] = entry.getValue();
            } else {
                int i10 = (-iB) - 1;
                if (!Intrinsics.a(entry.getValue(), vArr[i10])) {
                    vArr[i10] = entry.getValue();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @Nullable
    public final V remove(Object key) {
        d();
        int iJ = j(key);
        if (iJ < 0) {
            return null;
        }
        V[] vArr = this.f10780b;
        Intrinsics.c(vArr);
        V v10 = vArr[iJ];
        n(iJ);
        return v10;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f10787i;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.f10787i * 3) + 2);
        sb2.append("{");
        b bVar = new b(this);
        int i10 = 0;
        while (bVar.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Intrinsics.checkNotNullParameter(sb2, "sb");
            int i11 = bVar.f10796b;
            d<K, V> dVar = bVar.f10795a;
            if (i11 >= dVar.f10784f) {
                throw new NoSuchElementException();
            }
            bVar.f10796b = i11 + 1;
            bVar.f10797c = i11;
            K k10 = dVar.f10779a[i11];
            if (k10 == dVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(k10);
            }
            sb2.append('=');
            V[] vArr = dVar.f10780b;
            Intrinsics.c(vArr);
            V v10 = vArr[bVar.f10797c];
            if (v10 == dVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(v10);
            }
            bVar.d();
            i10++;
        }
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        g<V> gVar = this.f10789k;
        if (gVar != null) {
            return gVar;
        }
        g<V> gVar2 = new g<>(this);
        this.f10789k = gVar2;
        return gVar2;
    }
}
