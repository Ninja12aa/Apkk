package okhttp3.internal.publicsuffix;

import java.net.IDN;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.text.d;
import kotlin.text.l;
import okhttp3.internal._UtilCommonKt;
import okio.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;
import w5.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class PublicSuffixDatabase {
    private static final char EXCEPTION_MARKER = '!';

    @NotNull
    private final PublicSuffixList publicSuffixList;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final f WILDCARD_LABEL = f.f14177g.e(42);

    @NotNull
    private static final List<String> PREVAILING_RULE = m.d("*");

    @NotNull
    private static PublicSuffixDatabase instance = new PublicSuffixDatabase(PublicSuffixList_androidKt.getDefault(PublicSuffixList.Companion));

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(s5.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String binarySearch(f fVar, f[] fVarArr, int i6) {
            int i7;
            int and;
            boolean z6;
            int and2;
            int z7 = fVar.z();
            int i8 = 0;
            while (i8 < z7) {
                int i9 = (i8 + z7) / 2;
                while (i9 > -1 && fVar.e(i9) != 10) {
                    i9--;
                }
                int i10 = i9 + 1;
                int i11 = 1;
                while (true) {
                    i7 = i10 + i11;
                    if (fVar.e(i7) == 10) {
                        break;
                    }
                    i11++;
                }
                int i12 = i7 - i10;
                int i13 = i6;
                boolean z8 = false;
                int i14 = 0;
                int i15 = 0;
                while (true) {
                    if (z8) {
                        and = 46;
                        z6 = false;
                    } else {
                        boolean z9 = z8;
                        and = _UtilCommonKt.and(fVarArr[i13].e(i14), 255);
                        z6 = z9;
                    }
                    and2 = and - _UtilCommonKt.and(fVar.e(i10 + i15), 255);
                    if (and2 != 0) {
                        break;
                    }
                    i15++;
                    i14++;
                    if (i15 == i12) {
                        break;
                    }
                    if (fVarArr[i13].z() == i14) {
                        if (i13 == fVarArr.length - 1) {
                            break;
                        }
                        i13++;
                        z8 = true;
                        i14 = -1;
                    } else {
                        z8 = z6;
                    }
                }
                if (and2 >= 0) {
                    if (and2 <= 0) {
                        int i16 = i12 - i15;
                        int z10 = fVarArr[i13].z() - i14;
                        int length = fVarArr.length;
                        for (int i17 = i13 + 1; i17 < length; i17++) {
                            z10 += fVarArr[i17].z();
                        }
                        if (z10 >= i16) {
                            if (z10 <= i16) {
                                return fVar.C(i10, i12 + i10).B(d.f13351b);
                            }
                        }
                    }
                    i8 = i7 + 1;
                }
                z7 = i9;
            }
            return null;
        }

        @NotNull
        public final PublicSuffixDatabase get() {
            return PublicSuffixDatabase.instance;
        }

        public final void resetForTests$okhttp() {
            PublicSuffixDatabase.instance = new PublicSuffixDatabase(PublicSuffixList_androidKt.getDefault(PublicSuffixList.Companion));
        }

        private Companion() {
        }
    }

    public PublicSuffixDatabase(@NotNull PublicSuffixList publicSuffixList) {
        h.f(publicSuffixList, "publicSuffixList");
        this.publicSuffixList = publicSuffixList;
    }

    private final List<String> findMatchingRule(List<String> list) {
        String str;
        String str2;
        String str3;
        List<String> j6;
        List<String> j7;
        this.publicSuffixList.ensureLoaded();
        int size = list.size();
        f[] fVarArr = new f[size];
        for (int i6 = 0; i6 < size; i6++) {
            fVarArr[i6] = f.f14177g.d(list.get(i6));
        }
        int i7 = 0;
        while (true) {
            str = null;
            if (i7 < size) {
                str2 = Companion.binarySearch(this.publicSuffixList.getBytes(), fVarArr, i7);
                if (str2 != null) {
                    break;
                }
                i7++;
            } else {
                str2 = null;
                break;
            }
        }
        if (size > 1) {
            f[] fVarArr2 = (f[]) fVarArr.clone();
            int length = fVarArr2.length - 1;
            for (int i8 = 0; i8 < length; i8++) {
                fVarArr2[i8] = WILDCARD_LABEL;
                String binarySearch = Companion.binarySearch(this.publicSuffixList.getBytes(), fVarArr2, i8);
                if (binarySearch != null) {
                    str3 = binarySearch;
                    break;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
            int i9 = size - 1;
            int i10 = 0;
            while (true) {
                if (i10 >= i9) {
                    break;
                }
                String binarySearch2 = Companion.binarySearch(this.publicSuffixList.getExceptionBytes(), fVarArr, i10);
                if (binarySearch2 != null) {
                    str = binarySearch2;
                    break;
                }
                i10++;
            }
        }
        if (str != null) {
            return l.p0(EXCEPTION_MARKER + str, new char[]{'.'}, false, 0, 6, null);
        }
        if (str2 == null && str3 == null) {
            return PREVAILING_RULE;
        }
        if (str2 == null || (j6 = l.p0(str2, new char[]{'.'}, false, 0, 6, null)) == null) {
            j6 = m.j();
        }
        if (str3 == null || (j7 = l.p0(str3, new char[]{'.'}, false, 0, 6, null)) == null) {
            j7 = m.j();
        }
        if (j6.size() > j7.size()) {
            return j6;
        }
        return j7;
    }

    private final List<String> splitDomain(String str) {
        List<String> p02 = l.p0(str, new char[]{'.'}, false, 0, 6, null);
        if (h.a(m.M(p02), "")) {
            return m.E(p02, 1);
        }
        return p02;
    }

    @Nullable
    public final String getEffectiveTldPlusOne(@NotNull String str) {
        int size;
        int size2;
        h.f(str, "domain");
        String unicode = IDN.toUnicode(str);
        h.c(unicode);
        List<String> splitDomain = splitDomain(unicode);
        List<String> findMatchingRule = findMatchingRule(splitDomain);
        if (splitDomain.size() == findMatchingRule.size() && findMatchingRule.get(0).charAt(0) != '!') {
            return null;
        }
        if (findMatchingRule.get(0).charAt(0) == '!') {
            size = splitDomain.size();
            size2 = findMatchingRule.size();
        } else {
            size = splitDomain.size();
            size2 = findMatchingRule.size() + 1;
        }
        return g.l(g.i(m.C(splitDomain(str)), size - size2), ".", null, null, 0, null, null, 62, null);
    }
}
