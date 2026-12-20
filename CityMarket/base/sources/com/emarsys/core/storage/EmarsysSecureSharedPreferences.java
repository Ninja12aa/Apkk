package com.emarsys.core.storage;

import B.l;
import android.content.SharedPreferences;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.collections.N;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;

/* JADX INFO: compiled from: EmarsysSecureSharedPreferences.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 12\u00020\u0001:\u0003123B9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0016J\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016J(\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00032\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u001eH\u0016J\u0011\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0003H\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000bH\u0016J\u0010\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000bH\u0016J \u0010&\u001a\u0004\u0018\u0001H'\"\u0006\b\u0000\u0010'\u0018\u00012\u0006\u0010\u0012\u001a\u00020\u0003H\u0082\b¢\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0003H\u0002J\u000e\u0010,\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0003J&\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030.2\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010/\u001a\u0004\u0018\u000100R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/emarsys/core/storage/EmarsysSecureSharedPreferences;", "Landroid/content/SharedPreferences;", "fileName", "", "sharedPreferences", "aead", "Lcom/google/crypto/tink/Aead;", "deterministicAead", "Lcom/google/crypto/tink/DeterministicAead;", "listeners", "", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "<init>", "(Ljava/lang/String;Landroid/content/SharedPreferences;Lcom/google/crypto/tink/Aead;Lcom/google/crypto/tink/DeterministicAead;Ljava/util/List;)V", "getAll", "", "", "getString", Constants.KEY, "defValue", "getStringSet", "", "defValues", "getInt", "", "getLong", "", "getFloat", "", "getBoolean", "", "contains", "edit", "Landroid/content/SharedPreferences$Editor;", "registerOnSharedPreferenceChangeListener", "", "listener", "unregisterOnSharedPreferenceChangeListener", "getDecryptedObject", "T", "(Ljava/lang/String;)Ljava/lang/Object;", "encryptKey", "decryptKey", "encryptedKey", "isReservedKey", "encryptKeyValuePair", "Lkotlin/Pair;", "value", "", "Companion", "Editor", "EncryptedType", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EmarsysSecureSharedPreferences implements SharedPreferences {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f16969f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f16970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f16971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final V6.a f16972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final V6.d f16973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<SharedPreferences.OnSharedPreferenceChangeListener> f16974e;

    /* JADX INFO: compiled from: EmarsysSecureSharedPreferences.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0082\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/emarsys/core/storage/EmarsysSecureSharedPreferences$EncryptedType;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "STRING", "STRING_SET", "INT", "LONG", "FLOAT", "BOOLEAN", "Companion", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EncryptedType {
        STRING(0),
        STRING_SET(1),
        INT(2),
        LONG(3),
        FLOAT(4),
        BOOLEAN(5);

        private final int id;
        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.emarsys.core.storage.EmarsysSecureSharedPreferences$EncryptedType$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: EmarsysSecureSharedPreferences.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/emarsys/core/storage/EmarsysSecureSharedPreferences$EncryptedType$Companion;", "", "<init>", "()V", "fromId", "Lcom/emarsys/core/storage/EmarsysSecureSharedPreferences$EncryptedType;", "id", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Nullable
            public static EncryptedType a(int i10) {
                if (i10 == 0) {
                    return EncryptedType.STRING;
                }
                if (i10 == 1) {
                    return EncryptedType.STRING_SET;
                }
                if (i10 == 2) {
                    return EncryptedType.INT;
                }
                if (i10 == 3) {
                    return EncryptedType.LONG;
                }
                if (i10 == 4) {
                    return EncryptedType.FLOAT;
                }
                if (i10 != 5) {
                    return null;
                }
                return EncryptedType.BOOLEAN;
            }
        }

        EncryptedType(int i10) {
            this.id = i10;
        }

        @NotNull
        public static p092fd.a<EncryptedType> getEntries() {
            return $ENTRIES;
        }

        public final int getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: EmarsysSecureSharedPreferences.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/emarsys/core/storage/EmarsysSecureSharedPreferences$Companion;", "", "<init>", "()V", "KEY_KEYSET_ALIAS", "", "VALUE_KEYSET_ALIAS", "NULL_VALUE", "create", "Landroid/content/SharedPreferences;", "fileName", "context", "Landroid/content/Context;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: EmarsysSecureSharedPreferences.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016J \u0010\u000f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\t2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u001b\u001a\u00020\u0001H\u0016J\b\u0010\u001c\u001a\u00020\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u0018\u0010 \u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/emarsys/core/storage/EmarsysSecureSharedPreferences$Editor;", "Landroid/content/SharedPreferences$Editor;", "encryptedSharedPreferences", "Lcom/emarsys/core/storage/EmarsysSecureSharedPreferences;", "editor", "<init>", "(Lcom/emarsys/core/storage/EmarsysSecureSharedPreferences;Landroid/content/SharedPreferences$Editor;)V", "keysChanged", "", "", "clearRequested", "Ljava/util/concurrent/atomic/AtomicBoolean;", "putString", Constants.KEY, "value", "putStringSet", "values", "", "putInt", "", "putLong", "", "putFloat", "", "putBoolean", "", "remove", "clear", "commit", "apply", "", "clearKeysIfNeeded", "putEncryptedObject", "", "notifyListeners", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final EmarsysSecureSharedPreferences f16976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final SharedPreferences.Editor f16977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final CopyOnWriteArrayList f16978c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final AtomicBoolean f16979d;

        public b(@NotNull EmarsysSecureSharedPreferences encryptedSharedPreferences, @NotNull SharedPreferences.Editor editor) {
            Intrinsics.checkNotNullParameter(encryptedSharedPreferences, "encryptedSharedPreferences");
            Intrinsics.checkNotNullParameter(editor, "editor");
            this.f16976a = encryptedSharedPreferences;
            this.f16977b = editor;
            this.f16978c = new CopyOnWriteArrayList();
            this.f16979d = new AtomicBoolean(false);
        }

        public final void a() {
            if (this.f16979d.getAndSet(false)) {
                EmarsysSecureSharedPreferences emarsysSecureSharedPreferences = this.f16976a;
                Set setKeySet = ((LinkedHashMap) emarsysSecureSharedPreferences.getAll()).keySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : setKeySet) {
                    String str = (String) obj;
                    if (!this.f16978c.contains(str) && EmarsysSecureSharedPreferences.c(str)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f16977b.remove(emarsysSecureSharedPreferences.a((String) it.next()));
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            a();
            this.f16977b.apply();
            b();
            this.f16978c.clear();
        }

        public final void b() {
            EmarsysSecureSharedPreferences emarsysSecureSharedPreferences = this.f16976a;
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : emarsysSecureSharedPreferences.f16974e) {
                Iterator it = this.f16978c.iterator();
                while (it.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(emarsysSecureSharedPreferences, (String) it.next());
                }
            }
        }

        public final void c(String str, byte[] bArr) {
            EmarsysSecureSharedPreferences emarsysSecureSharedPreferences = this.f16976a;
            emarsysSecureSharedPreferences.getClass();
            if (EmarsysSecureSharedPreferences.c(str)) {
                throw new SecurityException(str.concat(" is a reserved key for the encryption keyset."));
            }
            this.f16978c.add(str);
            try {
                Pair<String, String> pairB = emarsysSecureSharedPreferences.b(str, bArr);
                this.f16977b.putString(pairB.f31174a, pairB.f31175b);
            } catch (GeneralSecurityException e10) {
                throw new SecurityException(l.k("Could not encrypt data: ", e10.getMessage()), e10);
            }
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor clear() {
            this.f16979d.set(true);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f16978c;
            a();
            try {
                return this.f16977b.commit();
            } finally {
                b();
                copyOnWriteArrayList.clear();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putBoolean(@NotNull String key, boolean value) {
            Intrinsics.checkNotNullParameter(key, "key");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(EncryptedType.BOOLEAN.getId());
            byteBufferAllocate.put(value ? (byte) 1 : (byte) 0);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            c(key, bArrArray);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putFloat(@NotNull String key, float value) {
            Intrinsics.checkNotNullParameter(key, "key");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(EncryptedType.FLOAT.getId());
            byteBufferAllocate.putFloat(value);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            c(key, bArrArray);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putInt(@NotNull String key, int value) {
            Intrinsics.checkNotNullParameter(key, "key");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(EncryptedType.INT.getId());
            byteBufferAllocate.putInt(value);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            c(key, bArrArray);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putLong(@NotNull String key, long value) {
            Intrinsics.checkNotNullParameter(key, "key");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(EncryptedType.LONG.getId());
            byteBufferAllocate.putLong(value);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            c(key, bArrArray);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putString(@NotNull String key, @Nullable String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (value == null) {
                value = "__NULL__";
            }
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = value.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
            byteBufferAllocate.putInt(EncryptedType.STRING.getId());
            byteBufferAllocate.putInt(length);
            byteBufferAllocate.put(bytes);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            c(key, bArrArray);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putStringSet(@NotNull String key, @Nullable Set<String> values) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (values == null) {
                values = N.c("__NULL__");
            }
            int size = (values.size() * 4) + 4;
            ArrayList<byte[]> arrayList = new ArrayList(q.m(values, 10));
            for (String str : values) {
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                byte[] bytes = str.getBytes(UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                size += bytes.length;
                arrayList.add(bytes);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size);
            byteBufferAllocate.putInt(EncryptedType.STRING_SET.getId());
            for (byte[] bArr : arrayList) {
                byteBufferAllocate.putInt(bArr.length);
                byteBufferAllocate.put(bArr);
            }
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            c(key, bArrArray);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor remove(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            EmarsysSecureSharedPreferences emarsysSecureSharedPreferences = this.f16976a;
            emarsysSecureSharedPreferences.getClass();
            if (EmarsysSecureSharedPreferences.c(key)) {
                throw new SecurityException(key.concat(" is a reserved key for the encryption keyset."));
            }
            this.f16977b.remove(emarsysSecureSharedPreferences.a(key));
            this.f16978c.remove(key);
            return this;
        }
    }

    /* JADX INFO: compiled from: EmarsysSecureSharedPreferences.kt */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16980a;

        static {
            int[] iArr = new int[EncryptedType.values().length];
            try {
                iArr[EncryptedType.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EncryptedType.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EncryptedType.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EncryptedType.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EncryptedType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EncryptedType.STRING_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f16980a = iArr;
        }
    }

    private EmarsysSecureSharedPreferences(String str, SharedPreferences sharedPreferences, V6.a aVar, V6.d dVar, List<SharedPreferences.OnSharedPreferenceChangeListener> list) {
        this.f16970a = str;
        this.f16971b = sharedPreferences;
        this.f16972c = aVar;
        this.f16973d = dVar;
        this.f16974e = list;
    }

    public /* synthetic */ EmarsysSecureSharedPreferences(String str, SharedPreferences sharedPreferences, V6.a aVar, V6.d dVar, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, sharedPreferences, aVar, dVar, (i10 & 16) != 0 ? new ArrayList() : list);
    }

    public static boolean c(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return "__emarsys_encrypted_prefs_key_keyset__".equals(key) || "__emarsys_encrypted_prefs_value_keyset__".equals(key);
    }

    @NotNull
    public final String a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            V6.d dVar = this.f16973d;
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = key.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bytes2 = this.f16970a.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            byte[] bArrA = dVar.a(bytes, bytes2);
            Intrinsics.checkNotNullExpressionValue(bArrA, "encryptDeterministically(...)");
            return p150j7.e.b(bArrA);
        } catch (GeneralSecurityException e10) {
            throw new SecurityException(l.k("Could not encrypt key. ", e10.getMessage()), e10);
        }
    }

    @NotNull
    public final Pair<String, String> b(@NotNull String key, @Nullable byte[] bArr) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strA = a(key);
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = strA.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrA = this.f16972c.a(bArr, bytes);
        Intrinsics.checkNotNullExpressionValue(bArrA, "encrypt(...)");
        return new Pair<>(strA, p150j7.e.b(bArrA));
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (c(key)) {
            throw new SecurityException(key.concat(" is a reserved key for the encryption keyset."));
        }
        return this.f16971b.contains(a(key));
    }

    @Override // android.content.SharedPreferences
    @NotNull
    public final SharedPreferences.Editor edit() {
        SharedPreferences.Editor editorEdit = this.f16971b.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        return new b(this, editorEdit);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x016b  */
    @Override // android.content.SharedPreferences
    @NotNull
    public final Map<String, Object> getAll() {
        Object objValueOf;
        SharedPreferences sharedPreferences = this.f16971b;
        Set<Map.Entry<String, ?>> setEntrySet = sharedPreferences.getAll().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            Object key = ((Map.Entry) obj).getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            if (!c((String) key)) {
                arrayList.add(obj);
            }
        }
        int iC = H.c(q.m(arrayList, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object key2 = ((Map.Entry) it.next()).getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
            String str = (String) key2;
            try {
                V6.d dVar = this.f16973d;
                byte[] bArrA = p150j7.e.a(str);
                byte[] bytes = this.f16970a.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrB = dVar.b(bArrA, bytes);
                Intrinsics.checkNotNullExpressionValue(bArrB, "decryptDeterministically(...)");
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                String str2 = new String(bArrB, UTF_8);
                if (c(str2)) {
                    throw new SecurityException(str2.concat(" is a reserved key for the encryption keyset."));
                }
                try {
                    String strA = a(str2);
                    String string = sharedPreferences.getString(strA, null);
                    if (string != null) {
                        byte[] bArrA2 = p150j7.e.a(string);
                        V6.a aVar = this.f16972c;
                        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                        byte[] bytes2 = strA.getBytes(UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                        byte[] bArrB2 = aVar.b(bArrA2, bytes2);
                        Intrinsics.checkNotNullExpressionValue(bArrB2, "decrypt(...)");
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrB2);
                        byteBufferWrap.position(0);
                        int i10 = byteBufferWrap.getInt();
                        EncryptedType.INSTANCE.getClass();
                        EncryptedType encryptedTypeA = EncryptedType.Companion.a(i10);
                        switch (encryptedTypeA == null ? -1 : c.f16980a[encryptedTypeA.ordinal()]) {
                            case 1:
                                int i11 = byteBufferWrap.getInt();
                                ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                                byteBufferWrap.limit(i11);
                                String string2 = UTF_8.decode(byteBufferSlice).toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                if (Intrinsics.a(string2, "__NULL__")) {
                                    objValueOf = null;
                                } else {
                                    objValueOf = string2;
                                }
                                break;
                            case 2:
                                objValueOf = Integer.valueOf(byteBufferWrap.getInt());
                                break;
                            case 3:
                                objValueOf = Long.valueOf(byteBufferWrap.getLong());
                                break;
                            case 4:
                                objValueOf = Float.valueOf(byteBufferWrap.getFloat());
                                break;
                            case 5:
                                objValueOf = Boolean.valueOf(byteBufferWrap.get() != 0);
                                break;
                            case 6:
                                p080f0.b bVar = new p080f0.b(0, 1, null);
                                while (byteBufferWrap.hasRemaining()) {
                                    int i12 = byteBufferWrap.getInt();
                                    ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                                    byteBufferSlice2.limit(i12);
                                    byteBufferWrap.position(byteBufferWrap.position() + i12);
                                    String string3 = StandardCharsets.UTF_8.decode(byteBufferSlice2).toString();
                                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                    bVar.add(string3);
                                }
                                int i13 = bVar.f27196c;
                                objValueOf = bVar;
                                if (i13 == 1 && "__NULL__".equals(bVar.f27195b[0])) {
                                    objValueOf = bVar;
                                    objValueOf = null;
                                }
                                break;
                            default:
                                objValueOf = null;
                                break;
                        }
                    } else {
                        objValueOf = null;
                    }
                    Pair pair = new Pair(str2, objValueOf != null ? objValueOf : null);
                    linkedHashMap.put(pair.f31174a, pair.f31175b);
                } catch (GeneralSecurityException e10) {
                    throw new SecurityException(l.k("Could not decrypt value. ", e10.getMessage()), e10);
                }
            } catch (GeneralSecurityException e11) {
                throw new SecurityException(l.k("Could not decrypt key. ", e11.getMessage()), e11);
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
    @Override // android.content.SharedPreferences
    public final boolean getBoolean(@NotNull String key, boolean defValue) {
        Object objValueOf;
        p080f0.b bVar;
        Intrinsics.checkNotNullParameter(key, "key");
        if (c(key)) {
            throw new SecurityException(key.concat(" is a reserved key for the encryption keyset."));
        }
        try {
            String strA = a(key);
            Object obj = null;
            obj = null;
            String string = this.f16971b.getString(strA, null);
            if (string != null) {
                byte[] bArrA = p150j7.e.a(string);
                V6.a aVar = this.f16972c;
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                byte[] bytes = strA.getBytes(UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrB = aVar.b(bArrA, bytes);
                Intrinsics.checkNotNullExpressionValue(bArrB, "decrypt(...)");
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrB);
                byteBufferWrap.position(0);
                int i10 = byteBufferWrap.getInt();
                EncryptedType.INSTANCE.getClass();
                EncryptedType encryptedTypeA = EncryptedType.Companion.a(i10);
                switch (encryptedTypeA == null ? -1 : c.f16980a[encryptedTypeA.ordinal()]) {
                    case 1:
                        int i11 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                        byteBufferWrap.limit(i11);
                        String string2 = UTF_8.decode(byteBufferSlice).toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        if (!Intrinsics.a(string2, "__NULL__")) {
                            objValueOf = string2;
                        } else {
                            objValueOf = null;
                        }
                        break;
                    case 2:
                        objValueOf = Integer.valueOf(byteBufferWrap.getInt());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(byteBufferWrap.getLong());
                        break;
                    case 4:
                        objValueOf = Float.valueOf(byteBufferWrap.getFloat());
                        break;
                    case 5:
                        objValueOf = Boolean.valueOf(byteBufferWrap.get() != 0);
                        break;
                    case 6:
                        bVar = new p080f0.b(0, 1, null);
                        while (byteBufferWrap.hasRemaining()) {
                            int i12 = byteBufferWrap.getInt();
                            ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                            byteBufferSlice2.limit(i12);
                            byteBufferWrap.position(byteBufferWrap.position() + i12);
                            String string3 = StandardCharsets.UTF_8.decode(byteBufferSlice2).toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            bVar.add(string3);
                        }
                        int i13 = bVar.f27196c;
                        objValueOf = bVar;
                        if (i13 == 1 && "__NULL__".equals(bVar.f27195b[0])) {
                            objValueOf = bVar;
                            objValueOf = null;
                        }
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                objValueOf = null;
            }
            if (objValueOf != null && (objValueOf instanceof Boolean)) {
                obj = objValueOf;
            }
            Boolean bool = (Boolean) obj;
            return bool != null ? bool.booleanValue() : defValue;
        } catch (GeneralSecurityException e10) {
            throw new SecurityException(l.k("Could not decrypt value. ", e10.getMessage()), e10);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
    @Override // android.content.SharedPreferences
    public final float getFloat(@NotNull String key, float defValue) {
        Object objValueOf;
        p080f0.b bVar;
        Intrinsics.checkNotNullParameter(key, "key");
        if (c(key)) {
            throw new SecurityException(key.concat(" is a reserved key for the encryption keyset."));
        }
        try {
            String strA = a(key);
            Object obj = null;
            obj = null;
            String string = this.f16971b.getString(strA, null);
            if (string != null) {
                byte[] bArrA = p150j7.e.a(string);
                V6.a aVar = this.f16972c;
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                byte[] bytes = strA.getBytes(UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrB = aVar.b(bArrA, bytes);
                Intrinsics.checkNotNullExpressionValue(bArrB, "decrypt(...)");
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrB);
                byteBufferWrap.position(0);
                int i10 = byteBufferWrap.getInt();
                EncryptedType.INSTANCE.getClass();
                EncryptedType encryptedTypeA = EncryptedType.Companion.a(i10);
                switch (encryptedTypeA == null ? -1 : c.f16980a[encryptedTypeA.ordinal()]) {
                    case 1:
                        int i11 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                        byteBufferWrap.limit(i11);
                        String string2 = UTF_8.decode(byteBufferSlice).toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        if (!Intrinsics.a(string2, "__NULL__")) {
                            objValueOf = string2;
                        } else {
                            objValueOf = null;
                        }
                        break;
                    case 2:
                        objValueOf = Integer.valueOf(byteBufferWrap.getInt());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(byteBufferWrap.getLong());
                        break;
                    case 4:
                        objValueOf = Float.valueOf(byteBufferWrap.getFloat());
                        break;
                    case 5:
                        objValueOf = Boolean.valueOf(byteBufferWrap.get() != 0);
                        break;
                    case 6:
                        bVar = new p080f0.b(0, 1, null);
                        while (byteBufferWrap.hasRemaining()) {
                            int i12 = byteBufferWrap.getInt();
                            ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                            byteBufferSlice2.limit(i12);
                            byteBufferWrap.position(byteBufferWrap.position() + i12);
                            String string3 = StandardCharsets.UTF_8.decode(byteBufferSlice2).toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            bVar.add(string3);
                        }
                        int i13 = bVar.f27196c;
                        objValueOf = bVar;
                        if (i13 == 1 && "__NULL__".equals(bVar.f27195b[0])) {
                            objValueOf = bVar;
                            objValueOf = null;
                        }
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                objValueOf = null;
            }
            if (objValueOf != null && (objValueOf instanceof Float)) {
                obj = objValueOf;
            }
            Float f10 = (Float) obj;
            return f10 != null ? f10.floatValue() : defValue;
        } catch (GeneralSecurityException e10) {
            throw new SecurityException(l.k("Could not decrypt value. ", e10.getMessage()), e10);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
    @Override // android.content.SharedPreferences
    public final int getInt(@NotNull String key, int defValue) {
        Object objValueOf;
        p080f0.b bVar;
        Intrinsics.checkNotNullParameter(key, "key");
        if (c(key)) {
            throw new SecurityException(key.concat(" is a reserved key for the encryption keyset."));
        }
        try {
            String strA = a(key);
            Object obj = null;
            obj = null;
            String string = this.f16971b.getString(strA, null);
            if (string != null) {
                byte[] bArrA = p150j7.e.a(string);
                V6.a aVar = this.f16972c;
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                byte[] bytes = strA.getBytes(UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrB = aVar.b(bArrA, bytes);
                Intrinsics.checkNotNullExpressionValue(bArrB, "decrypt(...)");
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrB);
                byteBufferWrap.position(0);
                int i10 = byteBufferWrap.getInt();
                EncryptedType.INSTANCE.getClass();
                EncryptedType encryptedTypeA = EncryptedType.Companion.a(i10);
                switch (encryptedTypeA == null ? -1 : c.f16980a[encryptedTypeA.ordinal()]) {
                    case 1:
                        int i11 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                        byteBufferWrap.limit(i11);
                        String string2 = UTF_8.decode(byteBufferSlice).toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        if (!Intrinsics.a(string2, "__NULL__")) {
                            objValueOf = string2;
                        } else {
                            objValueOf = null;
                        }
                        break;
                    case 2:
                        objValueOf = Integer.valueOf(byteBufferWrap.getInt());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(byteBufferWrap.getLong());
                        break;
                    case 4:
                        objValueOf = Float.valueOf(byteBufferWrap.getFloat());
                        break;
                    case 5:
                        objValueOf = Boolean.valueOf(byteBufferWrap.get() != 0);
                        break;
                    case 6:
                        bVar = new p080f0.b(0, 1, null);
                        while (byteBufferWrap.hasRemaining()) {
                            int i12 = byteBufferWrap.getInt();
                            ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                            byteBufferSlice2.limit(i12);
                            byteBufferWrap.position(byteBufferWrap.position() + i12);
                            String string3 = StandardCharsets.UTF_8.decode(byteBufferSlice2).toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            bVar.add(string3);
                        }
                        int i13 = bVar.f27196c;
                        objValueOf = bVar;
                        if (i13 == 1 && "__NULL__".equals(bVar.f27195b[0])) {
                            objValueOf = bVar;
                            objValueOf = null;
                        }
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                objValueOf = null;
            }
            if (objValueOf != null && (objValueOf instanceof Integer)) {
                obj = objValueOf;
            }
            Integer num = (Integer) obj;
            return num != null ? num.intValue() : defValue;
        } catch (GeneralSecurityException e10) {
            throw new SecurityException(l.k("Could not decrypt value. ", e10.getMessage()), e10);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
    @Override // android.content.SharedPreferences
    public final long getLong(@NotNull String key, long defValue) {
        Object objValueOf;
        p080f0.b bVar;
        Intrinsics.checkNotNullParameter(key, "key");
        if (c(key)) {
            throw new SecurityException(key.concat(" is a reserved key for the encryption keyset."));
        }
        try {
            String strA = a(key);
            Object obj = null;
            obj = null;
            String string = this.f16971b.getString(strA, null);
            if (string != null) {
                byte[] bArrA = p150j7.e.a(string);
                V6.a aVar = this.f16972c;
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                byte[] bytes = strA.getBytes(UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrB = aVar.b(bArrA, bytes);
                Intrinsics.checkNotNullExpressionValue(bArrB, "decrypt(...)");
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrB);
                byteBufferWrap.position(0);
                int i10 = byteBufferWrap.getInt();
                EncryptedType.INSTANCE.getClass();
                EncryptedType encryptedTypeA = EncryptedType.Companion.a(i10);
                switch (encryptedTypeA == null ? -1 : c.f16980a[encryptedTypeA.ordinal()]) {
                    case 1:
                        int i11 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                        byteBufferWrap.limit(i11);
                        String string2 = UTF_8.decode(byteBufferSlice).toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        if (!Intrinsics.a(string2, "__NULL__")) {
                            objValueOf = string2;
                        } else {
                            objValueOf = null;
                        }
                        break;
                    case 2:
                        objValueOf = Integer.valueOf(byteBufferWrap.getInt());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(byteBufferWrap.getLong());
                        break;
                    case 4:
                        objValueOf = Float.valueOf(byteBufferWrap.getFloat());
                        break;
                    case 5:
                        objValueOf = Boolean.valueOf(byteBufferWrap.get() != 0);
                        break;
                    case 6:
                        bVar = new p080f0.b(0, 1, null);
                        while (byteBufferWrap.hasRemaining()) {
                            int i12 = byteBufferWrap.getInt();
                            ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                            byteBufferSlice2.limit(i12);
                            byteBufferWrap.position(byteBufferWrap.position() + i12);
                            String string3 = StandardCharsets.UTF_8.decode(byteBufferSlice2).toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            bVar.add(string3);
                        }
                        int i13 = bVar.f27196c;
                        objValueOf = bVar;
                        if (i13 == 1 && "__NULL__".equals(bVar.f27195b[0])) {
                            objValueOf = bVar;
                            objValueOf = null;
                        }
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                objValueOf = null;
            }
            if (objValueOf != null && (objValueOf instanceof Long)) {
                obj = objValueOf;
            }
            Long l9 = (Long) obj;
            return l9 != null ? l9.longValue() : defValue;
        } catch (GeneralSecurityException e10) {
            throw new SecurityException(l.k("Could not decrypt value. ", e10.getMessage()), e10);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
    @Override // android.content.SharedPreferences
    @Nullable
    public final String getString(@NotNull String key, @Nullable String defValue) {
        Object objValueOf;
        p080f0.b bVar;
        Intrinsics.checkNotNullParameter(key, "key");
        if (c(key)) {
            throw new SecurityException(key.concat(" is a reserved key for the encryption keyset."));
        }
        try {
            String strA = a(key);
            Object obj = null;
            obj = null;
            String string = this.f16971b.getString(strA, null);
            if (string != null) {
                byte[] bArrA = p150j7.e.a(string);
                V6.a aVar = this.f16972c;
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                byte[] bytes = strA.getBytes(UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrB = aVar.b(bArrA, bytes);
                Intrinsics.checkNotNullExpressionValue(bArrB, "decrypt(...)");
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrB);
                byteBufferWrap.position(0);
                int i10 = byteBufferWrap.getInt();
                EncryptedType.INSTANCE.getClass();
                EncryptedType encryptedTypeA = EncryptedType.Companion.a(i10);
                switch (encryptedTypeA == null ? -1 : c.f16980a[encryptedTypeA.ordinal()]) {
                    case 1:
                        int i11 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                        byteBufferWrap.limit(i11);
                        String string2 = UTF_8.decode(byteBufferSlice).toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        if (!Intrinsics.a(string2, "__NULL__")) {
                            objValueOf = string2;
                        } else {
                            objValueOf = null;
                        }
                        break;
                    case 2:
                        objValueOf = Integer.valueOf(byteBufferWrap.getInt());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(byteBufferWrap.getLong());
                        break;
                    case 4:
                        objValueOf = Float.valueOf(byteBufferWrap.getFloat());
                        break;
                    case 5:
                        objValueOf = Boolean.valueOf(byteBufferWrap.get() != 0);
                        break;
                    case 6:
                        bVar = new p080f0.b(0, 1, null);
                        while (byteBufferWrap.hasRemaining()) {
                            int i12 = byteBufferWrap.getInt();
                            ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                            byteBufferSlice2.limit(i12);
                            byteBufferWrap.position(byteBufferWrap.position() + i12);
                            String string3 = StandardCharsets.UTF_8.decode(byteBufferSlice2).toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            bVar.add(string3);
                        }
                        int i13 = bVar.f27196c;
                        objValueOf = bVar;
                        if (i13 == 1 && "__NULL__".equals(bVar.f27195b[0])) {
                            objValueOf = bVar;
                            objValueOf = null;
                        }
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                objValueOf = null;
            }
            if (objValueOf != null && (objValueOf instanceof String)) {
                obj = objValueOf;
            }
            String str = (String) obj;
            return str == null ? defValue : str;
        } catch (GeneralSecurityException e10) {
            throw new SecurityException(l.k("Could not decrypt value. ", e10.getMessage()), e10);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    @Override // android.content.SharedPreferences
    @Nullable
    public final Set<String> getStringSet(@NotNull String key, @Nullable Set<String> defValues) {
        Object objValueOf;
        Object obj;
        p080f0.b bVar;
        Intrinsics.checkNotNullParameter(key, "key");
        if (c(key)) {
            throw new SecurityException(key.concat(" is a reserved key for the encryption keyset."));
        }
        try {
            String strA = a(key);
            String string = this.f16971b.getString(strA, null);
            if (string != null) {
                byte[] bArrA = p150j7.e.a(string);
                V6.a aVar = this.f16972c;
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                byte[] bytes = strA.getBytes(UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrB = aVar.b(bArrA, bytes);
                Intrinsics.checkNotNullExpressionValue(bArrB, "decrypt(...)");
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrB);
                byteBufferWrap.position(0);
                int i10 = byteBufferWrap.getInt();
                EncryptedType.INSTANCE.getClass();
                EncryptedType encryptedTypeA = EncryptedType.Companion.a(i10);
                switch (encryptedTypeA == null ? -1 : c.f16980a[encryptedTypeA.ordinal()]) {
                    case 1:
                        int i11 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                        byteBufferWrap.limit(i11);
                        String string2 = UTF_8.decode(byteBufferSlice).toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        if (!Intrinsics.a(string2, "__NULL__")) {
                            objValueOf = string2;
                        } else {
                            objValueOf = null;
                        }
                        break;
                    case 2:
                        objValueOf = Integer.valueOf(byteBufferWrap.getInt());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(byteBufferWrap.getLong());
                        break;
                    case 4:
                        objValueOf = Float.valueOf(byteBufferWrap.getFloat());
                        break;
                    case 5:
                        objValueOf = Boolean.valueOf(byteBufferWrap.get() != 0);
                        break;
                    case 6:
                        bVar = new p080f0.b(0, 1, null);
                        while (byteBufferWrap.hasRemaining()) {
                            int i12 = byteBufferWrap.getInt();
                            ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                            byteBufferSlice2.limit(i12);
                            byteBufferWrap.position(byteBufferWrap.position() + i12);
                            String string3 = StandardCharsets.UTF_8.decode(byteBufferSlice2).toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            bVar.add(string3);
                        }
                        int i13 = bVar.f27196c;
                        objValueOf = bVar;
                        if (i13 == 1 && "__NULL__".equals(bVar.f27195b[0])) {
                            objValueOf = bVar;
                            objValueOf = null;
                        }
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                objValueOf = null;
            }
            if (objValueOf != null) {
                boolean z10 = objValueOf instanceof Set;
                obj = objValueOf;
                if (!z10) {
                    obj = null;
                }
            } else {
                obj = null;
            }
            Set<String> set = (Set) obj;
            Set<String> set2 = set != null ? set : null;
            return set2 == null ? defValues : set2;
        } catch (GeneralSecurityException e10) {
            throw new SecurityException(l.k("Could not decrypt value. ", e10.getMessage()), e10);
        }
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(@NotNull SharedPreferences.OnSharedPreferenceChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f16974e.add(listener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(@NotNull SharedPreferences.OnSharedPreferenceChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f16974e.remove(listener);
    }
}
