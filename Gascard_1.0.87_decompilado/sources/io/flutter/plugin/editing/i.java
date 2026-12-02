package io.flutter.plugin.editing;

import android.view.textservice.SentenceSuggestionsInfo;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.SuggestionsInfo;
import android.view.textservice.TextInfo;
import android.view.textservice.TextServicesManager;
import h5.C1039a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements SpellCheckerSession.SpellCheckerSessionListener {

    /* renamed from: a, reason: collision with root package name */
    public final A2.f f7853a;

    /* renamed from: b, reason: collision with root package name */
    public final TextServicesManager f7854b;

    /* renamed from: c, reason: collision with root package name */
    public SpellCheckerSession f7855c;

    /* renamed from: d, reason: collision with root package name */
    public io.flutter.plugin.common.a f7856d;

    public i(TextServicesManager textServicesManager, A2.f fVar) {
        this.f7854b = textServicesManager;
        this.f7853a = fVar;
        fVar.f35L = this;
    }

    public final void a(String str, String str2, io.flutter.plugin.common.a aVar) {
        if (this.f7856d != null) {
            aVar.c("error", "Previous spell check request still pending.", null);
            return;
        }
        this.f7856d = aVar;
        Locale a6 = C1039a.a(str);
        if (this.f7855c == null) {
            this.f7855c = this.f7854b.newSpellCheckerSession(null, a6, this, true);
        }
        this.f7855c.getSentenceSuggestions(new TextInfo[]{new TextInfo(str2)}, 5);
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSentenceSuggestions(SentenceSuggestionsInfo[] sentenceSuggestionsInfoArr) {
        if (sentenceSuggestionsInfoArr.length == 0) {
            this.f7856d.a(new ArrayList());
            this.f7856d = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        SentenceSuggestionsInfo sentenceSuggestionsInfo = sentenceSuggestionsInfoArr[0];
        if (sentenceSuggestionsInfo == null) {
            this.f7856d.a(new ArrayList());
            this.f7856d = null;
            return;
        }
        for (int i6 = 0; i6 < sentenceSuggestionsInfo.getSuggestionsCount(); i6++) {
            SuggestionsInfo suggestionsInfoAt = sentenceSuggestionsInfo.getSuggestionsInfoAt(i6);
            int suggestionsCount = suggestionsInfoAt.getSuggestionsCount();
            if (suggestionsCount > 0) {
                HashMap hashMap = new HashMap();
                int offsetAt = sentenceSuggestionsInfo.getOffsetAt(i6);
                int lengthAt = sentenceSuggestionsInfo.getLengthAt(i6) + offsetAt;
                hashMap.put("startIndex", Integer.valueOf(offsetAt));
                hashMap.put("endIndex", Integer.valueOf(lengthAt));
                ArrayList arrayList2 = new ArrayList();
                boolean z3 = false;
                for (int i7 = 0; i7 < suggestionsCount; i7++) {
                    String suggestionAt = suggestionsInfoAt.getSuggestionAt(i7);
                    if (!suggestionAt.isEmpty()) {
                        arrayList2.add(suggestionAt);
                        z3 = true;
                    }
                }
                if (z3) {
                    hashMap.put("suggestions", arrayList2);
                    arrayList.add(hashMap);
                }
            }
        }
        this.f7856d.a(arrayList);
        this.f7856d = null;
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSuggestions(SuggestionsInfo[] suggestionsInfoArr) {
    }
}
