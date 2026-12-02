package io.flutter.plugin.editing;

import V4.u;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.DynamicLayout;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.common.MethodChannel;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends BaseInputConnection implements f {

    /* renamed from: a, reason: collision with root package name */
    public final u f7825a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7826b;

    /* renamed from: c, reason: collision with root package name */
    public final V0.a f7827c;

    /* renamed from: d, reason: collision with root package name */
    public final g f7828d;

    /* renamed from: e, reason: collision with root package name */
    public final EditorInfo f7829e;

    /* renamed from: f, reason: collision with root package name */
    public ExtractedTextRequest f7830f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7831g;

    /* renamed from: h, reason: collision with root package name */
    public CursorAnchorInfo.Builder f7832h;

    /* renamed from: i, reason: collision with root package name */
    public final ExtractedText f7833i;
    public final InputMethodManager j;

    /* renamed from: k, reason: collision with root package name */
    public final DynamicLayout f7834k;

    /* renamed from: l, reason: collision with root package name */
    public final a f7835l;

    /* renamed from: m, reason: collision with root package name */
    public final C1567k f7836m;

    /* renamed from: n, reason: collision with root package name */
    public int f7837n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(u uVar, int i6, V0.a aVar, C1567k c1567k, g gVar, EditorInfo editorInfo) {
        super(uVar, true);
        FlutterJNI flutterJNI = new FlutterJNI();
        this.f7831g = false;
        this.f7833i = new ExtractedText();
        this.f7837n = 0;
        this.f7825a = uVar;
        this.f7826b = i6;
        this.f7827c = aVar;
        this.f7828d = gVar;
        gVar.a(this);
        this.f7829e = editorInfo;
        this.f7836m = c1567k;
        this.f7835l = new a(0, flutterJNI);
        this.f7834k = new DynamicLayout(gVar, new TextPaint(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.j = (InputMethodManager) uVar.getContext().getSystemService("input_method");
    }

    @Override // io.flutter.plugin.editing.f
    public final void a(boolean z3) {
        g gVar = this.f7828d;
        gVar.getClass();
        int selectionStart = Selection.getSelectionStart(gVar);
        int selectionEnd = Selection.getSelectionEnd(gVar);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(gVar);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(gVar);
        InputMethodManager inputMethodManager = this.j;
        u uVar = this.f7825a;
        inputMethodManager.updateSelection(uVar, selectionStart, selectionEnd, composingSpanStart, composingSpanEnd);
        ExtractedTextRequest extractedTextRequest = this.f7830f;
        if (extractedTextRequest != null) {
            inputMethodManager.updateExtractedText(uVar, extractedTextRequest.token, c(extractedTextRequest));
        }
        if (this.f7831g) {
            inputMethodManager.updateCursorAnchorInfo(uVar, b());
        }
    }

    public final CursorAnchorInfo b() {
        CursorAnchorInfo.Builder builder = this.f7832h;
        if (builder == null) {
            this.f7832h = new CursorAnchorInfo.Builder();
        } else {
            builder.reset();
        }
        CursorAnchorInfo.Builder builder2 = this.f7832h;
        g gVar = this.f7828d;
        gVar.getClass();
        int selectionStart = Selection.getSelectionStart(gVar);
        gVar.getClass();
        builder2.setSelectionRange(selectionStart, Selection.getSelectionEnd(gVar));
        gVar.getClass();
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(gVar);
        gVar.getClass();
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(gVar);
        if (composingSpanStart >= 0 && composingSpanEnd > composingSpanStart) {
            this.f7832h.setComposingText(composingSpanStart, gVar.toString().subSequence(composingSpanStart, composingSpanEnd));
        } else {
            this.f7832h.setComposingText(-1, "");
        }
        return this.f7832h.build();
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.f7828d.b();
        this.f7837n++;
        return super.beginBatchEdit();
    }

    public final ExtractedText c(ExtractedTextRequest extractedTextRequest) {
        ExtractedText extractedText = this.f7833i;
        extractedText.startOffset = 0;
        extractedText.partialStartOffset = -1;
        extractedText.partialEndOffset = -1;
        CharSequence charSequence = this.f7828d;
        charSequence.getClass();
        extractedText.selectionStart = Selection.getSelectionStart(charSequence);
        charSequence.getClass();
        extractedText.selectionEnd = Selection.getSelectionEnd(charSequence);
        if (extractedTextRequest == null || (extractedTextRequest.flags & 1) == 0) {
            charSequence = charSequence.toString();
        }
        extractedText.text = charSequence;
        return extractedText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final void closeConnection() {
        super.closeConnection();
        this.f7828d.e(this);
        while (this.f7837n > 0) {
            endBatchEdit();
            this.f7837n--;
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i6, Bundle bundle) {
        int i7;
        if (Build.VERSION.SDK_INT >= 25 && (i6 & 1) != 0) {
            try {
                inputContentInfo.requestPermission();
                if (inputContentInfo.getDescription().getMimeTypeCount() > 0) {
                    inputContentInfo.requestPermission();
                    Uri contentUri = inputContentInfo.getContentUri();
                    String mimeType = inputContentInfo.getDescription().getMimeType(0);
                    Context context = this.f7825a.getContext();
                    if (contentUri != null) {
                        try {
                            InputStream openInputStream = context.getContentResolver().openInputStream(contentUri);
                            if (openInputStream != null) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[65536];
                                while (true) {
                                    try {
                                        i7 = openInputStream.read(bArr);
                                    } catch (IOException unused) {
                                        i7 = -1;
                                    }
                                    if (i7 == -1) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        HashMap hashMap = new HashMap();
                                        hashMap.put("mimeType", mimeType);
                                        hashMap.put("data", byteArray);
                                        hashMap.put("uri", contentUri.toString());
                                        ((MethodChannel) this.f7827c.f4558L).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(this.f7826b), "TextInputAction.commitContent", hashMap), null);
                                        inputContentInfo.releasePermission();
                                        return true;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i7);
                                }
                            }
                        } catch (FileNotFoundException unused2) {
                            inputContentInfo.releasePermission();
                            return false;
                        }
                    }
                    inputContentInfo.releasePermission();
                }
            } catch (Exception unused3) {
            }
        }
        return false;
    }

    public final boolean d(boolean z3, boolean z4) {
        int charCount;
        int charCount2;
        int charCount3;
        int charCount4;
        int min;
        int codePointBefore;
        int charCount5;
        int charCount6;
        int i6;
        int i7;
        int charCount7;
        g gVar = this.f7828d;
        int selectionStart = Selection.getSelectionStart(gVar);
        int selectionEnd = Selection.getSelectionEnd(gVar);
        int i8 = 0;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        a aVar = this.f7835l;
        if (z3) {
            FlutterJNI flutterJNI = (FlutterJNI) aVar.f7823L;
            if (selectionEnd <= 1 || (charCount6 = selectionEnd - (charCount5 = Character.charCount((codePointBefore = Character.codePointBefore(gVar, selectionEnd))))) == 0) {
                i7 = 0;
            } else {
                if (codePointBefore == 10) {
                    if (Character.codePointBefore(gVar, charCount6) == 13) {
                        charCount5++;
                    }
                } else if (flutterJNI.isCodePointRegionalIndicator(codePointBefore)) {
                    int codePointBefore2 = Character.codePointBefore(gVar, charCount6);
                    int charCount8 = charCount6 - Character.charCount(codePointBefore2);
                    int i9 = 1;
                    while (charCount8 > 0 && flutterJNI.isCodePointRegionalIndicator(codePointBefore2)) {
                        codePointBefore2 = Character.codePointBefore(gVar, charCount8);
                        charCount8 -= Character.charCount(codePointBefore2);
                        i9++;
                    }
                    if (i9 % 2 == 0) {
                        charCount5 += 2;
                    }
                } else if (codePointBefore == 8419) {
                    int codePointBefore3 = Character.codePointBefore(gVar, charCount6);
                    int charCount9 = charCount6 - Character.charCount(codePointBefore3);
                    if (charCount9 > 0 && flutterJNI.isCodePointVariantSelector(codePointBefore3)) {
                        int codePointBefore4 = Character.codePointBefore(gVar, charCount9);
                        if (a.s(codePointBefore4)) {
                            charCount7 = Character.charCount(codePointBefore4) + Character.charCount(codePointBefore3);
                            charCount5 += charCount7;
                        }
                    } else if (a.s(codePointBefore3)) {
                        charCount7 = Character.charCount(codePointBefore3);
                        charCount5 += charCount7;
                    }
                } else {
                    if (codePointBefore == 917631) {
                        int codePointBefore5 = Character.codePointBefore(gVar, charCount6);
                        charCount6 -= Character.charCount(codePointBefore5);
                        codePointBefore = codePointBefore5;
                        while (charCount6 > 0 && 917536 <= codePointBefore && codePointBefore <= 917630) {
                            charCount5 += Character.charCount(codePointBefore);
                            codePointBefore = Character.codePointBefore(gVar, charCount6);
                            charCount6 -= Character.charCount(codePointBefore);
                        }
                        if (!flutterJNI.isCodePointEmoji(codePointBefore)) {
                            i7 = selectionEnd - 2;
                        } else {
                            charCount5 += Character.charCount(codePointBefore);
                        }
                    }
                    if (flutterJNI.isCodePointVariantSelector(codePointBefore)) {
                        codePointBefore = Character.codePointBefore(gVar, charCount6);
                        if (flutterJNI.isCodePointEmoji(codePointBefore)) {
                            charCount5 += Character.charCount(codePointBefore);
                            charCount6 -= charCount5;
                        }
                    }
                    if (flutterJNI.isCodePointEmoji(codePointBefore)) {
                        boolean z6 = false;
                        int i10 = 0;
                        while (true) {
                            if (z6) {
                                charCount5 = Character.charCount(codePointBefore) + i10 + 1 + charCount5;
                                z6 = false;
                            }
                            if (flutterJNI.isCodePointEmojiModifier(codePointBefore)) {
                                int codePointBefore6 = Character.codePointBefore(gVar, charCount6);
                                int charCount10 = charCount6 - Character.charCount(codePointBefore6);
                                if (charCount10 > 0 && flutterJNI.isCodePointVariantSelector(codePointBefore6)) {
                                    codePointBefore6 = Character.codePointBefore(gVar, charCount10);
                                    if (flutterJNI.isCodePointEmoji(codePointBefore6)) {
                                        i6 = Character.charCount(codePointBefore6);
                                        Character.charCount(codePointBefore6);
                                    }
                                } else {
                                    i6 = 0;
                                }
                                if (flutterJNI.isCodePointEmojiModifierBase(codePointBefore6)) {
                                    charCount5 += Character.charCount(codePointBefore6) + i6;
                                }
                            } else {
                                if (charCount6 > 0) {
                                    int codePointBefore7 = Character.codePointBefore(gVar, charCount6);
                                    charCount6 -= Character.charCount(codePointBefore7);
                                    if (codePointBefore7 == 8205) {
                                        int codePointBefore8 = Character.codePointBefore(gVar, charCount6);
                                        charCount6 -= Character.charCount(codePointBefore8);
                                        if (charCount6 > 0 && flutterJNI.isCodePointVariantSelector(codePointBefore8)) {
                                            codePointBefore8 = Character.codePointBefore(gVar, charCount6);
                                            i10 = Character.charCount(codePointBefore8);
                                            charCount6 -= Character.charCount(codePointBefore8);
                                        } else {
                                            i10 = 0;
                                        }
                                        codePointBefore = codePointBefore8;
                                        z6 = true;
                                        if (charCount6 != 0 || !z6 || !flutterJNI.isCodePointEmoji(codePointBefore)) {
                                            break;
                                            break;
                                        }
                                    } else {
                                        codePointBefore = codePointBefore7;
                                    }
                                }
                                i10 = 0;
                                if (charCount6 != 0) {
                                    break;
                                }
                            }
                        }
                    }
                }
                i7 = selectionEnd - charCount5;
            }
            min = Math.max(i7, 0);
        } else {
            FlutterJNI flutterJNI2 = (FlutterJNI) aVar.f7823L;
            int length = gVar.length();
            int i11 = length - 1;
            if (selectionEnd >= i11) {
                i8 = length;
            } else {
                int codePointAt = Character.codePointAt(gVar, selectionEnd);
                int charCount11 = Character.charCount(codePointAt);
                int i12 = selectionEnd + charCount11;
                if (i12 != 0) {
                    if (codePointAt == 10) {
                        if (Character.codePointAt(gVar, i12) == 13) {
                            charCount11++;
                        }
                    } else if (flutterJNI2.isCodePointRegionalIndicator(codePointAt)) {
                        if (i12 < i11 && flutterJNI2.isCodePointRegionalIndicator(Character.codePointAt(gVar, i12))) {
                            int i13 = selectionEnd;
                            while (i13 > 0 && flutterJNI2.isCodePointRegionalIndicator(Character.codePointBefore(gVar, selectionEnd))) {
                                i13 -= Character.charCount(Character.codePointBefore(gVar, selectionEnd));
                                i8++;
                            }
                            if (i8 % 2 == 0) {
                                charCount11 += 2;
                            }
                        } else {
                            i8 = i12;
                        }
                    } else {
                        if (a.s(codePointAt)) {
                            charCount11 += Character.charCount(codePointAt);
                        }
                        if (codePointAt == 8419) {
                            int codePointBefore9 = Character.codePointBefore(gVar, i12);
                            int charCount12 = Character.charCount(codePointBefore9) + i12;
                            if (charCount12 < length && flutterJNI2.isCodePointVariantSelector(codePointBefore9)) {
                                int codePointAt2 = Character.codePointAt(gVar, charCount12);
                                if (a.s(codePointAt2)) {
                                    charCount2 = Character.charCount(codePointBefore9);
                                    charCount3 = Character.charCount(codePointAt2);
                                    charCount11 += charCount3 + charCount2;
                                }
                            } else if (a.s(codePointBefore9)) {
                                charCount = Character.charCount(codePointBefore9);
                                charCount11 += charCount;
                            }
                        } else if (flutterJNI2.isCodePointEmoji(codePointAt)) {
                            boolean z7 = false;
                            int i14 = 0;
                            while (true) {
                                if (z7) {
                                    charCount11 = Character.charCount(codePointAt) + i14 + 1 + charCount11;
                                    z7 = false;
                                }
                                if (flutterJNI2.isCodePointEmojiModifier(codePointAt)) {
                                    break;
                                }
                                if (i12 < length) {
                                    int codePointAt3 = Character.codePointAt(gVar, i12);
                                    int charCount13 = Character.charCount(codePointAt3) + i12;
                                    if (codePointAt3 == 8419) {
                                        int codePointBefore10 = Character.codePointBefore(gVar, charCount13);
                                        int charCount14 = Character.charCount(codePointBefore10) + charCount13;
                                        if (charCount14 < length && flutterJNI2.isCodePointVariantSelector(codePointBefore10)) {
                                            int codePointAt4 = Character.codePointAt(gVar, charCount14);
                                            if (a.s(codePointAt4)) {
                                                charCount2 = Character.charCount(codePointBefore10);
                                                charCount3 = Character.charCount(codePointAt4);
                                            }
                                        } else if (a.s(codePointBefore10)) {
                                            charCount = Character.charCount(codePointBefore10);
                                        }
                                    } else {
                                        if (flutterJNI2.isCodePointEmojiModifier(codePointAt3)) {
                                            charCount4 = Character.charCount(codePointAt3);
                                            break;
                                        }
                                        if (flutterJNI2.isCodePointVariantSelector(codePointAt3)) {
                                            charCount4 = Character.charCount(codePointAt3);
                                            break;
                                        }
                                        if (codePointAt3 == 8205) {
                                            int codePointAt5 = Character.codePointAt(gVar, charCount13);
                                            int charCount15 = Character.charCount(codePointAt5) + charCount13;
                                            if (charCount15 < length && flutterJNI2.isCodePointVariantSelector(codePointAt5)) {
                                                int codePointAt6 = Character.codePointAt(gVar, charCount15);
                                                int charCount16 = Character.charCount(codePointAt6);
                                                int charCount17 = Character.charCount(codePointAt6) + charCount15;
                                                i14 = charCount16;
                                                i12 = charCount17;
                                                codePointAt = codePointAt6;
                                                z7 = true;
                                                if (i12 < length || !z7 || !flutterJNI2.isCodePointEmoji(codePointAt)) {
                                                    break;
                                                }
                                            } else {
                                                codePointAt = codePointAt5;
                                                i12 = charCount15;
                                                z7 = true;
                                            }
                                        } else {
                                            codePointAt = codePointAt3;
                                            i12 = charCount13;
                                        }
                                    }
                                }
                                i14 = 0;
                                if (i12 < length) {
                                    break;
                                    break;
                                }
                            }
                            charCount11 += charCount4;
                        }
                    }
                    i8 = selectionEnd + charCount11;
                }
            }
            min = Math.min(i8, gVar.length());
        }
        if (selectionStart == selectionEnd && !z4) {
            setSelection(min, min);
            return true;
        }
        setSelection(selectionStart, min);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i6, int i7) {
        g gVar = this.f7828d;
        gVar.getClass();
        if (Selection.getSelectionStart(gVar) == -1) {
            return true;
        }
        return super.deleteSurroundingText(i6, i7);
    }

    public final boolean e(boolean z3, boolean z4) {
        g gVar = this.f7828d;
        int selectionStart = Selection.getSelectionStart(gVar);
        int selectionEnd = Selection.getSelectionEnd(gVar);
        boolean z6 = false;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        if (selectionStart == selectionEnd && !z4) {
            z6 = true;
        }
        beginBatchEdit();
        DynamicLayout dynamicLayout = this.f7834k;
        if (z6) {
            if (z3) {
                Selection.moveUp(gVar, dynamicLayout);
            } else {
                Selection.moveDown(gVar, dynamicLayout);
            }
            int selectionStart2 = Selection.getSelectionStart(gVar);
            setSelection(selectionStart2, selectionStart2);
        } else {
            if (z3) {
                Selection.extendUp(gVar, dynamicLayout);
            } else {
                Selection.extendDown(gVar, dynamicLayout);
            }
            setSelection(Selection.getSelectionStart(gVar), Selection.getSelectionEnd(gVar));
        }
        endBatchEdit();
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        boolean endBatchEdit = super.endBatchEdit();
        this.f7837n--;
        this.f7828d.c();
        return endBatchEdit;
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public final Editable getEditable() {
        return this.f7828d;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i6) {
        ExtractedTextRequest extractedTextRequest2;
        boolean z3 = true;
        if ((i6 & 1) == 0) {
            z3 = false;
        }
        if (z3) {
            extractedTextRequest2 = extractedTextRequest;
        } else {
            extractedTextRequest2 = null;
        }
        this.f7830f = extractedTextRequest2;
        return c(extractedTextRequest);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i6) {
        beginBatchEdit();
        boolean z3 = true;
        g gVar = this.f7828d;
        if (i6 == 16908319) {
            setSelection(0, gVar.length());
        } else {
            u uVar = this.f7825a;
            if (i6 == 16908320) {
                int selectionStart = Selection.getSelectionStart(gVar);
                int selectionEnd = Selection.getSelectionEnd(gVar);
                if (selectionStart != selectionEnd) {
                    int min = Math.min(selectionStart, selectionEnd);
                    int max = Math.max(selectionStart, selectionEnd);
                    ((ClipboardManager) uVar.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", gVar.subSequence(min, max)));
                    gVar.delete(min, max);
                    setSelection(min, min);
                }
            } else if (i6 == 16908321) {
                int selectionStart2 = Selection.getSelectionStart(gVar);
                int selectionEnd2 = Selection.getSelectionEnd(gVar);
                if (selectionStart2 != selectionEnd2) {
                    ((ClipboardManager) uVar.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", gVar.subSequence(Math.min(selectionStart2, selectionEnd2), Math.max(selectionStart2, selectionEnd2))));
                }
            } else if (i6 == 16908322) {
                ClipData primaryClip = ((ClipboardManager) uVar.getContext().getSystemService("clipboard")).getPrimaryClip();
                if (primaryClip != null) {
                    CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(uVar.getContext());
                    int max2 = Math.max(0, Selection.getSelectionStart(gVar));
                    int max3 = Math.max(0, Selection.getSelectionEnd(gVar));
                    int min2 = Math.min(max2, max3);
                    int max4 = Math.max(max2, max3);
                    if (min2 != max4) {
                        gVar.delete(min2, max4);
                    }
                    gVar.insert(min2, coerceToText);
                    int length = coerceToText.length() + min2;
                    setSelection(length, length);
                }
            } else {
                z3 = false;
            }
        }
        endBatchEdit();
        return z3;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i6) {
        int i7 = this.f7826b;
        V0.a aVar = this.f7827c;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            if (i6 != 5) {
                                if (i6 != 7) {
                                    ((MethodChannel) aVar.f4558L).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i7), "TextInputAction.done"), null);
                                } else {
                                    ((MethodChannel) aVar.f4558L).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i7), "TextInputAction.previous"), null);
                                }
                            } else {
                                ((MethodChannel) aVar.f4558L).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i7), "TextInputAction.next"), null);
                            }
                        } else {
                            ((MethodChannel) aVar.f4558L).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i7), "TextInputAction.send"), null);
                        }
                    } else {
                        ((MethodChannel) aVar.f4558L).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i7), "TextInputAction.search"), null);
                    }
                } else {
                    ((MethodChannel) aVar.f4558L).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i7), "TextInputAction.go"), null);
                }
            } else {
                ((MethodChannel) aVar.f4558L).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i7), "TextInputAction.newline"), null);
            }
        } else {
            ((MethodChannel) aVar.f4558L).a("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i7), "TextInputAction.unspecified"), null);
        }
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        V0.a aVar = this.f7827c;
        aVar.getClass();
        HashMap hashMap = new HashMap();
        hashMap.put("action", str);
        if (bundle != null) {
            HashMap hashMap2 = new HashMap();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj instanceof byte[]) {
                    hashMap2.put(str2, bundle.getByteArray(str2));
                } else if (obj instanceof Byte) {
                    hashMap2.put(str2, Byte.valueOf(bundle.getByte(str2)));
                } else if (obj instanceof char[]) {
                    hashMap2.put(str2, bundle.getCharArray(str2));
                } else if (obj instanceof Character) {
                    hashMap2.put(str2, Character.valueOf(bundle.getChar(str2)));
                } else if (obj instanceof CharSequence[]) {
                    hashMap2.put(str2, bundle.getCharSequenceArray(str2));
                } else if (obj instanceof CharSequence) {
                    hashMap2.put(str2, bundle.getCharSequence(str2));
                } else if (obj instanceof float[]) {
                    hashMap2.put(str2, bundle.getFloatArray(str2));
                } else if (obj instanceof Float) {
                    hashMap2.put(str2, Float.valueOf(bundle.getFloat(str2)));
                }
            }
            hashMap.put("data", hashMap2);
        }
        ((MethodChannel) aVar.f4558L).a("TextInputClient.performPrivateCommand", Arrays.asList(Integer.valueOf(this.f7826b), hashMap), null);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i6) {
        boolean z3;
        if ((i6 & 1) != 0) {
            this.j.updateCursorAnchorInfo(this.f7825a, b());
        }
        if ((i6 & 2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f7831g = z3;
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        return this.f7836m.z(keyEvent);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i6) {
        boolean composingText;
        beginBatchEdit();
        if (charSequence.length() == 0) {
            composingText = super.commitText(charSequence, i6);
        } else {
            composingText = super.setComposingText(charSequence, i6);
        }
        endBatchEdit();
        return composingText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setSelection(int i6, int i7) {
        beginBatchEdit();
        boolean selection = super.setSelection(i6, i7);
        endBatchEdit();
        return selection;
    }
}
